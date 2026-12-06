package lab2;

import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class MethodInvoker {

    public List<String> invokeAnnotatedMethods(Object obj) {
        ArrayList<String> log = new ArrayList<String>();
        Method[] methods = obj.getClass().getDeclaredMethods();

        for (Method method : methods) {
            if (!method.isAnnotationPresent(RunCount.class)) {
                continue;
            }

            if (Modifier.isPublic(method.getModifiers())) {
                continue;
            }

            Object[] params = new Object[method.getParameterCount()];
            for (int j = 0; j < params.length; j++) {
                params[j] = createParam(method.getParameterTypes()[j]);
            }

            if (Arrays.asList(params).contains(null)) {
                log.add("Не удалось создать параметр для " + method.getName());
                continue;
            }

            try {
                method.setAccessible(true);
                int count = method.getAnnotation(RunCount.class).value();
                for (int i = 0; i < count; i++) {
                    Object result = method.invoke(obj, params);
                    log.add("Вызов " + method.getName() + " №" + (i + 1) + ": " + result);
                }
            } catch (Exception e) {
                log.add("Ошибка в методе " + method.getName() + ": " + e.getMessage());
            }
        }
        return log;
    }

    private Object createParam(Class<?> type) {
        try {
            if (type.isPrimitive()) {
                return defaultValue(type);
            }

            Constructor<?>[] constructors = type.getDeclaredConstructors();
            Constructor<?> constructor = constructors[0];
            for (Constructor<?> c : constructors) {
                if (c.getParameterCount() < constructor.getParameterCount()) {
                    constructor = c;
                }
            }
            constructor.setAccessible(true);

            Class<?>[] types = constructor.getParameterTypes();
            Object[] args = new Object[types.length];
            for (int i = 0; i < args.length; i++) {
                args[i] = createParam(types[i]);
            }
            return constructor.newInstance(args);
        } catch (Exception e) {
            return null;
        }
    }

    private Object defaultValue(Class<?> type) {
        if (type.isArray()) {
            return Array.newInstance(type.getComponentType(), 0);
        }

        return switch (type.getName()) {
            case "int" -> 0;
            case "boolean" -> false;
            case "double" -> 0.0;
            case "long" -> 0L;
            case "float" -> 0.0f;
            case "short" -> (short) 0;
            case "byte" -> (byte) 0;
            case "char" -> '\u0000';
            case "java.lang.String" -> "строка";
            default -> null;
        };
    }
}
