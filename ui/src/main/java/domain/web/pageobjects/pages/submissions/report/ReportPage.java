package domain.web.pageobjects.pages.submissions.report;


import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;
import domain.web.pageobjects.components.caseSubmission.IDropDownMenu;
import domain.web.pageobjects.pages.SubmissionsPageFactory;
import helpers.EnvironmentHelper;
import utils.JavaScriptFunction;

import java.time.Duration;
import java.util.Map;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.Wait;
import static utils.JavaScriptFunction.jsClick;

public class ReportPage implements IReportPage {
    private final SelenideElement parent = $("section.stage.panelSlide");
    private final SelenideElement expandCollapseReportDetails = parent.$$("button").find(text("Report Details"));
    private final SelenideElement reportHeaderParent = parent.$("article." + EnvironmentHelper.ENV.getCSNameSpace() + "ReportDetailView");
    private final SelenideElement statusField = reportHeaderParent.$$(".slds-form-element__label").find(text("Report Status")).parent().$(".slds-form-element__static");
    private final SelenideElement settingsButton = reportHeaderParent.$x(".//span[contains(text() ,'Settings')]").closest("button");
    private final SelenideElement generateButton=reportHeaderParent.$x(".//span[contains(text(), 'Generate')]").ancestor("a");
    private final SelenideElement reportDocumentsParent = parent.$$("h2").find(text("Report Documents")).closest("." + EnvironmentHelper.ENV.getCSNameSpace() + "ReportDetailView");
    private final SelenideElement documentsTable = reportDocumentsParent.$("table");
    private final SelenideElement uploadButton = reportDocumentsParent.$$("button").find(text("Upload"));

    @Override
    public IReportPage expandCollapseReportDetails() {
        JavaScriptFunction.waitForPageLoad();
        expandCollapseReportDetails.execute(jsClick());
        return SubmissionsPageFactory.getReportPage();
    }

    @Override
    public IReportPage verifyReportStatusWithWaits(String status) {
        statusField.shouldBe(visible, Duration.ofMinutes(1));
        for (int i=0;i<10;i++) {
            if(statusField.text().equals(status)){
                break;
            }else {
                Selenide.refresh();
                Selenide.sleep(10000);
            }
        }
        statusField.shouldHave(text(status));
        return SubmissionsPageFactory.getReportPage();
    }

    @Override
    public IReportPage clickGenerateInSettingGearButton() {
        settingsButton
                .shouldBe(exist,Duration.ofSeconds(30))
                .execute(jsClick());
        generateButton
                .shouldBe(exist,Duration.ofSeconds(30))
                .execute(jsClick());
        return SubmissionsPageFactory.getReportPage();
    }

    @Override
    public IReportPage verifyUploadButtonDisabled() {
        uploadButton
                .shouldBe(disabled,Duration.ofSeconds(30));
        return SubmissionsPageFactory.getReportPage();
    }

    @Override
    public IDropDownMenu<IReportPage> clickOnActionButton(Map<String, String> row) {
        SubmissionsPageFactory.getCaseGrid(this, reportDocumentsParent)
                .clickDocumentActionButton(row);
        return SubmissionsPageFactory.getDropDownMenu(this, reportDocumentsParent);
    }
}