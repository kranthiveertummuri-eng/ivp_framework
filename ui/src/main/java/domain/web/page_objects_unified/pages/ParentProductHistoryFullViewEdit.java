package domain.web.page_objects_unified.pages;

import com.codeborne.selenide.ClickOptions;
import com.codeborne.selenide.Condition;
import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;
import data.constans.UIStrings;
import data.sobjectfields.ProductFields;
import db.labels.UiSheetLabelsFromSnowflake_M_Z;
import domain.web.page_objects_unified.overlays.ICPJDrugBrowserOverlay;
import domain.web.pageobjects.components.FullViewEditComponent;
import org.testng.Assert;
import utils.LocalizationUtils;
import utils.TimeUtils;

import static com.codeborne.selenide.Condition.enabled;
import static com.codeborne.selenide.Selenide.$x;

public class ParentProductHistoryFullViewEdit implements IParentProductHistoryFullViewEdit {
    private SelenideElement pageParent = $x("//p[contains(@id, 'CSR_Parent_Drug_Hist')]");
    private SelenideElement jdrugBrowserIcon = pageParent.$x(".//button[@title='" + LocalizationUtils.translate("JDrug Browser") + "']");
    private FullViewEditComponent fullViewEditComponent = new FullViewEditComponent(pageParent);

    // Fields
    @Override
    public IParentProductHistoryFullViewEdit setProductNameAsReported(String productNameAsReported) {
        fullViewEditComponent.setValueToInputField(ProductFields.PRODUCT_NAME_AS_REPORTED_EN.getLabel(), productNameAsReported);
        return UnifiedPageFactory.getParentProductHistoryFullViewEditPage();
    }

    @Override
    public ICPJDrugBrowserOverlay clickJDrugBrowserIcon() {
        jdrugBrowserIcon.shouldBe(enabled, TimeUtils.TIMEOUT_XXL).click(ClickOptions.usingJavaScript());
        return UnifiedPageFactory.getJDrugBrowserOverlay();
    }

    @Override
    public IParentProductHistoryFullViewEdit setValueAndPressEnterProductNameAsReported(String productNameAsReported) {
        fullViewEditComponent.setValueToInputFieldAndPressEnter(ProductFields.PRODUCT_NAME_AS_REPORTED_EN.getLabel(), productNameAsReported);
        return UnifiedPageFactory.getParentProductHistoryFullViewEditPage();
    }

    @Override
    public IParentProductHistoryFullViewEdit verifyProductEncodedSuccessfullyMessage() {
        Assert.assertTrue(fullViewEditComponent.checkIfProductEncodedSuccessfullyMessageExist());
        TimeUtils.tryWaitUntil(() -> fullViewEditComponent.checkIfFieldIsVisible(LocalizationUtils.translate(ProductFields.PRODUCT_NAME_AS_REPORTED_EN.getLabel())) == true);
        return UnifiedPageFactory.getParentProductHistoryFullViewEditPage();
    }

    @Override
    public IParentFullView clickOnSaveProductHistory() {
        fullViewEditComponent.clickOnSaveButton();
        return UnifiedPageFactory.getParentFullViewPage();
    }

    @Override
    public IParentProductHistoryFullViewEdit setIndicationAsReportedAndPressEnter(String indicationAsReported) {
        fullViewEditComponent.setValueToInputFieldAndPressEnter(UIStrings.INDICATION_AS_REPORTED, indicationAsReported);
        return UnifiedPageFactory.getParentProductHistoryFullViewEditPage();
    }

    @Override
    public IParentProductHistoryFullViewEdit setReactionAsReportedAndPressEnter(String reactionAsReported) {
        fullViewEditComponent.setValueToInputFieldAndPressEnter(UIStrings.REACTION_AS_REPORTED, reactionAsReported);
        return UnifiedPageFactory.getParentProductHistoryFullViewEditPage();
    }

    @Override
    public IParentProductHistoryFullViewEdit verifyEncodedSuccessfullyMessageAndClickClose() {
        Assert.assertTrue(fullViewEditComponent.checkIfEncodedSuccessfullyMessageExist());
        fullViewEditComponent.clickButton(UIStrings.CLOSE);
        return UnifiedPageFactory.getParentProductHistoryFullViewEditPage();
    }

    @Override
    public IParentProductHistoryFullViewEdit verifyIndicationAsReported(String indicationAsReported) {
        TimeUtils.tryWaitUntil(() -> indicationAsReported.equals(fullViewEditComponent.getFieldInputText(LocalizationUtils.translate(UIStrings.INDICATION_AS_REPORTED))));
        Assert.assertEquals(fullViewEditComponent.getFieldInputText(LocalizationUtils.translate(UIStrings.INDICATION_AS_REPORTED)), indicationAsReported);
        return UnifiedPageFactory.getParentProductHistoryFullViewEditPage();
    }

    @Override
    public IParentProductHistoryFullViewEdit verifyIndicationMedDraLLT(String indicationMedDraLLT) {
        TimeUtils.tryWaitUntil(() -> indicationMedDraLLT.equals(fullViewEditComponent.getFieldMedDraText(LocalizationUtils.translate(UIStrings.INDICATION_MED_DRA_LLT))));
        Assert.assertEquals(fullViewEditComponent.getFieldMedDraText(LocalizationUtils.translate(UIStrings.INDICATION_MED_DRA_LLT)), indicationMedDraLLT);
        return UnifiedPageFactory.getParentProductHistoryFullViewEditPage();
    }

    @Override
    public IParentProductHistoryFullViewEdit verifyIndicationMedDraPT(String indicationMedDraPT) {
        TimeUtils.tryWaitUntil(() -> indicationMedDraPT.equals(fullViewEditComponent.getFieldMedDraText(LocalizationUtils.translate(UIStrings.INDICATION_MED_DRA_PT))));
        Assert.assertEquals(fullViewEditComponent.getFieldMedDraText(LocalizationUtils.translate(UIStrings.INDICATION_MED_DRA_PT)), indicationMedDraPT);
        return UnifiedPageFactory.getParentProductHistoryFullViewEditPage();
    }

    @Override
    public IParentProductHistoryFullViewEdit verifyReactionAsReported(String reactionAsReported) {
        TimeUtils.tryWaitUntil(() -> reactionAsReported.equals(fullViewEditComponent.getFieldInputText(LocalizationUtils.translate(UIStrings.REACTION_AS_REPORTED))));
        Assert.assertEquals(fullViewEditComponent.getFieldInputText(LocalizationUtils.translate(UIStrings.REACTION_AS_REPORTED)), reactionAsReported);
        return UnifiedPageFactory.getParentProductHistoryFullViewEditPage();
    }

    @Override
    public IParentProductHistoryFullViewEdit verifyReactionMedDraLLT(String reactionMedDraLLT) {
        TimeUtils.tryWaitUntil(() -> reactionMedDraLLT.equals(fullViewEditComponent.getFieldMedDraText(LocalizationUtils.translate(UIStrings.REACTION_MED_DRA_LLT))));
        Assert.assertEquals(fullViewEditComponent.getFieldMedDraText(LocalizationUtils.translate(UIStrings.REACTION_MED_DRA_LLT)), reactionMedDraLLT);
        return UnifiedPageFactory.getParentProductHistoryFullViewEditPage();
    }

    @Override
    public IParentProductHistoryFullViewEdit verifyReactionMedDraPT(String reactionMedDraPT) {
        TimeUtils.tryWaitUntil(() -> reactionMedDraPT.equals(fullViewEditComponent.getFieldMedDraText(LocalizationUtils.translate(UIStrings.REACTION_MED_DRA_PT))));
        Assert.assertEquals(fullViewEditComponent.getFieldMedDraText(LocalizationUtils.translate(UIStrings.REACTION_MED_DRA_PT)), reactionMedDraPT);
        return UnifiedPageFactory.getParentProductHistoryFullViewEditPage();
    }

    @Override
    public IParentProductHistoryFullViewEdit verifyNamePartInventedNameFieldIsPresent() {
        verifyFieldAvailable(UiSheetLabelsFromSnowflake_M_Z.NAME_PART_INVENTED_NAME__PARENT__PARENTS_PRODUCT_HISTORY.getLocalizedLabel());
        return UnifiedPageFactory.getParentProductHistoryFullViewEditPage();
    }

    @Override
    public IParentProductHistoryFullViewEdit verifyNamePartScientificNameFieldIsPresent() {
        verifyFieldAvailable(UiSheetLabelsFromSnowflake_M_Z.NAME_PART_SCIENTIFIC_NAME__PARENT__PARENTS_PRODUCT_HISTORY.getLocalizedLabel());
        return UnifiedPageFactory.getParentProductHistoryFullViewEditPage();
    }

    @Override
    public IParentProductHistoryFullViewEdit verifyNamePartContainerNameFieldIsPresent() {
        verifyFieldAvailable(UiSheetLabelsFromSnowflake_M_Z.NAME_PART_CONTAINER_NAME__PARENT__PARENTS_PRODUCT_HISTORY.getLocalizedLabel());
        return UnifiedPageFactory.getParentProductHistoryFullViewEditPage();
    }

    @Override
    public IParentProductHistoryFullViewEdit verifyNamePartFormNameFieldIsPresent() {
        verifyFieldAvailable(UiSheetLabelsFromSnowflake_M_Z.NAME_PART_FORM_NAME__PARENT__PARENTS_PRODUCT_HISTORY.getLocalizedLabel());
        return UnifiedPageFactory.getParentProductHistoryFullViewEditPage();
    }

    @Override
    public IParentProductHistoryFullViewEdit verifyNamePartTrademarkNameFieldIsPresent() {
        verifyFieldAvailable(UiSheetLabelsFromSnowflake_M_Z.NAME_PART_TRADEMARK_NAME__PARENT__PARENTS_PRODUCT_HISTORY.getLocalizedLabel());
        return UnifiedPageFactory.getParentProductHistoryFullViewEditPage();
    }

    @Override
    public IParentProductHistoryFullViewEdit verifyNamePartDeviceNameFieldIsPresent() {
        verifyFieldAvailable(UiSheetLabelsFromSnowflake_M_Z.NAME_PART_DEVICE_NAME__PARENT__PARENTS_PRODUCT_HISTORY.getLocalizedLabel());
        return UnifiedPageFactory.getParentProductHistoryFullViewEditPage();
    }

    @Override
    public IParentProductHistoryFullViewEdit verifyNamePartStrengthNameFieldIsPresent() {
        verifyFieldAvailable(UiSheetLabelsFromSnowflake_M_Z.NAME_PART_STRENGTH_NAME__PARENT__PARENTS_PRODUCT_HISTORY.getLocalizedLabel());
        return UnifiedPageFactory.getParentProductHistoryFullViewEditPage();
    }

    @Override
    public IParentProductHistoryFullViewEdit verifyNamePartIntendedUseNameFieldIsPresent() {
        verifyFieldAvailable(UiSheetLabelsFromSnowflake_M_Z.NAME_PART_INTENDED_USE_NAME__PARENT__PARENTS_PRODUCT_HISTORY.getLocalizedLabel());
        return UnifiedPageFactory.getParentProductHistoryFullViewEditPage();
    }

    @Override
    public IParentProductHistoryFullViewEdit verifyMpidVersionDateNumberFieldIsPresent() {
        verifyFieldAvailable(UiSheetLabelsFromSnowflake_M_Z.MPID_VERSION_DATE_NUMBER__PARENT__PARENTS_PRODUCT_HISTORY.getLocalizedLabel());
        return UnifiedPageFactory.getParentProductHistoryFullViewEditPage();
    }

    @Override
    public IParentProductHistoryFullViewEdit verifyMpidVersionDateNumberFieldLength(int length) {
        String actual = fullViewEditComponent.getFieldTextMaxLength(UiSheetLabelsFromSnowflake_M_Z.MPID_VERSION_DATE_NUMBER__PARENT__PARENTS_PRODUCT_HISTORY.getLocalizedLabel());
        Assert.assertEquals(actual,String.valueOf(length),"max length is -->  "+actual);
        return UnifiedPageFactory.getParentProductHistoryFullViewEditPage();
    }

    @Override
    public IParentProductHistoryFullViewEdit setNamePartInventedNameFieldValue(String value) {
        fullViewEditComponent.setValueToTextAreaField(UiSheetLabelsFromSnowflake_M_Z.NAME_PART_INVENTED_NAME__PARENT__PARENTS_PRODUCT_HISTORY.getLocalizedLabel(), value);
        return UnifiedPageFactory.getParentProductHistoryFullViewEditPage();
    }

    @Override
    public IParentProductHistoryFullViewEdit setNamePartScientificNameFieldValue(String value) {
        fullViewEditComponent.setValueToTextAreaField(UiSheetLabelsFromSnowflake_M_Z.NAME_PART_SCIENTIFIC_NAME__PARENT__PARENTS_PRODUCT_HISTORY.getLocalizedLabel(), value);
        return UnifiedPageFactory.getParentProductHistoryFullViewEditPage();
    }

    @Override
    public IParentProductHistoryFullViewEdit setNamePartContainerNameFieldValue(String value) {
        fullViewEditComponent.setValueToTextAreaField(UiSheetLabelsFromSnowflake_M_Z.NAME_PART_CONTAINER_NAME__PARENT__PARENTS_PRODUCT_HISTORY.getLocalizedLabel(), value);
        return UnifiedPageFactory.getParentProductHistoryFullViewEditPage();
    }

    @Override
    public IParentProductHistoryFullViewEdit setNamePartFormNameFieldValue(String value) {
        fullViewEditComponent.setValueToTextAreaField(UiSheetLabelsFromSnowflake_M_Z.NAME_PART_FORM_NAME__PARENT__PARENTS_PRODUCT_HISTORY.getLocalizedLabel(), value);
        return UnifiedPageFactory.getParentProductHistoryFullViewEditPage();
    }

    @Override
    public IParentProductHistoryFullViewEdit setNamePartTrademarkNameFieldValue(String value) {
        fullViewEditComponent.setValueToTextAreaField(UiSheetLabelsFromSnowflake_M_Z.NAME_PART_TRADEMARK_NAME__PARENT__PARENTS_PRODUCT_HISTORY.getLocalizedLabel(), value);
        return UnifiedPageFactory.getParentProductHistoryFullViewEditPage();
    }

    @Override
    public IParentProductHistoryFullViewEdit setNamePartDeviceNameFieldValue(String value) {
        fullViewEditComponent.setValueToTextAreaField(UiSheetLabelsFromSnowflake_M_Z.NAME_PART_DEVICE_NAME__PARENT__PARENTS_PRODUCT_HISTORY.getLocalizedLabel(), value);
        return UnifiedPageFactory.getParentProductHistoryFullViewEditPage();
    }

    @Override
    public IParentProductHistoryFullViewEdit setNamePartStrengthNameFieldValue(String value) {
        fullViewEditComponent.setValueToTextAreaField(UiSheetLabelsFromSnowflake_M_Z.NAME_PART_STRENGTH_NAME__PARENT__PARENTS_PRODUCT_HISTORY.getLocalizedLabel(), value);
        return UnifiedPageFactory.getParentProductHistoryFullViewEditPage();
    }

    @Override
    public IParentProductHistoryFullViewEdit setNamePartIntendedUseNameFieldValue(String value) {
        fullViewEditComponent.setValueToTextAreaField(UiSheetLabelsFromSnowflake_M_Z.NAME_PART_INTENDED_USE_NAME__PARENT__PARENTS_PRODUCT_HISTORY.getLocalizedLabel(), value);
        return UnifiedPageFactory.getParentProductHistoryFullViewEditPage();
    }

    @Override
    public IParentProductHistoryFullViewEdit setMpidVersionDateNumberFieldValue(String value) {
        fullViewEditComponent.setValueToInputField(UiSheetLabelsFromSnowflake_M_Z.MPID_VERSION_DATE_NUMBER__PARENT__PARENTS_PRODUCT_HISTORY.getLocalizedLabel(), value);
        return UnifiedPageFactory.getParentProductHistoryFullViewEditPage();
    }

    private void verifyFieldAvailable(final String name) {
        Selenide.$x("//lightning-input-field[.//label[text()='" + name + "']]").shouldHave(Condition.visible, TimeUtils.TIMEOUT_L);
    }
}
