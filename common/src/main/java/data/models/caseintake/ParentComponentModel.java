package data.models.caseintake;

import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.ToString;

import java.util.List;


@Builder
@Getter
@EqualsAndHashCode
@ToString
public class ParentComponentModel {
    String initials;
    String dateOfBirth;
    Integer age;
    String ageUnit;
    String gender;
    Double weight;
    String weightUnit;
    Double height;
    String heightUnit;
    String ageGroup;
    String comment;
    String lastMenstrualPeriod;
    Boolean protectConfidentiality;
    String substanceName;
    String strength;
    String strengthUnit;
    String substanceTermIDVersion;
    String substanceTermID;
    String pregnant;
    List<String> races;
    private String dueDate;
    private String firstName;
}