package domain.web.page_objects_unified.pages;

public interface ICaseErrorWarnings {
    ICaseErrorWarnings clickWarningIcon(String Message);

    ICaseErrorWarnings clickWarningIconinFullview(String Message);

    ICaseErrorWarnings verifyCaseErrorWarningMessageinFullview(String Message);

    ICaseErrorWarnings verifyCaseErrorWarningMessageNotAvailableInFullView(String Message);

    ICaseErrorWarnings verifyCaseErrorWarningSectioninFullview(String Section);

    ICaseErrorWarnings scrollToCaseErrorWarningCard();


    ICaseErrorWarnings verifyCaseErrorWarningHeader();

    ICaseErrorWarnings verifyCaseErrorWarningMessage(String expValue);

    ICaseErrorWarnings verifyCaseErrorWarningMessage(String expValue,boolean status, int count);

    ICaseErrorWarnings verifyCaseErrorWarningSectionName(String expValue);

    ICaseErrorWarnings clickCaseErrorandWarning(String expValue);

    ICaseErrorWarnings clickCaseErrorandWarningViewALLBtn();

    ICaseErrorWarnings clickCaseErrorandWarningRecalculateBtn();

    ICaseErrorWarnings clickCaseErrorandWarningCollpasExpandBtn();

    ICaseErrorWarnings verifyWarningIconIsDisplayedUnderCaseErrorsWarningWidget();

    ICaseErrorWarnings verifyErrorIconIsDisplayedUnderCaseErrorsWarningWidget();

    ICaseErrorWarnings verifyCaseErrorWidgetRecordsCount(int recordsCount);

    ICaseErrorWarnings verifyCaseErrorWidgetRecordsCount(String message, int recordsCount);
}
