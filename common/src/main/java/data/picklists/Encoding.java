package data.picklists;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
@Deprecated
public enum Encoding {
    NOT_STARTED("Not Started"),
    IN_PROGRESS("In Progress"),
    SUCCESS("encoding-success"),
    ENCODED("product_encoded"),
    NOT_CODED("product_not_encoded"),
    FAILED("encoding-failed");

    private final String name;
}
