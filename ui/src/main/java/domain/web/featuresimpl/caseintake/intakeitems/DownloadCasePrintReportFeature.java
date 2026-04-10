package domain.web.featuresimpl.caseintake.intakeitems;

import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import domain.web.pageobjects.pages.caseintake.intakeitemrecordpage.IIntakeItemRecordPage;
import data.models.caseintake.InboxComponentModel;

import java.time.Duration;

import static utils.JavaScriptFunction.waitForHTML;

public class DownloadCasePrintReportFeature extends CaseIntakePageFactory implements Feature {

    private final InboxComponentModel model;
    private IIntakeItemRecordPage page;

    public DownloadCasePrintReportFeature(InboxComponentModel model) {
        this.model = model;
    }

    @Override
    public void init() {
        waitForHTML(Duration.ofSeconds(60));
    }

    @Override
    public void execute() {
        CaseIntakePageFactory.getFormPrintPreviewTab()
                .verifyPrintFormPreviewDisplayed(true)
                .verifyPrintBtn();
    }
}