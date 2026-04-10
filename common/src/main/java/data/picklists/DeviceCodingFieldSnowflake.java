package data.picklists;

import db.queries.picklists.VwRefPicklistValueQueries;

public enum DeviceCodingFieldSnowflake implements PicklistFromSnowflake {
    DEVICE_INVESTIGATOR_EVALUATION_RESULT("DEVICE_CODING_FIELD.investigator_eval_result_central"),
    DEVICE_INVESTIGATOR_HEALTH_EFFECT_IMPACT("DEVICE_CODING_FIELD.investigator_health_eff_impact_central"),
    DEVICE_IMPORTER_PROBLEM_CODE("DEVICE_CODING_FIELD.importer_device_problem_central"),
    DEVICE_INVESTIGATION_DETAILS_PROBLEM_CODE("DEVICE_CODING_FIELD.investigator_device_problem_central"),
    DEVICE_INVESTIGATOR_DEVICE_COMPONENT("DEVICE_CODING_FIELD.investigator_component_central"),
    DEVICE_INVESTIGATOR_EVALUATION_METHOD("DEVICE_CODING_FIELD.investigator_eval_method_central"),
    DEVICE_INVESTIGATOR_EVALUATION_CONCLUSION("DEVICE_CODING_FIELD.investigator_eval_conc_central"),
    DEVICE_INVESTIGATOR_HEALTH_EFFECT_CLINICAL("DEVICE_CODING_FIELD.investigator_health_eff_clin_central");
    String code;

    DeviceCodingFieldSnowflake(String code) {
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