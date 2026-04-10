package data.picklists;

public enum UnSolicitedCaseCausalityValues {

    INVALID_CASE_UNSOLICITED("Invalid Case - Unsolicited"),
    JP_RESEARCH_REPORT_UNSOLI("JP_Research Report_Unsoli"),
    JP_SAFETY_MEASURE_INFO_UNSOLI("JP_Safety Measure Info_Unsoli"),
    LEGAL("Legal"),
    LITERATURE("Literature"),
    LITERATURE_AFFILIATES("Literature - Affiliates"),
    LITERATURE_CCDS("Literature - CCDS"),
    LITERATURE_COMARKETER("Literature – Comarketer"),
    LITERATURE_MLM("Literature - MLM"),
    LITERATURE_OTHER("Literature - Other"),
    LITERATURE_UNSPECIFIED("Literature - Unspecified"),
    LITERATURE_WEEKLY_SEARCHES("Literature - Weekly Searches"),
    MULTIPLE_PATIENTS("Multiple Patients"),
    NON_INTERVENTIONAL_STUDY_UNSOLICITED("Non-Interventional Study (UnSolicited)"),
    NOT_AVAILABLE_TO_SENDER("Not Available to Sender"),
    OTHER("Other"),
    REGULATORY_AUTHORITY("Regulatory Authority"),
    SOCIAL_MEDIA("Social Media"),
    SPONTANEOUS("Spontaneous"),
    SPONTANEOUS_LITERATURE("Spontaneous Literature"),
    STIMULATED_SPONTANEOUS("Stimulated Spontaneous"),
    UNSOLICITED_LITERATURE("Unsolicited Literature"),
    US_COMBO_PRODUCT("US Combo Product"),
    VETERINARY("Veterinary"),
    SPONTANEOUS_COMPASSIONATE_USE("Spontaneous Compassionate Use"),
    SPONTANEOUS_NAMED_PATIENT_USE("Spontaneous Named Patient Use");



    String value;

    UnSolicitedCaseCausalityValues(String value)
    {
        this.value=value;
    }

    public String getValue() {
        return value;
    }
}