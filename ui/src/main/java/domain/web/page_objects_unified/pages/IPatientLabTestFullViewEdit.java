package domain.web.page_objects_unified.pages;

public interface IPatientLabTestFullViewEdit {
    IPatientLabTestFullViewEdit setLabTestReported(String labTestReported);

    IPatientLabTestFullViewEdit setLabTestReportedAndPressEnter(String labTestReported);

    IPatientLabTestFullViewEdit verifyEncodedSuccessfullyMessageAndClickClose();

    IPatientLabTestFullViewEdit verifyLabTestReported(String labTestReported);

    IPatientLabTestFullViewEdit verifyLabTestMedDraLLT(String meddraLLT);

    IPatientLabTestFullViewEdit verifyLabTestMedDraPT(String meddraPT);
}
