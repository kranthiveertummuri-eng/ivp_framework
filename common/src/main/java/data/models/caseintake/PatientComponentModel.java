package data.models.caseintake;

import data.picklists.CountrySnowflake;
import data.picklists.YesNoUnknownNotApplicable;
import lombok.Builder;
import lombok.Data;
import lombok.With;

import java.time.LocalDate;

@Builder
@Data
@With
public class PatientComponentModel {
    private String id;
    private String dateOfBirth;
    private Integer age;
    private String unit;
    private String gender;
    private String genderIdentification;
    private String firstName;
    private String middleName;
    private String lastName;
    private String wasAnAutopsyPerformed;
    private String lastMenstrualPeriod;
    private String dueDate;
    private String pregnant;
    private String initials;
    private String patientComment;
    private String patientSubjectId;
    private Double weight;
    private String pWeight;
    private String weightUnit;
    private Double height;
    private String heightUnit;
    private Integer gestation;
    private String gestationUnit;
    LocalDate dateOfBirthDate;
    String dateOfDeath;
    YesNoUnknownNotApplicable wasAnAutopsyPerformedPicklist;
    YesNoUnknownNotApplicable autopsyResultsAvailablePicklist;
    String ageAtOnset;
    String ageAtOnsetUnit;
    String ageGroup;
    String streetAddress;
    String city;
    String county;
    CountrySnowflake country;
    String countryString;
    String stateOrProvince;
    String postalCode;
    String phoneNumber;
    String emailAddress;
    String randomizationNumber;
    String dropoutReason;
    String raceNullFlavor;
    String ethnicityNullFlavor;
    String dateOfDeathNullFlavor;
    String wasAnAutopsyPerformedNullFlavor;
}
