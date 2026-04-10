package synapsert;

import reporting.EmailReport;
import reporting.ExtentReports.TestCaseReportPaths;
import reporting.TestModuleResultsMap;
import synapsert.models.TestArtifactsCollection;
import synapsert.models.TestCaseComments;

public class SerializeArtifacts {

    public static void serialize() {
        TestModuleResultsMap.serialize();
        TestCaseComments.serialize();
        TestCaseReportPaths.serialize();
        TestStatusCollector.serialize();
        EmailReport.generateReport();
        TestArtifactsCollection.serialize();

    }
}
