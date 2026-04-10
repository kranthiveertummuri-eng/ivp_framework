package data.enums.casesubmission.reportscheduler;

public enum DateTypeFields {
    APPROVED_DATE_FIELD("__Date_Approved__c"),
    SCHEDULED_DATE_FIELD("__Date_Scheduled__c"),
    DATE_SUBMITTED_FIELD("__Date_Submitted__c"),
    DATE_SUBMISSION_INITIATED_FIELD("__Date_Submission_Initiated__c"),
    DATE_TRANSMITTED_GATEWAY("__Date_Transmitted_by_Sender_Gateway__c"),
    DATE_MDN_RECEIVED("__MDN_Received_Date__c"),
    DATE_DOCUMENT_ADDED("__Date_Added__c"),
    DATE_ACKNOWLEDGED_FIELD("__Date_Acknowledged__c");

    private final String dateTypeField;

    DateTypeFields(String dateTypeField){
        this.dateTypeField = dateTypeField;
    }

    public String getDateTypeField(){
        return dateTypeField;
    }
}
