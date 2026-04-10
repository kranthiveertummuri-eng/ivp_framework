package data.sobjectfields;

import data.SystemProperties;
import utils.TestContext;

public enum IntakeFields implements SObjectFields {

    ID("Id", "Id"),
    NAME("Name", "Name"),
    OWNER_ID("OwnerId", "Case Owner"),
    CASE_CATEGORY(SystemProperties.NAMESPACE_CI + "__Ref_Case_Category__c", "Case Category"),
    CASE_TYPE(SystemProperties.NAMESPACE_CI + "__Case_Type__c", "Case Type"),
    LOCAL_RECEIPT_DATE(SystemProperties.NAMESPACE_CI + "__Local_Receipt_Date_v1__c", "Local Receipt Date"),
    MANUFACTURER_RECEIPT_DATE(SystemProperties.NAMESPACE_CI + "__Manufacturer_Receipt_Date_v1__c", "Manufacturer Receipt Date"),
    FIRST_DOSE(SystemProperties.NAMESPACE_CORE + "__First_Dose__c", "First Dose"),
    EXPIRATION_DATE(SystemProperties.NAMESPACE_CORE + "__Expiry_Date__c", "Expiration Date"),
    IS_STATUS_INVALID(SystemProperties.NAMESPACE_CI + "__Is_Status_Invalid__c", "Is Status Invalid"),
    ARCHIVED(SystemProperties.NAMESPACE_CI + "__Archived__c", "Archived"),
    ARCHIVE_DATE(SystemProperties.NAMESPACE_CI + "__Archive_Date__c", "Archive Date"),
    ARCHIVE_JUSTIFICATION(SystemProperties.NAMESPACE_CI + "__Archive_Justification__c", "Archive Justification"),
    JUSTIFICATION_OTHER(SystemProperties.NAMESPACE_CI + "__Justification_Other" + TestContext.getLocalizationPrefix() + "__c", "Justification Other"),
    STATUS(SystemProperties.NAMESPACE_CI + "__Status__c", "Status"),
    PROCESSING_ERROR(SystemProperties.NAMESPACE_CI + "__Processing_Errors__c", "Processing Errors"),
    INBOX(SystemProperties.NAMESPACE_CI + "__Inbox__c", "Inbox item"),
    PROCESSING_ERROR_TYPE(SystemProperties.NAMESPACE_CI + "__Processing_Error_Type__c", "Processing Error Type"),
    BUSINESS_UNIT(SystemProperties.NAMESPACE_CI + "__Business_Unit__c","Business Unit"),
    JUSTIFICATION_TYPE(SystemProperties.NAMESPACE_CI +"__Justification_Type__c","Justification Type"),
    JUSTIFICATION_TEXT_EN(SystemProperties.NAMESPACE_CI +"__Justification_Other_EN__c", "Justification Other EN"),
    JUSTIFICATION(SystemProperties.NAMESPACE_CI+"__yyJustification__c", "Justification");


    public static final String INTAKE_SOBJECT_NAME = SystemProperties.NAMESPACE_CI + "__Intake__c";

    private String name;
    private String label;

    IntakeFields(String name, String label) {
        this.name = name;
        this.label = label;
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public String getLabel() {
        return label;
    }

}
