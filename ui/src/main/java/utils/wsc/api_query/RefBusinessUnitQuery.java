package utils.wsc.api_query;

import data.enums.AppUser;

import data.sobjectfields.RefBusinessUnitFields;
import utils.wsc.WSC;

import static data.sobjectfields.RefBusinessUnitFields.ID;
import static data.sobjectfields.RefBusinessUnitFields.REF_BUSINESS_UNIT_SOBJECT_NAME;


public class RefBusinessUnitQuery implements IRefBusinessUnitQuery {

    @Override
    public String getBusinessUnitIdByUnitName(String businessUnitName, AppUser user) {
        String query = "SELECT " + ID.getName() + " FROM " + REF_BUSINESS_UNIT_SOBJECT_NAME
                + " WHERE " + RefBusinessUnitFields.NAME_EN.getName() + " = '" + businessUnitName + "'";
        return WSC.queryAsUser(query, AppUser.SYSTEM_ADMIN_USER)[0].getId();
    }
}
