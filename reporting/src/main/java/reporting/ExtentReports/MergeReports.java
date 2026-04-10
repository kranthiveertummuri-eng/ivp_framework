package reporting.ExtentReports;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import java.util.stream.Collectors;

public class MergeReports {
    public static void main(String[] args) {
        String dir = "C:\\Users\\Q1032860\\Desktop\\MergedReport";
        ExtentSparkReporter mergedSpark = new ExtentSparkReporter("C:\\Users\\Q1032860\\Desktop\\MergedReport\\spark.html");
        mergedSpark.config().setTheme(Theme.DARK);
        mergedSpark.config().setDocumentTitle("Consolidated Report Of All Teams");
        mergedSpark.config().setEncoding("utf-16");
        mergedSpark.config().setReportName("Consolidated Report Of All Teams");
        mergedSpark.config().setTimeStampFormat("EEEE, MMMM dd, yyyy, hh:mm a '('zzz')'");

        ExtentReports extentMerged = new ExtentReports();
        try{
            List<Path> paths = Files.walk(Paths.get(dir),2)
                    .filter(Files::isRegularFile)
                    .filter(path-> path.getFileName().toString().endsWith(".json")) // fetch only the files which are ending with .JSON
                    .collect(Collectors.toList());

            for(Path path : paths) {
                try {
                    extentMerged.createDomainFromJsonArchive(path.toString());
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }

            extentMerged.attachReporter(mergedSpark);
            extentMerged.flush();
        }catch (Exception e) {
            e.printStackTrace();
        }
    }
}
