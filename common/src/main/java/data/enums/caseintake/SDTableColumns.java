package data.enums.caseintake;

import lombok.AllArgsConstructor;
import utils.LocalizationUtils;

import static helpers.EnvironmentHelper.ENV;

@AllArgsConstructor
public enum SDTableColumns {
    SELECT_FOR_PREVIEWING(ENV.getRelease().equalsIgnoreCase("2020R3") ? "Select for Previewing" : "Preview"),
    PROTECTED("Protected"),
    ADD_TO_ALL_GROUPS("Add to All Groups"),
    SEND_FOR_PROCESSING("Send for Processing"),
    STORAGE_FILE_TYPE("Storage File Type"),
    FILE_NAME("File Name"),
    CREATED_DATE("Created Date"),
    DOCUMENT_STATUS("Document Status"),
    STATUS_DESCRIPTION("Status Description"),
    E2B_FILE_TYPE("E2B File Type"),
    REASON("Reason"),
    DOCUMENT_EXTRACTION_FORM_TYPE("Document Extraction: Form Type"),
    IS_REDACTED("Is Redacted"),
    JUSTIFICATION("Justification"),
    DOCUMENT_VALIDITY("Document Validity"),
    IS_TRANSLATION_REQUIRED(ENV.getRelease().equalsIgnoreCase("2020R3") ? "Is Translation Required" : "Translate?"),
    GROUP_NAME("Group Name"),
    INTAKE("Intake item#"),
    TRIAGE_STATUS("Triage status"),
    INVALID_JUSTIFICATION("Invalid Justification"),
    PRIMARY_REPORTER_COUNTRY("Primary Reporter Country"),
    PRIMARY_SUSPECT_PRODUCT("Primary Suspect Product");

    private final String column;

    public String getColumn(){
        return LocalizationUtils.translate(column);
    }
}
