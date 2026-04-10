package domain.web.page_objects_unified.pages;

public interface IRoutingForLocalCases {
    void changeRoutingLocalCasesAndValidateSuccessOrErrorMsg(String[] data);

    void validateRoutingHistoryWidgetLocalCases(String data);

    String durationBetweenTwoDates(String dateTime2, String dateTime1, String durationType);

    String getCaseStatusFromLocalCase();
}
