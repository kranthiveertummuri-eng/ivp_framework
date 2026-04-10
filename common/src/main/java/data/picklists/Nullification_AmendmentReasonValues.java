package data.picklists;

public enum
Nullification_AmendmentReasonValues {

    DUPLICATE_CASE_IS_IDENTIFIED("Duplicate Case is identified"),
    INCORRECT_WORLDWIDE_UNIQUE_CASE_IDENTIFICATION_NUMBER_USED_IN_EXISTING_CASE(" Incorrect ‘Worldwide unique Case Identification Number’ used in existing Case"),
    NO_AE_IDENTIFIED("No AE identified"),
    SENDER_SAFETY_REPORT_UNIQUE_IDENTIFIER_WAS_INCORRECT("‘Sender’s safety report unique identifier’ was incorrect"),
    NO_COMPANY_PRODUCT_ADMINISTERED("No Company Product administered"),
    NO_PATIENT_IDENTIFIED("No Patient identified"),
    FIRST_SENDER_OF_THIS_CASE_WAS_INCORRECT("‘First sender of this case’ was incorrect"),
    JP_ONLY_COMPANY_LICENSED_DRUG_IS_NOT_ADMINISTERED_AND_OTHER_COMPANYS_LICENSED_DRUG_IS_ADMINISTERED("(JP Only) Company Licensed Drug is not administered and other company’s licensed Drug is administered "),
    JP_ONLY_NO_INVESTIGATIONAL_DRUG_IS_ADMINISTERED_DUE_TO_UNBLINDING("(JP Only) No investigational Drug is administered due to unblinding"),
    JP_ONLY_PMDA_IDENTIFICATION_NUMBER_WAS_INCORRECT("(JP Only) PMDA Identification Number was incorrect"),
    OTHER("Other");
    String value;

    Nullification_AmendmentReasonValues(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }
}