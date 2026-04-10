package domain.web.pageobjects.overlays.caseintake.recordinformation.patient;

public interface IPatientLabTestFullView {

    IPatientLabTestFullView verifyLabTestDate(String value);
    IPatientLabTestFullView verifyLabTestReported(String value);
    IPatientLabTestFullView verifyNormalRangeLow(String value);
    IPatientLabTestFullView verifyNormalRangeHigh(String value);
    IPatientLabTestFullView verifyResult(String value);
    IPatientLabTestFullView verifyLabTestUnit(String value);
}
