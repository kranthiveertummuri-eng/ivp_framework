package utils.wsc.api_query;

import data.enums.AppUser;

public interface IRefBusinessUnitQuery {
    String getBusinessUnitIdByUnitName(String businessUnitName, AppUser user);
}
