package utils.wsc.api_query;

import data.enums.AppUser;

public interface IRefCaseCategoryQuery {
    String getCaseCategoryIdByCaseCategoryName(String caseCategoryName, AppUser user);
}
