package data.picklists;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum ScheduledCaseComparisonStatus {
    IN_PROGRESS("In Progress"),
    COMPARE("Compare");

    private String name;
}