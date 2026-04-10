package utils.wsc.api_query;

import data.sobjectfields.RefLicenseTypeFields;
import data.enums.AppUser;
import utils.wsc.WSC;


public class RefLicenseTypeQuery implements IRefLicenseTypeQuery {

    @Override
    public String getIdByLicenseTypeEn(String licenseTypeEn, AppUser user) {
        String query = "SELECT " + RefLicenseTypeFields.ID.getName() + " FROM " + RefLicenseTypeFields.REF_LICENSE_TYPE_SOBJECT_NAME
                + " WHERE " + RefLicenseTypeFields.LICENSE_TYPE_EN.getName() + " = '" + licenseTypeEn + "'";
        return WSC.queryAsUserCached(query, user)[0].getId();
    }
}
