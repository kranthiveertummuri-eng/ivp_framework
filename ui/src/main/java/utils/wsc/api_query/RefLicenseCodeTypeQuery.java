package utils.wsc.api_query;

import data.sobjectfields.RefLicenseCodeTypeFields;
import data.enums.AppUser;
import utils.wsc.WSC;


public class RefLicenseCodeTypeQuery implements IRefLicenseCodeTypeQuery {

    @Override
    public String getIdByLicenseCodeTypeEn(String licenseCodeTypeEn, AppUser user) {
        String query = "SELECT " + RefLicenseCodeTypeFields.ID.getName() + " FROM " + RefLicenseCodeTypeFields.REF_LICENSE_CODE_TYPE_SOBJECT_NAME
                + " WHERE " + RefLicenseCodeTypeFields.LICENSE_CODE_TYPE_EN.getName() + " = '" + licenseCodeTypeEn + "'";
        return WSC.queryAsUserCached(query, user)[0].getId();
    }
}
