package data.picklists;

import db.queries.picklists.VwRefPicklistValueQueries;

public enum ArchiveJustificationSnowflake implements PicklistFromSnowflake {

    RECORD_NOT_FULFILLING_CRITERIA_OF_COMPLETE_AE_REPORT("INTAKE_JUSTIFICATION.ARCH_1"),
    QUERIES_PRODUCT_COMPLAINTS("INTAKE_JUSTIFICATION.ARCH_3"),
    NON_COMPANY_PRODUCT_RELATED_REPORTS("INTAKE_JUSTIFICATION.ARCH_2"),
    OTHER("INTAKE_JUSTIFICATION.OTHER");
    final String code;

    ArchiveJustificationSnowflake(String code) {
        this.code = code;
    }

    @Override
    public String getLabelLocalized() {
        return VwRefPicklistValueQueries.getValueByCode(code).getLabelLocalized();
    }

    @Override
    public String getRecordId() {
        return VwRefPicklistValueQueries.getValueByCode(code).getRecordId();
    }

    @Override
    public String getCode() {
        return code;
    }
}
