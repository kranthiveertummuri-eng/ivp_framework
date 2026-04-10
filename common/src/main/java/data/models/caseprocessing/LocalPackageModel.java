package data.models.caseprocessing;

import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.ToString;

@Builder
@Getter
@EqualsAndHashCode
@ToString
public class LocalPackageModel {

    private String csrLocalID;
    private String country;
    private String localLanguageForReporting;
    private String caseVersion;
    private String manufacturerReceiptDate;
    private String primaryReporterCountry;
    private String countryOfIncidence;
    private Boolean caseSerious;
    private String caseCausality;
    private String caseListedness;
    private String medicallyConfirmed;
    private String status;
    private String owner;

}
