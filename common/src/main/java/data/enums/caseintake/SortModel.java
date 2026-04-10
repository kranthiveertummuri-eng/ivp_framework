package data.enums.caseintake;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum SortModel {
    ASC("Sorted Ascending"),
    DESC("Sorted Descending");

    private final String name;
}

