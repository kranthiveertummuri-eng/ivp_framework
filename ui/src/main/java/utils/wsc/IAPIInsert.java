package utils.wsc;

import data.enums.AppUser;
import data.models.caseSubmission.ReportModel;
import data.models.caseintake.*;
import data.picklists.CountrySnowflake;
import lombok.SneakyThrows;

import java.time.LocalDate;

public interface IAPIInsert {
    IAPIInsert createIntake(AppUser owner, IntakeComponentModel intakeModel);

    void createPatientForIntake(AppUser owner, String intakeId, PatientComponentModel patientComponentModel);

    void createPatientForIntake(String intakeId, String initials);

    IAPIInsert createPatientForCase(String caseId, String initials);

    IAPIInsert createPatientForCase(String caseId, PatientComponentModel patientModel);

    IAPIInsert createReporterForCase(String caseId, ReportersComponentModel reporterModel);

    void createParentForIntake(String intakeId, String initials);

    IAPIInsert createParentForCase(String caseId, String initials);

    void createCase(AppUser owner, CountrySnowflake countryOfIncidence, String caseType,
                    String caseCategory, String periodicReportingCaseType);

    @SneakyThrows
    void createCaseWithBackEndValues(CaseComponentModel caseModel);

    @SneakyThrows
    void createCase(AppUser owner, LocalDate crdLrdMrdDate, CountrySnowflake countryOfIncidence, String caseType,
                    String caseCategory, String periodicReportingCaseType);

    IAPIInsert createInitialFollowUpObjectForCase(String caseId, InitialFollowUpComponentModel initialFollowUpModel);

    IAPIInsert createStudyForCase(String caseId, StudyComponentModel studyModel);

    IAPIInsert createLiteratureForCase(String caseId, LiteratureComponentModel literatureModel);

    IAPIInsert createEventForCase(String caseId, EventComponentModel eventModel);

    IAPIInsert createPatientCauseOfDeathForPatient(String caseId, String patientId, PatientCauseOfDeathComponentModel patientCauseOfDeathModel);

    IAPIInsert createEventHospitalizationForEvent(String caseId, String eventId, EventHospitalizationComponentModel eventHospitalizationModel);

    IAPIInsert createEventTreatmentForEvent(String caseId, String eventId, String productId);

    IAPIInsert createProductForCase(String caseId, ProductComponentModel productModel);

    IAPIInsert createProductSecondaryForCase(String caseId, ProductComponentModel prodModel);

    IAPIInsert createPatientMedicalHistoryForPatient(String caseId, String patientId, PatientMedicalHistoryComponentModel patientMedicalHistoryModel);

    IAPIInsert createPatientProductHistoryForPatient(String caseId, String patientId, PatientProductHistoryComponentModel patientProductHistoryModel);

    IAPIInsert createPatientLabTestForPatient(String caseId, String patientId, PatientLabTestComponentModel patientLabTestModel);

    IAPIInsert createReportForCase(String caseId, ReportModel reportModel);
}
