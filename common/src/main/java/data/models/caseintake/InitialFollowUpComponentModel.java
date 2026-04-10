package data.models.caseintake;

import data.picklists.*;
import lombok.Builder;
import lombok.Data;

import java.time.LocalDate;

@Builder
@Data
public class InitialFollowUpComponentModel {
    private String localReceiptDate;
    private String centralReceiptDate;
    private String caseValidity;
    private String manufacturerReceiptDate;
    private String significantForICSRReporting;
    private String versionType;
    private String reasonForAmendmentOrNullification;
    private String otherReason;
    private String changeSummary;
    private String justificationForLateReceipt;
    private CaseCategorySnowflake caseCategory;
    private CaseTypeSnowflake caseType;
    private CountrySnowflake countryOfIncidence;
    private boolean overrideCaseSeriousness;
    private InitialFollowUp initialFollowUp;
    private LocalDate localReceiptDateDate;
    private LocalDate centralReceiptDateDate;
    private LocalDate manufacturerReceiptDateDate;
    private LocalDate initialPartnerReceiptDateDate;
    private LocalDate latestPartnerReceiptDateDate;
    private int versionNumber;
    private String changeSummaryEn;
    private boolean caseSerious;
    private boolean medicallySignificant;
    private boolean requiringIntervention;
    private boolean causedProlongedHospitalization;
    private boolean lifeThreatening;
    private boolean resultsInDeath;
    private boolean disablingIncapacitating;
    private boolean congenitalAnomalyBirthDefect;
    private boolean otherSerious;
    private MedicallyConfirmedSnowflake medicallyConfirmed;
    private CaseCausalitySnowflake caseCausality;
    private CaseListednessSnowflake CaseListedness;
    private CaseClassificationValues caseClassification;
}