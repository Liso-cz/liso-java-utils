package cz.ebrothers.common.utils;

import org.apache.commons.lang3.reflect.FieldUtils;
import org.apache.commons.lang3.reflect.MethodUtils;
import org.apache.commons.text.WordUtils;

import java.beans.IntrospectionException;
import java.beans.Introspector;
import java.beans.PropertyDescriptor;
import java.lang.annotation.Annotation;
import java.lang.reflect.*;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Reflection utilities.
 */
public class ReflectionUtils {

	/**
	 * Returns a field of the {@code fieldName} name declared in the specified object class and its super classes and makes it accessible.
	 */
	public static Field getField(Object object, String fieldName) {

		Field field = null;
		Class<?> klass = object.getClass();
		do {
			for (Field f : klass.getDeclaredFields()) {
				if (fieldName.equals(f.getName())) {
					field = f;
					field.setAccessible(true);
					break;
				}
			}
			klass = klass.getSuperclass();
		} while (field == null && klass != Object.class);

		return field;
	}

	/**
	 * Returns a method of the {@code methodName} name declared in the specified object class and its super classes and makes it accessible.
	 */
	public static Method getMethod(Object object, String methodName, Object... args) {
	    
	    Method method = null;
	    Class<?> klass = object.getClass();
	    Class<?>[] argClasses = Arrays.stream(args)
	            .map(param -> param.getClass())
	            .collect(Collectors.toList()).toArray(new Class<?>[0]);
	    // TODO:
	    for (int i = 0; i < argClasses.length; i++) {
	        if (argClasses[i].equals(Double.class)) {
	            argClasses[i] = double.class;
	        }
	    }

	    do {
	        try {
                method = klass.getDeclaredMethod(methodName, argClasses);
            } catch (NoSuchMethodException | SecurityException e) {
            }
	        klass = klass.getSuperclass();
	    } while (method == null && klass != Object.class);

	    if (method != null) {
	        method.setAccessible(true);
	    }
	    
	    return method;
	}

    public static boolean isField(Class<?> aClass, String name) {
        final Field[] declaredFields = FieldUtils.getAllFields(aClass);
        for (Field field : declaredFields) {
            if (field.getName().equals(name)) {
                return true;
            }
        }

        return false;
    }

    public static Field findField(Class<?> aClass, String name) {
        final Field[] declaredFields = FieldUtils.getAllFields(aClass);
        for (Field field : declaredFields) {
            if (field.getName().equals(name)) {
                return field;
            }
        }

        return null;
    }

    /**
     * todo:
     *
     * @param aClass
     * @param property
     * @param annotation
     * @return
     * @throws NoSuchFieldException
     */
    public static <T extends Annotation> T hasAnnotation(Class<?> aClass, PropertyDescriptor property, Class<T> annotation)
            throws NoSuchFieldException {
        if (isField(aClass, property.getName())) {
            final Field declaredField = findField(aClass, property.getName());
            T result = declaredField.getAnnotation(annotation);
            if (result != null)
                return result;
        }

        if (property.getReadMethod() != null) {
            final Method readMethod = property.getReadMethod();
            T result = readMethod.getAnnotation(annotation);
            return result;
        }

        return null;
    }
    public static boolean hasDefaultConstructor(Class<?> aClass) {
        for (Constructor<?> constructor : aClass.getConstructors()) {
            if (constructor.getParameterCount() == 0)
                return true;
        }

        return false;
    }

    public static Method findGetterMethod(Class<?> aClass, Field field) {
        String fieldName = field.getName();

        String getMethodName = "get" + WordUtils.capitalize(fieldName);
        Method result = MethodUtils.getAccessibleMethod(aClass, getMethodName);
        if (result == null) {
            String isMethodName = "is" + WordUtils.capitalize(fieldName);
            result = MethodUtils.getAccessibleMethod(aClass, isMethodName);
        }

        return result;
    }
    public static Method findSetterMethod(Class<?> aClass, Field field) {
        String fieldName = field.getName();

        String getMethodName = "set" + WordUtils.capitalize(fieldName);
        Method result = MethodUtils.getAccessibleMethod(aClass, getMethodName, field.getType());
        return result;
    }

    public static List<PropertyDescriptor> getAllPropertyDescriptors(Class<?> aClass) throws IntrospectionException {
        List<PropertyDescriptor> result = new ArrayList<>();

        Class<?> clazz = aClass;
        do {
            final PropertyDescriptor[] propertyDescriptors = Introspector.getBeanInfo(clazz).getPropertyDescriptors();
            result.addAll(Arrays.asList(propertyDescriptors));

            clazz = clazz.getSuperclass();
        } while (clazz != null);

        return result;
    }

    /**
     * Returns class of generic type for given interface which is implemented by given {@code target}/
     *
     * @param target
     * @param genericInterface
     * @return
     * @throws ClassNotFoundException
     */
    public static Class<?> getGenericType(Object target, Class<?> genericInterface) throws ClassNotFoundException {
        ParameterizedType interfaceType = findInterface(target, genericInterface);
        if (interfaceType != null) {
            final Type[] actualTypeArguments = interfaceType.getActualTypeArguments();
            final Type genericType = actualTypeArguments[0]; // we assume that it has only one generic type

            Class<?> result = Class.forName(genericType.getTypeName());
            return result;
        }

        return null;
    }

    /**
     * Returns parametrized (generic) type of given interface inplmeneted by {@code target}.
     *
     * @param target
     * @param interfaceClass
     * @return
     */
    public static ParameterizedType findInterface(Object target, Class<?> interfaceClass) {
        String className = interfaceClass.getName();


        for (Type anInterface : target.getClass().getGenericInterfaces()) {
            if (anInterface instanceof ParameterizedType) {
                ParameterizedType genericInterfaceType = (ParameterizedType) anInterface;

                final String typeName = genericInterfaceType.getRawType().getTypeName();
                if (typeName.equals(className))
                    return genericInterfaceType;
            }
        }

        return null;
    }
    
    public static Object invoke(Object obj, String methodName, Object...arguments) throws NoSuchMethodException {
        try {
            Method method = getMethod(obj, methodName, arguments);
            if (method == null) {
                throw new NoSuchMethodException(methodName);
            }
            Object result = method.invoke(obj, arguments);
            return result;
        } catch (SecurityException | InvocationTargetException | IllegalAccessException e) {
            throw new NoSuchMethodException(e.getMessage());
        }
    }
}
