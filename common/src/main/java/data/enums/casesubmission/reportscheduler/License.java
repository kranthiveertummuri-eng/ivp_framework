package data.enums.casesubmission.reportscheduler;

public enum  License {
    LICENSE_296("50580-296"),
    LICENSE_438("50580-438"),
    LICENSE_299("50580-299"),
    LICENSE_612("50580-612"),
    PANDA_1234("PANDA-1234"),
    PMA("PMA"),
    CTA("CTA"),
//    IND_WD444212("IND-WD444212; Wonder Drug Salt; Starch"),
    IND_WD444212("IND-WD444212; Starch; Wonder Drug Salt"),
    MPID_J32456("MPID-J32456; Wonder Drug Substance; Starch"),
    BLA_123("BLA-123"),
    CTA_456_789("CTA-456-789; Balsamic vinegar; Agar jelly; IVP Ingredient 1; Starch; Paracetamol; Quail eggs"),
    ANDA_12345("ANDA-12345; Pfizer Covid19 Vaccine"),
    BLA_COVID("BLA-COVID-0001; AZ Covid19 Vaccine"),
    PFIZER_COVID_VACCINE("Pfizer Covid19 Vaccine "),
    COVID_EUDRACT_1("COVID EUDRACT 1"),
    RANDOM("random"),
    STARCH("Starch"),
    INVESTIGATION_VACCINE("Investigational Vaccine"),
    INVESTIGATION_DRUG("Investigational Drug"),
    MARKETED_DRUG("Marketed Drug"),
    MARKETED_DEVICE("Marketed Device"),
    EMPTY_LICENSE(""),
    FR_98543_MKT("FR-98543 | FR | 510K-FLOSS-2021 | MKT"),
    HC_2020_MKT_0001_CA("HC-2020-MKT-0001 | CA");

    private final String license;

    License(String license){
        this.license = license;
    }

    public String getLicense(){
        return license;
    }
}