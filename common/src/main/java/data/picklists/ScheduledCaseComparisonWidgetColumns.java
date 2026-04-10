package data.picklists;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum ScheduledCaseComparisonWidgetColumns {
    SCHEDULED_NO("Scheduled #"),
    CASE_NUMBER("Case Number"),
    INTAKE_NUMBER("Intake Number"),
    SCHEDULED_DATE("Scheduled Date"),
    STATUS("Status");

    private String name;
}