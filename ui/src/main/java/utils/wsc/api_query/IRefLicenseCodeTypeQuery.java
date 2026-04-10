package utils.wsc.api_query;

import data.enums.AppUser;

public interface IRefLicenseCodeTypeQuery {
    String getIdByLicenseCodeTypeEn(String licenseCodeTypeEn, AppUser user);
}
