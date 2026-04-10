package synapsert;

import data.SystemProperties;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

import static data.SystemProperties.FILE_SEPERATOR;

public final class TestStatusCollector {
    private final static ConcurrentMap<String, TestExecutionStatus> TEST_STATUS_MAP = new ConcurrentHashMap<>();
    private final static String FILE_PATH = SystemProperties.FILE_SEPERATOR + "Artifacts" + FILE_SEPERATOR + "JiraArtifacts" +FILE_SEPERATOR + "test_status.txt";
    private final static String KEY_VALUE_SEPARATOR = ",";
    //public final static ConcurrentMap<String, Xls_Reader> testNameWithExcelSheetPath  = new ConcurrentHashMap<>();
    public final static ConcurrentMap<String, String> executionStatusForExcel = new ConcurrentHashMap<>();

    public static void put(String testId, TestExecutionStatus status) {
        TEST_STATUS_MAP.merge(testId, status, (v1, v2) ->
                (v2.equals(TestExecutionStatus.Failed)) ? v2 : v1);
    }
    public static ConcurrentMap<String, TestExecutionStatus> getMap() {
        return TEST_STATUS_MAP;
    }

    public static void update(String testId, TestExecutionStatus status) {
        TEST_STATUS_MAP.put(testId,status);
    }
    public static void serialize() {
        try {
            Files.write(Path.of(System.getProperty("user.dir"), FILE_PATH), () -> TEST_STATUS_MAP.entrySet().stream()
                    .<CharSequence>map(e -> e.getKey() + KEY_VALUE_SEPARATOR + e.getValue().name()).iterator());
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static Map<String, String> deserialize(String dirPath) {
        Map<String, String> map = new HashMap<>();
        try {
            Files.lines(Path.of(dirPath, FILE_PATH)).forEach(e -> {
                String[] split = e.split(KEY_VALUE_SEPARATOR);
                map.put(split[0], split[1]);
            });
        } catch (IOException e) {
            e.printStackTrace();
        }
        return map;
    }

    /* public static void putExcelPath(String testName, Xls_Reader xls) {
         testNameWithExcelSheetPath.put(testName, xls);
     }
 */
    public static void putExecutionStatus(String testName, String executionStatus) {

        executionStatusForExcel.merge(testName, executionStatus,
                (v1, v2) -> (v2.equals("Y")) ? v2 : v1);
    }

}
