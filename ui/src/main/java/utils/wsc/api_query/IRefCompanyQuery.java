package utils.wsc.api_query;

import data.enums.AppUser;

public interface IRefCompanyQuery {
    String getIdByCompanyNameEn(String companyNameEn, AppUser user);
}
