package domain.web.featuresimpl.submissions.reportScheduler;

import data.models.caseSubmission.ReportModel;
import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.components.caseSubmission.ICaseGrid;
import domain.web.pageobjects.pages.SubmissionsPageFactory;
import domain.web.pageobjects.pages.submissions.repostscheduler.IReportSchedulerCaseList;
import synapsert.models.TestArtifactsCollection;
import utils.TestContext;

import java.util.HashMap;
import java.util.List;

import static com.codeborne.selenide.Selenide.sleep;
import static data.enums.casesubmission.Status.IN_PROGRESS;
import static data.enums.casesubmission.Status.SCHEDULER;
import static data.enums.casesubmission.reportscheduler.ReportForm.CIOMS_I;
import static data.enums.casesubmission.reportscheduler.ReportForm.FDA_MEDWATCH_DRUG;
import static domain.web.helpers.utils.CaseModelUtil.getReportModelNew;
import static domain.web.helpers.utils.CaseModelUtil.getReportModelWithoutStatusNew;

public class GenerateFinalReportAndVerifyXMLAndDecodedViewerDocument implements Feature {

    private final ReportModel reportModel;
    private final String caseNumber;
    private ICaseGrid caseGrid;
    private HashMap<String,String> decodedViewerMap;
    private List<String> xmlValuesList;
    private IReportSchedulerCaseList page;
    private String jiraId;

    public GenerateFinalReportAndVerifyXMLAndDecodedViewerDocument(String caseNumber, ReportModel reportModel,
                                                                   List<String> valuesToBeVerifiedForXML, HashMap<String, String> valuesToBeVerifiedForPDF, String jiraId) {
        this.reportModel = reportModel;
        this.caseNumber = caseNumber;
        this.decodedViewerMap=valuesToBeVerifiedForPDF;
        this.xmlValuesList=valuesToBeVerifiedForXML;
        this.jiraId=jiraId;
    }

    @Override
    public void init() {
        page = SubmissionsPageFactory.getReportSchedulerCaseList();
    }

    @Override
    public void execute() {
        var caseGrid1 = page.reportSchedulerTableCases()
                .getCaseGridWithVersion(caseNumber, "0")
                .verifyRow(getReportModelNew(reportModel, SCHEDULER));

        var overlay =  caseGrid1.waitForFinalReportAndOpen(getReportModelNew(reportModel))
                .finalReport(getReportModelNew(reportModel));

        overlay = caseGrid1.waitForButtonChanged(getReportModelWithoutStatusNew(reportModel), "Final Preview")
                .finalPreviewReport(getReportModelNew(reportModel));

        overlay.getReportPageBoxPreviewLayoutFrame()
                .verifyXmlContainsValues(xmlValuesList);

        //Adding Artifacts in Syanpse RT
        TestArtifactsCollection.addingArtifact(jiraId, TestContext.getDownloadedFile().getName());

        overlay.getReportPageBoxPreviewLayoutFrame()
                .verifyE2BPdfReport(decodedViewerMap, true);

        TestArtifactsCollection.addingArtifact(jiraId, TestContext.getDownloadedFile().getName());

        overlay.closeDraftOverlay();


    }
}
