package reporting;


import java.util.concurrent.TimeUnit;

public class suiteExecutionTimeStamp {

    public static long startTime=0;
    public static long endTime=0;


    public static String timeDuration() {
        long executionTime = endTime - startTime;
        String duration= String.valueOf(TimeUnit.MILLISECONDS.toMinutes(executionTime));
        return duration+" minutes";
    }
}
