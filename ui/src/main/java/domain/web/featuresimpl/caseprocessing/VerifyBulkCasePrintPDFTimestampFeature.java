package domain.web.featuresimpl.caseprocessing;

import domain.web.featuresimpl.Feature;
import domain.web.featuresimpl.caseintake.intakeitems.IntakeRecordBaseFeature;
import domain.web.pageobjects.overlays.caseintake.recordinformation.IFormPrintPreviewTab;
import domain.web.pageobjects.pages.CaseIntakePageFactory;

import java.time.Duration;

import static domain.web.pageobjects.pages.caseintake.inboxitems.InboxItemsPage.existingIntakes;
import static utils.JavaScriptFunction.waitForHTML;

public class VerifyBulkCasePrintPDFTimestampFeature extends IntakeRecordBaseFeature implements Feature {

    IFormPrintPreviewTab previewTab;

    @Override
    public void init() {
        waitForHTML(Duration.ofSeconds(60));
        previewTab = CaseIntakePageFactory.getFormPrintPreviewTab();
    }

    @Override
    public void execute() {
        previewTab.verifyPrintFormPreviewDisplayed(true).verifyBulkCasePrintPDFSummarySection();
        String[] caseArray = existingIntakes.split(",");
        for (String caseName : caseArray) {
            previewTab.verifyCaseNumberInBulkPDFPage("Case Number", caseName);
        }
    }
}