package domain.web.pageobjects.overlays.caseintake;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;
import com.codeborne.selenide.conditions.Enabled;
import data.constans.UIStrings;
import domain.web.pageobjects.overlays.caseintake.itemoverlay.IMedDRABrowserOverlay;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import utils.LocalizationUtils;
import utils.SeleniumUtils;

import java.time.Duration;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.$$x;
import static com.codeborne.selenide.Selenide.$x;
import static org.testng.Assert.assertEquals;
import static utils.JavaScriptFunction.jsClick;
import static utils.JavaScriptFunction.waitForHTML;

public class PatientMedicalHistoryOverlay implements IPatientMedicalHistoryOverlay {

    SelenideElement parent = $$x(".//h2").find(ownText("Medical History")).closest(".slds-modal__container"),
            conditionAsReported = parent.$x(".//label[text() = 'Condition As Reported']/following-sibling::div/textarea"),
            saveButton = $x("//div[contains(@class,'modal-body')] //*[text()='"+LocalizationUtils.translate(UIStrings.SAVE)+"']"),
            conditionAsReportedMedDRA = parent.$x(".//label[text() = 'Condition As Reported']//ancestor::div[contains(@class, 'MeddraLauncher')]//button[not(@aria-describedby)]"),
            startDate = $x(".//label[text()='"+ LocalizationUtils.translate(UIStrings.PATIENT_MEDICAL_PRODUCT_HISTORY_START_DATE) +"']").parent().$x(".//input"),
            endDate =  $x(".//label[text()='"+LocalizationUtils.translate(UIStrings.END_DATE)+"']").parent().$x(".//input");

    @Override
    public IPatientMedicalHistoryOverlay verifyPopupOpen() {
        waitForHTML();
        parent.shouldBe(visible);
        return CaseIntakePageFactory.getPatientMedicalHistoryOverlay();
    }

    @Override
    public IPatientMedicalHistoryOverlay save() {
        saveButton.shouldBe(visible,Duration.ofSeconds(20)).
                shouldBe(enabled,Duration.ofSeconds(20)).execute(jsClick());
        return CaseIntakePageFactory.getPatientMedicalHistoryOverlay();
    }

    @Override
    public IPatientMedicalHistoryOverlay fillConditionAsReported(String value) {
        conditionAsReported.clear();
        conditionAsReported.sendKeys(value);
        return this;
    }

    @Override
    public IMedDRABrowserOverlay openMedDRABrowser() {
        conditionAsReportedMedDRA.execute(jsClick());
        return CaseIntakePageFactory.getMedDRABrowserOverlay();
    }

    @Override
    public IPatientMedicalHistoryOverlay verifyConditionMedDRALLT(String encodedValue) {
        Selenide.sleep(1000);
        String value = parent.$x(".//label[text() = 'Condition - MedDRA LLT']/../..").getAttribute("title");
        assertEquals(value, encodedValue, "Condition - MedDRA LLT has wrong value!");
        return CaseIntakePageFactory.getPatientMedicalHistoryOverlay();
    }

    @Override
    public IPatientMedicalHistoryOverlay verifyDATEErrorMessage(String dvcMessage) {

        $x("//*[text()='"+dvcMessage+"']")
                .shouldBe(visible, Duration.ofSeconds(25))
                .scrollIntoView(SeleniumUtils.INLINE_CENTER)
                .exists();

        return CaseIntakePageFactory.getPatientMedicalHistoryOverlay();
    }


    @Override
    public IPatientMedicalHistoryOverlay fillStartDate(String value) {
        startDate.clear();
        startDate.sendKeys(value);
        return this;
    }
    @Override
    public IPatientMedicalHistoryOverlay fillEndDate(String value) {
        endDate.clear();
        endDate.sendKeys(value);
        return this;
    }

}