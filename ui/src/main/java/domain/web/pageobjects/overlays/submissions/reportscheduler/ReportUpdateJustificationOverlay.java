package domain.web.pageobjects.overlays.submissions.reportscheduler;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.SelenideElement;
import domain.web.pageobjects.overlays.AbstractOverlay;
import domain.web.pageobjects.pages.SubmissionsPageFactory;
import domain.web.pageobjects.pages.submissions.report.IReportPage;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.$$x;
import static utils.JavaScriptFunction.waitForHTML;

public class ReportUpdateJustificationOverlay extends AbstractOverlay implements IReportUpdateJustificationOverlay {

    private final static String PAGE_TITLE = "Report Update Justification", SAVE = "Save", CANCEL = "Cancel";

    private final SelenideElement parent = $$x(".//h2").find(Condition.text(PAGE_TITLE)).closest(".slds-modal__container"),
            saveButton = parent.$$x(".//button").find(exactText(SAVE)),
            cancelButton = parent.$$x(".//button").find(exactText(CANCEL)),
            reportUpdateJustification = parent.$x(".//textarea");;

    @Override
    public IReportUpdateJustificationOverlay setUpdateJustificationReason(String reason) {
        reportUpdateJustification.setValue(reason);
        return SubmissionsPageFactory.getReportUpdateJustificationOverlay();
    }

    @Override
    public IReportUpdateJustificationOverlay verifyUpdateJustificationReasonEditable() {
        reportUpdateJustification.shouldHave(editable);
        return SubmissionsPageFactory.getReportUpdateJustificationOverlay();
    }

    @Override
    public IReportPage cancel() {
        cancelButton.click();
        return SubmissionsPageFactory.getReportPage();
    }

    @Override
    public IReportPage save() {
        saveButton.shouldHave(enabled).click();
        waitForHTML();
        return SubmissionsPageFactory.getReportPage();
    }

}