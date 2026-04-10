package utils.wsc.api_query;

import data.enums.AppUser;

public interface IRefLicenseTypeQuery {
    String getIdByLicenseTypeEn(String licenseTypeEn, AppUser user);
}
