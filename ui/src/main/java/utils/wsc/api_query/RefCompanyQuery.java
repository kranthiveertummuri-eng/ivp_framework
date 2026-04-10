package utils.wsc.api_query;

import data.sobjectfields.RefCompanyFields;
import data.enums.AppUser;
import utils.wsc.WSC;


public class RefCompanyQuery implements IRefCompanyQuery {

    @Override
    public String getIdByCompanyNameEn(String companyNameEn, AppUser user) {
        String query = "SELECT " + RefCompanyFields.ID.getName() + " FROM " + RefCompanyFields.REF_COMPANY_SOBJECT_NAME
                + " WHERE " + RefCompanyFields.COMPANY_NAME_EN.getName() + " = '" + companyNameEn + "'";
        return WSC.queryAsUserCached(query, user)[0].getId();
    }
}
