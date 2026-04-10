package domain.web.page_objects_unified.pages;

import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Selenide.$x;
import static domain.web.page_objects_unified.pages.UnifiedPageFactory.getCaseProcessingComponents;

public class ProductHistoryFullView implements IProductHistoryFullView {

    private final SelenideElement parent = $x("//section[contains(@class,'tabContent active')]");

    @Override
    public IProductHistoryFullView clickOnEditButtonFullView() {
        getCaseProcessingComponents(parent, this).clickOnEditButtonFullView();
        return UnifiedPageFactory.getProductHistoryFullViewPage();
    }

    @Override
    public IProductHistoryFullView clickOnSaveButtonFullView() {
        getCaseProcessingComponents(parent, this).clickOnSaveButtonFullView();
        return UnifiedPageFactory.getProductHistoryFullViewPage();
    }

    @Override
    public IProductHistoryFullView verifyStartDateNFValue(String nfValue) {
        getCaseProcessingComponents(parent, this).verifyTextInFullView(parent, "Start Date NF", nfValue);
        return UnifiedPageFactory.getProductHistoryFullViewPage();
    }

    @Override
    public IProductHistoryFullView verifyStartDate(String startDateValue) {
        getCaseProcessingComponents(parent, this).verifyTextInFullView(parent, "Start Date", startDateValue);
        return UnifiedPageFactory.getProductHistoryFullViewPage();
    }

    @Override
    public IProductHistoryFullView verifyEndDateNFValue(String nfValue) {
        getCaseProcessingComponents(parent, this).verifyTextInFullView(parent, "End Date NF", nfValue);
        return UnifiedPageFactory.getProductHistoryFullViewPage();
    }

    @Override
    public IProductHistoryFullView verifyEndDate(String endDateValue) {
        getCaseProcessingComponents(parent, this).verifyTextInFullView(parent, "End Date", endDateValue);
        return UnifiedPageFactory.getProductHistoryFullViewPage();
    }


    @Override
    public IProductHistoryFullView verifyContinuing(String continuingValue) {
        getCaseProcessingComponents(parent, this).verifyTextInFullView(parent, "Continuing", continuingValue);
        return UnifiedPageFactory.getProductHistoryFullViewPage();
    }


    @Override
    public IProductHistoryFullView verifyProductNameAsReported(String prodNameRepoValue) {
        getCaseProcessingComponents(parent, this).verifyTextInFullView(parent, "Product Name As Reported", prodNameRepoValue);
        return UnifiedPageFactory.getProductHistoryFullViewPage();
    }

    @Override
    public IProductHistoryFullView verifyProductNameAsReportedNFValue(String nfValue) {
        getCaseProcessingComponents(parent, this).verifyTextInFullView(parent, "Product Name As Reported NF", nfValue);
        return UnifiedPageFactory.getProductHistoryFullViewPage();
    }

    @Override
    public IProductHistoryFullView verifyProductName(String prodNameValue) {
        getCaseProcessingComponents(parent, this).verifyTextInFullView(parent, "Product Name", prodNameValue);
        return UnifiedPageFactory.getProductHistoryFullViewPage();
    }

    @Override
    public IProductHistoryFullView verifyGenericName(String genericNameValue) {
        getCaseProcessingComponents(parent, this).verifyTextInFullView(parent, "Generic Name", genericNameValue);
        return UnifiedPageFactory.getProductHistoryFullViewPage();
    }


    @Override
    public IProductHistoryFullView verifyIndicationAsReported(String indicateAsRepoValue) {
        getCaseProcessingComponents(parent, this).verifyTextInFullView(parent, "Indication As Reported", indicateAsRepoValue);
        return UnifiedPageFactory.getProductHistoryFullViewPage();
    }

    @Override
    public IProductHistoryFullView verifyIndicationMedDRALLT(String indicateMedDRALLT) {
        getCaseProcessingComponents(parent, this).verifyTextInFullView(parent, "Indication - MedDRA LLT", indicateMedDRALLT);
        return UnifiedPageFactory.getProductHistoryFullViewPage();
    }

    @Override
    public IProductHistoryFullView verifyIndicationMedDRAPT(String indicateMedDRAPT) {
        getCaseProcessingComponents(parent, this).verifyTextInFullView(parent, "Indication - MedDRA PT", indicateMedDRAPT);
        return UnifiedPageFactory.getProductHistoryFullViewPage();
    }

    @Override
    public IProductHistoryFullView verifyReactionAsReported(String reactAsRepoValue) {
        getCaseProcessingComponents(parent, this).verifyTextInFullView(parent, "Reaction As Reported", reactAsRepoValue);
        return UnifiedPageFactory.getProductHistoryFullViewPage();
    }

    @Override
    public IProductHistoryFullView verifyReactionMedDRALLT(String reactionMedDRALLT) {
        getCaseProcessingComponents(parent, this).verifyTextInFullView(parent, "Reaction - MedDRA LLT", reactionMedDRALLT);
        return UnifiedPageFactory.getProductHistoryFullViewPage();
    }

    @Override
    public IProductHistoryFullView verifyReactionMedDRAPT(String reactionMedDRAPT) {
        getCaseProcessingComponents(parent, this).verifyTextInFullView(parent, "Reaction - MedDRA PT", reactionMedDRAPT);
        return UnifiedPageFactory.getProductHistoryFullViewPage();
    }

    @Override
    public IProductHistoryFullView verifyComments(String commentValue) {
        getCaseProcessingComponents(parent, this).verifyTextInFullView(parent, "Comments", commentValue);
        return UnifiedPageFactory.getProductHistoryFullViewPage();
    }


}
