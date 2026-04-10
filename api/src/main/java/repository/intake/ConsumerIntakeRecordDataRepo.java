package repository.intake;

import data.enums.AppUser;
import data.picklists.DocumentExtractionStatusCIIB;
import data.enums.caseintake.ItemStatus;
import data.enums.caseintake.UserType;
import data.models.IntakeStatusModel;
import data.models.sfobjects.IntakeInformationResponseModel;
import data.models.sfobjects.RecordModel;
import helpers.Environment;
import helpers.SOQLHelpers;
import org.aeonbits.owner.ConfigFactory;
import repository.RecordRepository;
import salesforce.SalesforceClient;
import salesforce.SalesforceController;

import java.util.List;


public class ConsumerIntakeRecordDataRepo {

    private final static Environment ENV = ConfigFactory.create(Environment.class);
    private final static String CI_NAMESPACE = ENV.getCINameSpace();
    private final static String CORE_NAMESPACE = ENV.getCoreNameSpace();


    public IntakeInformationResponseModel getIntake() {
        String intakeId = getIntakeId();
        String caseId = createCase(intakeId, getRecordType());
        createCSRVersion(caseId, getCSRVersionType());
        return getIntakeById(intakeId);
    }
    public IntakeInformationResponseModel getIntake(UserType user) {
        String intakeId = getIntakeId(user);
        String caseId = createCase(user, intakeId, getRecordType());
        createCSRVersion(user, caseId, getCSRVersionType());
        return getIntakeById(user, intakeId);
    }

    public IntakeInformationResponseModel getIntakeWithEventSection() {
        String intakeId = getIntakeId();
        String caseId = createCase(intakeId, getRecordType());
        createCSRVersion(caseId, getCSRVersionType());
        createCSREvent(caseId);
        return getIntakeById(intakeId);
    }

    public IntakeInformationResponseModel getIntakeWithSD() {
        String intakeId = getIntakeId();
        String caseId = createCase(intakeId, getRecordType());
        createCSRVersion(caseId, getCSRVersionType());
        createCSRDocument(caseId);
        createSourceDocument(intakeId);
        return getIntakeById(intakeId);
    }

    public void updateIntakeStatus(String intakeId, ItemStatus status) {
        SalesforceController.updateIntakeStatus(RecordRepository.getTemplateIntakeRepository().getUpdatedIntakeStatusApexCode(status, intakeId));
    }

    public IntakeInformationResponseModel getIntakeWithAllSections() {
        String intakeId = getIntakeId();
        String caseId = createCase(intakeId, getRecordType());
        createCSRVersion(caseId, getCSRVersionType());
        createCSRStudy(caseId);
        createCSRLiterature(caseId);
        createCSRReporter(caseId);
        createCSRPatient(caseId);
        createCSRParent(caseId);
        createCSRProduct(caseId);
        createCSRReaction(caseId);
        createCSRDocument(caseId);
        createSourceDocument(intakeId);
        return getIntakeById(intakeId);
    }

    public RecordModel getIntakeByInboxId(String inboxId) {
        return getIntakeByInboxId(inboxId, UserType.ADMIN);
    }

    public RecordModel getIntakeByInboxId(String inboxId, UserType userType) {
        String query = String.format("SELECT+Id,Name+FROM+%s__Intake__c+WHERE+%s__Inbox__c='%s'", CI_NAMESPACE, CI_NAMESPACE, inboxId);
        return SalesforceController.executeQuery(query, SalesforceClient.getClientForUser(userType)).getRecords().get(0);
    }

    public List<RecordModel> getIntakesByInboxId(String inboxId, UserType userType) {
        String query = String.format("SELECT+Id,Name+FROM+%s__Intake__c+WHERE+%s__Inbox__c='%s'", CI_NAMESPACE, CI_NAMESPACE, inboxId);
        return SalesforceController.executeQuery(query, SalesforceClient.getClientForUser(userType)).getRecords();
    }

    private String getIntakeId() {
        return SalesforceController.createIntakeItem(RecordRepository
                        .getTemplateIntakeRepository()
                        .getIntakeObjectMap())
                .getId();
    }
    private String getIntakeId(UserType user) {
        return SalesforceController.createIntakeItem(user,RecordRepository
                        .getTemplateIntakeRepository()
                        .getIntakeObjectMap())
                .getId();
    }

    public String createCase(String intakeId, String recordTypeId) {
        return SalesforceController.createCase(RecordRepository
                        .getTemplateIntakeRepository()
                        .getCaseObjectMap(intakeId, recordTypeId))
                .getId();
    }
    public String createCase(UserType user, String intakeId, String recordTypeId) {
        return SalesforceController.createCase(user, RecordRepository
                        .getTemplateIntakeRepository()
                        .getCaseObjectMap(intakeId, recordTypeId))
                .getId();
    }

    public IntakeInformationResponseModel getCPCase() {
        String caseId = SalesforceController.createCPCase(RecordRepository
                        .getTemplateIntakeRepository()
                        .getCaseCPMap(getCaseType()))
                .getId();
        createCSRVersion(caseId, getCSRVersionType());
        createCSRPatient(caseId);
        return getCaseById(caseId);
    }


    private IntakeInformationResponseModel getIntakeById(String intakeId) {
        return SalesforceController.getIntakeById(intakeId);
    }
    private IntakeInformationResponseModel getIntakeById(UserType user, String intakeId) {
        return SalesforceController.getIntakeById(user, intakeId);
    }

    private IntakeInformationResponseModel getCaseById(String caseId) {
        return SalesforceController.getCaseById(caseId);
    }

    public String getRecordType() {
        return SalesforceController.executeQuery("SELECT+Id+from+RecordType+WHERE+SobjectType='Case'+AND+DeveloperName='INTAKE'")
                .getRecords()
                .get(0)
                .getId();
    }

    public String getCSRVersionType() {
        return SalesforceController.executeQuery(String.format("SELECT+Id+from+RecordType+WHERE+SobjectType='%s__CSR_Version__c'+AND+DeveloperName='INTAKE'", CORE_NAMESPACE))
                .getRecords()
                .get(0)
                .getId();
    }

    public String getCaseType() {
        return SalesforceController.executeQuery("SELECT+Id+from+RecordType+WHERE+SobjectType='Case'+AND+DeveloperName='CSR'")
                .getRecords()
                .get(0)
                .getId();
    }

    private void createCSRVersion(String caseId, String recordTypeId) {
        SalesforceController.createCsrVersion(RecordRepository
                    .getTemplateIntakeRepository()
                    .getCSRVersionObjectModel(caseId, recordTypeId));
    }
    private void createCSRVersion(UserType user, String caseId, String recordTypeId) {
        SalesforceController.createCsrVersion(user,RecordRepository
                .getTemplateIntakeRepository()
                .getCSRVersionObjectModel(caseId, recordTypeId));
    }

    public void updateCommentsNarrativeSection(String caseId, String value) {
        String objectId = SOQLHelpers.getCommentsNarrativeIdByCaseId(caseId);
        SalesforceController.updateCommentsNarrativeSection(RecordRepository
                .getTemplateIntakeRepository()
                .getCommentsNarrativeObjectModel(objectId, value), objectId);
    }

    public void updatePatientFirstName(String intakeId, String value) {
        String objectId = SOQLHelpers.getPatientIdByIntakeId(intakeId);
        SalesforceController.updatePatientSection(RecordRepository
                .getTemplateIntakeRepository()
                .getPatientFirstNameObjectModel(objectId, value), objectId);
    }

    public void updateSDStatus(String intakeId, DocumentExtractionStatusCIIB value) {
        String objectId = SOQLHelpers.getDocumentByIntakeID(intakeId);
        SalesforceController.updateSourceDocumentSection(RecordRepository
                .getTemplateIntakeRepository()
                .getSDObjectModel(value), objectId);
    }



    public void createCSRStudy(String caseId) {
        SalesforceController.createCSRStudy(RecordRepository
                .getTemplateIntakeRepository()
                .getCSRStudyObjectMap(caseId));
    }

    private void createCSRLiterature(String caseId) {
        SalesforceController.createCSRLiterature(RecordRepository
                .getTemplateIntakeRepository()
                .getCSRLiteratureObjectMap(caseId));
    }

    private void createCSRReporter(String caseId) {
        SalesforceController.createCSRReporter(RecordRepository
                .getTemplateIntakeRepository()
                .getBaseCSRObjectMap(caseId));
    }

    private void createCSRPatient(String caseId) {
        SalesforceController.createCSRPatient(RecordRepository
                .getTemplateIntakeRepository()
                .getBaseCSRObjectMap(caseId));
    }

    private void createCSRParent(String caseId) {
        SalesforceController.createCSRParent(RecordRepository
                .getTemplateIntakeRepository()
                .getBaseCSRObjectMap(caseId));
    }

    private void createCSRProduct(String caseId) {
        SalesforceController.createCSRProduct(RecordRepository
                .getTemplateIntakeRepository()
                .getBaseCSRObjectMap(caseId));
    }

    private void createCSRReaction(String caseId) {
        SalesforceController.createCSRReaction(RecordRepository
                .getTemplateIntakeRepository()
                .getBaseCSRObjectMap(caseId));
    }

    private void createCSRDocument(String caseId) {
        SalesforceController.createCSRDocument(RecordRepository
                .getTemplateIntakeRepository()
                .getCSRDocumentObjectMap(caseId));
    }

    private void createSourceDocument(String intakeId) {
        SalesforceController.createSourceDocument(RecordRepository
                .getTemplateIntakeRepository()
                .getSourceDocumentObjectMap(intakeId));
    }

    public void createCSREvent(String caseId) {
        SalesforceController.createCSRReaction(RecordRepository
                .getTemplateIntakeRepository()
                .getCSREventObjectMap(caseId));
    }

    public void createCSRNarrativeComments(String intakeId) {
        String caseId = SOQLHelpers.getCaseIdByIntakeId(intakeId);
        SalesforceController.createNarrativeComment(RecordRepository
                .getTemplateIntakeRepository()
                .getBaseCSRObjectMap(caseId));
    }

    public void updateIntakeStatus(IntakeStatusModel statusModel) {
        SalesforceController.updateIntakeStatus(RecordRepository
                .getTemplateIntakeRepository().getIntakeStatusModel(statusModel));
    }

    public void updateIntakeOwner(AppUser user, String intakeId) {
        SalesforceController.updateIntakeOwner(RecordRepository
                .getTemplateIntakeRepository().getIntakeOwnerModel(user), intakeId);
    }


}
