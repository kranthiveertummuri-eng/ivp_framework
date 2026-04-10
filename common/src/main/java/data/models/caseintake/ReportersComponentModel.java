package data.models.caseintake;

import data.picklists.CountrySnowflake;
import lombok.Builder;
import lombok.Data;
import lombok.With;
import lombok.experimental.Wither;

@With
@Builder
@Data
public class ReportersComponentModel {
    private String id;
    private Boolean primaryReporter;
    private CountrySnowflake country;
    private String countryCode;
    private String firstName;
    private String lastName;
    private String reportSource;
    private String qualification;
    private String countryNFValue;
    private String qualificationNFValue;
    private String phoneNumber;
    private String phoneNumberNFValue;
    private String reporterSectionValue;
    private String reporterSourceOther;
    private String contactCorrespondence;
    private String stateOrProvince1;
    private String stateOrProvince2;
    private String middleName;
    private String title;
    private String qualificationDetail;
    private String organisation;
    private String postalCode;
    private String city;
    private String street;
    private String department;

    private String countryString;
    private String stateOfProvince;
    private String contactForCorrespondence;
    private Boolean protectConfidentiality;

    private String email;
    private String emailAddressNullFlavor;
    private String organizationInstitution;
    private String streetAddress1;
    private String streetAddress2;
    private String county;
    private String reporterId;
    private String faxNumber;
    private String reportSentToHaByReporter;
    private String institutionId;

    private Boolean titleNullFlavor;
    private Boolean firstNameNullFlavor;
    private Boolean middleNameNullFlavor;
    private Boolean lastNameNullFlavor;
    private String initialFirstNameAndLastName;
}