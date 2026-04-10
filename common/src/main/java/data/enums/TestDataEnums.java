package data.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum TestDataEnums {

    JIRA_IDs(0),
    CSR_ID(1),
    CASE_NUMBER(2),
    CSR_NUMBER(3),
    INTAKE_ID(4),
    INTAKE_NUMBER(5),
    STATUS(6);

    private int columIndex;
}