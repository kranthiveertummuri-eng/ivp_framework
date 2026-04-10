package utils.wsc.api_query;

import data.sobjectfields.RefStrengthUnitFields;
import data.enums.AppUser;
import utils.wsc.WSC;


public class RefStrengthUnitQuery implements IRefStrengthUnitQuery {

    @Override
    public String getIdByUnitEn(String unitEn, AppUser user) {
        String query = "SELECT " + RefStrengthUnitFields.ID.getName() + " FROM " + RefStrengthUnitFields.REF_STRENGTH_UNIT_SOBJECT_NAME
                + " WHERE " + RefStrengthUnitFields.UNIT_EN.getName() + " = '" + unitEn + "'";
        return WSC.queryAsUserCached(query, user)[0].getId();
    }
}
