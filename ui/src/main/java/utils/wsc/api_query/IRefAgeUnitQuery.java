package utils.wsc.api_query;

import data.enums.AppUser;

public interface IRefAgeUnitQuery {
    String getIdByAgeUnitEn(String countryName, AppUser user);
}
