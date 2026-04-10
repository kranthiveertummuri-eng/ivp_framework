package utils.wsc.api_query;

import data.sobjectfields.RefResearchClassificationFields;
import data.enums.AppUser;
import utils.wsc.WSC;


public class RefResearchClassificationQuery implements IRefResearchClassificationQuery {
    @Override
    public String getIdByResearchClassEn(String genderEn, AppUser user) {
        String query = "SELECT " + RefResearchClassificationFields.ID.getName() + " FROM " + RefResearchClassificationFields.REF_RESEARCH_CLASSIFICATION_SOBJECT_NAME
                + " WHERE " + RefResearchClassificationFields.RESEARCH_CLASS_EN.getName() + " = '" + genderEn + "'";
        return WSC.queryAsUserCached(query, user)[0].getId();
    }

}
