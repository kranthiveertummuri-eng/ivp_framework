package domain.web.featuresimpl.caseprocessing;

import domain.web.featuresimpl.Feature;
import domain.web.featuresimpl.caseintake.intakeitems.IntakeRecordBaseFeature;
import domain.web.pageobjects.overlays.caseintake.recordinformation.IFormPrintPreviewTab;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import data.dto.PrintDto;

import java.time.Duration;
import java.util.List;

import static utils.JavaScriptFunction.waitForHTML;

public class VerifyDataOnPrintReportFeature extends IntakeRecordBaseFeature implements Feature {
    private final List<PrintDto> expectedData;

    public VerifyDataOnPrintReportFeature(List<PrintDto> expectedData) {
        this.expectedData = expectedData;
    }

    @Override
    public void init() {
        waitForHTML(Duration.ofSeconds(60));
    }

    @Override
    public void execute() {
        IFormPrintPreviewTab previewTab = CaseIntakePageFactory.getFormPrintPreviewTab()
                .verifyPrintFormPreviewDisplayed(true);
        previewTab.verifyPrintData(expectedData);
    }
}