package data.enums.casesubmission;

import lombok.AllArgsConstructor;
import lombok.Getter;
@Getter
@AllArgsConstructor
public enum DocumentTableColumns {
    DOCUMENT_TYPE("Document Type"),
    FILE_NAME("File Name"),
    DESCRIPTION("Description"),
    DATE_ADDED("Date Added (GMT)");

    private final String columnName;
}
