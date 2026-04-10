package data.enums.casesubmission.reportscheduler;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum OutputType {
    DRAFT("DRAFT"),
    FINAL("FINAL");

    private String type;
}