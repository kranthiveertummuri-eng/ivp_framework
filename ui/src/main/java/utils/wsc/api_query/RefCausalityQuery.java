package utils.wsc.api_query;

import data.sobjectfields.RefCausalityFields;
import data.enums.AppUser;
import utils.wsc.WSC;


public class RefCausalityQuery implements IRefCausalityQuery {

    @Override
    public String getIdByCausalityEn(String causalityEn, AppUser user) {
        String query = "SELECT " + RefCausalityFields.ID.getName() + " FROM " + RefCausalityFields.REF_CAUSALITY_SOBJECT_NAME
                + " WHERE " + RefCausalityFields.CAUSALITY_EN.getName() + " = '" + causalityEn + "'";
        return WSC.queryAsUserCached(query, user)[0].getId();
    }
}
