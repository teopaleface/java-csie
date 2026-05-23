package reflection;

import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.StringJoiner;

public final class ReflectionUtils {
    private ReflectionUtils() {
    }

    public static void printClassInformation(Class<?> clazz) {
        System.out.println("Class name: " + clazz.getName());
        System.out.println("Package name: " + clazz.getPackageName());
        System.out.println("Superclass: " + clazz.getSuperclass().getName());

        Class<?>[] interfaces = clazz.getInterfaces();
        if (interfaces.length == 0) {
            System.out.println("Interfaces: none");
            return;
        }

        System.out.println("Interfaces:");
        for (Class<?> currentInterface : interfaces) {
            System.out.println(currentInterface.getName());
        }
    }

    public static void printDeclaredFields(Class<?> clazz) {
        for (Field field : clazz.getDeclaredFields()) {
            System.out.println(Modifier.toString(field.getModifiers()) + " "
                    + field.getType().getSimpleName() + " "
                    + field.getName());
        }
    }

    public static void printDeclaredMethods(Class<?> clazz) {
        for (Method method : clazz.getDeclaredMethods()) {
            System.out.println(Modifier.toString(method.getModifiers()) + " "
                    + method.getReturnType().getSimpleName() + " "
                    + method.getName() + "(" + getParameterTypes(method) + ")");
        }
    }

    public static Object createWithNoArgumentConstructor(Class<?> clazz) throws ReflectiveOperationException {
        Constructor<?> constructor = clazz.getConstructor();
        return constructor.newInstance();
    }

    public static Object callPublicMethod(Object target, String methodName) throws ReflectiveOperationException {
        Method method = target.getClass().getMethod(methodName);
        return method.invoke(target);
    }

    public static Object readPrivateField(Object target, String fieldName) throws ReflectiveOperationException {
        Field field = target.getClass().getDeclaredField(fieldName);
        field.setAccessible(true);
        return field.get(target);
    }

    public static void updatePrivateField(Object target, String fieldName, Object value) throws ReflectiveOperationException {
        Field field = target.getClass().getDeclaredField(fieldName);
        field.setAccessible(true);
        field.set(target, value);
    }

    public static Object callPrivateMethod(Object target, String methodName) throws ReflectiveOperationException {
        Method method = target.getClass().getDeclaredMethod(methodName);
        method.setAccessible(true);
        return method.invoke(target);
    }

    public static Object createWithConstructor(Class<?> clazz, Object... arguments) throws ReflectiveOperationException {
        Class<?>[] parameterTypes = new Class<?>[arguments.length];

        for (int i = 0; i < arguments.length; i++) {
            parameterTypes[i] = toPrimitiveType(arguments[i].getClass());
        }

        Constructor<?> constructor = clazz.getConstructor(parameterTypes);
        return constructor.newInstance(arguments);
    }

    public static void inspect(Object obj) throws ReflectiveOperationException {
        Class<?> clazz = obj.getClass();
        System.out.println("Object type: " + clazz.getName());

        for (Field field : clazz.getDeclaredFields()) {
            field.setAccessible(true);
            System.out.println(field.getName() + " = " + field.get(obj));
        }
    }

    public static String toJson(Object obj) throws ReflectiveOperationException {
        StringJoiner json = new StringJoiner(",", "{", "}");

        for (Field field : obj.getClass().getDeclaredFields()) {
            field.setAccessible(true);
            Object value = field.get(obj);
            json.add("\"" + field.getName() + "\":" + toJsonValue(value));
        }

        return json.toString();
    }

    public static <T> T fromCsv(Class<T> clazz, String headerRow, String valueRow) throws ReflectiveOperationException {
        String[] headers = headerRow.split(",");
        String[] values = valueRow.split(",");

        if (headers.length != values.length) {
            throw new IllegalArgumentException("Header count does not match value count.");
        }

        T object = clazz.getConstructor().newInstance();

        for (int i = 0; i < headers.length; i++) {
            Field field = clazz.getDeclaredField(headers[i].trim());
            field.setAccessible(true);
            field.set(object, convertValue(values[i].trim(), field.getType()));
        }

        return object;
    }

    private static String getParameterTypes(Method method) {
        StringJoiner parameters = new StringJoiner(", ");

        for (Class<?> parameterType : method.getParameterTypes()) {
            parameters.add(parameterType.getSimpleName());
        }

        return parameters.toString();
    }

    private static Class<?> toPrimitiveType(Class<?> type) {
        if (type == Integer.class) {
            return int.class;
        }
        if (type == Long.class) {
            return long.class;
        }
        if (type == Double.class) {
            return double.class;
        }
        if (type == Boolean.class) {
            return boolean.class;
        }
        return type;
    }

    private static String toJsonValue(Object value) {
        if (value == null) {
            return "null";
        }
        if (value instanceof Number || value instanceof Boolean) {
            return value.toString();
        }
        return "\"" + escapeJson(value.toString()) + "\"";
    }

    private static String escapeJson(String value) {
        return value.replace("\\", "\\\\").replace("\"", "\\\"");
    }

    private static Object convertValue(String value, Class<?> targetType) {
        if (targetType == String.class) {
            return value;
        }
        if (targetType == int.class || targetType == Integer.class) {
            return Integer.parseInt(value);
        }
        if (targetType == long.class || targetType == Long.class) {
            return Long.parseLong(value);
        }
        if (targetType == double.class || targetType == Double.class) {
            return Double.parseDouble(value);
        }
        if (targetType == boolean.class || targetType == Boolean.class) {
            return Boolean.parseBoolean(value);
        }
        throw new IllegalArgumentException("Unsupported field type: " + targetType.getName());
    }
}
