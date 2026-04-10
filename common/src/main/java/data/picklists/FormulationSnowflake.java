package data.picklists;

import db.queries.picklists.VwRefFormulationQueries;

import java.util.Arrays;

public enum FormulationSnowflake implements PicklistFromSnowflake{

    TABLET("615"),
    COATED_TABLET("35"),
    UNKNOWN_NOS("650"),
    SUBLINGUAL_SPRAY_PFT("593"),
    ORODISPERSIBLE_TABLET("391"),
    INJECTION_PFT("273"),
    CAPSULE_NOS("17");

    String code;

    FormulationSnowflake(String code) {
        this.code = code;
    }

    @Override
    public String getLabelLocalized() {
        return VwRefFormulationQueries.getFormulationByCode(code).getLabelLocalized();
    }

    @Override
    public String getRecordId() {
        return VwRefFormulationQueries.getFormulationByCode(code).getRecordId();
    }

    @Override
    public String getCode() {
        return code;
    }

    public static FormulationSnowflake getByCode(String code) {
        return Arrays.stream(values()).filter(el -> el.code.equals(code)).findFirst().get();
    }
}
