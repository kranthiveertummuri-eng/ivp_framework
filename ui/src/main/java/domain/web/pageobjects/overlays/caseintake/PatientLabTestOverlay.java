package domain.web.pageobjects.overlays.caseintake;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.SelenideElement;
import domain.web.pageobjects.overlays.caseintake.itemoverlay.IMedDRABrowserOverlay;
import domain.web.pageobjects.overlays.caseintake.recordinformation.patient.IPatientLabTestFullView;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import helpers.DateHelper;
import utils.JavaScriptFunction;


import java.time.Duration;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.$$x;
import static com.codeborne.selenide.Selenide.$x;
import static utils.JavaScriptFunction.jsClick;
import static utils.JavaScriptFunction.waitForHTML;

public class PatientLabTestOverlay implements IPatientLabTestOverlay {

    SelenideElement parent = $$x(".//h2").find(ownText("Patient Lab Test")).closest(".slds-modal__container"),
            patientLabTestparent = $x("//div[@class='wsTabset oneConsoleTabset navexConsoleTabset']"),
            labTestReported = parent.$x(".//label[text() = 'Lab Test Reported']/..//following-sibling::div/input"),
            saveButton = parent.$$("button").find(Condition.exactText("Save")),
            resultField = parent.$x(".//input[@name = 'result']"),
            closeWindowBtn = parent.$x(".//button[@title = 'Close this window']"),
            labTestReportedMedDRA = parent.$x(".//label[text() = 'Lab Test Reported']//ancestor::div//button[@title = 'MedDRA Launcher']"),
            labTestDate = parent.$x(".//input[contains(@name, '__Test_Date__c')]"),
            labTestAsReported = patientLabTestparent.$x(".//lightning-output-field/span[text()='Lab Test Reported']").parent().$x(".//lightning-formatted-text"),
            result = patientLabTestparent.$x(".//lightning-output-field/span[text()='Result']").parent().$x(".//lightning-formatted-text"),
            labTestUnit = patientLabTestparent.$x(".//span//label[text()='Lab Test Unit']").parent().$x("./lightning-formatted-text"),
            closeSection =patientLabTestparent.$x(".//span[@title='detail']/../..//button[@type='button'][contains(@title,'Close LT-')]"),
            closePatientLabTests =patientLabTestparent.$x(".//span[text()='Close Patient Lab Tests']/..");

    @Override
    public IPatientLabTestOverlay verifyPopupOpen() {
        waitForHTML();
        parent.shouldBe(visible);
        return CaseIntakePageFactory.getPatientLabTestOverlay();
    }

    @Override
    public IPatientLabTestOverlay save() {
        saveButton.execute(jsClick());
        closeWindowBtn.click();
        waitForHTML();
        return CaseIntakePageFactory.getPatientLabTestOverlay();
    }

    @Override
    public IPatientLabTestOverlay fillLabTestReported(String value) {
        labTestReported.clear();
        labTestReported.sendKeys(value);
        return this;
    }

    @Override
    public IMedDRABrowserOverlay openMedDRABrowser() {
        labTestReportedMedDRA.execute(jsClick());
        return CaseIntakePageFactory.getMedDRABrowserOverlay();
    }

    @Override
    public IPatientLabTestOverlay fillResultField(String value) {
        resultField.clear();
        resultField.sendKeys(value);
        return this;
    }

    @Override
    public IPatientLabTestOverlay fillLabTestField() {
        labTestDate.clear();
        labTestDate.sendKeys(DateHelper.getPastDateFormatDMY());
        return this;
    }
    @Override
    public IPatientLabTestOverlay fillLabTestDate(String date) {
        labTestDate.clear();
        labTestDate.sendKeys(date);
        return this;
    }
    @Override
    public IPatientLabTestFullView clickOnRecord(String result, String recordName){
        SelenideElement record= $x("//section[@aria-expanded='true']//section[@aria-expanded='true']//tr//lightning-base-formatted-text[text()='"+result+"']//ancestor::tr//button[text()='"+recordName+"']");
        record.shouldBe(visible, Duration.ofSeconds(30)).execute(jsClick());
        return CaseIntakePageFactory.getPatientLabTestFullView();
    }

    @Override
    public IPatientLabTestOverlay closeSection(){
        closeSection.shouldBe(enabled).execute(JavaScriptFunction.jsClick());
        return this;
    }
    @Override
    public IPatientLabTestOverlay closePatientLabTests(){
        closePatientLabTests.shouldBe(enabled).execute(JavaScriptFunction.jsClick());
        return this;
    }
}