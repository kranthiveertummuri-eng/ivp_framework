package domain.web;


import java.util.HashMap;
import java.util.Map;

public class FeatureContext {

    public enum Entity {
        PDF_FILE,
        PDF_FILES,
        INBOX,
        INTAKE,
        CASE,
        XML_FILE,
        SELECTED_ITEMS,
        SKIP_EXECUTION
    }

    private static ThreadLocal<Map<Entity, Object>> CONTEXT = ThreadLocal.withInitial(HashMap::new);

    public static void addObjectToContext(Entity entity, Object object) {
        CONTEXT.get().put(entity, object);
    }

    @SuppressWarnings("unchecked")
    public static <T> T getObjectFromContext(Entity entity) {
        return (T)CONTEXT.get().get(entity);
    }

    public static void resetContext() {
        CONTEXT.remove();
    }

}
