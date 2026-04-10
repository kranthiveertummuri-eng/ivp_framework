package reporting;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

import static data.SystemProperties.FILE_SEPERATOR;

public class TestModuleResultsMap {

    final static ConcurrentMap<String, Integer> MODULE_RESULTS_PASS = new ConcurrentHashMap<>();
    final static ConcurrentMap<String, Integer> MODULE_RESULTS_FAIL = new ConcurrentHashMap<>();
    private final static String FILE_PATH = FILE_SEPERATOR + "Artifacts" + FILE_SEPERATOR + "JiraArtifacts" + FILE_SEPERATOR+ "module_results.txt";
    private final static String KEY_VALUE_SEPARATOR = ",";


    public static void modulepasscounter(String moduleName) {
        MODULE_RESULTS_PASS.putIfAbsent(moduleName, 0);
        MODULE_RESULTS_FAIL.putIfAbsent(moduleName, 0);
        int increment = MODULE_RESULTS_PASS.get(moduleName) + 1;
        MODULE_RESULTS_PASS.put(moduleName, increment);

    }

    public static void modulefailcounter(String moduleName) {
        MODULE_RESULTS_FAIL.putIfAbsent(moduleName, 0);
        MODULE_RESULTS_PASS.putIfAbsent(moduleName, 0);
        int increment = MODULE_RESULTS_FAIL.get(moduleName) + 1;
        MODULE_RESULTS_FAIL.put(moduleName, increment);

    }

    public static void serialize() {
        try {
            Files.write(Path.of(System.getProperty("user.dir"), FILE_PATH), () -> MODULE_RESULTS_PASS.entrySet().stream()
                    .<CharSequence>map(e -> e.getKey() + KEY_VALUE_SEPARATOR + e.getValue().toString() + KEY_VALUE_SEPARATOR + MODULE_RESULTS_FAIL.get(e.getKey())).iterator());
        } catch (IOException e) {
            e.printStackTrace();
        }
    }


    public static Map<String, List<String>> deserialize(String dirPath) {
        Map<String,  List<String>> map = new HashMap<>();
        try {
            Files.lines(Path.of(dirPath, FILE_PATH)).forEach(e -> {
                List<String> list=new ArrayList<>();
                String[] values = e.split(KEY_VALUE_SEPARATOR);
                String key = values[0];
                String passcount=values[1];
                String failcount=values[2];
                list.add(passcount);
                list.add(failcount);
                map.put(key, list);
            });
        } catch (IOException e) {
            e.printStackTrace();
        }
        return map;
    }




}
