package domain.web.pageobjects.overlays.submissions.submissiontracking;

import com.codeborne.selenide.SelenideElement;
import domain.web.pageobjects.pages.SubmissionsPageFactory;

import static com.codeborne.selenide.Condition.exactText;
import static com.codeborne.selenide.Condition.value;
import static com.codeborne.selenide.Selenide.$;


public class ReportViewerOverlay<T> implements IReportViewerOverlay<T> {

    private final SelenideElement parent = $(".uiContainerManager .modal-body"),
            caseNumber = parent.$$("label").find(exactText("Case Number")).parent(),
            viewType = parent.$$("label").find(exactText("View Type")).parent(),
            reportForm = parent.$$("label").find(exactText("Report Form")).parent(),
            reportId = parent.$$("label").find(exactText("Report ID")).parent(),
            cancelButton = parent.$$("button").find(exactText("Cancel"));
    private T page;

    public ReportViewerOverlay(T page) {
        this.page = page;
    }

    @Override
    public T clickCancelButton() {
        cancelButton.click();
        return page;
    }

    @Override
    public IReportViewerOverlay<T> verifyCaseNumber(String idNumber) {
        caseNumber.shouldHave(value(idNumber));
        return SubmissionsPageFactory.getRepotViewerOverlay(this);
    }

    @Override
    public IReportViewerOverlay<T> verifyReportForm(String report) {
        reportForm.shouldHave(value(report));
        return SubmissionsPageFactory.getRepotViewerOverlay(this);
    }
}
