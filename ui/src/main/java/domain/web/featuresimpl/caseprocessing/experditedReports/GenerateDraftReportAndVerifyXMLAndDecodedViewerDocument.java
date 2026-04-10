package domain.web.featuresimpl.caseprocessing.experditedReports;

import data.models.caseSubmission.ReportModel;
import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.components.caseSubmission.ICaseGrid;
import domain.web.pageobjects.pages.SubmissionsPageFactory;

import java.util.HashMap;
import java.util.List;

import static domain.web.helpers.utils.CaseModelUtil.getReportModelNew;
import static domain.web.helpers.utils.CaseModelUtil.getReportModelWithoutStatusNew;

public class GenerateDraftReportAndVerifyXMLAndDecodedViewerDocument implements Feature {

    private final ReportModel reportModel;
    private final String caseNumber;
    private ICaseGrid caseGrid;
    private HashMap<String,String> decodedViewerMap;
    private List<String> xmlValuesList;

    public GenerateDraftReportAndVerifyXMLAndDecodedViewerDocument(String caseNumber, ReportModel reportModel,
                                                                   List<String> valuesToBeVerifiedForXML, HashMap<String, String> valuesToBeVerifiedForPDF) {
        this.reportModel = reportModel;
        this.caseNumber = caseNumber;
        this.decodedViewerMap=valuesToBeVerifiedForPDF;
        this.xmlValuesList=valuesToBeVerifiedForXML;
    }

    @Override
    public void init() {
        caseGrid = SubmissionsPageFactory
                .getNavigationPanel()
                .openRegulatoryReports()
                .caseGrid();
    }

    @Override
    public void execute() {
        caseGrid.draftReport(getReportModelNew(reportModel));

        var draftOverlay = caseGrid.waitForButtonChanged(getReportModelWithoutStatusNew(reportModel), "Draft Preview")
                .draftPreviewReport(getReportModelNew(reportModel));

        draftOverlay.getReportPageBoxPreviewLayoutFrame()
                .verifyXmlContainsValues(xmlValuesList)
                        .verifyE2BPdfReport(decodedViewerMap, true);

        draftOverlay.closeDraftOverlay();
    }
}
