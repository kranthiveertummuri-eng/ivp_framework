package utils.wsc.api_query;

import data.sobjectfields.RefEventOutcomeFields;
import data.enums.AppUser;
import utils.wsc.WSC;


public class RefEventOutcomeQuery implements IRefEventOutcomeQuery {
    @Override
    public String getIdByEventOutcomeEn(String eventOutcomeEn, AppUser user) {
        String query = "SELECT " + RefEventOutcomeFields.ID.getName() + " FROM " + RefEventOutcomeFields.REF_EVENT_OUTCOME_SOBJECT_NAME
                + " WHERE " + RefEventOutcomeFields.EVENT_OUTCOME_EN.getName() + " = '" + eventOutcomeEn + "'";
        return WSC.queryAsUserCached(query, user)[0].getId();
    }

}
