package utils.wsc.api_query;

import data.sobjectfields.RefGenderFields;
import data.enums.AppUser;
import utils.wsc.WSC;


public class RefGenderQuery implements IRefGenderQuery {
    @Override
    public String getIdByGenderEn(String genderEn, AppUser user) {
        String query = "SELECT " + RefGenderFields.ID.getName() + " FROM " + RefGenderFields.REF_GENDER_SOBJECT_NAME
                + " WHERE " + RefGenderFields.GENDER_EN.getName() + " = '" + genderEn + "'";
        return WSC.queryAsUserCached(query, user)[0].getId();
    }

}
