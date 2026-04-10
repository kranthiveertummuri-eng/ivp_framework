package data.models.sfobjects;

import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonProperty;
import data.picklists.DocumentExtractionStatusCIIB;
import data.enums.caseintake.ItemStatus;
import data.models.InboxModel;
import lombok.Data;

@Data
public class RecordModel {
    private Attributes attributes;

    @JsonProperty("Name")
    private String name;

    @JsonProperty("DIVPBASE__Bulk_Intake_Numbers__c")
    @JsonAlias({"DIVPCINT__Bulk_Intake_Numbers__c", "DIVPCORE__Bulk_Intake_Numbers__c", "IVPBASE__Bulk_Intake_Numbers__c"})
    private String BulkIntakeNumbers;

    @JsonProperty("DIVPBASE__Is_Bulk__c")
    private String isBulk;

    @JsonProperty("Id")
    private String id;

    @JsonProperty("DIVPCORE__PII_Protected__c")
    @JsonAlias({"PIVPCORE2__PII_Protected__c", "DIVPBASE__PII_Protected__c", "IVPBASE__PII_Protected__c"})
    private String piiProtected;

    @JsonProperty("DIVPCINT__Owner_Full_Name__c")
    @JsonAlias({"IVPCINT__Owner_Full_Name__c", "DIVPBASE__Owner_Full_Name__c", "IVPBASE__Owner_Full_Name__c"})
    private String owner;

    @JsonProperty("DIVPBASE__Generic_Name_EN__c")
    @JsonAlias({"IVPBASE__Generic_Name_EN__c"})
    private String genericName;

    @JsonProperty("DIVPBASE__Product_Name_As_Reported_EN__c")
    @JsonAlias({"IVPBASE__Product_Name_As_Reported_EN__c"})
    private String productNameAsReported;

    @JsonProperty("DIVPBASE__Product_Name_EN__c")
    @JsonAlias({"IVPBASE__Product_Name_EN__c"})
    private String productName;

    @JsonProperty("DIVPBASE__Product_Name_As_Reported_JA__c")
    @JsonAlias({"IVPBASE__Product_Name_As_Reported_JA__c"})
    private String blindedProductNameAsReported;

    @JsonProperty("DIVPBASE__Product_Name_JA__c")
    @JsonAlias({"IVPBASE__Product_Name_JA__c"})
    private String blindedProductName;

    @JsonProperty("DIVPCINT__Date_Added__c")
    @JsonAlias({"PIVPCORE2__Date_Added__c", "DIVPBASE__Date_Added__c", "IVPBASE__Date_Added__c", "IVPCINT__Date_Added__c"})
    private String dateAdded;

    @JsonProperty("DIVPCORE__Narrative_Text_EN__c")
    @JsonAlias({"PIVPCORE2__Narrative_Text_EN__c", "DIVPBASE__Narrative_Text_EN__c", "IVPBASE__Narrative_Text_EN__c"})
    private String narrativeText;

    @JsonProperty("DIVPCORE__Coding_Status__c")
    @JsonAlias({"PIVPCORE2__Coding_Status__c", "DIVPBASE__Coding_Status__c", "IVPBASE__Coding_Status__c"})
    private String codingStatus;

    @JsonProperty("DIVPCINT__Storage_File_Name__c")
    @JsonAlias({"IVPCINT__Storage_File_Name__c", "DIVPBASE__Storage_File_Name__c", "IVPBASE__Storage_File_Name__c"})
    private String storageFileName;

    @JsonProperty("IVPCINT__Safety_Case_ID__c")
    @JsonAlias({"DIVPCINT__Safety_Case_ID__c"})
    private String safetyCaseId;

    @JsonProperty("DIVPCORE__Intake_Encoding__c")
    @JsonAlias({"PIVPCORE2__Intake_Encoding__c", "DIVPBASE__Intake_Encoding__c", "IVPBASE__Intake_Encoding__c", "DIVPBASE__Encoding__c", "IVPBASE__Encoding__c"})
    private String encoding;

    @JsonProperty("DIVPCINT__Inbox__c")
    @JsonAlias({"DIVPCIN2__Inbox__c", "PIVPCIN2__Inbox__c", "DIVPCIN__Inbox__c", "IVPCINT__Inbox__c"})
    private String inboxId;

    @JsonProperty("DIVPCINT__Intake__c")
    @JsonAlias({"DIVPCIN2__Intake__c", "PIVPCIN2__Intake__c", "DIVPCIN__Intake__c", "IVPCINT__Intake__c"})
    private String intakeId;

    @JsonProperty("DIVPCINT__Inbox__r")
    @JsonAlias({"DIVPCIN2__Inbox__r", "PIVPCIN2__Inbox__r", "DIVPCIN__Inbox__r", "IVPCINT__Inbox__r"})
    private InboxModel inbox;

    @JsonProperty("DIVPCINT__Case__c")
    @JsonAlias({"PIVPCORE2__Case__c", "DIVPBASE__Case__c", "IVPBASE__Case__c", "IVPCINT__Case__c"})
    private String caseId;

    @JsonProperty("DIVPBASE__Original_File_Name__c")
    @JsonAlias({"PIVPCORE2__Original_File_Name__c", "DIVPBASE__Original_File_Name__c", "IVPBASE__Original_File_Name__c", "IVPCINT__File_Name__c", "DIVPCINT__File_Name__c"})
    private String fileName;

    @JsonProperty("DIVPBASE__Country_Name_EN__c")
    @JsonAlias({"PIVPCORE2__Country_Name_EN__c", "DIVPBASE__Country_Name_EN__c", "IVPBASE__Country_Name_EN__c"})
    private String countryName;

    @JsonProperty("DIVPBASE__Country_Of_Incidence__c")
    @JsonAlias({"PIVPCORE2__Country_Of_Incidence__c", "DIVPBASE__Country_Of_Incidence__c", "IVPBASE__Country_Of_Incidence__c"})
    private String countryOfIncidence;

    @JsonAlias({"IVPBASE__Country_Of_Incidence__r", "DIVPBASE__Country_Of_Incidence__r"})
//    @JsonProperty("DIVPBASE__Country_Of_Incidence__r")
    private CountryOfIncidence countryOfIncidenceObj;

    @JsonAlias({"IVPBASE__Country_Of_Incidence__r", "DIVPBASE__Country_Of_Incidence__r"})
    private String countryOfIncidenceEN;

    @JsonProperty("DIVPCORE__Calculated_Country__c")
    @JsonAlias({"IVPBASE__Calculated_Country__c", "DIVPBASE__Calculated_Country__c"})
    private String caseCountry;

    @JsonProperty("DIVPCINT__Justification_Other_EN__c")
    @JsonAlias({"PIVPCORE2__Justification_Other_EN__c", "DIVPBASE__Justification_Other_EN__c", "IVPBASE__Justification_Other_EN__c", "IVPCINT__Justification_Other_EN__c"})
    private String justification;

    @JsonProperty("DIVPCINT__Manufacturer_Receipt_Date__c")
    @JsonAlias({"PIVPCORE2__Manufacturer_Receipt_Date__c", "DIVPBASE__Manufacturer_Receipt_Date__c", "IVPBASE__Manufacturer_Receipt_Date__c", "IVPCINT__Manufacturer_Receipt_Date__c"})
    private String manufacturerReceiptDate;

    @JsonProperty("DIVPCINT__Local_Receipt_Date__c")
    @JsonAlias({"PIVPCORE2__Local_Receipt_Date__c", "DIVPBASE__Local_Receipt_Date__c", "IVPBASE__Local_Receipt_Date__c", "IVPCINT__Local_Receipt_Date__c"})
    private String localReceiptDate;

    @JsonProperty("DIVPCINT__Last_Name_EN__c")
    @JsonAlias({"PIVPCORE2__Last_Name_EN__c", "IVPCINT__Last_Name_EN__c", "DIVPBASE__Last_Name_EN__c", "IVPBASE__Last_Name_EN__c"})
    private String patientLastName;

    @JsonProperty("DIVPCINT__First_Name_EN__c")
    @JsonAlias({"PIVPCORE2__First_Name_EN__c", "IVPCINT__First_Name_EN__c", "DIVPBASE__First_Name_EN__c", "IVPBASE__First_Name_EN__c"})
    private String patientFirstName;

    @JsonProperty("DIVPCINT__Document_Extraction_Canonical_File_ID__c")
    @JsonAlias({"PIVPCORE2__Document_Extraction_Canonical_File_ID__c", "IVPCINT__Document_Extraction_Canonical_File_ID__c", "DIVPBASE__Document_Extraction_Canonical_File_ID__c", "IVPBASE__Document_Extraction_Canonical_File_ID__c"})
    private String canonicalFileId;

    @JsonProperty("DIVPCINT__Invalid_Reason__c")
    @JsonAlias({"PIVPCORE2__Invalid_Reason__c", "IVPCINT__Invalid_Reason__c", "DIVPBASE__Invalid_Reason__c", "IVPBASE__Invalid_Reason__c"})
    private String invalidReason;

    @JsonProperty("IVPBASE__CSR_Number__c")
    @JsonAlias({"PIVPCORE2__CSR_Number__c", "DIVPBASE__CSR_Number__c", "DIVPCINT__CSR_Number__c", "IVPCINT__CSR_Number__c"})
    private String csrCaseNumber;

    @JsonProperty("DIVPBASE__Archived__c")
    @JsonAlias({"PIVPCORE2__Archived__c", "DIVPCORE__Archived__c", "IVPBASE__Archived__c"})
    private boolean isArchived;

    @JsonProperty("DIVPBASE__Intake_Comment_EN__c")
    @JsonAlias({"IVPCORE__Intake_Comment_EN__c", "DIVPCORE__Intake_Comment_EN__c", "IVPBASE__Intake_Comment_EN__c"})
    private String intakeComment;

    @JsonProperty("DIVPBASE__Invalid_Justification_Other_Reason__c")
    @JsonAlias({"DIVPCINT__Invalid_Reason_Other__c", "DIVPCORE__Invalid_Justification_Other_Reason__c", "IVPBASE__Invalid_Justification_Other_Reason__c", "IVPCINT__Invalid_Justification_Other_Reason__c", "IVPCINT__Invalid_Reason_Other__c"})
    private String inboxComment;

    @JsonProperty("DIVPBASE__Report_Instance_Id__c")
    @JsonAlias({"DIVPCINT__Report_Instance_Id__c", "DIVPCORE__Report_Instance_Id__c", "IVPBASE__Report_Instance_Id__c"})
    private String printReportId;

    @JsonProperty("DIVPBASE__Archive_Date__c")
    @JsonAlias({"PIVPCORE2__Archive_Date__c", "DIVPCORE__Archive_Date__c", "IVPBASE__Archive_Date__c"})
    private String archivedDate;

    @JsonProperty("DIVPCINT__Email_Subject_en__c")
    @JsonAlias({"PIVPCORE2__Email_Subject_en__c", "IVPCINT__Email_Subject_en__c", "DIVPBASE__Email_Subject_en__c", "IVPBASE__Email_Subject_en__c"})
    private String subject;

    @JsonProperty("DIVPBASE__Archive_Justification_Other__c")
    @JsonAlias({"PIVPCORE2__Archive_Justification_Other__c", "DIVPCORE__Archive_Justification_Other__c", "IVPBASE__Archive_Justification_Other__c"})
    private String archivedJustificationOther;

    @JsonProperty("DIVPBASE__Archive_Justification__c")
    @JsonAlias({"PIVPCORE2__Archive_Justification__c", "DIVPCORE__Archive_Justification__c", "IVPBASE__Archive_Justification__c"})
    private String archivedJustification;

    @JsonProperty("DIVPBASE__Bulk_Case_Numbers__c")
    @JsonAlias({"DIVPCINT__Bulk_Case_Numbers__c", "DIVPCORE__Bulk_Case_Numbers__c", "IVPBASE__Bulk_Case_Numbers__c"})
    private String BulkCaseNumbers;

    @JsonProperty("CaseNumber")
    private String caseNumber;

    @JsonProperty("AccessLevel")
    private String accessLevel;

    @JsonProperty("RowCause")
    private String rowCause;

    @JsonProperty("UserOrGroupId")
    private String userOrGroupId;

    @JsonProperty("TimeZoneSidKey")
    private String timeZone;

    @JsonProperty("CreatedDate")
    private String createdDate;

    @JsonProperty("LastModifiedDate")
    private String lastModifiedDate;

    @JsonProperty("DIVPCINT__Document_Extraction_Status__c")
    @JsonAlias({"IVPCINT__Document_Extraction_Status__c"})
    private DocumentExtractionStatusCIIB documentExtractionStatus;

    @JsonProperty("DIVPCINT__Calculate_Storage_File_Type__c")
    @JsonAlias({"IVPCINT__Calculate_Storage_File_Type__c"})
    private String storageFileType;

    @JsonProperty("DIVPCINT__Status__c")
    @JsonAlias({"IVPCINT__Status__c"})
    private ItemStatus itemStatus;

    @JsonProperty("DIVPCINT__Decoded_ACK_File_Id__c")
    @JsonAlias({"IVPCINT__Decoded_ACK_File_Id__c"})
    private String decodedAckFileId;

    @JsonProperty("LanguageLocaleKey")
    private String language;

    @JsonProperty("DIVPCINT__Triage_Date_Time__c")
    @JsonAlias({"IVPCINT__Triage_Date_Time__c"})
    private String triageDateTime;

    @JsonProperty("DIVPCORE__Version_Number__c")
    @JsonAlias({"IVPBASE__Version_Number__c", "DIVPBASE__Version_Number__c"})
    private String version;

    @JsonProperty("IVPCSM__Report_Name_EN__c")
    @JsonAlias({"DIVPCSM__Report_Name_EN__c"})
    private String reportName;

    @JsonProperty("IVPCSM__Destination__c")
    @JsonAlias({"DIVPCSM__Destination__c"})
    private String reportDestinationId;

    @JsonProperty("IVPCSM__CSR__r")
    @JsonAlias({"DIVPCSM__CSR__r"})
    private CsrCase csrReportCase;

    @JsonProperty("IVPCSM__Product_Name__c")
    @JsonAlias({"DIVPCSM__Product_Name__c"})
    private String reportProduct;

    @JsonProperty("IVPCSM__Status__c")
    @JsonAlias({"DIVPCSM__Status__c"})
    private String reportStatusId;

    @JsonProperty("IVPCSM__Report_Form__c")
    @JsonAlias({"DIVPCSM__Report_Form__c"})
    private String reportFormId;

    @JsonProperty("IVPCSM__Date_Added__c")
    @JsonAlias({"DIVPCSM__Date_Added__c"})
    private String documentDateAdded;

    @JsonProperty("IVPCSM__CSR_Report__r")
    @JsonAlias({"DIVPCSM__CSR_Report__r"})
    private CsrReport csrReport;

    @JsonProperty("IVPCSM__File_Name__c")
    @JsonAlias({"DIVPCSM__File_Name__c"})
    private String documentFileName;

    @JsonProperty("IVPCSM__License_Name__c")
    @JsonAlias({"DIVPCSM__License_Name__c"})
    private String licenseName;

    @JsonProperty("DIVPCSM__License_Number_Type__r")
    @JsonAlias({"IVPCSM__License_Number_Type__r"})
    private ReportLicenseCode reportLicenseCode;

    @JsonAlias({"DIVPCSM__Status__r", "IVPCSM__Status__r"})
    private ReportStatus reportStatus;

    @JsonProperty("IVPCSM__Acknowledgement_Status__c")
    @JsonAlias({"DIVPCSM__Acknowledgement_Status__c"})
    private String ackStatusId;

    @JsonProperty("IVPCSM__Version_Type__c")
    @JsonAlias({"DIVPCSM__Version_Type__c"})
    private String reportCategory;

    @JsonProperty("IVPCSM__Date_Due__c")
    @JsonAlias({"DIVPCSM__Date_Due__c"})
    private String reportDateDue;

    @JsonProperty("IVPCSM__Central_Receipt_Date_v1__c")
    @JsonAlias({"DIVPCSM__Central_Receipt_Date_v1__c","DIVPBASE__Central_Receipt_Date_v1__c","IVPBASE__Central_Receipt_Date_v1__c"})
    private String centralReceiptDate;

    @JsonProperty("IVPCSM__Date_Scheduled__c")
    @JsonAlias({"DIVPCSM__Date_Scheduled__c"})
    private String scheduledDate;

    @JsonProperty("IVPCSM__Date_Acknowledged__c")
    @JsonAlias({"IVPCSM__Date_Acknowledged__c", "DIVPCSM__Date_Acknowledged__c"})
    private String acknowledgmentDate;

    @JsonProperty("IVPCSM__Date_Submitted__c")
    @JsonAlias({"DIVPCSM__Date_Submitted__c"})
    private String reportDateSubmitted;

    @JsonProperty("IVPCSM__Date_Approved__c")
    @JsonAlias({"DIVPCSM__Date_Approved__c"})
    private String reportDateApproved;

    @JsonProperty("IVPCSM__Date_Transmitted__c")
    @JsonAlias({"DIVPCSM__Date_Transmitted__c"})
    private String reportDateTransmitted;

    @JsonProperty("IVPCSM__Date_Generated__c")
    @JsonAlias({"DIVPCSM__Date_Generated__c"})
    private String reportDateGenerated;

    @JsonProperty("IVPCSM__MDN_Received_Date__c")
    @JsonAlias({"DIVPCSM__MDN_Received_Date__c"})
    private String reportMdnReceivedDate;

    @JsonProperty("IVPCSM__Date_Submission_Initiated__c")
    @JsonAlias({"DIVPCSM__Date_Submission_Initiated__c"})
    private String reportDateSubmissionInitiated;

    @JsonProperty("IVPCSM__Date_Transmitted_by_Sender_Gateway__c")
    @JsonAlias({"DIVPCSM__Date_Transmitted_by_Sender_Gateway__c"})
    private String reportDateTransmittedGateway;

    @JsonProperty("IVPCSM__Non_Submission_Reason_Text_EN__c")
    @JsonAlias({"DIVPCSM__Non_Submission_Reason_Text_EN__c"})
    private String reportNonSubmissionReason;

    @JsonProperty("IVPCSM__Justification_Text_EN__c")
    @JsonAlias({"DIVPCSM__Justification_Text_EN__c"})
    private String reportJustificationTextEN;

    @JsonProperty("IVPCSM__Approval_Justification__c")
    @JsonAlias({"DIVPCSM__Approval_Justification__c"})
    private String reportApprovalJustification;

    @JsonProperty("IVPCSM__Justification__c")
    @JsonAlias({"DIVPCSM__Justification__c"})
    private String reportJustification;

    @JsonProperty("IVPCSM__Time_Frame__c")
    @JsonAlias({"DIVPCSM__Time_Frame__c"})
    private String reportTimeFrame;

    @JsonProperty("IVPCSM__Submit_Notes__c")
    @JsonAlias({"DIVPCSM__Submit_Notes__c"})
    private String reportSubmitNotes;

    @JsonProperty("IVPCSM__Version_Type__r")
    @JsonAlias({"DIVPCSM__Version_Type__r"})
    private VersionType versionType;

    @JsonProperty("IVPCSM__Report_Type__c")
    @JsonAlias({"DIVPCSM__Report_Type__c"})
    private String reportType;

    @JsonProperty("IVPCSM__Protect_Confidentiality__c")
    @JsonAlias({"DIVPCSM__Protect_Confidentiality__c"})
    private Boolean reportProtectConfidentiality;

    @JsonProperty("DIVPCSM__Initial_Followup__c")
    @JsonAlias({"IVPCSM__Initial_Followup__c"})
    private String reportVersion;

    @JsonProperty("IVPCSM__Report_Document_Type__c")
    @JsonAlias({"DIVPCSM__Report_Document_Type__c"})
    private String reportDocumentType;

    @JsonProperty("IVPCSM__License_Number_Type__c")
    @JsonAlias({"DIVPCSM__License_Number_Type__c"})
    private String licenseNumberTypeId;

    @JsonProperty("DIVPCSM__License_v1__r")
    @JsonAlias({"IVPCSM__License_v1__r"})
    private LicenseCountry licenseCountryRegion;

    @JsonProperty("IVPCSM__License_Number__c")
    @JsonAlias({"DIVPCSM__License_Number__c"})
    private String licenseNumber;

    @JsonAlias({"IVPCSM__CaseNumber__c", "DIVPCSM__CaseNumber__c"})
    private String caseNumberNew;

    @JsonProperty("IVPCSM__CSR_Report__c")
    @JsonAlias({"IVPCSM__Report__c", "DIVPCSM__CSR_Report__c"})
    private String csrReportId;

    @JsonProperty("IVPBASE__CSR__r")
    @JsonAlias({"DIVPBASE__CSR__r"})
    private CsrCase csrProductCase;

    @JsonProperty("IVPBASE__Concentration_Strength__c")
    @JsonAlias({"DIVPBASE__Concentration_Strength__c"})
    private String concentrationStrength;

    @JsonProperty("IVPBASE__License_Country_Name__c")
    @JsonAlias({"DIVPBASE__License_Country_Name__c"})
    private String licenseCountryName;

    @JsonProperty("IVPBASE__License_Number__c")
    @JsonAlias({"DIVPBASE__License_Number__c"})
    private String productLicenseNumber;

    @JsonProperty("IVPBASE__License_Number_Type__r")
    @JsonAlias({"DIVPBASE__License_Number_Type__r"})
    private LicenseNumber productLicenseNumberType;

    @JsonProperty("IVPBASE__Concentration_Strength_Unit__r")
    @JsonAlias({"DIVPBASE__Concentration_Strength_Unit__r"})
    private Unit concentrationUnit;

    @JsonProperty("IVPCSM__Acknowledgement_Status__r")
    @JsonAlias({"DIVPCSM__Acknowledgement_Status__r"})
    private AcnowledmentStatusRefModel acknowledmenetRef;

    @JsonProperty("DIVPCORE__Form_Name_EN__c")
    @JsonAlias({"IVPBASE__Form_Name_EN__c", "DIVPBASE__Form_Name_EN__c"})
    private String reportFormName;

    @JsonProperty("DIVPCORE__Report_Status_EN__c")
    @JsonAlias({"IVPBASE__Report_Status_EN__c", "DIVPBASE__Report_Status_EN__c"})
    private String reportStatusName;

    @JsonProperty("DIVPCORE__Name_EN__c")
    @JsonAlias({"IVPBASE__Name_EN__c", "DIVPBASE__Name_EN__c"})
    private String nameDestination;

    @JsonProperty("IVPBASE__Code__c")
    @JsonAlias({"DIVPBASE__Code__c"})
    private String ackCode;

    @JsonProperty("IVPBASE__License_Code_Type_EN__c")
    @JsonAlias({"DIVPBASE__License_Code_Type_EN__c"})
    private String licenseCodeType;

    @JsonProperty("IVPCSM__docs_for_inclusion_in_final_report__c")
    @JsonAlias({"DIVPCSM__docs_for_inclusion_in_final_report__c"})
    private String docsForInclusion;

    @JsonProperty("DIVPBASE__License__r")
    @JsonAlias({"IVPBASE__License__r"})
    private LicenseName licenseNameCode;

    @JsonProperty("IVPCSM__Output_Type__c")
    @JsonAlias({"DIVPCSM__Output_Type__c"})
    private String outputType;

    @JsonAlias({"DIVPBASE__Workflow_Status__r", "IVPBASE__Workflow_Status__r"})
    private WorkflowStatus workflowStatus;

    @JsonProperty("IVPBASE__Drug_Type__c")
    @JsonAlias({"DIVPBASE__Drug_Type__c"})
    private String drugType;
}
