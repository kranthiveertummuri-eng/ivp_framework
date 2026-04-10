package utils.wsc;

import com.sforce.soap.partner.sobject.SObject;
import data.constans.UIStrings;
import data.enums.AppUser;
import data.enums.InterfaceLanguage;
import data.models.caseSubmission.ReportModel;
import data.models.caseintake.*;
import data.picklists.*;
import data.sobjectfields.*;
import domain.web.pageobjects.pages.APIPageFactory;
import lombok.SneakyThrows;
import utils.DateUtil;
import utils.TestContext;

import java.time.LocalDate;
import java.util.Objects;

public class APIInsert implements IAPIInsert {

    @Override
    public IAPIInsert createIntake(AppUser owner, IntakeComponentModel intakeModel) {
        LocalDate yesterday = DateUtil.getYesterdaysDateInYYYYmmDDFormat();
        //Getting the IDs for the corresponding Intake properties
        String caseCategoryId = APIPageFactory.getRefCaseCategoryQuery().getCaseCategoryIdByCaseCategoryName(intakeModel.getCaseCategory(), owner);
        String countryOfIncidenceId = APIPageFactory.getRefCountryQuery().getCountryIdByCountryName(intakeModel.getCountryOfIncidence(), owner);
        //Intake object creation
        String intakeId = createIntakeObject(owner, intakeModel);
        String intakeNumber = APIPageFactory.getIntakeQuery().getIntakeNameById(owner, intakeId);
        //Case object creation
        String caseId = createCaseObjectForIntake(owner, intakeId, yesterday, intakeModel.getCaseType(), caseCategoryId, countryOfIncidenceId, intakeModel.getPeriodicReportingCaseType());
        //Creating a record in the Initial / FollowUp grid
        createInitialFollowUpObjectForIntake(owner, caseId, yesterday, yesterday, yesterday);
        //Saving the Intake ID as a ThreadLocal variables
        intakeModel.setIntakeId(intakeId);
        TestContext.setIntakeId(intakeId);
        intakeModel.setIntakeNumber(intakeNumber);
        TestContext.setIntakeNumber(intakeNumber);
        return APIPageFactory.getAPIInsert();
    }

    @Override
    public void createPatientForIntake(AppUser owner, String intakeId, PatientComponentModel patientComponentModel) {
        String caseId = APIPageFactory.getCaseQuery().getIdByIntakeId(intakeId, owner);
        String recordTypeId = APIPageFactory.getRecordTypeQuery().getRecordTypeIdByRecordTypeName(PatientFields.CSR_PATIENT_SOBJECT_NAME, UIStrings.INTAKE, owner);

        SObject patient = new SObject(PatientFields.CSR_PATIENT_SOBJECT_NAME);
        patient.setSObjectField(PatientFields.INITIALS.getName(), patientComponentModel.getInitials());
        patient.setSObjectField(PatientFields.CSR.getName(), caseId);
        patient.setSObjectField(PatientFields.RECORD_TYPE_ID.getName(), recordTypeId);
        String patientId = WSC.create(patient, owner)[0].getId();
        TestContext.setPatientId(patientId);
    }

    @Override
    public void createPatientForIntake(String intakeId, String initials) {
        AppUser owner = TestContext.getCurrentLocalization() == InterfaceLanguage.JAPANESE ? AppUser.CASE_INTAKE_JAPAN_SUPERVISOR : AppUser.CASE_INTAKE_US_SUPERVISOR;
        String caseId = APIPageFactory.getCaseQuery().getIdByIntakeId(intakeId, owner);
        String recordTypeId = APIPageFactory.getRecordTypeQuery().getRecordTypeIdByRecordTypeName(PatientFields.CSR_PATIENT_SOBJECT_NAME, UIStrings.INTAKE, owner);

        SObject patient = new SObject(PatientFields.CSR_PATIENT_SOBJECT_NAME);
        patient.setSObjectField(PatientFields.INITIALS.getName(), initials);
        patient.setSObjectField(PatientFields.CSR.getName(), caseId);
        patient.setSObjectField(PatientFields.RECORD_TYPE_ID.getName(), recordTypeId);
        WSC.create(patient, owner);
    }

    @Override
    public IAPIInsert createPatientForCase(String caseId, String initials) {
        AppUser owner = TestContext.getCurrentLocalization() == InterfaceLanguage.JAPANESE ? AppUser.CASE_PROCESSING_JAPAN_SUPERVISOR : AppUser.CASE_PROCESSING_SUPERVISOR;
        String recordTypeId = APIPageFactory.getRecordTypeQuery().getRecordTypeIdByRecordTypeName(PatientFields.CSR_PATIENT_SOBJECT_NAME, UIStrings.CSR, owner);

        SObject patient = new SObject(PatientFields.CSR_PATIENT_SOBJECT_NAME);
        patient.setSObjectField(PatientFields.INITIALS.getName(), initials);
        patient.setSObjectField(PatientFields.CSR.getName(), caseId);
        patient.setSObjectField(PatientFields.RECORD_TYPE_ID.getName(), recordTypeId);
        WSC.create(patient, owner);
        return APIPageFactory.getAPIInsert();
    }

    @Override
    public IAPIInsert createPatientForCase(String caseId, PatientComponentModel patientModel) {
        AppUser owner = TestContext.getCurrentLocalization() == InterfaceLanguage.JAPANESE ? AppUser.CASE_PROCESSING_JAPAN_SUPERVISOR : AppUser.CASE_PROCESSING_SUPERVISOR;
        String recordTypeId = APIPageFactory.getRecordTypeQuery().getRecordTypeIdByRecordTypeName(PatientFields.CSR_PATIENT_SOBJECT_NAME, UIStrings.CSR, owner);
        String genderId = APIPageFactory.getRefGenderQuery().getIdByGenderEn(patientModel.getGender(), owner);
        String ageUnitId = APIPageFactory.getRefAgeUnitQuery().getIdByAgeUnitEn(patientModel.getAgeAtOnsetUnit(), owner);

        SObject patient = new SObject(PatientFields.CSR_PATIENT_SOBJECT_NAME);
        setSObjectField(patient, PatientFields.CSR.getName(), caseId);

        setSObjectField(patient, PatientFields.INITIALS.getName(), patientModel.getInitials());
        setSObjectField(patient, PatientFields.GENDER_ID.getName(), genderId);
        setSObjectField(patient, PatientFields.RECORD_TYPE_ID.getName(), recordTypeId);
        patient.setSObjectField(PatientFields.AUTOPSY_DONE.getName(), patientModel.getWasAnAutopsyPerformedPicklist().getName());
        patient.setSObjectField(PatientFields.AUTOPSY_RESULTS_AVAILABLE.getName(), patientModel.getWasAnAutopsyPerformedPicklist().getName());
        String patientId = WSC.create(patient, owner)[0].getId();
        TestContext.setPatientId(patientId);

        // Need this workaround, as Age and Age Unit should be set with update, not create
        SObject patientUpd = new SObject(PatientFields.CSR_PATIENT_SOBJECT_NAME);
        setSObjectField(patientUpd, PatientFields.ID.getName(), patientId);
        setSObjectField(patientUpd, PatientFields.AGE.getName(), patientModel.getAgeAtOnset());
        setSObjectField(patientUpd, PatientFields.AGE_UNIT_ID.getName(), ageUnitId);
        setSObjectField(patientUpd, PatientFields.DEATH_DATE.getName(), patientModel.getDateOfDeath());
        WSC.update(patientUpd, owner);

        return APIPageFactory.getAPIInsert();
    }

    @Override
    public IAPIInsert createReporterForCase(String caseId, ReportersComponentModel reporterModel) {
        AppUser owner = TestContext.getCurrentLocalization() == InterfaceLanguage.JAPANESE ? AppUser.CASE_PROCESSING_JAPAN_SUPERVISOR : AppUser.CASE_PROCESSING_SUPERVISOR;
        String reporterQualificationId = APIPageFactory.getRefReporterQualificationQuery().getIdByReporterQualificationEn(reporterModel.getQualification(), owner);

        SObject reporter = new SObject(CSRReporterFields.CSR_REPORTER_SOBJECT_NAME);
        setSObjectField(reporter, CSRReporterFields.CASE_ID.getName(), caseId);
        setSObjectField(reporter, CSRReporterFields.PRIMARY_REPORTER.getName(), reporterModel.getPrimaryReporter());
        setSObjectField(reporter, CSRReporterFields.FIRST_NAME_EN.getName(), reporterModel.getFirstName());
        setSObjectField(reporter, CSRReporterFields.LAST_NAME_JA.getName(), reporterModel.getLastName());
        setSObjectField(reporter, CSRReporterFields.COUNTRY.getName(), reporterModel.getCountryString());
//        setSObjectField(reporter, CSRReporterFields.STATE_OR_PROVINCE_JA.getName(), reporterModel.getStateOfProvince());
        setSObjectField(reporter, CSRReporterFields.QUALIFICATION_ID.getName(), reporterQualificationId);
        setSObjectField(reporter, CSRReporterFields.QUALIFICATION_DETAIL.getName(), reporterModel.getQualificationDetail());
        WSC.create(reporter, owner);
        return APIPageFactory.getAPIInsert();
    }

    @Override
    public void createParentForIntake(String intakeId, String initials) {
        AppUser owner = TestContext.getCurrentLocalization() == InterfaceLanguage.JAPANESE ? AppUser.CASE_INTAKE_JAPAN_SUPERVISOR : AppUser.CASE_INTAKE_US_SUPERVISOR;
        String caseId = APIPageFactory.getCaseQuery().getIdByIntakeId(intakeId, owner);
        String recordTypeId = APIPageFactory.getRecordTypeQuery().getRecordTypeIdByRecordTypeName(ParentFields.PARENT_OBJECT_NAME, UIStrings.INTAKE, owner);

        SObject parent = new SObject(ParentFields.PARENT_OBJECT_NAME);
        parent.setSObjectField(PatientFields.INITIALS.getName(), initials);
        parent.setSObjectField(PatientFields.CSR.getName(), caseId);
        parent.setSObjectField(PatientFields.RECORD_TYPE_ID.getName(), recordTypeId);
        WSC.create(parent, owner);
    }

    @Override
    public IAPIInsert createParentForCase(String caseId, String initials) {
        AppUser owner = TestContext.getCurrentLocalization() == InterfaceLanguage.JAPANESE ? AppUser.CASE_PROCESSING_JAPAN_SUPERVISOR : AppUser.CASE_PROCESSING_SUPERVISOR;
        String recordTypeId = APIPageFactory.getRecordTypeQuery().getRecordTypeIdByRecordTypeName(ParentFields.PARENT_OBJECT_NAME, UIStrings.CSR, owner);

        SObject parent = new SObject(ParentFields.PARENT_OBJECT_NAME);
        parent.setSObjectField(PatientFields.INITIALS.getName(), initials);
        parent.setSObjectField(PatientFields.CSR.getName(), caseId);
        parent.setSObjectField(PatientFields.RECORD_TYPE_ID.getName(), recordTypeId);
        WSC.create(parent, owner);
        return APIPageFactory.getAPIInsert();
    }

    @SneakyThrows
    @Override
    public void createCase(AppUser owner, CountrySnowflake countryOfIncidence, String caseType,
                           String caseCategory, String periodicReportingCaseType) {
        LocalDate yesterday = DateUtil.getYesterdaysDateInYYYYmmDDFormat();
        //Getting the IDs for the corresponding Intake properties
        String caseCategoryId = APIPageFactory.getRefCaseCategoryQuery().getCaseCategoryIdByCaseCategoryName(caseCategory, owner);
        String countryOfIncidenceId = APIPageFactory.getRefCountryQuery().getCountryIdByCountryName(countryOfIncidence.getLabelLocalized(), owner);
        //Case object creation
        String caseId = createCaseObjectForCase(owner, yesterday, caseType, caseCategoryId, countryOfIncidenceId, periodicReportingCaseType);
        //Creating a record in the Initial / FollowUp grid
        createInitialFollowUpObjectForCase(owner, caseId, yesterday, yesterday, yesterday);
        //Case owner changing
        APIPageFactory.getAPIUpdate().changeCaseOwner(caseId, owner);
        //Saving the Case Number, Case ID as a ThreadLocal variables
        String caseNumber = APIPageFactory.getCaseQuery().getCSRNumberByCaseId(caseId, owner);
        TestContext.setCaseId(caseId);
        TestContext.setCaseNumber(caseNumber);
    }


    @SneakyThrows
    @Override
    public void  createCaseWithBackEndValues(CaseComponentModel caseModel) {
        LocalDate yesterday = DateUtil.getYesterdaysDateInYYYYmmDDFormat();
        String businessUnitId = APIPageFactory.getRefBusinessUnitQuery().getBusinessUnitIdByUnitName(caseModel.getBusinessUnit().getName(), caseModel.getCaseOwner());
        String caseTypeId = Objects.isNull(caseModel.getCaseType()) ? null : caseModel.getCaseType().getCode();
        String caseCategoryId = Objects.isNull(caseModel.getCaseCategory()) ? null : caseModel.getCaseCategory().getRecordId();
        String periodicReportingCaseTypeId = Objects.isNull(caseModel.getPeriodicReportingCaseType()) ? null : caseModel.getPeriodicReportingCaseType().getCode();
        String caseId = createCaseObjectForCase(caseModel.getCaseOwner(), yesterday, caseTypeId, caseCategoryId,
                caseModel.getCountryOfIncidence().getRecordId(), periodicReportingCaseTypeId, businessUnitId, caseModel.getBusinessUnit().getCode());
        System.out.println("----------->ID" + caseId);
        //Saving the Case Number, Case ID as a ThreadLocal variables
        String caseNumber = APIPageFactory.getCaseQuery().getCSRNumberByCaseId(caseId, caseModel.getCaseOwner());
        TestContext.setCaseId(caseId);
        TestContext.setCaseNumber(caseNumber);
        caseModel.setCaseId(TestContext.getCaseId());
        caseModel.setCaseNumber(TestContext.getCaseNumber());
        //Case owner changing
        APIPageFactory.getAPIUpdate().changeCaseOwner(caseId, caseModel.getCaseOwner());
    }

    @SneakyThrows
    @Override
    public void createCase(AppUser owner, LocalDate crdLrdMrdDate, CountrySnowflake countryOfIncidence, String caseType,
                           String caseCategory, String periodicReportingCaseType) {
        //Getting the IDs for the corresponding Intake properties
        String caseCategoryId = APIPageFactory.getRefCaseCategoryQuery().getCaseCategoryIdByCaseCategoryName(caseCategory, owner);
        String countryOfIncidenceId = APIPageFactory.getRefCountryQuery().getCountryIdByCountryName(countryOfIncidence.getLabelLocalized(), owner);
        //Case object creation
        String caseId = createCaseObjectForCase(owner, crdLrdMrdDate, caseType, caseCategoryId, countryOfIncidenceId, periodicReportingCaseType);
        //Creating a record in the Initial / FollowUp grid
//        createInitialFollowUpObjectForCase(owner, caseId, crdLrdMrdDate, crdLrdMrdDate, crdLrdMrdDate);
        //Case owner changing
        APIPageFactory.getAPIUpdate().changeCaseOwner(caseId, owner);
        //Saving the Case Number, Case ID as a ThreadLocal variables
        String caseNumber = APIPageFactory.getCaseQuery().getCSRNumberByCaseId(caseId, owner);
        TestContext.setCaseId(caseId);
        TestContext.setCaseNumber(caseNumber);
    }

    private String createInitialFollowUpObjectForIntake(AppUser owner, String caseId, LocalDate crd, LocalDate lrd, LocalDate mrd) {
        String recordTypeId = APIPageFactory.getRecordTypeQuery().getRecordTypeIdByRecordTypeName(CSRVersionFields.S_OBJECT_NAME, UIStrings.INTAKE, owner);

        SObject caseVersionObject = new SObject(CSRVersionFields.S_OBJECT_NAME);
        caseVersionObject.setSObjectField(CSRVersionFields.CASE_ID.getName(), caseId);
        caseVersionObject.setSObjectField(CSRVersionFields.CENTRAL_RECEIPT_DATE.getName(), DateUtil.localDateToCalendar(crd));
        caseVersionObject.setSObjectField(CSRVersionFields.LOCAL_RECEIPT_DATE.getName(), DateUtil.localDateToCalendar(lrd));
        caseVersionObject.setSObjectField(CSRVersionFields.MANUFACTURER_RECEIPT_DATE.getName(), DateUtil.localDateToCalendar(mrd));
        caseVersionObject.setSObjectField(CSRVersionFields.RECORD_TYPE_ID.getName(), recordTypeId);
        return WSC.create(caseVersionObject, owner)[0].getId();
    }

    private String createInitialFollowUpObjectForCase(AppUser owner, String caseId, LocalDate crd, LocalDate lrd, LocalDate mrd) {
        String recordTypeId = APIPageFactory.getRecordTypeQuery().getRecordTypeIdByRecordTypeName(CSRVersionFields.S_OBJECT_NAME, UIStrings.CSR, owner);

        SObject caseVersionObject = new SObject(CSRVersionFields.S_OBJECT_NAME);
        caseVersionObject.setSObjectField(CSRVersionFields.CASE_ID.getName(), caseId);
        caseVersionObject.setSObjectField(CSRVersionFields.CENTRAL_RECEIPT_DATE.getName(), DateUtil.localDateToCalendar(crd));
        caseVersionObject.setSObjectField(CSRVersionFields.LOCAL_RECEIPT_DATE.getName(), DateUtil.localDateToCalendar(lrd));
        caseVersionObject.setSObjectField(CSRVersionFields.MANUFACTURER_RECEIPT_DATE.getName(), DateUtil.localDateToCalendar(mrd));
        caseVersionObject.setSObjectField(CSRVersionFields.RECORD_TYPE_ID.getName(), recordTypeId);
        caseVersionObject.setSObjectField(CSRVersionFields.INITIAL_FOLLOW_UP_NUMBER.getName(), 0);
        caseVersionObject.setSObjectField(CSRVersionFields.INITIAL_FOLLOW_UP.getName(), "I");
        caseVersionObject.setSObjectField(CSRVersionFields.VERSION_NUMBER.getName(), 0);
        caseVersionObject.setSObjectField(CSRVersionFields.INITIAL_FOLLOW_UP_NUMBER_TEXT.getName(), UIStrings.INITIAL);
        return WSC.create(caseVersionObject, owner)[0].getId();
    }

    @Override
    public IAPIInsert createInitialFollowUpObjectForCase(String caseId, InitialFollowUpComponentModel initialFollowUpModel) {
        AppUser owner = TestContext.getCurrentLocalization() == InterfaceLanguage.JAPANESE ? AppUser.CASE_PROCESSING_JAPAN_SUPERVISOR : AppUser.CASE_PROCESSING_SUPERVISOR;
        String recordTypeId = APIPageFactory.getRecordTypeQuery().getRecordTypeIdByRecordTypeName(CSRVersionFields.S_OBJECT_NAME, UIStrings.CSR, owner);

        SObject caseVersionObject = new SObject(CSRVersionFields.S_OBJECT_NAME);
        caseVersionObject.setSObjectField(CSRVersionFields.CASE_ID.getName(), caseId);
        caseVersionObject.setSObjectField(CSRVersionFields.CENTRAL_RECEIPT_DATE.getName(), DateUtil.localDateToCalendar(initialFollowUpModel.getCentralReceiptDateDate()));
        caseVersionObject.setSObjectField(CSRVersionFields.LOCAL_RECEIPT_DATE.getName(), DateUtil.localDateToCalendar(initialFollowUpModel.getLocalReceiptDateDate()));
        caseVersionObject.setSObjectField(CSRVersionFields.MANUFACTURER_RECEIPT_DATE.getName(), DateUtil.localDateToCalendar(initialFollowUpModel.getManufacturerReceiptDateDate()));
        caseVersionObject.setSObjectField(CSRVersionFields.RECORD_TYPE_ID.getName(), recordTypeId);
        caseVersionObject.setSObjectField(CSRVersionFields.INITIAL_FOLLOW_UP_NUMBER.getName(), initialFollowUpModel.getInitialFollowUp().getNumber());
        caseVersionObject.setSObjectField(CSRVersionFields.INITIAL_FOLLOW_UP.getName(), initialFollowUpModel.getInitialFollowUp().getName());
        caseVersionObject.setSObjectField(CSRVersionFields.VERSION_NUMBER.getName(), initialFollowUpModel.getVersionNumber());
        caseVersionObject.setSObjectField(CSRVersionFields.INITIAL_FOLLOW_UP_NUMBER_TEXT.getName(), initialFollowUpModel.getInitialFollowUp().getText());
        caseVersionObject.setSObjectField(CSRVersionFields.CHANGE_SUMMARY_EN.getName(), initialFollowUpModel.getChangeSummaryEn());
        caseVersionObject.setSObjectField(CSRVersionFields.INITAL_PARTNER_RECEIPT_DATE.getName(), DateUtil.localDateToCalendar(initialFollowUpModel.getInitialPartnerReceiptDateDate()));
        caseVersionObject.setSObjectField(CSRVersionFields.LATEST_PARTNER_RECEIPT_DATE.getName(), DateUtil.localDateToCalendar(initialFollowUpModel.getLatestPartnerReceiptDateDate()));

        WSC.create(caseVersionObject, owner)[0].getId();
        return APIPageFactory.getAPIInsert();
    }

    private String createIntakeObject(AppUser owner, IntakeComponentModel intakeModel) {
        String caseCategoryId = APIPageFactory.getRefCaseCategoryQuery().getCaseCategoryIdByCaseCategoryName(intakeModel.getCaseCategory(), owner);
        String archiveJustificationId = null == intakeModel.getArchiveJustification() ? null :APIPageFactory.getRefArchiveJustificationIntakeQuery().getIdByJustificationEn(intakeModel.getArchiveJustification(), owner);

        SObject intake = new SObject(IntakeFields.INTAKE_SOBJECT_NAME);
        setSObjectField(intake, IntakeFields.CASE_CATEGORY.getName(), caseCategoryId);
        setSObjectField(intake, IntakeFields.ARCHIVE_JUSTIFICATION.getName(), archiveJustificationId);
        setSObjectField(intake, IntakeFields.STATUS.getName(), intakeModel.getStatus());
        setSObjectField(intake, IntakeFields.ARCHIVE_DATE.getName(), intakeModel.getArchiveDate() == null ? null : DateUtil.localDateTimeToCalendar(intakeModel.getArchiveDate()));
        setSObjectField(intake, IntakeFields.MANUFACTURER_RECEIPT_DATE.getName(), DateUtil.localDateToCalendar(intakeModel.getManufacturerReceiptDate()));
        setSObjectField(intake, IntakeFields.LOCAL_RECEIPT_DATE.getName(), DateUtil.localDateToCalendar(intakeModel.getLocalReceiptDate()));
        if(Objects.nonNull(intakeModel.getJustificant_type()))
            setSObjectField(intake, IntakeFields.JUSTIFICATION_TYPE.getName(), intakeModel.getJustificant_type().getValue());
        if(Objects.nonNull(intakeModel.getJustificationText())) {
            setSObjectField(intake, IntakeFields.JUSTIFICATION_TEXT_EN.getName(), intakeModel.getJustificationText());
            setSObjectField(intake,IntakeFields.JUSTIFICATION.getName(), intakeModel.getJustificationText());
        }
        return WSC.create(intake, owner)[0].getId();
    }

    private String createIntakeObject(AppUser owner, String caseCategoryId, LocalDate lrd, LocalDate mrd) {
        SObject intake = new SObject(IntakeFields.INTAKE_SOBJECT_NAME);
        intake.setSObjectField(IntakeFields.MANUFACTURER_RECEIPT_DATE.getName(), DateUtil.localDateToCalendar(mrd));
        intake.setSObjectField(IntakeFields.CASE_CATEGORY.getName(), caseCategoryId);
        intake.setSObjectField(IntakeFields.LOCAL_RECEIPT_DATE.getName(), DateUtil.localDateToCalendar(mrd));
        return WSC.create(intake, owner)[0].getId();
    }

    private String createCaseObjectForIntake(AppUser owner, String intakeId, LocalDate mrd,
                                             String caseTypeId, String caseCategoryId,
                                             String countryOfIncidenceId, String periodicReportingCaseType) {
        String recordTypeId = APIPageFactory.getRecordTypeQuery().getRecordTypeIdByRecordTypeName(CaseFields.CASE_SOBJECT_NAME, UIStrings.INTAKE, owner);
        String recordTypeValue = UIStrings.INTAKE.toUpperCase();

        SObject caseObject = new SObject(CaseFields.CASE_SOBJECT_NAME);
        caseObject.setSObjectField(CaseFields.INTAKE_ID.getName(), intakeId);
        caseObject.setSObjectField(CaseFields.MANUFACTURER_RECEIPT_DATE.getName(), DateUtil.localDateToCalendar(mrd));
        if(caseTypeId!=null) {
            caseObject.setSObjectField(CaseFields.CASE_TYPE.getName(), caseTypeId);
        }
        caseObject.setSObjectField(CaseFields.CASE_CATEGORY.getName(), caseCategoryId);
        caseObject.setSObjectField(CaseFields.COUNTRY_OF_INCIDENCE_ID.getName(), countryOfIncidenceId);
        caseObject.setSObjectField(CaseFields.PERIODIC_REPORTING_CASE_TYPE.getName(), periodicReportingCaseType);
        caseObject.setSObjectField(CaseFields.RECORD_TYPE_ID.getName(), recordTypeId);
        caseObject.setSObjectField(CaseFields.RECORD_TYPE_VALUE.getName(), recordTypeValue);
        return WSC.create(caseObject, owner)[0].getId();

    }

    private String createCaseObjectForCase(AppUser owner, LocalDate mrd,
                                           String caseTypeId, String caseCategoryId,
                                           String countryOfIncidenceId, String periodicReportingCaseType, String businessUnitId, String businessUnitCode) {
        String recordTypeId = APIPageFactory.getRecordTypeQuery().getRecordTypeIdByRecordTypeName(CaseFields.CASE_SOBJECT_NAME, UIStrings.CSR, owner);
        String recordTypeValue = UIStrings.CSR;
        String csrNumber = UIStrings.CASE_NUMBER_TEMPLATE + System.currentTimeMillis();

        SObject caseObject = new SObject(CaseFields.CASE_SOBJECT_NAME);
        caseObject.setSObjectField(CaseFields.MANUFACTURER_RECEIPT_DATE.getName(), DateUtil.localDateToCalendar(mrd));
        caseObject.setSObjectField(CaseFields.CASE_TYPE.getName(), caseTypeId);
        caseObject.setSObjectField(CaseFields.CASE_CATEGORY.getName(), caseCategoryId);
        caseObject.setSObjectField(CaseFields.COUNTRY_OF_INCIDENCE_ID.getName(), countryOfIncidenceId);
        caseObject.setSObjectField(CaseFields.RECORD_TYPE_VALUE.getName(), recordTypeValue);
        caseObject.setSObjectField(CaseFields.RECORD_TYPE_ID.getName(), recordTypeId);
        caseObject.setSObjectField(CaseFields.PERIODIC_REPORTING_CASE_TYPE.getName(), periodicReportingCaseType);
        caseObject.setSObjectField(CaseFields.CSR_NUMBER.getName(), csrNumber);
        caseObject.setSObjectField(CaseFields.BUSINESS_UNIT.getName(), businessUnitId);
        caseObject.setSObjectField(CaseFields.BUSINESS_UNIT_CODE.getName(), businessUnitCode);
        caseObject.setSObjectField(CaseFields.VERSION_NUMBER.getName(),  "0");
        return WSC.create(caseObject, owner)[0].getId();
    }


    private String createCaseObjectForCase(AppUser owner, LocalDate mrd,
                                           String caseTypeId, String caseCategoryId,
                                           String countryOfIncidenceId, String periodicReportingCaseType) {
        String recordTypeId = APIPageFactory.getRecordTypeQuery().getRecordTypeIdByRecordTypeName(CaseFields.CASE_SOBJECT_NAME, UIStrings.CSR, owner);
        String recordTypeValue = UIStrings.CSR;
        String csrNumber = UIStrings.CASE_NUMBER_TEMPLATE + System.currentTimeMillis();

        SObject caseObject = new SObject(CaseFields.CASE_SOBJECT_NAME);
        caseObject.setSObjectField(CaseFields.MANUFACTURER_RECEIPT_DATE.getName(), DateUtil.localDateToCalendar(mrd));
        caseObject.setSObjectField(CaseFields.CASE_TYPE.getName(), caseTypeId);
        caseObject.setSObjectField(CaseFields.CASE_CATEGORY.getName(), caseCategoryId);
        caseObject.setSObjectField(CaseFields.COUNTRY_OF_INCIDENCE_ID.getName(), countryOfIncidenceId);
        caseObject.setSObjectField(CaseFields.RECORD_TYPE_VALUE.getName(), recordTypeValue);
        caseObject.setSObjectField(CaseFields.RECORD_TYPE_ID.getName(), recordTypeId);
        caseObject.setSObjectField(CaseFields.PERIODIC_REPORTING_CASE_TYPE.getName(), periodicReportingCaseType);
        caseObject.setSObjectField(CaseFields.CSR_NUMBER.getName(), csrNumber);
        caseObject.setSObjectField(CaseFields.VERSION_NUMBER.getName(),  "0");
        return WSC.create(caseObject, owner)[0].getId();
    }

    @Override
    public IAPIInsert createStudyForCase(String caseId, StudyComponentModel studyModel) {
        AppUser owner = TestContext.getCurrentLocalization() == InterfaceLanguage.JAPANESE ? AppUser.CASE_PROCESSING_JAPAN_SUPERVISOR : AppUser.CASE_PROCESSING_SUPERVISOR;
        String recordTypeId = APIPageFactory.getRecordTypeQuery().getRecordTypeIdByRecordTypeName(CSRStudyFields.CSR_STUDY_SOBJECT_NAME, UIStrings.CSR, owner);
        String studyTypeId = APIPageFactory.getRefStudyTypeQuery().getIdByStudyTypeEn(StudyType.PATIENT_SUPPORT_PROGRAM.getText(), owner);
        String phaseId = APIPageFactory.getRefStudyPhaseQuery().getIdByStudyPhaseEn(studyModel.getPhase(), owner);
        String studyFieldId = APIPageFactory.getRefStudyQuery().getIdByProtocolNum(studyModel.getProtocolNumber(), owner);

        SObject study = new SObject(CSRStudyFields.CSR_STUDY_SOBJECT_NAME);
        setSObjectField(study, CSRStudyFields.CSR.getName(), caseId);
        setSObjectField(study, CSRStudyFields.CODING_METHOD.getName(), "MANUAL");
        setSObjectField(study, CSRStudyFields.CODING_STATUS.getName(), "CODED");
        setSObjectField(study, CSRStudyFields.IS_CODED.getName(), true);
        setSObjectField(study, CSRStudyFields.PHASE.getName(), phaseId);
        setSObjectField(study, CSRStudyFields.PROJECT_ID.getName(), studyModel.getProjectId());
        setSObjectField(study, CSRStudyFields.STUDY_NAME_EN.getName(), studyModel.getStudyName());
        setSObjectField(study, CSRStudyFields.STUDY_NUMBER.getName(), studyModel.getProtocolId());
        setSObjectField(study, CSRStudyFields.STUDY_TITLE_EN.getName(), studyModel.getStudyTitle());
        setSObjectField(study, CSRStudyFields.STUDY_TYPE_ID.getName(), studyTypeId);
        setSObjectField(study, CSRStudyFields.STUDY.getName(), studyFieldId);
        setSObjectField(study, CSRStudyFields.RECORD_TYPE_ID.getName(), recordTypeId);
        WSC.create(study, owner);
        return APIPageFactory.getAPIInsert();
    }

    @Override
    public IAPIInsert createLiteratureForCase(String caseId, LiteratureComponentModel literatureModel) {
        AppUser owner = TestContext.getCurrentLocalization() == InterfaceLanguage.JAPANESE ? AppUser.CASE_PROCESSING_JAPAN_SUPERVISOR : AppUser.CASE_PROCESSING_SUPERVISOR;
        String researchClassId = APIPageFactory.getRefResearchClassificationQuery().getIdByResearchClassEn(literatureModel.getTestResearchClassification(), owner);
        String countryId = APIPageFactory.getRefCountryQuery().getCountryIdByCountryName(literatureModel.getCountryOfPublication(), owner);

        SObject literature = new SObject(CSRLiteratureFields.CSR_LITERATURE_SOBJECT_NAME);
        setSObjectField(literature, CSRLiteratureFields.CSR.getName(), caseId);
        setSObjectField(literature, CSRLiteratureFields.AUTHOR_NAME.getName(), literatureModel.getAuthor());
        setSObjectField(literature, CSRLiteratureFields.PUBLISH_COUNTRY_ID.getName(), countryId);
        setSObjectField(literature, CSRLiteratureFields.DIGITAL_OBJECT_IDENTIFIER.getName(), literatureModel.getDigitalObjectIdentifier());
        setSObjectField(literature, CSRLiteratureFields.JOURNAL_NAME.getName(), literatureModel.getJournal());
        setSObjectField(literature, CSRLiteratureFields.PUBLISH_YEAR.getName(), literatureModel.getYear());
        setSObjectField(literature, CSRLiteratureFields.PAGES.getName(), literatureModel.getPages());
        setSObjectField(literature, CSRLiteratureFields.RESEARCH_CLASSIFICATION_ID.getName(), researchClassId);
        setSObjectField(literature, CSRLiteratureFields.LITERATURE_TITLE.getName(), literatureModel.getTitle());
        setSObjectField(literature, CSRLiteratureFields.VOLUME.getName(), literatureModel.getVolume());
        WSC.create(literature, owner);
        return APIPageFactory.getAPIInsert();
    }

    @Override
    public IAPIInsert createEventForCase(String caseId, EventComponentModel eventModel) {
        AppUser owner = TestContext.getCurrentLocalization() == InterfaceLanguage.JAPANESE ? AppUser.CASE_PROCESSING_JAPAN_SUPERVISOR : AppUser.CASE_PROCESSING_SUPERVISOR;
        String recordTypeId = APIPageFactory.getRecordTypeQuery().getRecordTypeIdByRecordTypeName(CSRReactionFields.CSR_REACTION_SOBJECT_NAME, UIStrings.CSR, owner);

        SObject event = new SObject(CSRReactionFields.CSR_REACTION_SOBJECT_NAME);
        event.setSObjectField(CSRReactionFields.CSR.getName(), caseId);
        event.setSObjectField(CSRReactionFields.RECORD_TYPE_ID.getName(), recordTypeId);
        event.setSObjectField(CSRReactionFields.CODING_METHOD.getName(), CodingMethod.MANUAL.getText());
        event.setSObjectField(CSRReactionFields.CODING_STATUS.getName(), CodingStatus.CODED.name());
        event.setSObjectField(CSRReactionFields.MEDDRA_REF_ID.getName(), eventModel.getMedDraRefId());
        event.setSObjectField(CSRReactionFields.REPORTED_TERM_TRANSLATED_EN.getName(), eventModel.getEventAsReported());
        event.setSObjectField(CSRReactionFields.HOSPITALIZATION.getName(), eventModel.getHospitalization());
        event.setSObjectField(CSRReactionFields.LIFE_THREATENING.getName(), eventModel.getLifeThreatening());
        event.setSObjectField(CSRReactionFields.MEDICALLY_SIGNIFICANT.getName(), eventModel.getMedicallySignificant());
        event.setSObjectField(CSRReactionFields.OUTCOME_ID.getName(), eventModel.getOutcome().getValueKey());
        event.setSObjectField(CSRReactionFields.DEATH.getName(), eventModel.getDeath());

        String eventId = WSC.create(event, owner)[0].getId();
        TestContext.setEventId(eventId);
        APIPageFactory.getRestAPIUpdateQuery()
                .updateEventStartEndDate(eventId, DateUtil.convertLocalDateTimeToStringFullDateTime(eventModel.getStartDateDate(), true), DateUtil.convertLocalDateTimeToStringFullDateTime(eventModel.getEndDateDate(), true));

        return APIPageFactory.getAPIInsert();
    }

    @Override
    public IAPIInsert createPatientCauseOfDeathForPatient(String caseId, String patientId, PatientCauseOfDeathComponentModel patientCauseOfDeathModel) {
        AppUser owner = TestContext.getCurrentLocalization() == InterfaceLanguage.JAPANESE ? AppUser.CASE_PROCESSING_JAPAN_SUPERVISOR : AppUser.CASE_PROCESSING_SUPERVISOR;
        String recordTypeId = APIPageFactory.getRecordTypeQuery().getRecordTypeIdByRecordTypeName(CSRPatientCauseOfDeathFields.CSR_PATIENT_CAUSE_OF_DEATH_SOBJECT_NAME, UIStrings.CSR, owner);
        String caseNumber = APIPageFactory.getCaseQuery().getCaseNumberByCSRId(caseId, owner);

        SObject patientCauseOfDeath = new SObject(CSRPatientCauseOfDeathFields.CSR_PATIENT_CAUSE_OF_DEATH_SOBJECT_NAME);
        patientCauseOfDeath.setSObjectField(CSRPatientCauseOfDeathFields.PATIENT_ID.getName(), patientId);
        patientCauseOfDeath.setSObjectField(CSRPatientCauseOfDeathFields.CASE_NUMBER.getName(), caseNumber);
        patientCauseOfDeath.setSObjectField(CSRPatientCauseOfDeathFields.EVALUATION_TYPE.getName(), patientCauseOfDeathModel.getCauseOfDeathAutopsyResult());
        patientCauseOfDeath.setSObjectField(CSRPatientCauseOfDeathFields.RECORD_TYPE_ID.getName(), recordTypeId);
        patientCauseOfDeath.setSObjectField(CSRPatientCauseOfDeathFields.CODING_METHOD.getName(), CodingMethod.MANUAL.getText());
        patientCauseOfDeath.setSObjectField(CSRPatientCauseOfDeathFields.CODING_STATUS.getName(), CodingStatus.CODED.name());
        patientCauseOfDeath.setSObjectField(CSRPatientCauseOfDeathFields.MEDDRA_REF_ID.getName(), patientCauseOfDeathModel.getMedDraRefId());
        patientCauseOfDeath.setSObjectField(CSRPatientCauseOfDeathFields.CAUSE_TEXT_EN.getName(), patientCauseOfDeathModel.getCauseTextEn());

        WSC.create(patientCauseOfDeath, owner)[0].getId();
        return APIPageFactory.getAPIInsert();
    }

    @Override
    public IAPIInsert createEventHospitalizationForEvent(String caseId, String eventId, EventHospitalizationComponentModel eventHospitalizationModel) {
        AppUser owner = TestContext.getCurrentLocalization() == InterfaceLanguage.JAPANESE ? AppUser.CASE_PROCESSING_JAPAN_SUPERVISOR : AppUser.CASE_PROCESSING_SUPERVISOR;
        String recordTypeId = APIPageFactory.getRecordTypeQuery().getRecordTypeIdByRecordTypeName(CSRReactionHospitalizationFields.CSR_REACTION_HOSPITALIZATION_SOBJECT_NAME, UIStrings.CSR, owner);
        String caseNumber = APIPageFactory.getCaseQuery().getCaseNumberByCSRId(caseId, owner);

        SObject reactionHospitalization = new SObject(CSRReactionHospitalizationFields.CSR_REACTION_HOSPITALIZATION_SOBJECT_NAME);
        reactionHospitalization.setSObjectField(CSRPatientCauseOfDeathFields.RECORD_TYPE_ID.getName(), recordTypeId);
        reactionHospitalization.setSObjectField(CSRReactionHospitalizationFields.CASE_NUMBER.getName(), caseNumber);
        reactionHospitalization.setSObjectField(CSRReactionHospitalizationFields.REACTION_ID.getName(), eventId);
//        reactionHospitalization.setSObjectField(CSRReactionHospitalizationFields.START_DATE.getName(), eventHospitalizationModel.getStartDate());

        String reactionHospitalizationId = WSC.create(reactionHospitalization, owner)[0].getId();
        APIPageFactory.getRestAPIUpdateQuery()
                .updateEventHospitalizationStartEndDate(reactionHospitalizationId, DateUtil.convertLocalDateTimeToStringFullDateTime(eventHospitalizationModel.getStartDate(), true), DateUtil.convertLocalDateTimeToStringFullDateTime(eventHospitalizationModel.getEndDate(), true));

        return APIPageFactory.getAPIInsert();
    }

    @Override
    public IAPIInsert createEventTreatmentForEvent(String caseId, String eventId, String productId) {
        AppUser owner = TestContext.getCurrentLocalization() == InterfaceLanguage.JAPANESE ? AppUser.CASE_PROCESSING_JAPAN_SUPERVISOR : AppUser.CASE_PROCESSING_SUPERVISOR;
        String recordTypeId = APIPageFactory.getRecordTypeQuery().getRecordTypeIdByRecordTypeName(CSRReactionTreatmentFields.CSR_REACTION_TREATMENT_SOBJECT_NAME, UIStrings.CSR, owner);
        String caseNumber = APIPageFactory.getCaseQuery().getCaseNumberByCSRId(caseId, owner);

        SObject eventTreatment = new SObject(CSRReactionTreatmentFields.CSR_REACTION_TREATMENT_SOBJECT_NAME);
        setSObjectField(eventTreatment, CSRReactionTreatmentFields.CASE_NUMBER.getName(), caseNumber);
        setSObjectField(eventTreatment, CSRReactionTreatmentFields.REACTION_ID.getName(), eventId);
        setSObjectField(eventTreatment, CSRReactionTreatmentFields.PRODUCT_ID.getName(), productId);
        setSObjectField(eventTreatment, CSRReactionTreatmentFields.RECORD_TYPE_ID.getName(), recordTypeId);
        WSC.create(eventTreatment, owner);
        return APIPageFactory.getAPIInsert();
    }

    @Override
    public IAPIInsert createProductForCase(String caseId, ProductComponentModel prodModel) {
        String productId = createProductForCasePrivate(caseId, prodModel);
        TestContext.setProductId(productId);
        return APIPageFactory.getAPIInsert();
    }

    @Override
    public IAPIInsert createProductSecondaryForCase(String caseId, ProductComponentModel prodModel) {
        String productId = createProductForCasePrivate(caseId, prodModel);
        TestContext.setProductSecondaryId(productId);
        return APIPageFactory.getAPIInsert();
    }

    private String createProductForCasePrivate(String caseId, ProductComponentModel prodModel) {

        AppUser owner = TestContext.getCurrentLocalization() == InterfaceLanguage.JAPANESE ? AppUser.CASE_PROCESSING_JAPAN_SUPERVISOR : AppUser.CASE_PROCESSING_SUPERVISOR;
        String recordTypeId = APIPageFactory.getRecordTypeQuery().getRecordTypeIdByRecordTypeName(ProductFields.PRODUCT_SOBJECT_NAME, UIStrings.CSR, owner);
        String caseNumber = APIPageFactory.getCaseQuery().getCaseNumberByCSRId(caseId, owner);
//        String strengthUnitId = prodModel.getConcentrationUnit() != null ? APIPageFactory.getRefStrengthUnitQuery().getIdByUnitEn(prodModel.getConcentrationUnit(), owner) : null;
        String drugAuthorizationCountryId = prodModel.getDrugAuthorizationCountry() != null ? APIPageFactory.getRefCountryQuery().getCountryIdByCountryName(prodModel.getDrugAuthorizationCountry(), owner) : null;
        String countryWhereDrugWasObtainedId = prodModel.getCountryWhereDrugWasObtained() != null ? APIPageFactory.getRefCountryQuery().getCountryIdByCountryName(prodModel.getCountryWhereDrugWasObtained(), owner) : null;
        String formulationId = prodModel.getFormulation() != null ? APIPageFactory.getRefFormulationQuery().getIdByFormulationEn(prodModel.getFormulation(), owner) : null;
        String licenseCodeTypeId = prodModel.getLicenseNumberType() != null ? APIPageFactory.getRefLicenseCodeTypeQuery().getIdByLicenseCodeTypeEn(prodModel.getLicenseNumberType(), owner) : null;
//        String licenseTypeId = prodModel.getLicenseType() != null ? APIPageFactory.getRefLicenseTypeQuery().getIdByLicenseTypeEn(prodModel.getLicenseType(), owner) : null;
        String manufacturerId = prodModel.getManufacturer() != null ? APIPageFactory.getRefCompanyQuery().getIdByCompanyNameEn(prodModel.getManufacturer(), owner) : null;

        SObject product = new SObject(ProductFields.PRODUCT_SOBJECT_NAME);
        setSObjectField(product, ProductFields.MARKET_AUTHORIZATION_HOLDER.getName(), prodModel.getMarketAuthorizationHolder());
        setSObjectField(product, ProductFields.CASE_NUMBER.getName(), caseNumber);
        setSObjectField(product, ProductFields.CODING_METHOD.getName(), CodingMethod.MANUAL.getText());
        setSObjectField(product, ProductFields.CODING_STATUS.getName(), CodingStatus.CODED.name());
        setSObjectField(product, ProductFields.COMPANY_DRUG_CODE.getName(), prodModel.getCompanyDrugCode());
//        setSObjectField(product, ProductFields.CONCENTRATION_UNIT_ID.getName(), strengthUnitId);
        setSObjectField(product, ProductFields.CONCENTRATION.getName(), prodModel.getConcentration());
        setSObjectField(product, ProductFields.CONTINUING.getName(), false);
        setSObjectField(product, ProductFields.DRUG_AUTHORIZATION_COUNTRY_ID.getName(), drugAuthorizationCountryId);
        setSObjectField(product, ProductFields.COUNTRY_WHERE_DRUG_WAS_OBTAINED_ID.getName(), countryWhereDrugWasObtainedId);
        setSObjectField(product, ProductFields.CASE_ID.getName(), caseId);
        setSObjectField(product, ProductFields.DICTIONARY_NAME.getName(), prodModel.getDictionaryName());
        setSObjectField(product, ProductFields.DRUG_TYPE.getName(), prodModel.getDrugType());
        setSObjectField(product, ProductFields.FIRST_DOSE.getName(), prodModel.getFirstDoseDateTime() != null ? DateUtil.convertLocalDateTimeToStringFullDateTime(prodModel.getFirstDoseDateTime(), true) : null);
        setSObjectField(product, ProductFields.FORMULATION_ID.getName(), formulationId);
        setSObjectField(product, ProductFields.GENERIC_NAME_EN.getName(), prodModel.getGenericName());
        setSObjectField(product, ProductFields.IS_CODED.getName(), true);
        setSObjectField(product, ProductFields.LAST_DOSE.getName(), prodModel.getLastDoseDateTime() != null ? DateUtil.convertLocalDateTimeToStringFullDateTime(prodModel.getLastDoseDateTime(), true) : null);
        setSObjectField(product, ProductFields.LICENSE_COUNTRY_EN.getName(), prodModel.getLicenseCountry());
        setSObjectField(product, ProductFields.LICENSE_NAME.getName(), prodModel.getLicenseName());
        setSObjectField(product, ProductFields.LICENSE_NUMBER_TYPE.getName(), licenseCodeTypeId);
        setSObjectField(product, ProductFields.LICENSE_NUMBER.getName(), prodModel.getLicenseNumber());
//        setSObjectField(product, ProductFields.LICENSE_TYPE_ID.getName(), licenseTypeId);
        setSObjectField(product, ProductFields.MANUFACTURER_ID.getName(), manufacturerId);
        setSObjectField(product, ProductFields.PRODUCT_CATEGORY.getName(), prodModel.getProductCategory());
        setSObjectField(product, ProductFields.PRODUCT_IDENTIFIER_V1.getName(), prodModel.getProductIdentifier().getCode());
        setSObjectField(product, ProductFields.PRODUCT_INDICATOR.getName(), prodModel.getProductIndicator().getLabelLocalized());
        setSObjectField(product, ProductFields.PRODUCT_NAME_AS_REPORTED_EN.getName(), prodModel.getProductNameAsReported());
        setSObjectField(product, ProductFields.PRODUCT_NAME_EN.getName(), prodModel.getProductName());
        setSObjectField(product, ProductFields.RECORD_TYPE_ID.getName(), recordTypeId);

        return WSC.create(product, owner)[0].getId();
    }

    @Override
    public IAPIInsert createPatientMedicalHistoryForPatient(String caseId, String patientId, PatientMedicalHistoryComponentModel patientMedicalHistoryModel) {

        AppUser owner = TestContext.getCurrentLocalization() == InterfaceLanguage.JAPANESE ? AppUser.CASE_PROCESSING_JAPAN_SUPERVISOR : AppUser.CASE_PROCESSING_SUPERVISOR;
        String recordTypeId = APIPageFactory.getRecordTypeQuery().getRecordTypeIdByRecordTypeName(CSRPatientMedHistFields.CSR_PATIENT_MED_HISTORY_SOBJECT_NAME, UIStrings.CSR, owner);
        String caseNumber = APIPageFactory.getCaseQuery().getCaseNumberByCSRId(caseId, owner);
        String conditionTypeId = APIPageFactory.getRefMedHistoryCondTypeQuery().getIdByConditionTypeEn(patientMedicalHistoryModel.getConditionType(), owner);
        SObject patientMedicalHistory = new SObject(CSRPatientMedHistFields.CSR_PATIENT_MED_HISTORY_SOBJECT_NAME);
        setSObjectField(patientMedicalHistory, CSRPatientMedHistFields.CASE_NUMBER.getName(), caseNumber);
        setSObjectField(patientMedicalHistory, CSRPatientMedHistFields.CODING_METHOD.getName(), CodingMethod.MANUAL.getText());
        setSObjectField(patientMedicalHistory, CSRPatientMedHistFields.CODING_STATUS.getName(), CodingStatus.CODED.name());
        setSObjectField(patientMedicalHistory, CSRPatientMedHistFields.CONDITION_TYPE_ID.getName(), conditionTypeId);
        setSObjectField(patientMedicalHistory, CSRPatientMedHistFields.CONTINUING.getName(), patientMedicalHistoryModel.getContinuing());
        setSObjectField(patientMedicalHistory, CSRPatientMedHistFields.ITEM_REPORTED_EN.getName(), patientMedicalHistoryModel.getItemReportedEn());
        setSObjectField(patientMedicalHistory, CSRPatientMedHistFields.MEDDRA_REF_ID.getName(), patientMedicalHistoryModel.getMedDRARefId());
        setSObjectField(patientMedicalHistory, CSRPatientMedHistFields.PATIENT_ID.getName(), patientId);
        setSObjectField(patientMedicalHistory, CSRPatientMedHistFields.START_DATE.getName(), DateUtil.convertLocalDateToStringFullDate(patientMedicalHistoryModel.getStartDate()));
        setSObjectField(patientMedicalHistory, CSRPatientMedHistFields.END_DATE.getName(), DateUtil.convertLocalDateToStringFullDate(patientMedicalHistoryModel.getEndDate()));
        setSObjectField(patientMedicalHistory, CSRPatientMedHistFields.RECORD_TYPE_ID.getName(), recordTypeId);

        WSC.create(patientMedicalHistory, owner)[0].getId();
        return APIPageFactory.getAPIInsert();
    }

    @Override
    public IAPIInsert createPatientProductHistoryForPatient(String caseId, String patientId, PatientProductHistoryComponentModel patientProductHistoryModel) {
        AppUser owner = TestContext.getCurrentLocalization() == InterfaceLanguage.JAPANESE ? AppUser.CASE_PROCESSING_JAPAN_SUPERVISOR : AppUser.CASE_PROCESSING_SUPERVISOR;
        String recordTypeId = APIPageFactory.getRecordTypeQuery().getRecordTypeIdByRecordTypeName(CSRPatientDrugHistFields.CSR_PATIENT_DRUG_HISTORY_SOBJECT_NAME, UIStrings.CSR, owner);
        String caseNumber = APIPageFactory.getCaseQuery().getCaseNumberByCSRId(caseId, owner);

        SObject patientProductHistory = new SObject(CSRPatientDrugHistFields.CSR_PATIENT_DRUG_HISTORY_SOBJECT_NAME);
        setSObjectField(patientProductHistory, CSRPatientDrugHistFields.CASE_NUMBER.getName(), caseNumber);
        setSObjectField(patientProductHistory, CSRPatientDrugHistFields.START_DATE.getName(), DateUtil.convertLocalDateToStringFullDate(patientProductHistoryModel.getStartDate()));
        setSObjectField(patientProductHistory, CSRPatientDrugHistFields.END_DATE.getName(), DateUtil.convertLocalDateToStringFullDate(patientProductHistoryModel.getEndDate()));
        setSObjectField(patientProductHistory, CSRPatientDrugHistFields.GENERIC_NAME_EN.getName(), patientProductHistoryModel.getGenericNameEn());
        setSObjectField(patientProductHistory, CSRPatientDrugHistFields.INDICATION_AS_REPORTED_EN.getName(), patientProductHistoryModel.getIndicationAsReportedEn());
        setSObjectField(patientProductHistory, CSRPatientDrugHistFields.INDICATION_CODING_METHOD.getName(), CodingMethod.MANUAL.getText());
        setSObjectField(patientProductHistory, CSRPatientDrugHistFields.INDICATION_CODING_STATUS.getName(), CodingStatus.CODED.name());
        setSObjectField(patientProductHistory, CSRPatientDrugHistFields.MEDDRA_REF_ID.getName(), patientProductHistoryModel.getEventMedDRARefId());
        setSObjectField(patientProductHistory, CSRPatientDrugHistFields.PATIENT_ID.getName(), patientId);
        setSObjectField(patientProductHistory, CSRPatientDrugHistFields.MEDICINAL_PRODUCT_ID.getName(), patientProductHistoryModel.getMedicinalProductId());
        setSObjectField(patientProductHistory, CSRPatientDrugHistFields.PRODUCT_CODING_METHOD.getName(), CodingMethod.MANUAL.getText());
        setSObjectField(patientProductHistory, CSRPatientDrugHistFields.PRODUCT_CODING_STATUS.getName(), CodingStatus.CODED.name());
        setSObjectField(patientProductHistory, CSRPatientDrugHistFields.PRODUCT_DICTIONARY_NAME.getName(), patientProductHistoryModel.getProductDictionary());
        setSObjectField(patientProductHistory, CSRPatientDrugHistFields.PRODUCT_NAME_AS_REPORTED_EN.getName(), patientProductHistoryModel.getProductNameAsReportedEn());
        setSObjectField(patientProductHistory, CSRPatientDrugHistFields.PRODUCT_NAME_EN.getName(), patientProductHistoryModel.getProductNameEn());
        setSObjectField(patientProductHistory, CSRPatientDrugHistFields.RECORD_TYPE_ID.getName(), recordTypeId);

        WSC.create(patientProductHistory, owner)[0].getId();
        return APIPageFactory.getAPIInsert();
    }

    @Override
    public IAPIInsert createPatientLabTestForPatient(String caseId, String patientId, PatientLabTestComponentModel patientLabTestModel) {
        AppUser owner = TestContext.getCurrentLocalization() == InterfaceLanguage.JAPANESE ? AppUser.CASE_PROCESSING_JAPAN_SUPERVISOR : AppUser.CASE_PROCESSING_SUPERVISOR;
        String recordTypeId = APIPageFactory.getRecordTypeQuery().getRecordTypeIdByRecordTypeName(CSRPatientLabTestFields.CSR_PATIENT_LAB_TEST_SOBJECT_NAME, UIStrings.CSR, owner);
        String caseNumber = APIPageFactory.getCaseQuery().getCaseNumberByCSRId(caseId, owner);
        String assessmentId = APIPageFactory.getRefAssessmentQuery().getIdByAssessmentNameEn(patientLabTestModel.getEvaluation(), owner);
        String labTestUnitId = APIPageFactory.getRefLabTestUnitQuery().getIdByLabTestUnitEn(patientLabTestModel.getResultUnit(), owner);

        SObject patientLabTest = new SObject(CSRPatientLabTestFields.CSR_PATIENT_LAB_TEST_SOBJECT_NAME);
        setSObjectField(patientLabTest, CSRPatientLabTestFields.ASSESSMENT_ID.getName(), assessmentId);
        setSObjectField(patientLabTest, CSRPatientLabTestFields.CASE_NUMBER.getName(), caseNumber);
        setSObjectField(patientLabTest, CSRPatientLabTestFields.CODING_METHOD.getName(), CodingMethod.MANUAL.getText());
        setSObjectField(patientLabTest, CSRPatientLabTestFields.CODING_STATUS.getName(), CodingStatus.CODED.name());
        setSObjectField(patientLabTest, CSRPatientLabTestFields.MEDDRA_REF_ID.getName(), patientLabTestModel.getMedDRARefId());
        setSObjectField(patientLabTest, CSRPatientLabTestFields.NORMAL_HIGH.getName(), patientLabTestModel.getNormalRangeHigh());
        setSObjectField(patientLabTest, CSRPatientLabTestFields.NORMAL_LOW.getName(), patientLabTestModel.getNormalRangeLow());
        setSObjectField(patientLabTest, CSRPatientLabTestFields.NOTES_EN.getName(), patientLabTestModel.getNotes());
        setSObjectField(patientLabTest, CSRPatientLabTestFields.PATIENT_ID.getName(), patientId);
        setSObjectField(patientLabTest, CSRPatientLabTestFields.RESULT_UNIT_ID.getName(), labTestUnitId);
        setSObjectField(patientLabTest, CSRPatientLabTestFields.RESULT.getName(), patientLabTestModel.getResult());
        setSObjectField(patientLabTest, CSRPatientLabTestFields.TEST_DATE.getName(), DateUtil.convertLocalDateToStringFullDate(patientLabTestModel.getLabTestDateLocalDate()));
        setSObjectField(patientLabTest, CSRPatientLabTestFields.TEST_NAME_EN.getName(), patientLabTestModel.getTestName());
        setSObjectField(patientLabTest, CSRPatientLabTestFields.RECORD_TYPE_ID.getName(), recordTypeId);

        WSC.create(patientLabTest, owner)[0].getId();
        return APIPageFactory.getAPIInsert();
    }

    @Override
    public IAPIInsert createReportForCase(String caseId, ReportModel reportModel) {
        AppUser owner = AppUser.SYSTEM_ADMIN_USER;
        SObject csrReport = new SObject(CSRReportFields.CSR_REPORT_SOBJECT_NAME);

        String formId = reportModel.getReportForm()!= null ? APIPageFactory.getRefReportFormQuery().getIdByFormNameEn(reportModel.getReportForm(), owner) : null;

        String destinationId = reportModel.getDestination()!=null ? APIPageFactory.getRefReportDestinationQuery().getIdByFormDestinationEn(reportModel.getDestination(), owner) : null;


        String licenseNumberTypeId = reportModel.getLicenseType()!=null ? APIPageFactory.getRefLicenseCodeTypeQuery().getIdByLicenseCodeTypeEn(reportModel.getLicenseType(),owner) : null;
        String languageId = APIPageFactory.getRefLanguageQuery().getIdByLanguageEn("English", owner);

        String sourceId = APIPageFactory.getRefPartyAssociationQuery().getSenderIdFromPartyAssociation(destinationId, reportModel.getReportForm(), owner );

        String productId = APIPageFactory.getProductQuery().getProductIdByCaseId(caseId, owner);
        String mrd = APIPageFactory.getCaseQuery().getMRDByCaseId(caseId, owner);

        setSObjectField(csrReport,CSRReportFields.CSR.getName(),caseId);
        setSObjectField(csrReport, CSRReportFields.CSR_VERSION_NUMBER.getName(),reportModel.getCaseVersion());
        setSObjectField(csrReport, CSRReportFields.INITIAL_FOLLOWUP.getName(), "I");
        setSObjectField(csrReport, CSRReportFields.INITIAL_FOLLOWUP_LABEL.getName(),"0");
        setSObjectField(csrReport, CSRReportFields.REPORT_SEQUENCE_NUMBER.getName(), "0");

        setSObjectField(csrReport, CSRReportFields.REPORT_FORM.getName(), formId);
        setSObjectField(csrReport, CSRReportFields.REPORT_TYPE.getName(), reportModel.getReportTypePicklist().getName());
        setSObjectField(csrReport, CSRReportFields.REPORT_NAME.getName(),
                reportModel.getDestination() + reportModel.getTimeline() + reportModel.getReportForm());

        setSObjectField(csrReport, CSRReportFields.DESTINATION.getName(), destinationId);
        setSObjectField(csrReport, CSRReportFields.LANGUAGE.getName(), languageId);
        setSObjectField(csrReport, CSRReportFields.PRODUCT_NAME.getName(), reportModel.getProduct());
        setSObjectField(csrReport, CSRReportFields.PRODUCT.getName(), productId);
        setSObjectField(csrReport, CSRReportFields.LICENSE_NAME.getName(), reportModel.getLicense());
        setSObjectField(csrReport, CSRReportFields.LICENSE_NUMBER.getName(), reportModel.getLicenseNumber());
        setSObjectField(csrReport, CSRReportFields.LICENSE_NUMBER_TYPE.getName(), licenseNumberTypeId);
        setSObjectField(csrReport, CSRReportFields.PROTECT_CONFIDENTIALITY.getName(), reportModel.getProtectConfidentiality());
        setSObjectField(csrReport, CSRReportFields.TIME_FRAME.getName(), reportModel.getTimeline());

        setSObjectField(csrReport, CSRReportFields.IS_DELETED.getName(), false);
        setSObjectField(csrReport, CSRReportFields.STATUS.getName(),reportModel.getReportStatusPicklist().getName());
        setSObjectField(csrReport, CSRReportFields.OUTPUT_TYPE.getName(), reportModel.getOutputTypePicklist().getName());
        setSObjectField(csrReport, CSRReportFields.SCHEDULING_METHOD.getName(), SchedulingMethodPicklist.MANUAL.getName());
        setSObjectField(csrReport, CSRReportFields.SOURCE.getName(), sourceId);
        setSObjectField(csrReport, CSRReportFields.BUSINESS_UNIT_CODE.getName(), reportModel.getBusinessUnit());
        setSObjectField(csrReport, CSRReportFields.CASE_BUSINESS_UNIT_CODE.getName(), reportModel.getBusinessUnit());

        setSObjectField(csrReport, CSRReportFields.MANUFACTURING_RECEIPT_DATE.getName(), DateUtil.localDateToCalendar(LocalDate.now().minusMonths(1)));
        setSObjectField(csrReport, CSRReportFields.DATE_DUE.getName(), DateUtil.localDateToCalendar(LocalDate.now().minusDays(1)));
        setSObjectField(csrReport, CSRReportFields.DATE_SCHEDULED.getName(), DateUtil.localDateToCalendar(LocalDate.now().minusDays(6)));

        WSC.create(csrReport, owner)[0].getId();
        return APIPageFactory.getAPIInsert();
    }

    private void setSObjectField(SObject sObject, String fieldName, Object value) {
        if (value != null) {
            sObject.setSObjectField(fieldName, value);
        }
    }

}

