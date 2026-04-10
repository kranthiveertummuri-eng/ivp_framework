package utils.wsc.api_query;

import data.enums.AppUser;
import data.enums.InterfaceLanguage;
import data.sobjectfields.RefCaseCategoryFields;
import utils.TestContext;
import utils.wsc.WSC;

import static data.sobjectfields.RefCaseCategoryFields.*;

public class RefCaseCategoryQuery implements IRefCaseCategoryQuery {
    @Override
    public String getCaseCategoryIdByCaseCategoryName(String caseCategoryName, AppUser user) {
        RefCaseCategoryFields caseCategoryField = InterfaceLanguage.JAPANESE.equals(TestContext.getCurrentLocalization()) ? CASE_CATEGORY_JA : CASE_CATEGORY_EN;

        String query = "SELECT " + ID.getName() + " FROM " + REF_CASE_CATEGORY_SOBJECT_NAME
                + " WHERE " + caseCategoryField.getName() + " = '" + caseCategoryName + "'";
        return WSC.queryAsUserCached(query, user)[0].getId();
    }
}
