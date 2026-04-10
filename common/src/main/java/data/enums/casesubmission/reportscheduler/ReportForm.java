package data.enums.casesubmission.reportscheduler;

public enum ReportForm {
    CIOMS("CIOMS"),
    CIOMS_I("CIOMS-I"),
    CIOMS_I_LOCAL("CIOMS-I Local"),
    E2B_R2("E2B R2"),
    E2B_R2_EMA("E2B R2 EMA"),
    E2B_R2_FDA("E2B R2 FDA"),
    E2B_R3("E2B R3"),
    E2B("E2B"),
    MEDWATCH("MedWatch"),
    E2B_R3_EMA("E2B R3 EMA"),
    E2B_R2_CANADA("E2B R2 HA CANADA"),
    SM_EMA_R3("SM - EMA R3"),
    SM_FDA_R2("SM - FDA R2"),
    EU_MIR("EU MIR"),
    CANADIAN_DEVICE_FORM("Canadian Device Form"),
    E2B_R2_SWISSMEDIC("E2B R2 HA SWISSMEDIC"),
    CANADIAN_EXPEDITED_FORM("Canadian Expedited Form"),
    FDA_MEDWATCH_DRUG("FDA MedWatch Drug"),
    FDA_MEDWATCH_DEVICE("FDA MedWatch Device"),
    FDA_MEDWATCH("FDA MedWatch"),
    FDA_EVAERS("FDA eVAERs"),
    FDA("FDA"),
    PMDA("PMDA "),
    MED_WATCH("MEDWATCH"),
    EMPTY_REPORT_FORM(""),
    PMDA_FORM_2_1("PMDA Form 2-1"),
    PMDA_FORM_2_2("PMDA Form 2-2"),
    PMDA_FORM_2_3("PMDA Form 2-3"),
    PMDA_FORM_2_4("PMDA Form 2-4"),
    PMDA_FORM_2_5("PMDA Form 2-5"),
    NEW_REPORT_FORM("New Report Form"),
    E2B_R3_FDA_EMDR("E2B R3 FDA eMDR");
    private final String reportForm;

    ReportForm(String reportForm){
        this.reportForm = reportForm;
    }

    public String getReportForm(){
        return reportForm;
    }
}