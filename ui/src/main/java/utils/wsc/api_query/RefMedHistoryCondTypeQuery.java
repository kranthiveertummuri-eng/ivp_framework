package utils.wsc.api_query;

import data.sobjectfields.RefMedHistoryCondTypeFields;
import data.enums.AppUser;
import utils.wsc.WSC;


public class RefMedHistoryCondTypeQuery implements IRefMedHistoryCondTypeQuery {

    @Override
    public String getIdByConditionTypeEn(String conditionTypeEn, AppUser user) {
        String query = "SELECT " + RefMedHistoryCondTypeFields.ID.getName() + " FROM " + RefMedHistoryCondTypeFields.REF_MED_HISTORY_COND_TYPE_SOBJECT_NAME
                + " WHERE " + RefMedHistoryCondTypeFields.CONDITION_TYPE_EN.getName() + " = '" + conditionTypeEn + "'";
        return WSC.queryAsUserCached(query, user)[0].getId();
    }

}
