package utils.wsc.api_query;

import data.enums.AppUser;

public interface IRefCountryQuery {
    String getCountryIdByCountryName(String countryName, AppUser user);
}
