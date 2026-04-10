package data.enums.caseintake;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum Elements {
    INPUT("Input"),
    COMBOBOX("Combobox"),
    CHECKBOX("Checkbox"),
    TEXTAREA("Textarea");

    private String name;
}
