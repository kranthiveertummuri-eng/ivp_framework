package data.dto;

import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.ToString;

@Builder
@Getter
@EqualsAndHashCode
@ToString
public class LocalPackageFieldsBooleanDto {

    private Boolean type;
    private Boolean csrLocalID;
    private Boolean country;
    private Boolean localLanguageForReporting;
    private Boolean caseVersion;
    private Boolean manufacturerReceiptDate;
    private Boolean primaryReporterCountry;
    private Boolean countryOfIncidence;
    private Boolean caseSerious;
    private Boolean caseCausality;
    private Boolean caseListedness;
    private Boolean medicallyConfirmed;

    // Medical Status
    private Boolean nicotineUse;
    private Boolean alcoholAbuse;
    private Boolean allergicHistory;
    private Boolean drugAbuse;
    private Boolean pacemakerUser;
    private Boolean immunodeficiency;
    private Boolean contraceptiveUser;
    private Boolean radiotherapy;
    private Boolean physiotherapy;
    private Boolean specialDiet;
    private Boolean implantUser;
    private Boolean metabolicDisease;
    private Boolean otherFreeText;

}
