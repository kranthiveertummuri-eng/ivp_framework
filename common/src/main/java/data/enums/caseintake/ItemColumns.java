package data.enums.caseintake;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum ItemColumns {
    ARCHIVED("Archived"),
    ARCHIVE_DATE("Date Archived"),
    ARCHIVE_JUSTIFICATION_OTHER("Archive Justification Other"),
    ARCHIVE_JUSTIFICATION("Archive Justification");

    public final String name;
}