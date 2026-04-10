package data.picklists;

import db.queries.picklists.VwPckCsrArCaseTypeQueries;

public enum PeriodicReportingCaseTypeSnowflake implements PicklistFromSnowflake {
    CT_SPON("CT-SPON");
    String code;

    PeriodicReportingCaseTypeSnowflake(String code) {
        this.code = code;
    }

    @Override
    public String getLabelLocalized() {
        return VwPckCsrArCaseTypeQueries.getPeriodicReportingCaseTypeByCode(code).getLabelLocalized();
    }

    public String getRecordId() {
        return VwPckCsrArCaseTypeQueries.getPeriodicReportingCaseTypeByCode(code).getRecordId();
    }

    @Override
    public String getCode() {
        return code;
    }

}
