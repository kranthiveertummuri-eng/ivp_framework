package domain.web.featuresimpl.caseintake.intakeitems;

import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.overlays.caseintake.recordinformation.IFormPrintPreviewTab;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import data.models.caseintake.InboxComponentModel;
import utils.LocalizationUtils;

import java.time.Duration;
import java.util.List;

import static utils.JavaScriptFunction.waitForHTML;

public class VerifyBulkPrintPDFSummarySectionReportFeature extends IntakeRecordBaseFeature implements Feature {

    private List<InboxComponentModel> intakeList;
    IFormPrintPreviewTab previewTab;

    public VerifyBulkPrintPDFSummarySectionReportFeature(List<InboxComponentModel> intakeList) {
        this.intakeList = intakeList;
    }

    @Override
    public void init() {
        waitForHTML(Duration.ofSeconds(60));
        previewTab = CaseIntakePageFactory.getFormPrintPreviewTab();
    }

    @Override
    public void execute() {
        previewTab.verifyPrintFormPreviewDisplayed(true).verifyBulkPrintPDFSummarySection(intakeList, true)
                .verifyIntakeNumberInBulkPDFPage(LocalizationUtils.translate("Intake Number"), intakeList.get(0).getIntakeItem())
                .verifyIntakeNumberInBulkPDFPage(LocalizationUtils.translate("Intake Number"), intakeList.get(1).getIntakeItem());
    }
}