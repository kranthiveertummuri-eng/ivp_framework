package reporting.ExtentReports;


import com.aventstack.extentreports.AnalysisStrategy;
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.JsonFormatter;
import com.aventstack.extentreports.reporter.configuration.Theme;
import data.SystemProperties;
import helpers.Environment;
import helpers.EnvironmentHelper;
import lombok.extern.java.Log;
import utils.DateUtil;

import java.io.File;
import java.net.InetAddress;

import static data.SystemProperties.*;


@Log
public class ExtentManager {


    //private  ExtentReports extent;
    private static String documentTitle = "Automation Report";
    private static String fileSeperator = System.getProperty("file.separator");
    private static String reportFilepath = System.getProperty("user.dir") + fileSeperator + "Artifacts";
    static String reportName;
    static String reportFileLocation;
    public static String currentdate = null;

    public static ExtentReports extentObj ;

    public static ExtentReports getExtentObjForConsolidatedReport() {
        if(extentObj==null){
            extentObj = ExtentManager.getInstance("ConsolidatedReport");
        }
        return extentObj;


    }

    public static synchronized ExtentReports getInstance(String testName) {
        currentdate = DateUtil.currentDateExtentReport();
        reportName = testName + "_" + currentdate + ".html";
        reportFileLocation = reportFilepath + fileSeperator + reportName;
        ExtentReports extent = new ExtentReports();
        return initializeInstance(reportFileLocation, extent);
    }

  /*  public static synchronized String getJsonFilePath(){
        return reportFilepath + fileSeperator + "JsonFile_" + currentdate + ".json";
    }*/

    public static synchronized ExtentReports initializeInstance(String fileName, ExtentReports extent) {
     //   String jsonFilePath = getJsonFilePath();
        try {
            //String fileName = getReportPath(reportFilepath);

            ExtentSparkReporter htmlReporter = new ExtentSparkReporter(fileName);
         /*   JsonFormatter json = new JsonFormatter(jsonFilePath);*/
            htmlReporter.config().setTheme(Theme.DARK);
            htmlReporter.config().setDocumentTitle(documentTitle);
            htmlReporter.config().setEncoding("utf-16");
            htmlReporter.config().setReportName(reportName);
            htmlReporter.config().setTimeStampFormat("EEEE, MMMM dd, yyyy, hh:mm a '('zzz')'");
            extent = new ExtentReports();
            // extent.setSystemInfo("OS", "Windows");
            extent.setSystemInfo("Environment Name (PTE CODE)", ENV);
            extent.setSystemInfo("Environment URL", EnvironmentHelper.ENV.getEnvUrl());
            extent.setSystemInfo("Host Address", InetAddress.getLocalHost().getHostAddress());
            extent.setSystemInfo("Test Suite Name", SUITENAME);
            extent.setSystemInfo("Job URL", System.getProperty("job.url"));
            extent.setSystemInfo("Job ID", System.getProperty("job.id"));
            // extent.setSystemInfo("Environment Name", System.getProperty("env.name"));
            extent.setSystemInfo("User", System.getProperty("user.name"));
            extent.setSystemInfo("User ID", System.getProperty("user.id"));
            extent.setSystemInfo("User Email", System.getProperty("user.email"));
            extent.setSystemInfo("Browser Type", System.getProperty("remote.driver.type"));
            extent.setAnalysisStrategy(AnalysisStrategy.TEST);
            extent.getStats();
           /* extent.createDomainFromJsonArchive(jsonFilePath);*/
            extent.attachReporter(htmlReporter);
        } catch (Exception e) {
            e.getCause();
        }
        return extent;
    }


}