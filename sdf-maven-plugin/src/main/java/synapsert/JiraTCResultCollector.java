package synapsert;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

public class JiraTCResultCollector {
    public static Map<Integer, ConcurrentMap<String, TestExecutionStatus>> testResultsStatus = new HashMap<>();
    public static ConcurrentMap<String,String> testCaseScreenShots=new ConcurrentHashMap<>();



    public static synchronized  ConcurrentMap<String, TestExecutionStatus> getTestMap() {
        return testResultsStatus.get((int) (long) (Thread.currentThread().getId()));

    }

    public static void storingResults(String testCaseName, TestExecutionStatus result) {
        String testName= testCaseName.trim();
        System.out.println(testName+": -->  "+(int) (long) (Thread.currentThread().getId()));
        if(!testResultsStatus.containsKey((int) (long) (Thread.currentThread().getId()))){
            ConcurrentMap<String, TestExecutionStatus> TEST_RESULT = new ConcurrentHashMap<>();

            TEST_RESULT.put(testName,result);
            testResultsStatus.put((int) (long) (Thread.currentThread().getId()), TEST_RESULT);
        }
        else
            testResultsStatus.get((int) (long) (Thread.currentThread().getId())).put(testName, result);



    }



}
