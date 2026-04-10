package domain.web.page_objects_unified.pages;

import com.codeborne.selenide.ClickOptions;
import com.codeborne.selenide.Condition;
import com.codeborne.selenide.SelenideElement;
import domain.web.pageobjects.components.FullViewEditComponent;
import domain.web.pageobjects.components.salesforce.GlobalHeader;
import data.models.caseintake.QAInvestigationComponentModel;
import utils.JavaScriptFunction;
import utils.LocalizationUtils;
import utils.TimeUtils;

import java.time.Duration;
import java.util.Objects;

import static com.codeborne.selenide.Selenide.$x;
import static domain.web.page_objects_unified.pages.UnifiedPageFactory.getCaseProcessingComponents;
import static utils.WaitUtils.waitForSpinnerToDisappear;


public class QAInvestigationFullViewEdit implements IQAInvestigationFullViewEdit {
    private final SelenideElement parent = $x(".//section[contains(@class,'tabContent active')]");
    SelenideElement Type_xpath = $x("//input[contains(@name,'__Type__c')]");
    SelenideElement Select_Type_xpath = $x("//lightning-base-combobox-item[@data-value='2']");
    SelenideElement qaReceivedDate = $x("//input[contains(@name,'__QA_Received_Date__c')]");
    SelenideElement batchLot_xpath = $x("//input[contains(@name,'__Batch_Lot_Id__c')]");
    SelenideElement BatchLotResults_xpath = $x("//input[contains(@name,'__Batch_Lot_Results__c')]");
    SelenideElement qaInvestigationReceivedDate = $x("//input[contains(@name,'__QA_Result_Date__c')]");
    SelenideElement qaInvestigationResult = $x("//input[contains(@name,'__QA_Investigation_Result__c')]");
    SelenideElement pqcNumber = $x("//input[contains(@name,'__PQC_Number__c')]");
    SelenideElement qaConclusion = $x("//input[contains(@name,'__QA_Conclusion_EN__c')]");

    private FullViewEditComponent fullViewEditComponent= new FullViewEditComponent(GlobalHeader.ACTIVE_WINDOW_PARENT);
    @Override
    public IQAInvestigationFullViewEdit clickQAInvestigationNewButton() {
        getCaseProcessingComponents(parent, this).clickGridNewButton("QA Investigation");
        waitForSpinnerToDisappear();
        return UnifiedPageFactory.getQAInvestigationFullViewEdit();
    }

    @Override
    public IQAInvestigationFullViewEdit clickQAInvestigationGridLink(String gridLink) {
        getCaseProcessingComponents(parent, this).clickGridLink("QA Investigation", gridLink);
        waitForSpinnerToDisappear();
        return UnifiedPageFactory.getQAInvestigationFullViewEdit();
    }

    @Override
    public IQAInvestigationFullViewEdit clickQAInvestigationGridEditIcon(String gridLink) {
        getCaseProcessingComponents(parent, this).clickGridEditIcon("QA Investigation", gridLink);
        waitForSpinnerToDisappear();
        return UnifiedPageFactory.getQAInvestigationFullViewEdit();
    }

    @Override
    public IQAInvestigationFullViewEdit clickQAInvestigationGridDeleteIcon(String gridLink) {
        getCaseProcessingComponents(parent, this).clickGridDeleteIcon("QA Investigation", gridLink);
        waitForSpinnerToDisappear();
        return UnifiedPageFactory.getQAInvestigationFullViewEdit();
    }

    @Override
    public IQAInvestigationFullViewEdit clickQAInvestigationSaveButton() {
        getCaseProcessingComponents(parent, this).clickOnSaveButtonOverlay();
        waitForSpinnerToDisappear();
        return UnifiedPageFactory.getQAInvestigationFullViewEdit();
    }


    @Override
    public IQAInvestigationFullViewEdit selectInvestigationType() {
        JavaScriptFunction.waitForPageLoad();
        Type_xpath.click(ClickOptions.usingJavaScript());
        JavaScriptFunction.waitForPageLoad();
        Select_Type_xpath.click(ClickOptions.usingJavaScript());
        return UnifiedPageFactory.getQAInvestigationFullViewEdit();
    }

    @Override
    public IQAInvestigationFullViewEdit selectInvestigationStatus(String value) {
        getCaseProcessingComponents(parent, "Status", this).selectItem(value);
        return UnifiedPageFactory.getQAInvestigationFullViewEdit();
    }

    @Override
    public IQAInvestigationFullViewEdit setQaReceivedDate(String date) {
        qaReceivedDate.shouldBe(Condition.visible, TimeUtils.TIMEOUT_XL).setValue(date);
        TimeUtils.waitABit();
        return UnifiedPageFactory.getQAInvestigationFullViewEdit();
    }

    @Override
    public IQAInvestigationFullViewEdit setBatchLot(String batchLot) {
        batchLot_xpath.shouldBe(Condition.visible, Duration.ofSeconds(3)).setValue(batchLot);
        return UnifiedPageFactory.getQAInvestigationFullViewEdit();
    }

    @Override
    public IQAInvestigationFullViewEdit selectBatchLotTestedCB(boolean isChecked) {
        fullViewEditComponent.setValueToCheckboxField(LocalizationUtils.translate("Batch Lot Tested"), isChecked);
        TimeUtils.waitABit();
        return UnifiedPageFactory.getQAInvestigationFullViewEdit();
    }

    @Override
    public IQAInvestigationFullViewEdit selectWithinSpecifications(String value) {
        getCaseProcessingComponents(parent, "Within Specifications", this).selectItem(value);
        return UnifiedPageFactory.getQAInvestigationFullViewEdit();
    }

    @Override
    public IQAInvestigationFullViewEdit setBatchLotResults(String batchLot) {
        BatchLotResults_xpath.shouldBe(Condition.visible, Duration.ofSeconds(3)).setValue(batchLot);
        return UnifiedPageFactory.getQAInvestigationFullViewEdit();
    }

    @Override
    public IQAInvestigationFullViewEdit setQAInvestigationResultDate(String date) {
        qaInvestigationReceivedDate.shouldBe(Condition.visible, Duration.ofSeconds(3)).setValue(date);
        TimeUtils.waitABit();
        return UnifiedPageFactory.getQAInvestigationFullViewEdit();
    }

    @Override
    public IQAInvestigationFullViewEdit setQAInvestigationResults(String value) {
        qaInvestigationResult.shouldBe(Condition.visible, Duration.ofSeconds(3)).setValue(value);
        return UnifiedPageFactory.getQAInvestigationFullViewEdit();
    }

    @Override
    public IQAInvestigationFullViewEdit setPQCNumber(String value) {
        pqcNumber.shouldBe(Condition.visible, Duration.ofSeconds(3)).setValue(value);
        return UnifiedPageFactory.getQAInvestigationFullViewEdit();
    }

    @Override
    public IQAInvestigationFullViewEdit setQAConclusion(String value) {
        qaConclusion.shouldBe(Condition.visible, Duration.ofSeconds(3)).setValue(value);
        return UnifiedPageFactory.getQAInvestigationFullViewEdit();
    }
    @Override
    public IQAInvestigationFullViewEdit fillQaInvestigationFields(QAInvestigationComponentModel qaInvestigationModel) {
        if (Objects.nonNull(qaInvestigationModel.getQaReceivedDate())) {
            setQaReceivedDate(qaInvestigationModel.getQaReceivedDate());
        }
        if (Objects.nonNull(qaInvestigationModel.getBatchLotTested())) {
            selectBatchLotTestedCB(qaInvestigationModel.getBatchLotTested());
        }
        if (Objects.nonNull(qaInvestigationModel.getQaInvestigationResultDate())) {
            setQAInvestigationResultDate(qaInvestigationModel.getQaInvestigationResultDate());
        }
        return UnifiedPageFactory.getQAInvestigationFullViewEdit();
    }


}
