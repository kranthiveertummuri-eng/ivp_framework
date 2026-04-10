package data.picklists;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum PatientRelationEnum {
    NONE("--None--"),
    PATIENT("Patient"),
    BROTHER("Brother"),
    SISTER("SISTER"),
    MOTHER("Mother"),
    FATHER("Father");

    private String name;
}