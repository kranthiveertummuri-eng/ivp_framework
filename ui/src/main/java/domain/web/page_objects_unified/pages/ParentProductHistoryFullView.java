package domain.web.page_objects_unified.pages;

import com.codeborne.selenide.SelenideElement;
import db.labels.UiSheetLabelsFromSnowflake_M_Z;
import domain.web.pageobjects.components.FullViewComponent;
import domain.web.pageobjects.components.GridComponent;
import domain.web.pageobjects.components.RelatedList;
import org.testng.Assert;
import utils.LocalizationUtils;
import utils.TimeUtils;

import static domain.web.page_objects_unified.pages.UnifiedPageFactory.getCaseProcessingComponents;
import static domain.web.pageobjects.components.salesforce.GlobalHeader.ACTIVE_WINDOW_PARENT;
import static utils.LocalizationUtils.translate;

public class ParentProductHistoryFullView implements IParentProductHistoryFullView {
    //private final SelenideElement parent=$x(".//div[@class='oneWorkspace active hasActiveSubtab hasPinnedRegionTemplate navexWorkspace']");
    private final SelenideElement parent = ACTIVE_WINDOW_PARENT;
    private final FullViewComponent fullViewComponent = new FullViewComponent(parent);
    private final GridComponent gridComponent = new GridComponent(ACTIVE_WINDOW_PARENT);


    @Override
    public ISubstanceInformationEditPage clickNewSubstanceInformation() {
        gridComponent.clickNewButtonOnGrid(LocalizationUtils.translate(RelatedList.SUBSTANCE_INFORMATION.getText()));
        return UnifiedPageFactory.getSubstanceInformationEdit();
    }


    @Override
    public IParentProductHistoryFullView verifyStatDate(String sDate) {
        getCaseProcessingComponents(parent, this).verifyTextInFullView(parent, "Start Date", sDate);
        return UnifiedPageFactory.getParentProductHistoryFullView();
    }

    @Override
    public IParentProductHistoryFullView verifyProductName(String prodName) {
        getCaseProcessingComponents(parent, this).verifyTextInFullView(parent, translate("Product Name"), prodName);
        return UnifiedPageFactory.getParentProductHistoryFullView();
    }

    @Override
    public IParentProductHistoryFullView verifyGenericName(String genericName) {
        getCaseProcessingComponents(parent, this).verifyTextInFullView(parent, translate("Generic Name"), genericName);
        return UnifiedPageFactory.getParentProductHistoryFullView();
    }

    @Override
    public IParentProductHistoryFullView verifyProductNameAsReported(String prodNameRepoValue) {
        getCaseProcessingComponents(parent, this).verifyTextInFullView(parent, "Product Name As Reported", prodNameRepoValue);
        return UnifiedPageFactory.getParentProductHistoryFullView();
    }

    @Override
    public IParentProductHistoryFullView verifyReactionMedDRALLT(String reactionMedDRALLTValue) {
        getCaseProcessingComponents(parent, this).verifyTextInFullView(parent, "Reaction - MedDRA LLT", reactionMedDRALLTValue);
        return UnifiedPageFactory.getParentProductHistoryFullView();
    }

    @Override
    public IParentProductHistoryFullView verifyReactionMedDRAPT(String reactionMedDRAPTValue) {
        getCaseProcessingComponents(parent, this).verifyTextInFullView(parent, "Reaction - MedDRA PT", reactionMedDRAPTValue);
        return UnifiedPageFactory.getParentProductHistoryFullView();
    }

    @Override
    public IParentProductHistoryFullView verifyReactionAsReported(String reactionAsReportedValue) {
        getCaseProcessingComponents(parent, this).verifyTextInFullView(parent, "Reaction As Reported", reactionAsReportedValue);
        return UnifiedPageFactory.getParentProductHistoryFullView();
    }

    @Override
    public IParentProductHistoryFullView verifyMpId(String mpid) {
        TimeUtils.tryWaitUntil(() -> mpid.equals(fullViewComponent.getFieldText(UiSheetLabelsFromSnowflake_M_Z.MPID__PATIENT__PATIENTS_PRODUCT_HISTORY.getLocalizedLabel())));
        Assert.assertEquals(fullViewComponent.getFieldText(UiSheetLabelsFromSnowflake_M_Z.MPID__PATIENT__PATIENTS_PRODUCT_HISTORY.getLocalizedLabel()), mpid);
        return UnifiedPageFactory.getParentProductHistoryFullView();
    }

    @Override
    public IParentProductHistoryFullView verifyMpidVersionDateNumber(String mpidVersionDateNumber) {
        TimeUtils.tryWaitUntil(() -> mpidVersionDateNumber.equals(fullViewComponent.getFieldText(UiSheetLabelsFromSnowflake_M_Z.MPID_VERSION_DATE_NUMBER__PATIENT__PATIENTS_PRODUCT_HISTORY.getLocalizedLabel())));
        Assert.assertEquals(fullViewComponent.getFieldText(UiSheetLabelsFromSnowflake_M_Z.MPID_VERSION_DATE_NUMBER__PATIENT__PATIENTS_PRODUCT_HISTORY.getLocalizedLabel()), mpidVersionDateNumber);
        return UnifiedPageFactory.getParentProductHistoryFullView();
    }

    @Override
    public IParentProductHistoryFullViewEdit clickEdit() {
        fullViewComponent.clickComponentEdit();
        return UnifiedPageFactory.getParentProductHistoryFullViewEditPage();
    }

    @Override
    public IParentProductHistoryFullView verifyNamePartInventedNameFieldValue(String value) {
        Assert.assertEquals(fullViewComponent.getFieldText(UiSheetLabelsFromSnowflake_M_Z.NAME_PART_INVENTED_NAME__PARENT__PARENTS_PRODUCT_HISTORY.getLocalizedLabel()), value);
        return UnifiedPageFactory.getParentProductHistoryFullView();
    }

    @Override
    public IParentProductHistoryFullView verifyNamePartScientificNameFieldValue(String value) {
        Assert.assertEquals(fullViewComponent.getFieldText(UiSheetLabelsFromSnowflake_M_Z.NAME_PART_SCIENTIFIC_NAME__PARENT__PARENTS_PRODUCT_HISTORY.getLocalizedLabel()), value);
        return UnifiedPageFactory.getParentProductHistoryFullView();
    }

    @Override
    public IParentProductHistoryFullView verifyNamePartContainerNameFieldValue(String value) {
        Assert.assertEquals(fullViewComponent.getFieldText(UiSheetLabelsFromSnowflake_M_Z.NAME_PART_CONTAINER_NAME__PARENT__PARENTS_PRODUCT_HISTORY.getLocalizedLabel()), value);
        return UnifiedPageFactory.getParentProductHistoryFullView();
    }

    @Override
    public IParentProductHistoryFullView verifyNamePartFormNameFieldValue(String value) {
        Assert.assertEquals(fullViewComponent.getFieldText(UiSheetLabelsFromSnowflake_M_Z.NAME_PART_FORM_NAME__PARENT__PARENTS_PRODUCT_HISTORY.getLocalizedLabel()), value);
        return UnifiedPageFactory.getParentProductHistoryFullView();
    }

    @Override
    public IParentProductHistoryFullView verifyNamePartTrademarkNameFieldValue(String value) {
        Assert.assertEquals(fullViewComponent.getFieldText(UiSheetLabelsFromSnowflake_M_Z.NAME_PART_TRADEMARK_NAME__PARENT__PARENTS_PRODUCT_HISTORY.getLocalizedLabel()), value);
        return UnifiedPageFactory.getParentProductHistoryFullView();
    }

    @Override
    public IParentProductHistoryFullView verifyNamePartDeviceNameFieldValue(String value) {
        Assert.assertEquals(fullViewComponent.getFieldText(UiSheetLabelsFromSnowflake_M_Z.NAME_PART_DEVICE_NAME__PARENT__PARENTS_PRODUCT_HISTORY.getLocalizedLabel()), value);
        return UnifiedPageFactory.getParentProductHistoryFullView();
    }

    @Override
    public IParentProductHistoryFullView verifyNamePartStrengthNameFieldValue(String value) {
        Assert.assertEquals(fullViewComponent.getFieldText(UiSheetLabelsFromSnowflake_M_Z.NAME_PART_STRENGTH_NAME__PARENT__PARENTS_PRODUCT_HISTORY.getLocalizedLabel()), value);
        return UnifiedPageFactory.getParentProductHistoryFullView();
    }

    @Override
    public IParentProductHistoryFullView verifyNamePartIntendedUseNameFieldValue(String value) {
        Assert.assertEquals(fullViewComponent.getFieldText(UiSheetLabelsFromSnowflake_M_Z.NAME_PART_INTENDED_USE_NAME__PARENT__PARENTS_PRODUCT_HISTORY.getLocalizedLabel()), value);
        return UnifiedPageFactory.getParentProductHistoryFullView();
    }

    @Override
    public IParentProductHistoryFullView verifyMpidVersionDateNumberFieldValue(String value) {
        Assert.assertEquals(fullViewComponent.getFieldText(UiSheetLabelsFromSnowflake_M_Z.MPID_VERSION_DATE_NUMBER__PARENT__PARENTS_PRODUCT_HISTORY.getLocalizedLabel()), value);
        return UnifiedPageFactory.getParentProductHistoryFullView();
    }

    @Override
    public IParentProductHistoryFullView verifyFieldTooltip(String fieldName, String tooltip) {
        Assert.assertEquals(fullViewComponent.getToolTipTextMessage(fieldName), tooltip);
        return UnifiedPageFactory.getParentProductHistoryFullView();
    }
}
