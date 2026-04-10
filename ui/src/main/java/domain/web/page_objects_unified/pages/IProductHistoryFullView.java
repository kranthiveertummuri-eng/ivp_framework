package domain.web.page_objects_unified.pages;


public interface IProductHistoryFullView {

    IProductHistoryFullView clickOnEditButtonFullView();

    IProductHistoryFullView clickOnSaveButtonFullView();

    IProductHistoryFullView verifyStartDateNFValue(String nfValue);

    IProductHistoryFullView verifyStartDate(String startDateValue);

    IProductHistoryFullView verifyEndDateNFValue(String nfValue);

    IProductHistoryFullView verifyEndDate(String endDateValue);

    IProductHistoryFullView verifyContinuing(String continuingValue);

    IProductHistoryFullView verifyProductNameAsReported(String prodNameRepoValue);

    IProductHistoryFullView verifyProductNameAsReportedNFValue(String nfValue);

    IProductHistoryFullView verifyProductName(String prodNameValue);

    IProductHistoryFullView verifyGenericName(String genericNameValue);

    IProductHistoryFullView verifyIndicationAsReported(String indicateAsRepoValue);

    IProductHistoryFullView verifyIndicationMedDRALLT(String indicateMedDRALLT);

    IProductHistoryFullView verifyIndicationMedDRAPT(String indicateMedDRAPT);

    IProductHistoryFullView verifyReactionAsReported(String reactAsRepoValue);

    IProductHistoryFullView verifyReactionMedDRALLT(String reactionMedDRALLT);

    IProductHistoryFullView verifyReactionMedDRAPT(String reactionMedDRAPT);

    IProductHistoryFullView verifyComments(String commentValue);
}
