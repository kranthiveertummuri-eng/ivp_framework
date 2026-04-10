package data.enums.reports;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum MergeReportColorCoding {

    RED("F8C8C8"),
    LIGHT_RED("F9E7E7"),
    WHITE("FFFFFF"),
    GREEN("C8F6E0"),
    LIGHT_GREEN("E9F9F1"),
    GREY("D4D5D9");

    private String color;
}