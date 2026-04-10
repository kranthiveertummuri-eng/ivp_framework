package domain.web.pageobjects.overlays.submissions.reportscheduler;


import domain.web.pageobjects.pages.submissions.repostscheduler.IReportSchedulerCaseList;

public interface IGenerationErrorOverlay {


    IGenerationErrorOverlay verifyErrorCodeIsEmpty();

    IGenerationErrorOverlay verifyErrorCode(String errorCode);

    IGenerationErrorOverlay verifyIsErrorMessageIsEmpty();

    IGenerationErrorOverlay verifyErrorIdIsEmpty();

    IGenerationErrorOverlay verifyErrorCodeIsNotEmpty();

    IGenerationErrorOverlay verifyIsErrorMessageIsNotEmpty();

    IGenerationErrorOverlay verifyErrorMessage(String errorMessage);

    IGenerationErrorOverlay verifyErrorIdIsNotEmpty();

    IGenerationErrorOverlay verifyCloseButtonIsExist();

    IGenerationErrorOverlay verifyWarningMessageIsExist();

    IReportSchedulerCaseList close();

    IReportSchedulerCaseList regenerateReport();

    IGenerationErrorOverlay verifyErrorMessageNotCorrect(String errorMessage);
}
