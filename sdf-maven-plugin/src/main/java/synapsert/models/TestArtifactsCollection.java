package synapsert.models;

import com.google.common.collect.ArrayListMultimap;
import com.google.common.collect.Multimap;

import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

import static data.SystemProperties.FILE_SEPERATOR;


public class TestArtifactsCollection {

    final public static Multimap<String, String> AttachmentsCollectionMapForArtifacts = ArrayListMultimap.create();
    private static String fileSeperator = System.getProperty("file.separator");
    //private static String artifactFilepath = System.getProperty("user.dir") + fileSeperator + "Artifacts" + fileSeperator;
    private final static String FILE_PATH = FILE_SEPERATOR + "Artifacts" +FILE_SEPERATOR + "JiraArtifacts" + FILE_SEPERATOR + "additional_artifacts.txt";
    private final static String KEY_VALUE_SEPARATOR = ",";

    public static void addingArtifact(String synapseRTTestCaseNames, String fileNames) {
        // String testCaseName = method.getAnnotation(SynapseArtifacts.class).testcaseKey();

        String[] testCases = synapseRTTestCaseNames.split(",");
        String[] multipleFileNames = fileNames.split(",");
        for (String tc : testCases) {

            for (String fileName : multipleFileNames) {
                AttachmentsCollectionMapForArtifacts.put(tc.trim(), fileName);
            }

        }
    }

    public static void serialize() {

        try {
            FileWriter writer = new FileWriter(System.getProperty("user.dir") + FILE_PATH, false);

            StringBuilder values = new StringBuilder();
            for (String reportName : AttachmentsCollectionMapForArtifacts.keySet()) {
                writer.append(reportName);
                for (String tc : AttachmentsCollectionMapForArtifacts.get(reportName)) {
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
        AttachmentsCollectionMapForArtifacts.clear();
        try {
            Files.lines(Path.of(dirPath, FILE_PATH)).forEach(e -> {
                String[] split = e.split(KEY_VALUE_SEPARATOR);
                for(int i=1; i<split.length;i++){
                    AttachmentsCollectionMapForArtifacts.put(split[0], split[i]);
                }
            });
        } catch (IOException e) {
            e.printStackTrace();
        }
        return AttachmentsCollectionMapForArtifacts;
    }

}
