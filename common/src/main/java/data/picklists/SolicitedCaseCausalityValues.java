package data.picklists;

public enum SolicitedCaseCausalityValues {
    CLINICAL_TRIAL("Clinical Trial"),
    CLINICAL_TRIAL_COMPANY("Clinical Trial - Company"),
    CLINICAL_TRIAL_NON_COMPANY("Clinical Trial - Non Company"),
    COMPASSIONATE_USE("Compassionate Use"),
    INDIVIDUAL_PATIENT_USER("Individual Patient Use"),
    INVALID_CASE_SOLICITED_NON_STUDY("Invalid Case - Solicited Non-Study"),
    INVALID_CASE_SOLICITED_STUDY("Invalid Case - Solicited Study"),
    JP_RESEARCH_REPORT_SOLI("JP_Research Report_Soli"),
    JP_SAFETY_MEASURE_INFO_SOLI("JP_Safety Measure Info_Soli"),
    NON_INTERVENTIONAL_STUDY_SOLICITED("Non-Interventional Study (Solicited)"),
    OTHER_STUDY_COMPANY("Other Study - Company"),
    OTHER_STUDY_NON_COMPANY("Other Study - Non Company"),
    PATIENT_PROGRAM("Patient Program"),
    POST_MARKETING_CLINICAL_TRIAL("Post Marketing Clinical Trial"),
    POST_MARKETING_NON_ICH_CLINICAL_TRIAL("Post Marketing Non ICH Clinical trial"),
    POST_MARKETING_SURVILLANCE("Post Marketing Surveillance"),
    REGISTRY("Registry"),
    SOLICITED_MARKET_RESEARCH_PROG("Solicited - Market Research Prog"),
    SOLICITED_PATIENT_SUPPORT_PROG("Solicited - Patient Support Prog"),
    SOLICITED_LITERATURE("Solicited Literature"),
    SOLICITED_NON_SPONSORED_CLINICAL_TRIAL("Solicited non-sponsored Clinical Trial"),
    SOLICITED_REPORT("Solicited Report"),
    SPONSORED_TRIAL("Sponsored Trial"),
    STUDY_LITERATURE("Study Literature");


    String value;

    SolicitedCaseCausalityValues(String value)
    {
        this.value=value;
    }

    public String getValue() {
        return value;
    }


}