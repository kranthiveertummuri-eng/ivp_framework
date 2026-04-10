package domain.web.featuresimpl.caseintake.inboxrecord;

import domain.web.FeatureContext;
import domain.web.featuresimpl.Feature;
import org.testng.Assert;
import org.testng.asserts.SoftAssert;
import reporting.CustomOperations.CustomTableExtentReport;
import reporting.CustomOperations.DataInsert_ExtentReport;
import repository.e2b.ReportSection;
import repository.e2b.TableRowData;
import utils.pdf.parsing.e2b.E2bregions;
import utils.reportingUtils.ReportingOperation;

import java.io.File;
import java.util.List;
import java.util.Map;

public class VerifyE2BR2PDFDataMappingFromXml extends InboxRecordBaseFeature implements Feature {

    private Map<ReportSection, List<TableRowData>> xmlData;
    private ReportSection reportSection;
    SoftAssert softAssert = new SoftAssert();

    public VerifyE2BR2PDFDataMappingFromXml(ReportSection reportSection, Map<ReportSection, List<TableRowData>> xmlData) {
        this.reportSection = reportSection;
        this.xmlData = xmlData;
    }

    @Override
    public void init() {
        Assert.assertNotNull(FeatureContext.getObjectFromContext(FeatureContext.Entity.PDF_FILE),
                "PDF document is missing. Have you executed DownloadPDFFromInboxRecordFeature?");
    }

    @Override
    public void execute() {
        File pdfFile = FeatureContext.getObjectFromContext(FeatureContext.Entity.PDF_FILE);
        E2bregions e2bregions = new E2bregions(pdfFile);
        ReportingOperation htmlTable = new ReportingOperation(softAssert);
        List<TableRowData> safetyReportFieldsPdf = e2bregions.getR2RowData(xmlData.get(reportSection));
        String[][] fieldsHtmlTable = htmlTable.dataForExtentReportTable(xmlData.get(reportSection), safetyReportFieldsPdf);
        CustomTableExtentReport extentReportObj = new CustomTableExtentReport();
        String report = extentReportObj.getMarkup(fieldsHtmlTable, "Section Name, XML Data, PDF Data, Matching Result");
        DataInsert_ExtentReport.dataInsertion(reportSection.getSectionName(), report);
        htmlTable.getSoftAssert().assertAll();
    }
}
