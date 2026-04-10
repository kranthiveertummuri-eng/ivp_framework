package domain.web.pageobjects.overlays.caseintake.recordinformation;

public interface IMedicalHistoryFullView {
    IMedicalHistoryFullView verifyConditionAsReported(final String value);

    IMedicalHistoryFullView verifyContinuing(final String value);

    IMedicalHistoryFullView verifyComments(final String value);

    IMedicalHistoryFullView verifyStartDate(final String value);

    IMedicalHistoryFullView verifyEndDate(final String value);

    void closeRecordTab();
}
