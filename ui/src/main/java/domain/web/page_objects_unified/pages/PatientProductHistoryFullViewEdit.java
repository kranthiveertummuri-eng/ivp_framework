package domain.web.page_objects_unified.pages;

import com.codeborne.selenide.ClickOptions;
import com.codeborne.selenide.SelenideElement;
import data.constans.UIStrings;
import db.labels.UiSheetLabelsFromSnowflake_M_Z;
import data.sobjectfields.ProductFields;
import domain.web.page_objects_unified.overlays.ICPJDrugBrowserOverlay;
import domain.web.page_objects_unified.overlays.IWhoDrugBrowserOverlay;
import domain.web.pageobjects.components.FullViewEditComponent;
import domain.web.pageobjects.overlays.IntakeForm.IProductSectionOverlay;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import org.testng.Assert;
import utils.LocalizationUtils;
import utils.TimeUtils;

import java.time.Duration;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.$x;
import static utils.JavaScriptFunction.jsClick;
import static utils.JavaScriptFunction.waitForHTML;

public class PatientProductHistoryFullViewEdit implements IPatientProductHistoryFullViewEdit {
    private SelenideElement pageParent = $x("(//div[contains(@class, 'windowViewMode-maximized active') or contains(@class, 'slds-modal__container')])[last()]");
    private SelenideElement jdrugBrowserIcon = pageParent.$x(".//button[@title='" + LocalizationUtils.translate("JDrug Browser") + "']");
    private FullViewEditComponent fullViewEditComponent = new FullViewEditComponent(pageParent);
    private SelenideElement startDate = $x("//*[text()='" + LocalizationUtils.translate(UIStrings.PATIENT_MEDICAL_PRODUCT_HISTORY_START_DATE) + "']/parent::*//input");
    private SelenideElement endDate = $x("//*[text()='" + LocalizationUtils.translate(UIStrings.END_DATE) + "']/parent::*//input");


    private SelenideElement name_Part_Invented_Name = $x("//label[text()='" + UiSheetLabelsFromSnowflake_M_Z.NAME_PART_INVENTED_NAME__DRUG_VACCINE__PRODUCT_INFORMATION.getLocalizedLabel() + "']/parent::* //textarea");
    private SelenideElement name_Part_Scientific_Name = $x("//label[text()='" + UiSheetLabelsFromSnowflake_M_Z.NAME_PART_SCIENTIFIC_NAME__DRUG_VACCINE__PRODUCT_INFORMATION.getLocalizedLabel() + "']/parent::* //textarea");
    private SelenideElement name_Part_Trademark_Name = $x("//label[text()='" + UiSheetLabelsFromSnowflake_M_Z.NAME_PART_TRADEMARK_NAME__DRUG_VACCINE__PRODUCT_INFORMATION.getLocalizedLabel() + "']/parent::* //textarea");
    private SelenideElement name_Part_Strength_Name = $x("//label[text()='" + UiSheetLabelsFromSnowflake_M_Z.NAME_PART_STRENGTH_NAME__DRUG_VACCINE__PRODUCT_INFORMATION.getLocalizedLabel() + "']/parent::* //textarea");
    private SelenideElement name_Part_Form_Name = $x("//label[text()='" + UiSheetLabelsFromSnowflake_M_Z.NAME_PART_FORM_NAME__DRUG_VACCINE__PRODUCT_INFORMATION.getLocalizedLabel() + "']/parent::* //textarea");
    private SelenideElement name_Part_Container_Name = $x("//label[text()='" + UiSheetLabelsFromSnowflake_M_Z.NAME_PART_CONTAINER_NAME__DRUG_VACCINE__PRODUCT_INFORMATION.getLocalizedLabel() + "']/parent::* //textarea");
    private SelenideElement name_Part_Device_Name = $x("//label[text()='" + UiSheetLabelsFromSnowflake_M_Z.NAME_PART_DEVICE_NAME__DRUG_VACCINE__PRODUCT_INFORMATION.getLocalizedLabel() + "']/parent::* //textarea");
    private SelenideElement name_Part_Intented_Use_Name = $x("//label[text()='" + UiSheetLabelsFromSnowflake_M_Z.NAME_PART_INTENDED_USE_NAME__DRUG_VACCINE__PRODUCT_INFORMATION.getLocalizedLabel() + "']/parent::* //textarea");
    private SelenideElement mpid_Version_Date_Number = $x("//label[text()='" + UiSheetLabelsFromSnowflake_M_Z.MPID_VERSION_DATE_NUMBER__DRUG_DEVICE_VACCINE_COSMETIC__ADDITIONAL_INFORMATION.getLocalizedLabel() + "']/parent::* //input");


    @Override
    public IPatientProductHistoryFullViewEdit setNamePartInventedName(String value) {
        name_Part_Invented_Name.shouldBe(exist, TimeUtils.TIMEOUT_XL).clear();
        name_Part_Invented_Name.setValue(value);
        return this;
    }

    @Override
    public IPatientProductHistoryFullViewEdit setNamePartScientificName(String value) {
        name_Part_Scientific_Name.shouldBe(exist, TimeUtils.TIMEOUT_XL).clear();
        name_Part_Scientific_Name.setValue(value);
        return this;
    }

    @Override
    public IPatientProductHistoryFullViewEdit setNamePartTrademarkName(String value) {
        name_Part_Trademark_Name.shouldBe(exist, TimeUtils.TIMEOUT_XL).clear();
        name_Part_Trademark_Name.setValue(value);
        return this;
    }

    @Override
    public IPatientProductHistoryFullViewEdit setNamePartStrengthName(String value) {
        name_Part_Strength_Name.shouldBe(exist, TimeUtils.TIMEOUT_XL).clear();
        name_Part_Strength_Name.setValue(value);
        return this;
    }

    @Override
    public IPatientProductHistoryFullViewEdit setNamePartFormName(String value) {
        name_Part_Form_Name.shouldBe(exist, TimeUtils.TIMEOUT_XL).clear();
        name_Part_Form_Name.setValue(value);
        return this;
    }

    @Override
    public IPatientProductHistoryFullViewEdit setNamePartContainerName(String value) {
        name_Part_Container_Name.shouldBe(exist, TimeUtils.TIMEOUT_XL).clear();
        name_Part_Container_Name.setValue(value);
        return this;
    }

    @Override
    public IPatientProductHistoryFullViewEdit setNamePartDeviceName(String value) {
        name_Part_Device_Name.shouldBe(exist, TimeUtils.TIMEOUT_XL).clear();
        name_Part_Device_Name.setValue(value);
        return this;
    }

    @Override
    public IPatientProductHistoryFullViewEdit setNamePartIntentedUseName(String value) {
        name_Part_Intented_Use_Name.shouldBe(exist, TimeUtils.TIMEOUT_XL).clear();
        name_Part_Intented_Use_Name.setValue(value);
        return this;
    }

    @Override
    public IPatientProductHistoryFullViewEdit setVersionDateNumber(String value) {
        mpid_Version_Date_Number.shouldBe(exist, TimeUtils.TIMEOUT_XL).clear();
        mpid_Version_Date_Number.setValue(value);
        return this;
    }


    @Override
    public IPatientProductHistoryFullViewEdit setStartDate(String date) {
        startDate.shouldBe(exist, Duration.ofSeconds(20)).clear();
        startDate.setValue(date);
        return this;
    }

    @Override
    public IPatientProductHistoryFullViewEdit setEndDate(String date) {
        endDate.shouldBe(exist, Duration.ofSeconds(20)).clear();
        endDate.setValue(date);
        return this;
    }


    @Override
    public IPatientProductHistoryFullViewEdit verifyToolTip(String label, String toolTip) {
        Assert.assertEquals(toolTip,fullViewEditComponent.getToolTipTextMessage(label),
                "ToolTip text message for label "+label+" is incorrect");
        return this;
    }



    @Override
    public IPatientProductHistoryFullView clickOnSaveButton() {
        fullViewEditComponent.clickOnSaveButton();
        return UnifiedPageFactory.getPatientProductHistoryFullView();
    }


    @Override
    public IPatientProductHistoryFullViewEdit setProductNameAsReported(String productNameAsReported) {
        TimeUtils.tryWaitUntil(() -> fullViewEditComponent.checkIfFieldIsVisible(UIStrings.PRODUCT_NAME_AS_REPORTED), TimeUtils.TIMEOUT_XXL);
        fullViewEditComponent.setValueToInputField(UIStrings.PRODUCT_NAME_AS_REPORTED, productNameAsReported);
        return UnifiedPageFactory.getPatientProductHistoryFullViewEdit();
    }

    @Override
    public ICPJDrugBrowserOverlay clickJDrugBrowserIcon() {
        jdrugBrowserIcon.shouldBe(enabled, TimeUtils.TIMEOUT_XXL).click(ClickOptions.usingJavaScript());
        return UnifiedPageFactory.getJDrugBrowserOverlay();
    }

    @Override
    public IProductSectionOverlay setValueAndPressEnterProductHistory(String productNameAsReported) {
        fullViewEditComponent.setValueToInputFieldAndPressEnter(ProductFields.PRODUCT_NAME_AS_REPORTED_EN.getLabel(), productNameAsReported);
        return UnifiedPageFactory.getProductSectionOverlay();
    }

    @Override
    public IPatientProductHistoryFullViewEdit setIndicationAsReportedAndPressEnter(String indicationAsReported) {
        fullViewEditComponent.setValueToInputFieldAndPressEnter(UIStrings.INDICATION_AS_REPORTED, indicationAsReported);
        return UnifiedPageFactory.getPatientProductHistoryFullViewEdit();
    }

    @Override
    public IPatientProductHistoryFullViewEdit setReactionAsReportedAndPressEnter(String reactionAsReported) {
        fullViewEditComponent.setValueToInputFieldAndPressEnter(UIStrings.REACTION_AS_REPORTED, reactionAsReported);
        return UnifiedPageFactory.getPatientProductHistoryFullViewEdit();
    }

    @Override
    public IPatientProductHistoryFullViewEdit verifyEncodedSuccessfullyMessageAndClickClose() {
        Assert.assertTrue(fullViewEditComponent.checkIfEncodedSuccessfullyMessageExist());
        fullViewEditComponent.clickButton(UIStrings.CLOSE);
        return UnifiedPageFactory.getPatientProductHistoryFullViewEdit();
    }

    @Override
    public IPatientFullView clickSave() {
        fullViewEditComponent.clickOnSaveButton();
        return UnifiedPageFactory.getPatientFullViewPage();
    }

}
