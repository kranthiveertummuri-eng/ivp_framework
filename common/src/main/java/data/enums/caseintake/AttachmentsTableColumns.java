package data.enums.caseintake;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum AttachmentsTableColumns {
    DOCUMENT_NAME("Document Name"),
    TYPE("Type"),
    DATE_ADDED("Date Added"),
    DESCRIPTION("Description");

    private String name;

}