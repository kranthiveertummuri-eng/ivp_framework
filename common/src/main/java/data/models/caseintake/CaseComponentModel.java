package data.models.caseintake;

import data.enums.AppUser;
import data.picklists.*;
import data.enums.caseprocessing.ArchiveCPJustification;
import lombok.*;

@Builder
@Getter
@Setter
@EqualsAndHashCode
@ToString
public class CaseComponentModel {

    private String caseId;
    private String caseNumber;
    private AppUser caseOwner;
    private CountrySnowflake countryOfIncidence;
    private CaseTypeSnowflake caseType;
    private CaseCategorySnowflake caseCategory;
    private PeriodicReportingCaseTypeSnowflake periodicReportingCaseType;
    private BusinessUnit businessUnit;

    private CaseValidity caseValidity;
    private InvalidJustificationSnowflake invalidJustification;
    private String invalidCaseDescription;
    private String localReceiptDate;
    private String centralReceiptDate;
    private String manufacturerReceiptDate;
    private String caseListedness;
    private Boolean isOverrideSeriousnessChecked;
    private Boolean isMedicallySignificant;
    private String caseSeriousnessJustification;
    private ArchiveCPJustification caseArchive;
    private String caseArchiveJustificationOther;
    private String aggregateReportingCaseType;
    private Boolean otherSerious;
    private Boolean medicallySignificant;
    private Boolean requiringIntervention;
    private Boolean caseSerious;
    private String mrdJustification;
    private String mrdJustificationDescription;
    private Boolean resultsInDeath;
    private Boolean disablingIncapacitating;
    private Boolean congenitalAnomalyBirthDefect;
    private Boolean causedProlongedHospitalization;
    private Boolean lifeThreatening;
    private MedicallyConfirmedSnowflake medicallyConfirmed;
    private CaseCausalitySnowflake caseCausality;
    private CaseClassificationValues caseClassification;
    private CaseStatus workflowState;


}