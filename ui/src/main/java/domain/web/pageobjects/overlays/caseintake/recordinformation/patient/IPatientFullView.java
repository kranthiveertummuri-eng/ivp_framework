package domain.web.pageobjects.overlays.caseintake.recordinformation.patient;

public interface IPatientFullView {
    IPatientFullView verifyCaseErrorDVCCount(int expectedSize);

    IPatientFullView verifyInitials(final String value);

    IPatientFullView verifyAge(final int value);

    IPatientFullView verifyAgeUnit(final String value);

    IPatientFullView verifyWeight(final double value);

    IPatientFullView verifyHeight(final double value);

    IPatientFullView verifyGender(final String value);

    IPatientFullView verifyGestationPeriod(final int value);

    IPatientFullView verifyGestationPeriodUnit(final String value);

    IPatientFullView verifyDateOfBirth(final String value);

    IPatientFullView verifyLastMenstrualPeriod(final String value);

    IPatientFullView verifyPatientSubjectId(final String value);

    IPatientFullView verifyPatientComment(final String value);
}
