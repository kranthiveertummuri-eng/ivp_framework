package domain.web.page_objects_unified.pages;

import com.codeborne.selenide.ClickOptions;
import com.codeborne.selenide.SelenideElement;
import data.constans.UIStrings;
import domain.web.page_objects_unified.overlays.IMeddraBrowserSectionOverlay;
import domain.web.pageobjects.components.FullViewEditComponent;
import org.testng.Assert;
import utils.LocalizationUtils;

import java.time.Duration;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$x;

public class PatientMedicalHistoryFullViewEdit implements IPatientMedicalHistoryFullViewEdit {

    private SelenideElement parent = $x("(//div[contains(@class, 'windowViewMode-maximized active') or contains(@class, 'slds-modal__container')])[last()]");
    private SelenideElement medDRASearchButton = parent.$x(".//button[@title='" + LocalizationUtils.translate("MedDRA Launcher") + "']");
    private SelenideElement startDate = $x("//*[text()='" + LocalizationUtils.translate(UIStrings.PATIENT_MEDICAL_PRODUCT_HISTORY_START_DATE) + "']/parent::*//input");
    private SelenideElement endDate = $x("//*[text()='" + LocalizationUtils.translate(UIStrings.END_DATE) + "']/parent::*//input");
    private FullViewEditComponent fullViewEditComponent = new FullViewEditComponent(parent);

    @Override
    public IPatientMedicalHistoryFullViewEdit setConditionAsReportedAndPressEnter(String conditionAsReported) {
        fullViewEditComponent.setValueToTextAreaFieldAndPressEnter(UIStrings.CONDITION_AS_REPORTED, conditionAsReported);
        return UnifiedPageFactory.getPatientMedicalHistoryFullViewEdit();
    }

    @Override
    public IMeddraBrowserSectionOverlay clickOnMedDraLauncher() {
        medDRASearchButton.shouldBe(visible).click(ClickOptions.usingJavaScript());
        return UnifiedPageFactory.getMeddraBrowserSectionOverlay();
    }

    @Override
    public IPatientMedicalHistoryFullViewEdit setStartDate(String date) {
        startDate.shouldBe(visible, Duration.ofSeconds(20)).clear();
        startDate.setValue(date);
        return UnifiedPageFactory.getPatientMedicalHistoryFullViewEdit();
    }

    @Override
    public IPatientMedicalHistoryFullViewEdit setEndDate(String date) {
        endDate.shouldBe(visible, Duration.ofSeconds(20)).clear();
        endDate.setValue(date);
        return UnifiedPageFactory.getPatientMedicalHistoryFullViewEdit();
    }

    @Override
    public IPatientMedicalHistoryFullViewEdit verifyEncodedSuccessfullyMessageAndClickClose() {
        Assert.assertTrue(fullViewEditComponent.checkIfEncodedSuccessfullyMessageExist());
        fullViewEditComponent.clickButton(UIStrings.CLOSE);
        return UnifiedPageFactory.getPatientMedicalHistoryFullViewEdit();
    }

    @Override
    public IPatientFullView clickSave() {
        fullViewEditComponent.clickOnSaveButton();
        return UnifiedPageFactory.getPatientFullViewPage();
    }

    @Override
    public IPatientMedicalHistoryFullView clickOnSaveButton() {
        fullViewEditComponent.clickOnSaveButton();
        return UnifiedPageFactory.getPatientMedicalHistoryFullView();
    }


}
