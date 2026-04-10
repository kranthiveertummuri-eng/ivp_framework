package utils.wsc.api_query;

import data.sobjectfields.RefAgeUnitFields;
import data.enums.AppUser;
import utils.wsc.WSC;

public class RefAgeUnitQuery implements IRefAgeUnitQuery {
    @Override
    public String getIdByAgeUnitEn(String ageUnitEn, AppUser user) {
        String query = "SELECT " + RefAgeUnitFields.ID.getName() + " FROM " + RefAgeUnitFields.REF_AGE_UNIT_SOBJECT_NAME
                + " WHERE " + RefAgeUnitFields.AGE_UNIT_EN.getName() + " = '" + ageUnitEn + "'";
        return WSC.queryAsUserCached(query, user)[0].getId();
    }
}
