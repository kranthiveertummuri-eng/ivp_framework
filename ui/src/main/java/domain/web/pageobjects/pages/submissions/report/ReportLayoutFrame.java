package domain.web.pageobjects.pages.submissions.report;

import com.codeborne.selenide.SelenideElement;
import domain.web.pageobjects.pages.SubmissionsPageFactory;

import static com.codeborne.selenide.Condition.exactText;
import static com.codeborne.selenide.Condition.exist;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.$$;
import static utils.JavaScriptFunction.dragAndDrop;


public class ReportLayoutFrame implements IReportLayoutFrame {

    private final static String REPORT_FORM = "Report Form";
    private final static String ACKNOWLEDGEMENT = "Acknowledgement";

    private SelenideElement reportForm = $$(".item.unused").find(exactText(REPORT_FORM)).parent(), acknowledgement = $$(
            ".item.unused").find(exactText(ACKNOWLEDGEMENT)).parent(), destSection = $("#item_Name .labelIcons img"),
            saveButton = $("#saveBtn"), reportFormSection = $$(".itemLabel .labelText").find(exactText(REPORT_FORM)),
            acknowledgementSection = $$(".itemLabel .labelText").find(exactText(ACKNOWLEDGEMENT));

    @Override
    public IReportLayoutFrame dragAndDropReportField() {
        dragAndDrop(reportForm, destSection);
        return SubmissionsPageFactory.getReportLayoutFrame();
    }

    @Override
    public IReportLayoutFrame dragAndDropAcknowledgementField() {
        dragAndDrop(acknowledgement, destSection);
        return SubmissionsPageFactory.getReportLayoutFrame();
    }

    @Override
    public IReportLayoutFrame verifyIsReportElementElementDrag() {
        reportFormSection.shouldBe(exist);
        return SubmissionsPageFactory.getReportLayoutFrame();
    }

    @Override
    public IReportLayoutFrame verifyIsAcknowledgementElementDrag() {
        acknowledgementSection.shouldBe(exist);
        return SubmissionsPageFactory.getReportLayoutFrame();
    }

    @Override
    public IReportLayoutPage save() {
        saveButton.click();
        return SubmissionsPageFactory.getReportLayoutPage();
    }
}