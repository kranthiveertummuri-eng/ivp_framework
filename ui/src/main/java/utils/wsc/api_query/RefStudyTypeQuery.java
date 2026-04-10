package utils.wsc.api_query;

import data.sobjectfields.RefStudyTypeFields;
import data.enums.AppUser;
import utils.wsc.WSC;

public class RefStudyTypeQuery implements IRefStudyTypeQuery {

    @Override
    public String getIdByStudyTypeEn(String studyTypeEn, AppUser user) {
        String query = "SELECT " + RefStudyTypeFields.ID.getName() + " FROM " + RefStudyTypeFields.REF_STUDY_TYPE_SOBJECT_NAME
                + " WHERE " + RefStudyTypeFields.STUDY_TYPE_EN.getName() + " = '" + studyTypeEn + "'";
        return WSC.queryAsUserCached(query, user)[0].getId();
    }
}

