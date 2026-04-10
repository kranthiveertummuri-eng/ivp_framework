package utils.wsc.api_query;

import data.sobjectfields.RefFormulationFields;
import data.enums.AppUser;
import utils.wsc.WSC;


public class RefFormulationQuery implements IRefFormulationQuery {

    @Override
    public String getIdByFormulationEn(String formulationEn, AppUser user) {
        String query = "SELECT " + RefFormulationFields.ID.getName() + " FROM " + RefFormulationFields.REF_FORMULATION_SOBJECT_NAME
                + " WHERE " + RefFormulationFields.FORMULATION_EN.getName() + " = '" + formulationEn + "'";
        return WSC.queryAsUserCached(query, user)[0].getId();
    }
}
