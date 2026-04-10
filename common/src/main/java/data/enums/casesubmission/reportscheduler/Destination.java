package data.enums.casesubmission.reportscheduler;

public enum Destination {
    CLIENT_REVIEW("Client Review"),
    HA_US_FDA("US FDA"),
    HA_EMA("EMA"),
    HA_GERMANY("GERMANY"),
    HA_PMDA("PMDA"),
    HA_CANADA("CANADA"),
    HA_UNITED_KINGDOM("UNITED KINGDOM"),
    FDA_MW("FDA MW"),
    FDA("FDA"),
    FDA_PERIODIC("FDA-Periodic"),
    HEALTH_CANADA_PERIODIC("Health Canada-Periodic"),
    HEALTH_CANADA("Health Canada"),
    EMA_EVCTM("EMA-EVCTM"),
    EMA_TEST_CENTER("EMA TEST CENTER NEW"),
    HA_IRELAND("HA Ireland (receiver)"),
    HA_BELGIUM("HA Belgium (receiver)"),
    EMA_PERIODIC("EMA-Periodic"),
    SM_TEST_1("SM - Test 1 EMA R2"),
    SM_TEST_2("SM - Test 2 EMA R3"),
    SM_TEST_3("SM - Test 3 FDA R2"),
    HA_FRANCE("HA France (receiver)"),
    HA_MEXICO("HA Mexico (receiver)"),
    SM_FDA_R2("SM - FDA R2"),
    SM_TEST_4("SM - Test 4 PDF"),
    SM_EMA_R3("SM - EMA R3"),
    SM_EMA_R2("SM - EMA R2"),
    EVCTM("EVCTM"),
    EMA_EVHUMAN("EMA EVHUMAN"),
    EMA_EVHUMAN1("EMA-EVHUMAN"),
    SM_1_EMA_R2("SM - Test 1 EMA R2"),
    CP_DUMMY_DESTINATION("Case Processing - Dummy Destination"),
    EVHUMAN("EVHUMAN"),
    SWISSMEDIC("SWISSMEDIC TEST CENTER"),
    FDA_CDER("FDA CDER"),
    LP_BMS("LP BMS"),
    CDETEST("CDETEST"),
    CDE_TEST_CENTER("CDE TEST CENTER"),
    HA_FDA("HA FDA"),
    GENERIC_LP("Generic LP"),
    LP_PFIZER("LP Pfizer"),
    LP_MERCK("LP Merck"),
    ARGUSCORE("ArgusCore"),
    SDEA("SDEA Partner"),
    PTY_15("PTY-15"),
    FINLAND("HA Finland (receiver)"),
    CANADA_TEST_CENTER("CANADA TEST CENTER"),
    FDA_TEST_CENTER("FDA TEST CENTER NEW"),
    SANOFI_TEST_CENTER("Sanofi TEST CENTER"),
    NOVARIS_TEST_CENTER("Novartis TEST CENTER"),
    RR_AQA("RR-AQA"),
    EMPTY_DEST("Select an Option");

    private final String destination;

    Destination(String destination){
        this.destination = destination;
    }

    public String getDestination(){
        return destination;
    }
}