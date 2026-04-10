package domain.web.page_objects_unified.pages;


public interface IQAInvestigationFullView {


    IQAInvestigationFullView clickOnEditButtonFullView();

    IQAInvestigationFullView clickOnSaveButtonFullView();


    IQAInvestigationFullView verifyType(String lotNumber);

    IQAInvestigationFullView verifyStatus(String value);

    IQAInvestigationFullView verifyQAReceivedDate(String value);

    IQAInvestigationFullView verifyBatchLot(String value);

    IQAInvestigationFullView verifyBatchLotTested(String value);

    IQAInvestigationFullView verifyWithinSpecifications(String value);

    IQAInvestigationFullView verifyBatchLotResults(String value);

    IQAInvestigationFullView verifyQAInvestigationResultDate(String value);

    IQAInvestigationFullView verifyQAInvestigationResults(String value);

    IQAInvestigationFullView verifyPQCNumber(String value);

    IQAInvestigationFullView verifyQAConclusion(String value);
}
