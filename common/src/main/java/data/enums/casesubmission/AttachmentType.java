package data.enums.casesubmission;

import lombok.AllArgsConstructor;
import lombok.Getter;

@AllArgsConstructor
@Getter
public enum AttachmentType {
    ACKNOWLEDGEMENT("Acknowledgement of Receipt", "Acknowledgement of Receipt"),
    SUBMISSION("Documentation of Submission", "Documentation of Submission"),
    INVESTIGATION("Investigation Documentation", "Investigation Documentation"),
    DECODED_VIEWER("DECODED_VIEWER", "Decoded Report Viewer"),
    VALIDATION_REPORT("VALIDATION_REPORT", "Validation Report"),
    REPORT("REPORT", "Report Output"),
    NONE("--None--", "None"),
    SELECT_AN_OPTION("Select an Option", "Select Option"),
    OTHER("Other", "Other");

    private final String attachmentType;
    private final String attachmentName;
}