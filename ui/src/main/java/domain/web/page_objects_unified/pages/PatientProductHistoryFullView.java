package domain.web.page_objects_unified.pages;

import com.codeborne.selenide.SelenideElement;
import data.sobjectfields.ProductFields;
import db.labels.UiSheetLabelsFromSnowflake_M_Z;
import domain.web.pageobjects.components.FullViewComponent;
import domain.web.pageobjects.components.GridComponent;
import domain.web.pageobjects.components.RelatedList;
import org.testng.Assert;
import utils.JavaScriptFunction;
import utils.LocalizationUtils;
import utils.TimeUtils;
import data.constans.UIStrings;

import java.time.Duration;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.$x;
import static domain.web.page_objects_unified.pages.UnifiedPageFactory.getCaseProcessingComponents;
import static domain.web.pageobjects.components.salesforce.GlobalHeader.ACTIVE_WINDOW_PARENT;
import static utils.LocalizationUtils.translate;
import static utils.TimeUtils.waitABit;

public class PatientProductHistoryFullView implements IPatientProductHistoryFullView {
    private final SelenideElement parent = $x("//*[@role='tabpanel'][@aria-expanded='true']//section[contains(@class, 'tabContent active')]");
    private SelenideElement startDate = $x("//*[text()='" + LocalizationUtils.translate(UIStrings.PATIENT_MEDICAL_PRODUCT_HISTORY_START_DATE) + "']/parent::* //lightning-formatted-text");
    private SelenideElement endDate = $x("//*[text()='" + LocalizationUtils.translate(UIStrings.END_DATE) + "']/parent::* //lightning-formatted-text");

    private final FullViewComponent fullViewComponent = new FullViewComponent(parent);
    private final GridComponent gridComponent = new GridComponent(ACTIVE_WINDOW_PARENT);

    @Override
    public ISubstanceInformationEditPage clickNewSubstanceInformation() {
        gridComponent.clickNewButtonOnGrid(LocalizationUtils.translate(RelatedList.SUBSTANCE_INFORMATION.getText()));
        return UnifiedPageFactory.getSubstanceInformationEdit();
    }

    @Override
    public ISubstanceInformationFullViewPage clickOnSubstanceInformationInGrid(String value) {
        gridComponent.clickOnCellButtonThatContainsText(LocalizationUtils.translate(RelatedList.SUBSTANCE_INFORMATION.getText()), value);
        JavaScriptFunction.waitForHTML(); waitABit();
        return UnifiedPageFactory.getSubstanceInformationFullView();
    }

    @Override
    public IPatientProductHistoryFullView verifyProductNameAsReported(String expectedProductNameAsReported) {
        Assert.assertEquals(fullViewComponent.getFieldText(translate(ProductFields.PRODUCT_NAME_AS_REPORTED_EN.getLabel())), expectedProductNameAsReported);
        return UnifiedPageFactory.getPatientProductHistoryFullView();
    }

    @Override
    public IPatientProductHistoryFullView verifyProductName(String expectedProductName) {
        Assert.assertEquals(fullViewComponent.getFieldText(translate(ProductFields.PRODUCT_NAME_EN.getLabel())), expectedProductName);
        return UnifiedPageFactory.getPatientProductHistoryFullView();
    }

    @Override
    public IPatientProductHistoryFullView verifyStartDate(String date) {
        startDate.shouldBe(visible, Duration.ofSeconds(30)).shouldHave(exactText(date));
        return this;
    }

    @Override
    public IPatientProductHistoryFullViewEdit clickOnEditButtonFullView() {
        getCaseProcessingComponents(parent, this).clickOnEditButtonFullView();
        return  UnifiedPageFactory.getPatientProductHistoryFullViewEdit();
    }

    @Override
    public IPatientProductHistoryFullView verifyEndDate(String date) {
        endDate.shouldBe(visible, Duration.ofSeconds(30)).shouldHave(exactText(date));
        return this;
    }

    @Override
    public IPatientProductHistoryFullView verifyTextInFullView(String label, String value) {
        getCaseProcessingComponents(parent, this).verifyTextInFullView(parent,label,value);
        return this;
    }


    @Override
    public IPatientProductHistoryFullView verifyGenericName(String expectedGenericName) {
        Assert.assertEquals(fullViewComponent.getFieldText(translate(ProductFields.GENERIC_NAME_EN.getLabel())), expectedGenericName);
        return UnifiedPageFactory.getPatientProductHistoryFullView();
    }

    @Override
    public IPatientProductHistoryFullView verifyIndicationAsReported(String indicationAsReported) {
        TimeUtils.tryWaitUntil(() -> indicationAsReported.equals(fullViewComponent.getFieldText(LocalizationUtils.translate(UIStrings.INDICATION_AS_REPORTED))));
        Assert.assertEquals(fullViewComponent.getFieldText(LocalizationUtils.translate(UIStrings.INDICATION_AS_REPORTED)), indicationAsReported);
        return UnifiedPageFactory.getPatientProductHistoryFullView();
    }

    @Override
    public IPatientProductHistoryFullView verifyReactionAsReported(String reactionAsReported) {
        TimeUtils.tryWaitUntil(() -> reactionAsReported.equals(fullViewComponent.getFieldText(LocalizationUtils.translate(UIStrings.REACTION_AS_REPORTED))));
        Assert.assertEquals(fullViewComponent.getFieldText(LocalizationUtils.translate(UIStrings.REACTION_AS_REPORTED)), reactionAsReported);
        return UnifiedPageFactory.getPatientProductHistoryFullView();
    }
    @Override
    public IPatientProductHistoryFullView verifyMpId(String mpid) {
        TimeUtils.tryWaitUntil(() -> mpid.equals(fullViewComponent.getFieldText(UiSheetLabelsFromSnowflake_M_Z.MPID__PATIENT__PATIENTS_PRODUCT_HISTORY.getLocalizedLabel())));
        Assert.assertEquals(fullViewComponent.getFieldText(UiSheetLabelsFromSnowflake_M_Z.MPID__PATIENT__PATIENTS_PRODUCT_HISTORY.getLocalizedLabel()), mpid);
        return UnifiedPageFactory.getPatientProductHistoryFullView();
    }
    @Override
    public IPatientProductHistoryFullView verifyMpidVersionDateNumber(String mpidVersionDateNumber) {
        TimeUtils.tryWaitUntil(() -> mpidVersionDateNumber.equals(fullViewComponent.getFieldText(UiSheetLabelsFromSnowflake_M_Z.MPID_VERSION_DATE_NUMBER__PATIENT__PATIENTS_PRODUCT_HISTORY.getLocalizedLabel())));
        Assert.assertEquals(fullViewComponent.getFieldText(UiSheetLabelsFromSnowflake_M_Z.MPID_VERSION_DATE_NUMBER__PATIENT__PATIENTS_PRODUCT_HISTORY.getLocalizedLabel()), mpidVersionDateNumber);
        return UnifiedPageFactory.getPatientProductHistoryFullView();
    }

    @Override
    public ISubstanceInformationEditPage clickSubstanceEditIcon(String name) {
        gridComponent.clickOnEditButtonInRowThatContainsText(LocalizationUtils.translate(RelatedList.SUBSTANCE_INFORMATION.getText()), name);
        return UnifiedPageFactory.getSubstanceInformationEdit();
    }
    @Override
    public IPatientProductHistoryFullView verifyMpidVersionDateNumberFieldValue(String value) {
        Assert.assertEquals(fullViewComponent.getFieldText(UiSheetLabelsFromSnowflake_M_Z.MPID_VERSION_DATE_NUMBER__PATIENT__PATIENTS_PRODUCT_HISTORY.getLocalizedLabel()), value);
        return UnifiedPageFactory.getPatientProductHistoryFullView();
    }
}
