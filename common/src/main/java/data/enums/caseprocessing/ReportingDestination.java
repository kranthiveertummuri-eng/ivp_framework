package data.enums.caseprocessing;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum ReportingDestination {

    HA_GERMANY_RECEIVER("HA Germany (receiver)"),
    FDA("FDA"),
    ;

    private final String name;
}
