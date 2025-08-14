package util;

import java.util.HashMap;
import java.util.Map;

public class ParameterHandler {

    private static final ThreadLocal<Map<String, Object>> scenarioVariables =
            ThreadLocal.withInitial(HashMap::new);

    private ParameterHandler() {}

    public static void set(String key, Object value) {
        scenarioVariables.get().put(key, value);
    }

    public static Object get(String key) {
        return scenarioVariables.get().get(key);
    }

    public static String getAsString(String key) {
        Object value = get(key);
        return value != null ? value.toString() : null;
    }

    public static void remove(String key) {
        scenarioVariables.get().remove(key);
    }

    public static void clear() {
        scenarioVariables.get().clear();
    }
}
