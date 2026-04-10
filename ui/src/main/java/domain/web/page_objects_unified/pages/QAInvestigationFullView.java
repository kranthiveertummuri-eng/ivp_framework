package domain.web.page_objects_unified.pages;

import com.codeborne.selenide.SelenideElement;
import utils.LocalizationUtils;

import static com.codeborne.selenide.Selenide.$x;
import static domain.web.page_objects_unified.pages.UnifiedPageFactory.getCaseProcessingComponents;

public class QAInvestigationFullView implements IQAInvestigationFullView {
    private final SelenideElement parent = $x(".//section[contains(@class,'tabContent active')]");

    @Override
    public IQAInvestigationFullView clickOnEditButtonFullView() {
        getCaseProcessingComponents(parent, this).clickOnEditButtonFullView();
        return UnifiedPageFactory.getQAInvestigationFullView();
    }

    @Override
    public IQAInvestigationFullView clickOnSaveButtonFullView() {
        getCaseProcessingComponents(parent, this).clickOnSaveButtonFullView();
        return UnifiedPageFactory.getQAInvestigationFullView();
    }

    @Override
    public IQAInvestigationFullView verifyType(String lotNumber) {
        getCaseProcessingComponents(parent, this).verifyTextInFullView(parent, "Type", lotNumber);
        return UnifiedPageFactory.getQAInvestigationFullView();
    }

    @Override
    public IQAInvestigationFullView verifyStatus(String value) {
        getCaseProcessingComponents(parent, this).verifyTextInFullView(parent, "Status", value);
        return UnifiedPageFactory.getQAInvestigationFullView();
    }

    @Override
    public IQAInvestigationFullView verifyQAReceivedDate(String value) {
        getCaseProcessingComponents(parent, this).verifyTextInFullView(parent, LocalizationUtils.translate("QA Received Date"), value);
        return UnifiedPageFactory.getQAInvestigationFullView();
    }

    @Override
    public IQAInvestigationFullView verifyBatchLot(String value) {
        getCaseProcessingComponents(parent, this).verifyTextInFullView(parent, "Batch Lot", value);
        return UnifiedPageFactory.getQAInvestigationFullView();
    }

    @Override
    public IQAInvestigationFullView verifyBatchLotTested(String value) {
        getCaseProcessingComponents(parent, this).verifySelectDeselectCheckbox(parent, "Batch Lot Tested", value);
        return UnifiedPageFactory.getQAInvestigationFullView();
    }

    @Override
    public IQAInvestigationFullView verifyWithinSpecifications(String value) {
        getCaseProcessingComponents(parent, this).verifyTextInFullView(parent, "Within Specifications", value);
        return UnifiedPageFactory.getQAInvestigationFullView();
    }

    @Override
    public IQAInvestigationFullView verifyBatchLotResults(String value) {
        getCaseProcessingComponents(parent, this).verifyTextInFullView(parent, "Batch Lot Results", value);
        return UnifiedPageFactory.getQAInvestigationFullView();
    }

    @Override
    public IQAInvestigationFullView verifyQAInvestigationResultDate(String value) {
        getCaseProcessingComponents(parent, this).verifyTextInFullView(parent, LocalizationUtils.translate("QA Investigation Result Date"), value);
        return UnifiedPageFactory.getQAInvestigationFullView();
    }

    @Override
    public IQAInvestigationFullView verifyQAInvestigationResults(String value) {
        getCaseProcessingComponents(parent, this).verifyTextInFullView(parent, "QA Investigation Results", value);
        return UnifiedPageFactory.getQAInvestigationFullView();
    }

    @Override
    public IQAInvestigationFullView verifyPQCNumber(String value) {
        getCaseProcessingComponents(parent, this).verifyTextInFullView(parent, "PQC Number", value);
        return UnifiedPageFactory.getQAInvestigationFullView();
    }

    @Override
    public IQAInvestigationFullView verifyQAConclusion(String value) {
        getCaseProcessingComponents(parent, this).verifyTextInFullView(parent, "QA Conclusion", value);
        return UnifiedPageFactory.getQAInvestigationFullView();
    }


}