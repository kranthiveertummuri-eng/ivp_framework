package reporting.ExtentReports;


import com.google.common.collect.ArrayListMultimap;
import com.google.common.collect.Multimap;

import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

import static data.SystemProperties.FILE_SEPERATOR;


public class TestCaseReportPaths {

    public static Multimap<String, String> reportsPathTestCasesMultiMap = ArrayListMultimap.create();
    public static Map<Integer, String> reportsPathWithTestCaseThreadIDMap = new HashMap<Integer, String>();
    private final static String FILE_PATH = FILE_SEPERATOR + "Artifacts" + FILE_SEPERATOR + "JiraArtifacts" + FILE_SEPERATOR+ "testcases_reportpath.txt";
    private final static String KEY_VALUE_SEPARATOR = ",";

    public static void putTestCaseKeys(String reportPath, String TcKey) {

        reportsPathTestCasesMultiMap.put(reportPath, TcKey);

    }

    public static Collection<String> getTestCaseKeys(String reportPath) {

        return reportsPathTestCasesMultiMap.get(reportPath);

    }

    public static void serialize() {

        try {
            FileWriter writer = new FileWriter(System.getProperty("user.dir") + FILE_PATH, false);

            StringBuilder values = new StringBuilder();
            for (String reportName : reportsPathTestCasesMultiMap.keySet()) {
                writer.append(reportName);
                for (String tc : reportsPathTestCasesMultiMap.get(reportName)) {
                    writer.append(KEY_VALUE_SEPARATOR).append(tc);

                }
                writer.append("\n");

            }
            writer.close();
        } catch (IOException ioException) {
            ioException.printStackTrace();
        }


    }

    public static  Multimap<String, String>  deserialize(String dirPath) {
        reportsPathTestCasesMultiMap.clear();
        try {
            Files.lines(Path.of(dirPath, FILE_PATH)).forEach(e -> {
                String[] split = e.split(KEY_VALUE_SEPARATOR);
                for(int i=1; i<split.length;i++){
                    reportsPathTestCasesMultiMap.put(split[0], split[i]);
                }
            });
        } catch (IOException e) {
            e.printStackTrace();
        }
        return reportsPathTestCasesMultiMap;
    }

}
