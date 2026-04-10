package reporting.ExtentReports;


import com.aventstack.extentreports.AnalysisStrategy;
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;
import data.SystemProperties;
import lombok.extern.java.Log;
import org.aeonbits.owner.ConfigFactory;
import reporting.Environment;
import utils.DateUtil;

import java.io.File;
import java.net.InetAddress;


@Log
public class ExtentManager_ConsolidatedReport {


    private static ExtentReports extent;
    private static String documentTitle = "Automation Report";
    private static String fileSeperator = System.getProperty("file.separator");
    private static String reportFilepath = System.getProperty("user.dir") + fileSeperator + "Artifacts";
    static String reportName ="ConsolidateReport_" + DateUtil.currentDateExtentReport() + ".html";
    static String reportFileLocation=reportFilepath + fileSeperator + reportName;


/*    public static synchronized ExtentReports getInstance() {
        if (extent == null)
            createInstance();
        return extent;
    }*/


    /*public static synchronized ExtentReports createInstance() {
        ExtentReports extent=null;
        try {
            String fileName = getReportPath(reportFilepath);
            ExtentSparkReporter htmlReporter = new ExtentSparkReporter(fileName);
            htmlReporter.config().setTheme(Theme.DARK);
            htmlReporter.config().setDocumentTitle(documentTitle);
            htmlReporter.config().setEncoding("utf-16");
            htmlReporter.config().setReportName(reportName);
            htmlReporter.config().setTimeStampFormat("EEEE, MMMM dd, yyyy, hh:mm a '('zzz')'");
            extent = new ExtentReports();
            extent.setSystemInfo("PTE CODE", SystemProperties.ENV);
            extent.setSystemInfo("Environment URL", ConfigFactory.create(Environment.class).getEnvUrl());
            extent.setSystemInfo("Host Address", InetAddress.getLocalHost().getHostAddress());
            extent.setSystemInfo("Job URL", System.getProperty("job.url"));
            extent.setSystemInfo("Job ID", System.getProperty("job.id"));
            extent.setSystemInfo("Environment Name", System.getProperty("environment"));
            extent.setSystemInfo("User", System.getProperty("user.name"));
            extent.setSystemInfo("User ID", System.getProperty("user.id"));
            extent.setSystemInfo("User Email", System.getProperty("user.email"));
            extent.setAnalysisStrategy(AnalysisStrategy.TEST);
            extent.getStats();
            extent.attachReporter(htmlReporter);
        } catch (Exception e) {
            e.getCause();
        }
        return extent;
    }

    private static String getReportPath (String path) {
        File testDirectory = new File(path);
        if (!testDirectory.exists()) {
            if (testDirectory.mkdir()) {
                System.out.println("Directory: " + path + " is created!" );
                return reportFileLocation;
            } else {
                System.out.println("Failed to create directory: " + path);
                return System.getProperty("user.dir");
            }
        } else {
            System.out.println("Directory already exists: " + path);
        }
        return reportFileLocation;
    }*/


}