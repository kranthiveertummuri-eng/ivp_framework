package data.enums.casesubmission.reportscheduler;

public enum AlertMessages {
    REPORT_MARKED_AS_NO_SUBMIT("Report was marked as no submit."),
    REPORTS_WERE_MARKED_AS_NO_SUBMIT("Reports were marked as no submit"),
    REPORT_SCHEDULED_FOR_SUBMISSION("Report was scheduled for Submission"),
    REPORTS_WERE_SCHEDULED_FOR_SUBMISSION("Reports were scheduled for Submission"),
    REPORTS_WERE_SUCCESSFULLY_RESUBMITTED("Reports were successfully resubmitted!"),
    COMPLETE_THIS_FIELD("Complete this field."),
    DUPLICATE_REPORT("Duplicate Report configuration"),
    UNSUCCESSFUL_UPLOAD_SIZE("File size cannot exceed 2 MB"),
    FILE_SUCCESSFULLY_UPLOADED("File successfully uploaded"),
    NO_PERMISSION_TO_EDIT_TASK("You can't perform this action on this page.");

    private final String message;

    AlertMessages(String message){
        this.message = message;
    }

    public String getMessage(){
        return message;
    }
}
