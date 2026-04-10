package data.picklists;

import db.queries.picklists.VwRefCountryQueries;
import db.queries.picklists.VwRefDocumentTypeQueries;

public enum DocumentTypeSnowflake implements PicklistFromSnowflake {
    ACK_OF_RECEIPT("14"),
    E2B_DECODED_FILE("32"),
    SAE_REPORT("23"),
    MRI("16"),
    SUMMARY_OF_FOLLOW_UP_MERGING("28"),
    OTHER("24"),
    FDA_REQUESTED_DOCUMENT("26"),
    EVALUATION_SUMMARY("29"),
    SOURCE_DOCUMENT_REDACTED("12"),
    LABORATORY_REPORT("19"),
    REQUESTED_SOURCE_DOCUMENT("10"),
    ECG_STRIP("3"),
    LITERATURE_ABSTRACT("8"),
    PMDA_ATTACHMENT("27"),
    LITERATURE_REFERENCE("6"),
    CT("17"),
    HOSPITAL_RECORD("20"),
    PTC_INVESTIGATION("13"),
    ULTRASOUND("18"),
    INVESTIGATIONAL_RESULTS("7"),
    SOURCE_ICSR_XML("30"),
    EMA_REQUESTED_DOCUMENT("25"),
    E2B_DIFFERENCES_REPORT("1"),
    SOURCE_DOCUMENT_TRANSLATED("11"),
    X_RAY("15"),
    PRODUCT_COMPLAINT("21"),
    PHOTOGRAPH("5"),
    RECALL("22"),
    E2B_ADDITIONAL_DOCUMENTS("31"),
    LITERATURE_FULL_ARTICLE("9"),
    AUTOPSY_REPORT("2"),
    CHEST_X_RAY("4");

    String code;

    DocumentTypeSnowflake(String code) {
        this.code = code;
    }


    @Override
    public String getLabelLocalized() {
        return VwRefDocumentTypeQueries.getDocumentTypeByCode(code).getLabelLocalized();
    }

    public String getRecordId() {
        return VwRefCountryQueries.getCountryByCode(code).getRecordId();
    }

    @Override
    public String getCode() {
        return code;
    }

}
