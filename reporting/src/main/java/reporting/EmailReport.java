package reporting;


import data.SystemProperties;
import helpers.Environment;
import helpers.EnvironmentHelper;
import lombok.extern.java.Log;
import org.testng.collections.Lists;
import utils.DateUtil;

import java.io.*;
import java.text.NumberFormat;
import java.text.SimpleDateFormat;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static data.SystemProperties.*;


@Log
public class EmailReport {
    private static SimpleDateFormat sdfdate = new SimpleDateFormat("yyyy-MM-dd hh:mm:ss a");
    private static SimpleDateFormat sdftime = new SimpleDateFormat("HH:mm:ss a");
    private static String outFilename = "EmailReport.html";
    private static NumberFormat integerFormat = NumberFormat.getIntegerInstance();
    private static NumberFormat decimalFormat = NumberFormat.getNumberInstance();
    private static Map<String, List<Integer>> testModuleResults;
    private static Map<String, List<String>> testCaseResults;
    protected static PrintWriter writer;
    protected List<LightningCustomEmailReport.SuiteResult> suiteResults = Lists.newArrayList();
    private static StringBuilder buffer = new StringBuilder();
    private static String currentDate;
    private static Map<String, List<String>> modulecounts = new HashMap<>();
    private static String URL= EnvironmentHelper.ENV.getEnvUrl();

    public static void generateReport() {
        try {
            writer = createWriter(System.getProperty("user.dir") + FILE_SEPERATOR + "Artifacts");
            modulecounts = TestModuleResultsMap.deserialize(System.getProperty("user.dir"));

            writeDocumentStart();
            writeHead();
            writeBody();
            writeDocumentEnd();
            writer.close();

        } catch (IOException e) {
            log.info("Unable to create output file" + e.getMessage());
            return;
        }


    }


    protected static void writeDocumentStart() {
        writer.println(
                "<!DOCTYPE html PUBLIC \"-//W3C//DTD XHTML 1.1//EN\" \"http://www.w3.org/TR/xhtml11/DTD/xhtml11.dtd\">");
        writer.print("<html xmlns=\"http://www.w3.org/1999/xhtml\">");
    }


    protected static void writeHead() {
        writer.print("<head>");
        writer.print("<title>IVP Report</title>");
        writeStylesheet();
        writer.print("</head>");
    }

    protected static void writeStylesheet() {
        writer.print("<style type=\"text/css\">");
        writer.print("table {margin-bottom:12px;border-collapse:collapse;empty-cells:show;}");
        writer.print("th,td {border:2px solid #007;padding:.25em .5em}");
        writer.print("th {vertical-align:bottom;}");
        writer.print("td {vertical-align:left}");
        writer.print("table a {font-weight:bold}");
        writer.print(".stripe td {background-color: #E6EBF9}");
        writer.print(".num {text-align:center}");
        writer.print(".passedodd td ");
        writer.print(".passedeven td ");
//writer.print(".skippedodd td {background-color: #DDD}");
//writer.print(".skippedeven td {background-color: #CCC}");
        writer.print(".failedodd td,.attn ");
        writer.print(".failedeven td,.stripe .attn ");
        writer.print(".stacktrace {white-space:pre;font-family:monospace}");
        writer.print(".totop {font-size:85%;text-align:center;border-bottom:2px solid #000}");
        writer.print("</style>");
    }

    protected static void writeBody() {

        writer.print("<body>");
        writeReportTitle("Automation Report");
        writeProjectDetails();
        writeSuiteSummary();
        writer.print("</body>");
    }


    protected static void writeReportTitle(String title) {
        writer.print("<left><h2>" + title + "</h2></left>");
    }

    protected static void writeDocumentEnd() {
        writer.print("</html>");
    }

    protected static void writeProjectDetails() {

        writer.print("<left><table>");
        writer.print("<tr style=\"background-color:powderblue;\">");
        writer.print("<th># Environment Variables</th>");
        writer.print("<th># Values</th>");
        writer.print("</tr>");
        writer.print("<tr>");
        writer.println("<th>Job URL"+"&#x2a;</td>");
        writer.print("<td> " + System.getProperty("job.url") + " </td>");
        writer.print("</tr>");
        writer.print("<tr>");
        writer.println("<th>PTE Code</td>");
        writer.print("<td> " + ENV  + " </td>");
        writer.print("</tr>");
        writer.print("<tr>");
        writer.println("<th>Suite Name</td>");
        writer.print("<td> " + SUITENAME + " </td>");
        writer.print("</tr>");
        writer.print("<tr>");
        writer.println("<th>Environment URL </td>");
        writer.print("<td> " + EnvironmentHelper.ENV.getEnvUrl() + " </td>");
        writer.print("</tr>");
        writer.print("<tr>");
        writer.println("<th>Execution Date</td>");
        writer.print("<td> " + DateUtil.currentTime + " </td>");
        writer.print("</tr>");
        writer.print("</tr>");
        writer.print("</table></left>");
        // writer.print("<left><p style=\"color:blue;font-size:12px;\">&#x2a;Please use Gitlab Username and Password to access the Job URL.</p></left>");


    }


    protected static void writeSuiteSummary() {

        int totalPassedTests = 0;
        int totalSkippedTests = 0;
        int totalFailedTests = 0;
        long totalDuration = 0;
        writer.print("<left><h3>" +""  + "</h3></left>");
        writer.print("<left><h3>" + "Module-wise Summary:" + "</h3></left>");
        writer.print("<left><table>");
        writer.print("<tr style=\"background-color:powderblue;\">");
        writer.print("<th> Module</th>");
        writer.print("<th># Passed</th>");
        //writer.print("<th># Skipped</th>");
        writer.print("<th ># Failed</th>");
        writer.print("<th> Total </th>");
        //writer.print("<th>Included Groups</th>");
        //writer.print("<th>Excluded Groups</th>");
        writer.print("</tr>");
        int totalpass=0;
        int totalfail=0;
        int totalexecuted=0;

        int testIndex = 0;

 /*writer.print("<tr><th colspan=\"8\">");
 writer.print(Utils.escapeHtml(suiteResult.getSuiteName()));
 writer.print("</th></tr>");*/

        for (String key : modulecounts.keySet()) {


            writer.print("<tr");
            if ((testIndex % 2) == 1) {
                writer.print(" class=\"stripe\"");
            }
            writer.print(">");

            buffer.setLength(0);
            writeTableData(key, "num");

            writeTableData(modulecounts.get(key).get(0), "num");
            //writeTableData(integerFormat.format(skippedTests), (skippedTests > 0 ? "num attn" : "num"));
            writeTableData(modulecounts.get(key).get(1), "num");

            int pass = Integer.parseInt(modulecounts.get(key).get(0));
            totalpass= pass+ totalpass;
            int fail = Integer.parseInt(modulecounts.get(key).get(1));
            totalfail=fail+totalfail;
            int rowtotal = pass + fail;
            writeTableData(integerFormat.format(rowtotal), "num");
            //writeTableData(testResult.getIncludedGroups());
            //writeTableData(testResult.getExcludedGroups());

            writer.print("</tr>");


            testIndex++;
        }
        totalexecuted=totalpass+totalfail;
        writer.print("<tr>");
        writeTableData("<b>Execution Summary</b>", "num");
        writeTableData("<b>"+integerFormat.format(totalpass)+"</b>", "num");
        writeTableData("<b>"+integerFormat.format(totalfail)+"</b>", "num");
        writeTableData("<b>"+integerFormat.format(totalexecuted)+"</b>", "num");
        writer.print("</tr>");
        writer.print("</table></left>");
    }


    protected static void writeTableData(String html, String cssClasses) {
        writeTag("td", html, cssClasses);
    }


    protected static void writeTag(String tag, String html, String cssClasses) {
        writer.print("<");
        writer.print(tag);
        if (cssClasses != null) {
            writer.print(" class=\"");
            writer.print(cssClasses);
            writer.print("\"");
        }
        writer.print(">");
        writer.print(html);
        writer.print("</");
        writer.print(tag);
        writer.print(">");
    }


    protected static PrintWriter createWriter(String outdir) throws IOException {
        new File(outdir).mkdirs();
        return new PrintWriter(new BufferedWriter(new FileWriter(new File(outdir, outFilename))));
    }

/*

    public static void main(String[] args){
         EmailReport.generateReport();
    }*/
}
