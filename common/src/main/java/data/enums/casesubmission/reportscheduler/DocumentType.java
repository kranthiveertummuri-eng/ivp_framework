package data.enums.casesubmission.reportscheduler;

import lombok.AllArgsConstructor;
import lombok.Getter;

@AllArgsConstructor
@Getter
public enum DocumentType {
    FINAL("FINAL"),
    DRAFT("DRAFT");

    private final String documentType;
}
