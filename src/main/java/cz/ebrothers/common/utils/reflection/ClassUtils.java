package cz.ebrothers.common.utils.reflection;

/**
 * User: Liso_cz
 * Date: 10.07.2019
 * Time: 16:03
 */
public final class ClassUtils {


    private ClassUtils() {

    }

    /**
     * Returns {@code true} if any of given classes are assignable from class of given object.
     *
     * @param object  the object whose class is checked
     * @param classes the classes to test assignability against
     * @return {@code true} if any of the given classes is assignable from the object's class
     */
    public static boolean isAssignableFrom(Object object, Class<?>[] classes) {
        final Class<?> objectClass = object.getClass();

        for (Class<?> aClass : classes) {
            if (aClass.isAssignableFrom(objectClass)) {
                return true;
            }
        }

        return false;
    }
}
