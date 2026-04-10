package synapsert.models;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Arrays;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

import static data.SystemProperties.FILE_SEPERATOR;


public final class TestCaseComments {
    final static ConcurrentMap<String, String> TEST_COMMENTS = new ConcurrentHashMap<>();
    final static String lineSeperator = System.getProperty("line.separator");
    private final static String FILE_PATH = FILE_SEPERATOR + "Artifacts" + FILE_SEPERATOR + "JiraArtifacts" + FILE_SEPERATOR + "test_comments.txt";
    private final static String KEY_VALUE_SEPARATOR = ",";
    private final static String LineSeparatorString = "---------LineSeparator---------";

    public static void put(String testId, String testComments) {

        TEST_COMMENTS.put(testId, testComments + lineSeperator + " For Detailed report, go to URL below: "
                + lineSeperator + LineSeparatorString);
    }

    public static String get(String testId) {
        return TEST_COMMENTS.get(testId).toString();

    }

    public static void serialize() {
        try {
            Files.write(Path.of(System.getProperty("user.dir"), FILE_PATH), () -> TEST_COMMENTS.entrySet().stream()
                    .<CharSequence>map(e -> e.getKey() + KEY_VALUE_SEPARATOR + e.getValue()).iterator());
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static Map<String, String> deserialize(String dirPath) {
        //Map<String, String> map = new HashMap<>();
        Path path = Path.of(dirPath + FILE_PATH);
        try {
            String[] aa = Files.readString(path).trim().split("---------LineSeparator---------");
            Arrays.stream(aa).forEach(e -> {
                String[] split = e.split(",", 2);
                TEST_COMMENTS.put(split[0].trim(), split[1].trim());
            });

        } catch (IOException e) {
            e.printStackTrace();
        }
        return TEST_COMMENTS;
    }
}