package userpassverification;


import com.google.common.collect.Multimap;
import data.Constants;
import data.SystemProperties;
import lombok.extern.java.Log;
import utils.DateUtil;

import java.io.*;
import java.text.NumberFormat;
import java.text.SimpleDateFormat;

import static data.Constants.ARTIFACT_FOLDER_PATH;
import static data.Constants.FILE_SEPERATOR;
import static data.SystemProperties.PTE_CODE;
import static data.SystemProperties.USERDIR;
import static userpassverification.SFPasswordException.NO_USER_NOTIFICATION;

@Log
public class SfUsersReport {
    private static String outFilename = "SFUserValidation_"+PTE_CODE+".html";
    protected static PrintWriter writer;
    private static StringBuilder buffer = new StringBuilder();

    public static void generateReport(Multimap<String, String> usersMap) {
        try {
            writer = createWriter(ARTIFACT_FOLDER_PATH);
            writeDocumentStart();
            writeHead();
            writeBody(usersMap);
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
        writer.print("<title>Salesforce User Report</title>");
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
        writer.print(".failedodd td,.attn ");
        writer.print(".failedeven td,.stripe .attn ");
        writer.print(".stacktrace {white-space:pre;font-family:monospace}");
        writer.print(".totop {font-size:85%;text-align:center;border-bottom:2px solid #000}");
        writer.print("</style>");
    }
    protected static void writeProjectDetails() {

        writer.print("<left><table>");
        writer.print("<tr style=\"background-color:powderblue;\">");
        writer.print("<th>Environment </th>");
        writer.print("<th># Values</th>");
        writer.print("</tr>");
        writer.print("<tr>");
        writer.println("<th>PTE Code</td>");
        writer.print("<td> " + PTE_CODE  + " </td>");
        writer.print("</tr>");
        writer.print("<tr>");
        writer.println("<th>Environment URL </td>");
        writer.print("<td> " + SystemProperties.SF_URL + " </td>");
        writer.print("</tr>");
        writer.print("<tr>");
        writer.println("<th>Date</td>");
        writer.print("<td> " + DateUtil.currentDateExtentReport() + " </td>");
        writer.print("</tr>");
        writer.print("</tr>");
        writer.print("</table></left>");

    }


    protected static void writeBody(Multimap<String, String> usersMap) {

        writer.print("<body>");
        writeReportTitle("Salesforce User Health Report:");
        writeProjectDetails();
        writeSummary(usersMap);
        writer.print("</body>");
    }


    protected static void writeReportTitle(String title) {
        writer.print("<left><h2>" + title + "</h2></left>");
    }

    protected static void writeDocumentEnd() {
        writer.print("</html>");
    }


    protected static void writeSummary(Multimap<String, String> users) {

        writer.print("<left><table>");
        writer.print("<tr style=\"background-color:powderblue;\">");
        writer.print("<th> Team Name</th>");
        writer.print("<th> User Names</th>");
        writer.print("<th> Total Users</th>");
        writer.print("</tr>");

        if (users.size() == 1) {

            int testIndex = 0;

            for (String teamName : users.keySet()) {
                writer.print("<tr");
                if ((testIndex % 2) == 1) {
                    writer.print(" class=\"stripe\"");
                }
                writer.print(">");

                buffer.setLength(0);
                writeTableData(teamName, "num");

                //writeTableData(teamName, "num");
                writeTableData(users.get(teamName).toString(), "num");
                writeTableData(String.valueOf(users.get(teamName).size()-1), "num");

                writer.print("</tr>");


                testIndex++;
            }

            writer.print("</table></left>");


        } else {

            int testIndex = 0;

            for (String teamName : users.keySet()) {
                writer.print("<tr");
                if ((testIndex % 2) == 1) {
                    writer.print(" class=\"stripe\"");
                }
                writer.print(">");

                buffer.setLength(0);
                writeTableData(teamName, "num");
                //users.get(teamName).remove("All Users having Password working");
                //writeTableData(teamName, "num");
                String finalUsers= users.get(teamName).toString().replace(NO_USER_NOTIFICATION.getNotification()+",","").replace("[","").replace("]","");
                writeTableData(finalUsers, "num");
                writeTableData(String.valueOf(users.get(teamName).size()-1), "num");

                writer.print("</tr>");


                testIndex++;
            }

            writer.print("</table></right>");
        }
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

}

