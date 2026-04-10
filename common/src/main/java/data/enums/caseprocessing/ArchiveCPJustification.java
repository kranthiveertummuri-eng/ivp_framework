package data.enums.caseprocessing;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum ArchiveCPJustification {
    NONE("--None--"),
    CASE_COMPLETE("Case complete"),
    OTHER("Other");

    private String name;
}
