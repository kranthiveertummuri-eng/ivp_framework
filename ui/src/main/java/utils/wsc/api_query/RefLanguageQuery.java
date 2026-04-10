package utils.wsc.api_query;

import data.enums.AppUser;
import data.sobjectfields.RefLanguageFields;
import data.sobjectfields.RefReportFormFields;
import utils.wsc.WSC;


public class RefLanguageQuery implements IRefLanguageQuery {
    @Override
    public String getIdByLanguageEn(String languageEn, AppUser user) {
        String query = "SELECT " + RefLanguageFields.ID.getName() + " FROM " + RefLanguageFields.REF_LANGUAGE_SOBJECT_NAME
                + " WHERE " + RefLanguageFields.LANGUAGE_NAME_EN.getName() + " = '" + languageEn + "'";
        return WSC.queryAsUserCached(query, user)[0].getId();
    }
}
