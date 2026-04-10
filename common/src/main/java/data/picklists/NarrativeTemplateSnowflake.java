package data.picklists;

import db.queries.picklists.VwRefNarrativeTemplateQueries;

public enum NarrativeTemplateSnowflake implements PicklistFromSnowflake {
    STUDY_NARRATIVE("STUDY"),
    SPONTANEOUS_NARRATIVE("SPON");
    String code;

    NarrativeTemplateSnowflake(String code) {
        this.code = code;
    }

    @Override
    public String getLabelLocalized() {
        return VwRefNarrativeTemplateQueries.getNarrativeTemplateByCode(code).getLabelLocalized();
    }

    public String getRecordId() {
        return VwRefNarrativeTemplateQueries.getNarrativeTemplateByCode(code).getRecordId();
    }

    @Override
    public String getCode() {
        return code;
    }

}
