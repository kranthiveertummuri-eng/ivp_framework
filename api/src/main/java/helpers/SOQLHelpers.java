package helpers;

import data.dto.SDDto;
import data.models.caseintake.*;
import data.picklists.DocumentExtractionStatusCIIB;
import data.enums.caseintake.UserType;
import data.enums.caseprocessing.ArchiveCPJustification;
import data.enums.caseprocessing.CaseStage;
import data.models.sfobjects.RecordModel;
import lombok.extern.java.Log;
import org.aeonbits.owner.ConfigFactory;
import org.awaitility.Awaitility;
import org.awaitility.Duration;
import org.hamcrest.Matchers;
import repository.intake.ConsumerIntakeRecordDataRepo;
import salesforce.SalesforceClient;
import salesforce.SalesforceController;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Objects;
import java.util.Random;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

import static java.util.concurrent.TimeUnit.SECONDS;
import static org.awaitility.Awaitility.await;
import static org.hamcrest.Matchers.notNullValue;

@Log
public class SOQLHelpers {

    private final static Environment ENV = ConfigFactory.create(Environment.class);
    private final static String CI_NAMESPACE = ENV.getCINameSpace();
    private final static String CORE_NAMESPACE = ENV.getCoreNameSpace();
    private final static DateTimeFormatter DEFAULT_DATETIME_FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ss.SSSZ");

    public static InboxComponentModel getInboxById(String inboxId, UserType userType) {
        RecordModel recordModel = SalesforceController.executeQuery(String.format("SELECT+Id,Name,CreatedDate,LastModifiedDate+FROM+%s__Inbox__c+WHERE+Id='%s'", CI_NAMESPACE, inboxId), SalesforceClient.getClientForUser(userType))
                .getRecords()
                .get(0);

        return InboxComponentModel.builder()
                .id(recordModel.getId())
                .inboxItem(recordModel.getName())
                .createdDate(LocalDateTime.parse(recordModel.getCreatedDate(), DEFAULT_DATETIME_FORMATTER))
                .lastModifiedDate(LocalDateTime.parse(recordModel.getLastModifiedDate(), DEFAULT_DATETIME_FORMATTER))
                .build();
    }

    public static String getCaseIdByIntakeId(String intakeId) {
        return getCaseIdByIntakeId(intakeId, UserType.ADMIN);
    }

    public static String getCaseIdByIntakeId(String intakeId, UserType userType) {
        return SalesforceController.executeQuery(String.format("SELECT+Id+FROM+Case+WHERE+%s__Intake__c ='%s'", CI_NAMESPACE, intakeId), SalesforceClient.getClientForUser(userType))
                .getRecords()
                .get(0)
                .getId();
    }

    public static String getCaseNarrativeTextFromIntakeByInboxId(String inboxId) {
        String intakeId = getIntakeIdByInboxId(inboxId);
        String caseId = getCaseIdByIntakeId(intakeId);
        return SalesforceController.executeQuery(String.format("SELECT+%s__Narrative_Text_EN__c+FROM+%s__CSR_Assessment__c+WHERE+%s__CSR__c='%s'", CORE_NAMESPACE, CORE_NAMESPACE, CORE_NAMESPACE, caseId))
                .getRecords()
                .get(0)
                .getNarrativeText();
    }

    public static InboxComponentModel getCaseModelByIntakeId(String intakeId) {
        return getCaseModelByIntakeId(intakeId, UserType.ADMIN);
    }

    public static InboxComponentModel getCaseModelByIntakeId(String intakeId, UserType apiUser) {
        String caseId = getNewCaseIdByIntakeId(intakeId, apiUser);
        RecordModel recordModel = SalesforceController.executeQuery(String.format("SELECT+Id,CaseNumber,%s__CSR_Number__c+FROM+Case+WHERE+Id='%s'+ORDER+BY+CreatedDate+DESC", CORE_NAMESPACE, caseId), SalesforceClient.getClientForUser(apiUser))
                .getRecords()
                .get(0);
        log.info(recordModel.toString());
        return InboxComponentModel.builder()
                .id(recordModel.getId())
                .caseItem(recordModel.getCaseNumber())
                .caseNumber(recordModel.getCsrCaseNumber())
                .build();
    }

    public static InboxComponentModel getCaseModelByCaseNumber(String caseNumber, UserType apiUser) {
        RecordModel recordModel = SalesforceController.executeQuery(String.format("SELECT+Id,CaseNumber,%s__CSR_Number__c+FROM+Case+WHERE+%s__CSR_Number__c='%s'+ORDER+BY+CreatedDate+DESC", CORE_NAMESPACE, CORE_NAMESPACE, caseNumber), SalesforceClient.getClientForUser(apiUser))
                .getRecords()
                .get(0);
        log.info(recordModel.toString());
        return InboxComponentModel.builder()
                .id(recordModel.getId())
                .caseItem(recordModel.getCaseNumber())
                .caseNumber(recordModel.getCsrCaseNumber())
                .build();
    }

    public static InboxComponentModel getArchivedCaseByJustification(ArchiveCPJustification justification) {
        RecordModel recordModel = SalesforceController.executeQuery(String.format("SELECT+Id,CaseNumber,%s__CSR_Number__c+From+Case+WHERE+%s__Archived__c=true+AND+%s__Archive_Justification__c='%s'", CORE_NAMESPACE, CORE_NAMESPACE, CORE_NAMESPACE, justification.getName()))
                .getRecords()
                .get(0);
        return InboxComponentModel.builder()
                .id(recordModel.getId())
                .caseItem(recordModel.getCaseNumber())
                .caseNumber(recordModel.getCsrCaseNumber())
                .build();
    }

    public static InboxComponentModel getClosedCase() {
        return getClosedCase(0);
    }

    public static InboxComponentModel getClosedCase(int number) {
        RecordModel recordModel = SalesforceController.executeQuery(String.format("SELECT+Id,CaseNumber,%s__CSR_Number__c+FROM+Case+WHERE+Status='CASE_CLOSED'+AND+%s__Archived__c=false order by %s__CSR_Number__c desc", CORE_NAMESPACE, CORE_NAMESPACE, CORE_NAMESPACE))
                .getRecords()
                .get(number);
        return InboxComponentModel.builder()
                .id(recordModel.getId())
                .caseItem(recordModel.getCaseNumber())
                .caseNumber(recordModel.getCsrCaseNumber())
                .build();
    }

    public static InboxComponentModel getReviewCase() {
        RecordModel recordModel = SalesforceController.executeQuery(String.format("SELECT+Id,CaseNumber,%s__CSR_Number__c+FROM+Case+WHERE+Status='Review'+AND+%s__Archived__c=false", CORE_NAMESPACE, CORE_NAMESPACE))
                .getRecords()
                .get(0);
        return InboxComponentModel.builder()
                .id(recordModel.getId())
                .caseItem(recordModel.getCaseNumber())
                .caseNumber(recordModel.getCsrCaseNumber())
                .build();
    }

    public static InboxComponentModel getCaseByStatusWithStudy(CaseStage stage) {
        return getCaseByStatusWithStudy(stage, UserType.ADMIN);
    }

    public static InboxComponentModel getCaseByStatusWithStudy(CaseStage stage, UserType userType) {
        RecordModel recordModel = SalesforceController.executeQuery(String.format("SELECT+Id,CaseNumber,%s__CSR_Number__c+FROM+Case+WHERE+Status='%s'+AND+Id+IN(SELECT+%s__CSR__c+FROM+%s__CSR_Study__c)+ORDER+BY+CreatedDate+DESC", CORE_NAMESPACE, stage.getApiName(), CORE_NAMESPACE, CORE_NAMESPACE), SalesforceClient.getClientForUser(userType))
                .getRecords()
                .get(0);
        InboxComponentModel model = InboxComponentModel.builder()
                .id(recordModel.getId())
                .caseItem(recordModel.getCaseNumber())
                .caseNumber(recordModel.getCsrCaseNumber())
                .build();
        log.info(model.toString());
        return model;
    }

    public static InboxComponentModel getCaseByStatusAndOwner(CaseStage stage, String userName) {
        String userId = SalesforceController.executeQuery(String.format("SELECT+Id+FROM+User+Where+Username='%s'", userName)).getRecords().get(0).getId();
        RecordModel recordModel = SalesforceController.executeQuery(String.format("SELECT+Id,CaseNumber,%s__CSR_Number__c+FROM+Case+WHERE+Status='%s'+AND+OwnerId='%s'+AND+Id+IN(SELECT+%s__CSR__c+FROM+%s__CSR_Study__c)+ORDER+BY+CreatedDate+DESC", CORE_NAMESPACE, stage.getApiName(), userId, CORE_NAMESPACE, CORE_NAMESPACE))
                .getRecords()
                .get(0);
        InboxComponentModel model = InboxComponentModel.builder()
                .id(recordModel.getId())
                .caseItem(recordModel.getCaseNumber())
                .caseNumber(recordModel.getCsrCaseNumber())
                .build();
        log.info(model.toString());
        return model;

    }

    public static String getIntakeIdByInboxId(String inboxId) {
        return SalesforceController.executeQuery(String.format("SELECT+Id+FROM+%s__Intake__c+WHERE+%s__Inbox__c='%s'", CI_NAMESPACE, CI_NAMESPACE, inboxId))
                .getRecords()
                .get(0)
                .getId();
    }

    public static List<RecordModel> getSecurityUserOrGroupModelByIntakeId(String intakeId) {
        String query = String.format("SELECT+AccessLevel,+RowCause,+UserOrGroupId+FROM+%s__Intake__share+WHERE+ParentId='%s'", CI_NAMESPACE, intakeId);
        List<RecordModel> objectList = SalesforceController.executeQuery(query)
                .getRecords();

        String userName = objectList.get(0).getUserOrGroupId();
        String userNameQuery = String.format("SELECT+Name+FROM+User+WHERE+Id='%s'", userName);
        objectList.get(0).setName(SalesforceController.executeQuery(userNameQuery).getRecords().get(0).getName());

        IntStream.range(1, objectList.size()).forEach(d -> {
            String groupName = objectList.get(d).getUserOrGroupId();
            String groupNameQuery = String.format("SELECT+Name+FROM+Group+WHERE+Id='%s'", groupName);
            objectList.get(d).setName(SalesforceController.executeQuery(groupNameQuery).getRecords().get(0).getName());
        });
        return objectList;
    }

    public static List<RecordModel> getSecurityGroupModelByIntakeId(String intakeId) {
        String query = String.format("SELECT+AccessLevel,+RowCause,+UserOrGroupId+FROM+%s__Intake__share+WHERE+ParentId='%s'", CI_NAMESPACE, intakeId);
        List<RecordModel> objectList = SalesforceController.executeQuery(query)
                .getRecords();

        IntStream.range(0, objectList.size()).forEach(d -> {
            String groupName = objectList.get(d).getUserOrGroupId();
            String groupNameQuery = String.format("SELECT+Name+FROM+Group+WHERE+Id='%s'", groupName);
            objectList.get(d).setName(SalesforceController.executeQuery(groupNameQuery).getRecords().get(0).getName());
        });
        return objectList;
    }

    public static String getSafetyCaseIdByIntake(String intakeId) {
        return getSafetyCaseIdByIntake(intakeId, UserType.ADMIN);
    }

    public static String getSafetyCaseIdByIntake(String intakeId, UserType apiUser) {
        String queryCaseId = String.format("SELECT+%s__Safety_Case_ID__c+FROM+%s__Intake__c+WHERE+Id='%s'", CI_NAMESPACE, CI_NAMESPACE, intakeId);
        return SalesforceController.executeQuery(queryCaseId, SalesforceClient.getClientForUser(apiUser)).getRecords().get(0).getSafetyCaseId();
    }

    public static String getNewCaseIdByIntakeId(String intakeId) {
        String queryCaseId = String.format("SELECT+%s__Case__c+FROM+%s__Intake__c+WHERE+Id='%s'", CI_NAMESPACE, CI_NAMESPACE, intakeId);
        return SalesforceController.executeQuery(queryCaseId).getRecords().get(0).getCaseId();
    }
    public static String getNewCaseIdByIntakeId(String intakeId, UserType apiUser) {
        String queryCaseId = String.format("SELECT+%s__Case__c+FROM+%s__Intake__c+WHERE+Id='%s'", CI_NAMESPACE, CI_NAMESPACE, intakeId);
        return SalesforceController.executeQuery(queryCaseId, SalesforceClient.getClientForUser(apiUser)).getRecords().get(0).getCaseId();
    }

    public static String getCountryOfIncidenceByIntakeId(String intakeId) {
        String caseId = getNewCaseIdByIntakeId(intakeId);
        String countryOfIncidenceQuery = String.format("SELECT+%s__Country_Of_Incidence__c+FROM+Case+WHERE Id='%s'", CORE_NAMESPACE, caseId);
        String countryOfIncidenceObjectId = SalesforceController.executeQuery(countryOfIncidenceQuery).getRecords().get(0).getCountryOfIncidence();
        String countryQuery = String.format("SELECT+%s__Country_Name_EN__c+FROM+%s__Ref_Country__c WHERE Id='%s'", CORE_NAMESPACE, CORE_NAMESPACE, countryOfIncidenceObjectId);
        return SalesforceController.executeQuery(countryQuery).getRecords().get(0).getCountryName();
    }

    public static boolean isDocumentExistFromCaseByIntakeId(String intakeId, String fileName) {
        String caseId = getNewCaseIdByIntakeId(intakeId);
        String query = String.format("SELECT+Id+FROM+%s__CSR_Document__c+WHERE+%s__Original_File_Name__c='%s'+AND+%s__CSR__c='%s'",
                CORE_NAMESPACE, CORE_NAMESPACE, fileName, CORE_NAMESPACE, caseId);
        return SalesforceController.executeQuery(query).getRecords().size() > 0;
    }

    public static boolean isDocumentExistByIntakeId(String intakeId, String fileName) {
        return isDocumentExistByIntakeId(intakeId, fileName, UserType.ADMIN);
    }

    public static boolean isDocumentExistByIntakeId(String intakeId, String fileName, UserType userType) {
        String query = String.format("SELECT+Id+FROM+%s__Source_Document__c+WHERE+%s__Intake__c='%s'+AND+%s__File_Name__c = '%s'",
                CI_NAMESPACE, CI_NAMESPACE, intakeId, CI_NAMESPACE, fileName);
        return SalesforceController.executeQuery(query, SalesforceClient.getClientForUser(userType)).getRecords().size() > 0;
    }

    public static boolean isDocumentExist(String fileName) {
        String query = String.format("SELECT+Id+FROM+%s__Source_Document__c+WHERE+%s__File_Name__c = '%s'",
                CI_NAMESPACE, CI_NAMESPACE, fileName);
        return SalesforceController.executeQuery(query).getRecords().size() > 0;
    }

    public static int getDocumentCountByInboxID(String inboxId) {
        String query = String.format("SELECT+Id+FROM+%s__Source_Document__c+WHERE+%s__Inbox__c = '%s'",
                CI_NAMESPACE, CI_NAMESPACE, inboxId);
        return SalesforceController.executeQuery(query).getRecords().size();
    }

    public static int getDocumentCountByIntakeID(String intakeId) {
        String query = String.format("SELECT+Id+FROM+%s__Source_Document__c+WHERE+%s__Intake__c = '%s'",
                CI_NAMESPACE, CI_NAMESPACE, intakeId);
        return SalesforceController.executeQuery(query).getRecords().size();
    }

    public static String getDocumentByIntakeID(String intakeId) {
        String query = String.format("SELECT+Id+FROM+%s__Source_Document__c+WHERE+%s__Intake__c = '%s'",
                CI_NAMESPACE, CI_NAMESPACE, intakeId);
        return SalesforceController.executeQuery(query).getRecords().get(0).getId();
    }

        public static String getExtractedDocumentByInboxID(String inboxId) {
            String query = String.format("SELECT+%s__Storage_File_Name__c+FROM+%s__Source_Document__c+Where+%s__Inbox__c='%s'+AND+%s__Document_Extraction_Status__c='EXTRACTED'", CI_NAMESPACE, CI_NAMESPACE, CI_NAMESPACE, inboxId, CI_NAMESPACE);
            return SalesforceController.executeQuery(query).getRecords().get(0).getStorageFileName();
        }

    public static String getIntakeIdByName(String intakeName) {
        String query = String.format("SELECT+Id+FROM+%s__Intake__c+WHERE+Name='%s'", CI_NAMESPACE, intakeName);
        return SalesforceController.executeQuery(query).getRecords().get(0).getId();
    }

    public static String getIntakeIdByName(String intakeName, UserType userType) {
        String query = String.format("SELECT+Id+FROM+%s__Intake__c+WHERE+Name='%s'", CI_NAMESPACE, intakeName);
        return SalesforceController.executeQuery(query, SalesforceClient.getClientForUser(userType)).getRecords().get(0).getId();
    }

    public static String getStudyCodingStatusByIntakeId(String intakeId) {
        String caseId = String.format("SELECT+Id+From+Case+Where+%s__Intake__c='%s'", CI_NAMESPACE, intakeId);
        String csrId = SalesforceController.executeQuery(caseId).getRecords().get(0).getId();
        String query = String.format("SELECT+%s__Coding_Status__c+FROM+%s__CSR_Study__c+WHERE+%s__CSR__c='%s'", CORE_NAMESPACE, CORE_NAMESPACE, CORE_NAMESPACE, csrId);
        return SalesforceController.executeQuery(query).getRecords().get(0).getCodingStatus();
    }

    public static String getIntakeNumberByIntakeId(String id) {
        return getIntakeNumberByIntakeId(id);
    }

    public static String getIntakeNumberByIntakeId(String id, UserType userType) {
        String query = String.format("SELECT+Name+FROM+%s__Intake__c+WHERE+id='%s'", CI_NAMESPACE, id);
        return SalesforceController.executeQuery(query, SalesforceClient.getClientForUser(userType)).getRecords().get(0).getName();
    }

    public static String getJustification(String intakeId) {
        String query = String.format("SELECT+%s__Justification_Other_EN__c+FROM+%s__Intake__c+WHERE+Id='%s'", CI_NAMESPACE, CI_NAMESPACE, intakeId);
        return SalesforceController.executeQuery(query).getRecords().get(0).getJustification();
    }

    public static String getLRDFromIntakeByInboxId(String inboxId) {
        String intakeId = getIntakeIdByInboxId(inboxId);
        String query = String.format("SELECT+%s__Local_Receipt_Date__c+FROM+%s__Intake__c+WHERE+Id='%s'", CI_NAMESPACE, CI_NAMESPACE, intakeId);
        return SalesforceController.executeQuery(query).getRecords().get(0).getLocalReceiptDate();
    }

    public static String getMRDFromIntakeByInboxId(String inboxId) {
        String intakeId = getIntakeIdByInboxId(inboxId);
        String query = String.format("SELECT+%s__Manufacturer_Receipt_Date__c+FROM+%s__Intake__c+WHERE+Id='%s'", CI_NAMESPACE, CI_NAMESPACE, intakeId);
        return SalesforceController.executeQuery(query).getRecords().get(0).getManufacturerReceiptDate();
    }

    public static List<String> getCanonicalIdValueByInboxId(String inboxId) {
        String query = String.format("SELECT+%s__Document_Extraction_Canonical_File_ID__c+FROM+%s__Source_Document__c+WHERE+%s__Inbox__c='%s'", CI_NAMESPACE, CI_NAMESPACE, CI_NAMESPACE, inboxId);
        return SalesforceController.executeQuery(query).getRecords().stream().map(d -> d.getCanonicalFileId()).collect(Collectors.toList());
    }

    public static String getInvalidOtherJustificationByIntakeId(String intakeId, String fileName) {
        String query = String.format("SELECT+%s__Invalid_SD_Just_Other_Intake__c+FROM+%s__Source_Document__c+WHERE+%s__Intake__c='%s'+AND+%s__File_Name__c='%s'", CI_NAMESPACE, CI_NAMESPACE, CI_NAMESPACE, intakeId, CI_NAMESPACE, fileName);
        return SalesforceController.executeQuery(query).getRecords().get(0).getInvalidReason();
    }

    public static String getCPItemNumber(boolean isArchived) {
        String query = String.format("SELECT+CaseNumber+FROM+Case+WHERE+%s__Archived__c=%s", CORE_NAMESPACE, isArchived);
        return SalesforceController.executeQuery(query).getRecords().get(0).getCaseNumber();
    }

    public static String getFileNameByInboxIdAndFileType(String inboxId, String fileType) {
        String query = String.format("SELECT+%s__Storage_File_Name__c+FROM+%s__Source_Document__c+Where+%s__Inbox__c='%s'+AND+%s__Storage_File_Type__c='%s'", CI_NAMESPACE, CI_NAMESPACE, CI_NAMESPACE, inboxId, CI_NAMESPACE, fileType);
        return SalesforceController.executeQuery(query).getRecords().get(0).getStorageFileName();
    }

    public static String getArchivedDateCP(String caseId) {
        String query = String.format("SELECT+%s__Archive_Date__c+FROM+Case+WHERE+Id='%s'", CORE_NAMESPACE, caseId);
        return SalesforceController.executeQuery(query).getRecords().get(0).getArchivedDate();
    }

    public static String getArchiveJustificationCP(String caseId) {
        String query = String.format("SELECT+%s__Archive_Justification__c+FROM+Case+WHERE+Id='%s'", CORE_NAMESPACE, caseId);
        return SalesforceController.executeQuery(query).getRecords().get(0).getArchivedJustification();
    }

    public static String getArchiveJustificationOtherCP(String caseId) {
        String query = String.format("SELECT+%s__Archive_Justification_Other__c+FROM+Case+WHERE+Id='%s'", CORE_NAMESPACE, caseId);
        return SalesforceController.executeQuery(query).getRecords().get(0).getArchivedJustificationOther();
    }

    public static boolean isCaseArchived(String caseId) {
        String query = String.format("SELECT+%s__Archive_Justification_Other__c+FROM+Case+WHERE+Id='%s'", CORE_NAMESPACE, caseId);
        return SalesforceController.executeQuery(query).getRecords().get(0).isArchived();
    }

    public static String getIntakeComment(String intakeId) {
        String query = String.format("SELECT+%s__Intake_Comment_EN__c+FROM+Case+WHERE+%S__Intake__c='%s'", CORE_NAMESPACE, CI_NAMESPACE, intakeId);
        return SalesforceController.executeQuery(query).getRecords().get(0).getIntakeComment();
    }

    public static String getInboxComment(String inboxId) {
        String query = String.format("SELECT+%s__Invalid_Reason_Other__c+FROM+%s__Inbox__c+WHERE+Id='%s'", CI_NAMESPACE, CI_NAMESPACE, inboxId);
        return SalesforceController.executeQuery(query).getRecords().get(0).getInboxComment();
    }

    public static InboxComponentModel getIntakeByFileName(String fileName) {
        return getIntakeByFileName(fileName, UserType.ADMIN);
    }

    public static InboxComponentModel getIntakeByFileName(String fileName, UserType userType) {
        String query = String.format("SELECT+%s__Intake__c,%s__Storage_File_Name__c+FROM+%s__Source_Document__c+WHERE+%s__File_Name__c='%s'", CI_NAMESPACE, CI_NAMESPACE, CI_NAMESPACE, CI_NAMESPACE, fileName);
        RecordModel record = SalesforceController.executeQuery(query, SalesforceClient.getClientForUser(userType)).getRecords().get(0);
        return InboxComponentModel.builder()
                .fileName(record.getStorageFileName())
                .id(record.getIntakeId())
                .intakeItem(getIntakeNumberByIntakeId(record.getIntakeId(), userType))
                .build();
    }

    public static InboxComponentModel getIntakeFromInboxId(InboxComponentModel inboxModel) {
        return getIntakeFromInboxId(inboxModel, UserType.ADMIN);
    }

    public static InboxComponentModel getIntakeFromInboxId(InboxComponentModel inboxModel, UserType userType) {
        await().atMost(150, SECONDS)
                .ignoreExceptions()
                .pollInterval(15, SECONDS)
                .until(() -> Objects.nonNull(new ConsumerIntakeRecordDataRepo().getIntakeByInboxId(inboxModel.getId(), userType)));
        RecordModel intake = new ConsumerIntakeRecordDataRepo().getIntakeByInboxId(inboxModel.getId(), userType);
        InboxComponentModel model = InboxComponentModel.builder()
                .id(intake.getId())
                .intakeItem(intake.getName())
                .fileName(inboxModel.getFileName())
                .build();
        log.info(model.toString());
        return model;
    }

    public static List<InboxComponentModel> getIntakesFromInbox(InboxComponentModel inboxItemModel, UserType userType) {

        await().atMost(90, SECONDS)
                .ignoreExceptions()
                .pollInterval(5, SECONDS)
                .until(() -> new ConsumerIntakeRecordDataRepo().getIntakesByInboxId(inboxItemModel.getId(), userType).size() > 0);

        return new ConsumerIntakeRecordDataRepo().getIntakesByInboxId(inboxItemModel.getId(), userType)
                .stream().map(intake -> InboxComponentModel.builder()
                        .id(intake.getId())
                        .intakeItem(intake.getName())
                        .fileName(inboxItemModel.getFileName())
                        .build()).collect(Collectors.toList());
    }

    public static InboxComponentModel getInboxBySubject(String subject, UserType userType) {
        String query = String.format("SELECT+Id,Name,%s__Email_Subject_en__c+FROM+%s__Inbox__c+Where+%s__Email_Subject_en__c='%s' ", CI_NAMESPACE, CI_NAMESPACE, CI_NAMESPACE, subject);
        RecordModel record = SalesforceController.executeQuery(query, SalesforceClient.getClientForUser(userType)).getRecords().get(0);
        return InboxComponentModel.builder()
                .id(record.getId())
                .inboxItem(record.getName())
                .emailSubject(record.getSubject())
                .build();
    }

    public static String gePrintReportId(String intakeName, boolean isCI) {
        String recordId = isCI ? String.format("%s__Intake_Number__c", CORE_NAMESPACE) : String.format("%s__CSR_Number__c", CORE_NAMESPACE);
        String query = String.format("SELECT+%s__Report_Instance_Id__c+FROM+%s__Draft_Report_Request__c+WHERE+%s = '%s'+ORDER+BY+CreatedDate+DESC", CORE_NAMESPACE, CORE_NAMESPACE, recordId, intakeName);
        return SalesforceController.executeQuery(query).getRecords().get(0).getPrintReportId();
    }

    public static int gePrintReportIdCount(String intakeName, boolean isCI) {
        String recordId = isCI ? String.format("%s__Intake_Number__c", CORE_NAMESPACE) : String.format("%s__CSR_Number__c", CORE_NAMESPACE);
        String query = String.format("SELECT+%s__Report_Instance_Id__c+FROM+%s__Draft_Report_Request__c+WHERE+%s = '%s'", CORE_NAMESPACE, CORE_NAMESPACE, recordId, intakeName);
        return SalesforceController.executeQuery(query).getRecords().size();
    }

    public static String getBulkPrintReportId(String intakeNames, boolean isCI) {
        String reportID = "";
        String recordId = isCI ? String.format("%s__Is_Bulk__c", CORE_NAMESPACE) : String.format("%s__Is_Bulk__c", CORE_NAMESPACE);
        String query = "SELECT " + CORE_NAMESPACE + "__Bulk_Intake_Numbers__c," + CORE_NAMESPACE + "__Report_Instance_Id__c FROM " + CORE_NAMESPACE + "__Draft_Report_Request__c WHERE " + recordId + "= true ORDER BY CreatedDate DESC NULLS LAST";
        List<RecordModel> records = SalesforceController.executeQuery(query).getRecords();
        for (RecordModel r : records) {
            if (r.getBulkIntakeNumbers().contains((intakeNames.split(","))[0])
                    && r.getBulkIntakeNumbers().contains((intakeNames.split(","))[1])) {
                reportID = r.getPrintReportId();
                break;
            }
        }
        return reportID;
    }

    public static String getBulkCasePrintReportId(String caseNames, boolean isCI) {
        String reportID = "";
        String recordId = isCI ? String.format("%s__Is_Bulk__c", CORE_NAMESPACE) : String.format("%s__Is_Bulk__c", CORE_NAMESPACE);
        String query = "SELECT " + CORE_NAMESPACE + "__Bulk_Case_Numbers__c," + CORE_NAMESPACE + "__Report_Instance_Id__c FROM " + CORE_NAMESPACE + "__Draft_Report_Request__c WHERE " + recordId + "= true ORDER BY CreatedDate DESC NULLS LAST";
        List<RecordModel> records = SalesforceController.executeQuery(query).getRecords();
        String[] caseArray = caseNames.split(",");
        boolean flag = true;
        outerLoop:
        for (RecordModel r : records) {
            for (int i = 0; i < caseArray.length; i++) {
                if (!r.getBulkCaseNumbers().contains(caseArray[i])) {
                    flag = false;
                    break;
                }
                if (i == caseArray.length - 1 && flag) {
                    reportID = r.getPrintReportId();
                    break outerLoop;
                }
            }
        }
        return reportID;
    }

    public static String getNameByUsername(String username) {
        String query = String.format("SELECT+Name+FROM+User+WHERE+Username='%s'", username);
        return SalesforceController.executeQuery(query).getRecords().get(0).getName();
    }

    public static String getOwnerByIntakeId(String intakeId) {
        String query = String.format("SELECT+%s__Owner_Full_Name__c+FROM+%s__Intake__c+WHERE+Id='%s'", CI_NAMESPACE, CI_NAMESPACE, intakeId);
        return SalesforceController.executeQuery(query).getRecords().get(0).getOwner();
    }

    public static String getPIIProtectedValueByBU(String buName) {
        String query = String.format("SELECT+%s__PII_Protected__c+FROM+%s__Ref_Business_Unit__c+WHERE+%s__Name_EN__c='%s'", CORE_NAMESPACE, CORE_NAMESPACE, CORE_NAMESPACE, buName);
        return SalesforceController.executeQuery(query).getRecords().get(0).getPiiProtected();
    }

    public static InboxComponentModel getLocalCaseRecordByBU(String buName) {
        String query = String.format("SELECT+Id,CaseNumber,%s__CSR_Number__c+FROM+Case+WHERE+%s__Business_Unit_Code__c='%s'+" +
                        "AND+Status='SUBMISSION'+AND+Id+IN(SELECT+%s__CSR__c+FROM+%s__CSR_Patient__c+" +
                        "WHERE+%s__First_Name_EN__c+!=null+AND+%s__Last_Name_EN__c+!=null)+AND+Id+" +
                        "IN+(SELECT+%s__CSR__c+FROM+%s__CSR_Product__c+WHERE+%s__Coding_Status__c=" +
                        "'CODED'+AND+%s__Product_Name_EN__c", CORE_NAMESPACE, CORE_NAMESPACE, buName, CORE_NAMESPACE, CORE_NAMESPACE, CORE_NAMESPACE, CORE_NAMESPACE, CORE_NAMESPACE,
                CORE_NAMESPACE, CORE_NAMESPACE, CORE_NAMESPACE) + "+LIKE+'%25worldwide%25')+ORDER+BY+CreatedDate+DESC";

        RecordModel recordModel = SalesforceController.executeQuery(query).getRecords().get(0);
        InboxComponentModel model = InboxComponentModel.builder()
                .id(recordModel.getId())
                .caseNumber(recordModel.getCsrCaseNumber())
                .build();
        log.info(model.toString());
        return model;
    }

    public static PatientComponentModel getPatientModelByCaseId(String caseId) {
        String query = String.format("SELECT+%s__First_Name_EN__c,%s__Last_Name_EN__c+FROM+%s__CSR_Patient__c+WHERE+%s__CSR__c='%s'", CORE_NAMESPACE, CORE_NAMESPACE, CORE_NAMESPACE, CORE_NAMESPACE, caseId);
        RecordModel recordModel = SalesforceController.executeQuery(query).getRecords().get(0);
        return PatientComponentModel.builder()
                .lastName(recordModel.getPatientLastName())
                .firstName(recordModel.getPatientFirstName())
                .build();
    }

    public static String getFileNameByInboxId(String inboxId) {
        String query = String.format("SELECT+%s__Storage_File_Name__c+FROM+%s__Source_Document__c+WHERE+%s__Inbox__c='%s'", CI_NAMESPACE, CI_NAMESPACE, CI_NAMESPACE, inboxId);
        return SalesforceController.executeQuery(query).getRecords().get(0).getStorageFileName();
    }

    public static String getFileNameByIntakeId(String intakeId) {
        String query = String.format("SELECT+%s__Storage_File_Name__c+FROM+%s__Source_Document__c+WHERE+%s__Intake__c='%s'", CI_NAMESPACE, CI_NAMESPACE, CI_NAMESPACE, intakeId);
        return SalesforceController.executeQuery(query).getRecords().get(0).getStorageFileName();
    }

    public static InboxComponentModel getInboxWithDocumentInPast() {
        String query = String.format("SELECT+Id,Name+FROM+%s__Inbox__c+WHERE+%s__Status__c='NEW'+AND+CreatedDate<YESTERDAY+AND+Id+IN+" +
                        "(SELECT+%s__Inbox__c+FROM+%s__Source_Document__c+WHERE+%s__Document_Extraction_Status__c='NOT_STARTED'+AND+(NOT+%s__Storage_File_ID_v1__c ",
                CI_NAMESPACE, CI_NAMESPACE, CI_NAMESPACE, CI_NAMESPACE, CI_NAMESPACE, CI_NAMESPACE).concat("+LIKE+'Box%25'))+ORDER+BY+CreatedDate+DESC+LIMIT+1");
        RecordModel recordModel = SalesforceController.executeQuery(query, SalesforceClient.getStandardUser()).getRecords().get(0);
        return InboxComponentModel.builder()
                .inboxItem(recordModel.getName())
                .id(recordModel.getId())
                .fileName(getFileNameByInboxId(recordModel.getId()))
                .build();
    }

    public static InboxComponentModel getInboxWithTakedaDocumentInPast() {
        String query = String.format("SELECT+Id,Name+FROM+%s__Inbox__c+WHERE+%s__Status__c='NEW'+AND+CreatedDate<YESTERDAY+AND+Id+IN+" +
                        "(SELECT+%s__Inbox__c+FROM+%s__Source_Document__c+WHERE+%s__Document_Extraction_Status__c='NOT_STARTED'+AND+%s__File_Name__c='Takeda.pdf'+AND+(NOT+%s__Storage_File_ID_v1__c ",
                CI_NAMESPACE, CI_NAMESPACE, CI_NAMESPACE, CI_NAMESPACE, CI_NAMESPACE, CI_NAMESPACE, CI_NAMESPACE).concat("+LIKE+'Box%25'))+ORDER+BY+CreatedDate+DESC+LIMIT+1");
        RecordModel recordModel = SalesforceController.executeQuery(query, SalesforceClient.getStandardUser()).getRecords().get(0);
        return InboxComponentModel.builder()
                .inboxItem(recordModel.getName())
                .id(recordModel.getId())
                .fileName("Takeda.pdf")
                .build();
    }

    public static InboxComponentModel getIntakeWithTakedaDocumentInPast(String username) {
        String ownerId = getUserIdByUsername(username);
        String query = String.format("SELECT+Id,Name+FROM+%s__Intake__c+WHERE+OwnerId='%s'+AND+%s__Status__c='IN_PROGRESS'+AND+CreatedDate<YESTERDAY+AND+Id+" +
                        "IN(SELECT+%s__Intake__c+FROM+%s__Source_Document__c+WHERE+%s__Document_Extraction_Status__c='NOT_STARTED'+AND+%s__Date_Added__c!=null+AND+%s__File_Name__c='Takeda.pdf')ORDER+BY+CreatedDate+DESC",
                CI_NAMESPACE, ownerId, CI_NAMESPACE, CI_NAMESPACE, CI_NAMESPACE, CI_NAMESPACE, CI_NAMESPACE, CI_NAMESPACE);
        List<RecordModel> recordModels = SalesforceController.executeQuery(query, SalesforceClient.getStandardUser()).getRecords();
        Random random = new Random();
        RecordModel recordModel = recordModels.get(random.nextInt(recordModels.size()));
        return InboxComponentModel.builder()
                .intakeItem(recordModel.getName())
                .id(recordModel.getId())
                .fileName(getFileNameByIntakeId(recordModel.getId()))
                .build();
    }

    public static String getDateAddedByInboxIdDocumentName(String inboxId, String fileName) {
        String query = String.format("SELECT+%s__Date_Added__c+FROM+%s__Source_Document__c+WHERE+%s__Inbox__c='%s'+AND+%s__Storage_File_Name__c='%s'",
                CI_NAMESPACE, CI_NAMESPACE, CI_NAMESPACE, inboxId, CI_NAMESPACE, fileName);
        return SalesforceController.executeQuery(query).getRecords().get(0).getDateAdded();
    }

    public static String getDateAddedByIntakeIdDocumentName(String intakeId, String fileName) {
        String query = String.format("SELECT+%s__Date_Added__c+FROM+%s__Source_Document__c+WHERE+%s__Intake__c='%s'+AND+%s__Storage_File_Name__c='%s'",
                CI_NAMESPACE, CI_NAMESPACE, CI_NAMESPACE, intakeId, CI_NAMESPACE, fileName);
        return SalesforceController.executeQuery(query).getRecords().get(0).getDateAdded();
    }

    public static InboxComponentModel getCaseUnblindedProduct() {
        return getCaseUnblindedProduct(UserType.ADMIN);
    }

    public static InboxComponentModel getCaseUnblindedProduct(UserType userType) {
        String query = String.format("SELECT+Id,CaseNumber,%s__CSR_Number__c+FROM+Case+WHERE+Id+IN+" +
                        "(SELECT+%s__CSR__c+FROM+%s__CSR_Product__c+WHERE+%s__Was_Blinded__c=true+AND+%s__Blinded__c=false)+ORDER+BY+LastModifiedDate+DESC",
                CORE_NAMESPACE, CORE_NAMESPACE, CORE_NAMESPACE, CORE_NAMESPACE, CORE_NAMESPACE);
        RecordModel recordModel = SalesforceController.executeQuery(query, SalesforceClient.getClientForUser(userType)).getRecords().get(0);
        InboxComponentModel model = InboxComponentModel.builder()
                .id(recordModel.getId())
                .caseNumber(recordModel.getCsrCaseNumber())
                .build();
        log.info(model.toString());
        return model;
    }

    public static String getCommentsNarrativeIdByCaseId(String caseId) {
        String query = String.format("SELECT+Id+FROM+%s__CSR_Assessment__c+WHERE+%s__CSR__c='%s'", CORE_NAMESPACE, CORE_NAMESPACE, caseId);
        return SalesforceController.executeQuery(query).getRecords().get(0).getId();
    }

    public static String getUserIdByUsername(String username) {
        String query = String.format("SELECT+Id+FROM+User+WHERE+Username='%s'", username);
        return SalesforceController.executeQuery(query).getRecords().get(0).getId();
    }

    public static String getUserTimezoneByUsername(String username) {
        String query = String.format("SELECT+TimeZoneSidKey+FROM+User+WHERE+Username='%s'", username);
        return SalesforceController.executeQuery(query).getRecords().get(0).getTimeZone();
    }

    public static String getPatientIdByIntakeId(String intakeId) {
        String caseId = SalesforceController.executeQuery(String.format("SELECT+Id+FROM+Case+WHERE+%s__Intake__c ='%s'", CI_NAMESPACE, intakeId))
                .getRecords()
                .get(0)
                .getId();
        String query = String.format("SELECT+Id+FROM+%s__CSR_Patient__c+WHERE+%s__CSR__c='%s'", CORE_NAMESPACE, CORE_NAMESPACE, caseId);
        return SalesforceController.executeQuery(query).getRecords().get(0).getId();
    }

    public static ProductComponentModel getProductModelByCaseId(String caseId) {
        String query = String.format("SELECT+%s__Product_Name_As_Reported_JA__c,%s__Product_Name_JA__c,%s__Generic_Name_EN__c,%s__Product_Name_EN__c,%s__Product_Name_As_Reported_EN__c+FROM+%s__CSR_Product__c+WHERE+%s__CSR__c = '%s'",
                CORE_NAMESPACE, CORE_NAMESPACE, CORE_NAMESPACE, CORE_NAMESPACE, CORE_NAMESPACE, CORE_NAMESPACE, CORE_NAMESPACE, caseId);
        RecordModel recordModel = SalesforceController.executeQuery(query).getRecords().get(0);
        ProductComponentModel model = ProductComponentModel.builder()
                .productName(recordModel.getProductName())
                .blindedProductName(recordModel.getBlindedProductName())
                .productNameAsReportedDVC(recordModel.getProductNameAsReported())
                .blindedProductNameAsReportedDVC(recordModel.getBlindedProductNameAsReported())
                .genericName(recordModel.getGenericName())
                .build();
        log.info(model.toString());
        return model;
    }

    public static ProductComponentModel getUnblindedProductModelByCaseId(String caseId) {
        String query = String.format("SELECT+%s__Product_Name_As_Reported_JA__c,%s__Product_Name_JA__c,%s__Generic_Name_EN__c,%s__Product_Name_EN__c,%s__Product_Name_As_Reported_EN__c+FROM+%s__CSR_Product__c+WHERE+%s__CSR__c='%s'+AND+%s__Was_Blinded__c=true+AND+%s__Blinded__c=false+AND+%s__Product_Identifier__c='Study Product'",
                CORE_NAMESPACE, CORE_NAMESPACE, CORE_NAMESPACE, CORE_NAMESPACE, CORE_NAMESPACE, CORE_NAMESPACE, CORE_NAMESPACE, caseId, CORE_NAMESPACE, CORE_NAMESPACE, CORE_NAMESPACE);

        RecordModel recordModel = SalesforceController.executeQuery(query).getRecords().get(0);
        ProductComponentModel model = ProductComponentModel.builder()
                .productName(recordModel.getProductName())
                .blindedProductName(recordModel.getBlindedProductName())
                .productNameAsReportedDVC(recordModel.getProductNameAsReported())
                .blindedProductNameAsReportedDVC(recordModel.getBlindedProductNameAsReported())
                .genericName(recordModel.getGenericName())
                .build();
        log.info(model.toString());
        return model;
    }

    public static List<InboxComponentModel> getIntakesByInboxId(String inboxId) {
        return getIntakesByInboxId(inboxId, UserType.ADMIN);
    }

    public static IntakeComponentModel getIntakeModelByInboxId(String inboxId, UserType userType) {
        RecordModel recordModel = SalesforceController.executeQuery(String.format("SELECT+Id,Name +FROM+%s__Intake__c+WHERE+%s__Inbox__c='%s'+ORDER+BY+CreatedDate+DESC", CI_NAMESPACE, CI_NAMESPACE, inboxId), SalesforceClient.getClientForUser(userType))
                .getRecords()
                .get(0);
        return IntakeComponentModel.builder().intakeId(recordModel.getId()).intakeNumber(recordModel.getName()).build();
    }

    public static List<InboxComponentModel> getIntakesByInboxId(String inboxId, UserType userType) {
        return SalesforceController.executeQuery(String.format("SELECT+Id,Name +FROM+%s__Intake__c+WHERE+%s__Inbox__c='%s'+ORDER+BY+CreatedDate+DESC", CI_NAMESPACE, CI_NAMESPACE, inboxId), SalesforceClient.getClientForUser(userType))
                .getRecords()
                .stream()
                .map(record -> InboxComponentModel.builder()
                        .intakeItem(record.getName())
                        .id(record.getId()).build()).collect(Collectors.toList());
    }

    public static List<String> getIntakeNamesByInboxId(String inboxId) {
        return getIntakeNamesByInboxId(inboxId, UserType.ADMIN);
    }

    public static List<String> getIntakeNamesByInboxId(String inboxId, UserType userType) {
        return SalesforceController.executeQuery(String.format("SELECT+Name +FROM+%s__Intake__c+WHERE+%s__Inbox__c='%s'", CI_NAMESPACE, CI_NAMESPACE, inboxId), SalesforceClient.getClientForUser(userType))
                .getRecords().stream().map(RecordModel::getName).collect(Collectors.toList());
    }





    public static List<SDDto> getSourceDocumentsByInboxId(String id, UserType userType) {
        String query = String.format("SELECT+Id,CreatedDate,%s__File_Name__c,%s__Document_Extraction_Status__c,%s__Calculate_Storage_File_Type__c+FROM+%s__Source_Document__c+WHERE+%s__Inbox__c='%s'",
                CI_NAMESPACE, CI_NAMESPACE, CI_NAMESPACE, CI_NAMESPACE, CI_NAMESPACE, id);
        List<RecordModel> recordModels = SalesforceController.executeQuery(query, SalesforceClient.getClientForUser(userType)).getRecords();
        return recordModels.stream().map(recordModel -> SDDto.builder()
                .id(recordModel.getId())
                .documentStatus(recordModel.getDocumentExtractionStatus().getName())
                .createdDate(recordModel.getCreatedDate())
                .storageFileType(recordModel.getStorageFileType())
                .fileName(recordModel.getFileName()).build()).collect(Collectors.toList());
    }

    public static InboxComponentModel getIntakeById(String id, UserType userType) {
        String query = String.format("SELECT+Id,Name,CreatedDate,LastModifiedDate,%s__Inbox__c+FROM+%s__Intake__c+WHERE+Id='%s'", CI_NAMESPACE, CI_NAMESPACE, id);
        RecordModel recordModel = SalesforceController.executeQuery(query, SalesforceClient.getClientForUser(userType)).getRecords().get(0);
        return InboxComponentModel.builder()
                .id(recordModel.getId())
                .intakeItem(recordModel.getName())
                .createdDate(LocalDateTime.parse(recordModel.getCreatedDate(), DEFAULT_DATETIME_FORMATTER))
                .lastModifiedDate(LocalDateTime.parse(recordModel.getLastModifiedDate(), DEFAULT_DATETIME_FORMATTER))
                .build();
    }

    public static String getDecodedAckFileIdByInboxId(String inboxId, UserType userType) {
        String query = String.format("SELECT+%s__Decoded_ACK_File_Id__c+FROM+%s__Inbox__c+WHERE+Id='%s'", CI_NAMESPACE, CI_NAMESPACE, inboxId);

        return Awaitility.await()
                .atMost(600, SECONDS)
                .pollInterval(30, SECONDS)
                .ignoreExceptions()
                .until(() -> SalesforceController.executeQuery(query, SalesforceClient.getClientForUser(userType))
                        .getRecords()
                        .get(0)
                        .getDecodedAckFileId(), Matchers.describedAs("Decoded Ack file id should not be null", notNullValue()));
    }

    public static String getUserLanguageByUsername(String userName) {
        String query = String.format("SELECT+LanguageLocaleKey+FROM+User+WHERE+Username='%s'", userName);
        return SalesforceController.executeQuery(query).getRecords().get(0).getLanguage();
    }

    public static List<InboxComponentModel> getLatestIntakesForUser(UserType jpUser) {
        String query = String.format("SELECT+Id,Name+FROM+%s__Intake__c+ORDER+BY+CreatedDate+DESC+LIMIT+10", CI_NAMESPACE);
        List<RecordModel> records =  SalesforceController.executeQuery(query, SalesforceClient.getClientForUser(jpUser)).getRecords();

        return records.stream().map(record -> InboxComponentModel
                .builder()
                .id(record.getId())
                .intakeItem(record.getName())
                .build())
                .collect(Collectors.toList());
    }
    public static void waitUntilInboxDocumentExtractionStatusEquals(String id, DocumentExtractionStatusCIIB status, UserType userType) {
        String query = String.format("SELECT+%s__Document_Extraction_Status__c+FROM+%s__Inbox__c+where+id='%s'",
                CI_NAMESPACE, CI_NAMESPACE, id);
        Awaitility.await()
                .atMost(Duration.TEN_MINUTES)
                .ignoreExceptions()
                .pollInterval(15, SECONDS)
                .until(() -> SalesforceController.executeQuery(query, SalesforceClient.getClientForUser(userType)).getRecords().get(0).getDocumentExtractionStatus(), Matchers.equalTo(status));
    }

    public static List<SDDto> getSourceDocumentsByIntakeId(String intakeId, UserType userType) {
        String query = String.format("SELECT+Id,CreatedDate,%s__File_Name__c,%s__Document_Extraction_Status__c,%s__Calculate_Storage_File_Type__c+FROM+%s__Source_Document__c+WHERE+%s__Intake__c='%s'",
                CI_NAMESPACE, CI_NAMESPACE, CI_NAMESPACE, CI_NAMESPACE, CI_NAMESPACE, intakeId);
        List<RecordModel> recordModels = SalesforceController.executeQuery(query, SalesforceClient.getClientForUser(userType)).getRecords();
        return recordModels.stream().map(recordModel -> SDDto.builder()
                .id(recordModel.getId())
                .documentStatus(recordModel.getDocumentExtractionStatus().getName())
                .createdDate(recordModel.getCreatedDate())
                .storageFileType(recordModel.getStorageFileType())
                .fileName(recordModel.getFileName()).build()).collect(Collectors.toList());
    }
    public static String getTriageDate(String id, String status, UserType userType) {
        String query=String.format("Select+%s__Triage_Date_Time__c+FROM+%s__Source_Document__c+WHERE+%s__Inbox__c='%s'+and+%s__Triage_SD_Status__c='%s'", CI_NAMESPACE, CI_NAMESPACE, CI_NAMESPACE, id, CI_NAMESPACE, status);
        return SalesforceController.executeQuery(query, SalesforceClient.getClientForUser(userType)).getRecords().get(0).getTriageDateTime();
    }
    public static InboxComponentModel findInboxBySourceDocName(String sourceDocName) {
        String query = String.format("SELECT+%s__Inbox__c,%s__Inbox__r.Name,%s__Storage_File_Name__c+FROM+%s__Source_Document__c+WHERE+%s__Storage_File_Name__c+LIKE+'%s%%25'", CI_NAMESPACE, CI_NAMESPACE, CI_NAMESPACE, CI_NAMESPACE, CI_NAMESPACE, sourceDocName);
        RecordModel inbox = SalesforceController.executeQuery(query).getRecords().get(0);
        log.info(inbox.toString());
        return InboxComponentModel.builder()
                .id(inbox.getInboxId())
                .inboxItem(inbox.getInbox().getName())
                .fileName(inbox.getStorageFileName())
                .build();

    }
}