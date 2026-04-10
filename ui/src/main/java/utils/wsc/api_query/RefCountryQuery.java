package utils.wsc.api_query;

import data.enums.AppUser;
import utils.wsc.WSC;

import static data.sobjectfields.RefCountryFields.*;

public class RefCountryQuery implements IRefCountryQuery {
    @Override
    public String getCountryIdByCountryName(String countryName, AppUser user) {
        String query = "SELECT " + ID.getName() + " FROM " + REF_COUNTRY_SOBJECT_NAME
                + " WHERE " + COUNTRY_NAME_LOCALIZED.getName() + " = '" + countryName + "'";
        return WSC.queryAsUserCached(query, user)[0].getId();
    }
}
