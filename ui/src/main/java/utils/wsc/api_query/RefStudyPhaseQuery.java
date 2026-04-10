package utils.wsc.api_query;

import data.sobjectfields.RefStudyPhaseFields;
import data.enums.AppUser;
import utils.wsc.WSC;

public class RefStudyPhaseQuery implements IRefStudyPhaseQuery {

    @Override
    public String getIdByStudyPhaseEn(String studyPhaseEn, AppUser user) {
        String query = "SELECT " + RefStudyPhaseFields.ID.getName() + " FROM " + RefStudyPhaseFields.REF_STUDY_PHASE_SOBJECT_NAME
                + " WHERE " + RefStudyPhaseFields.STUDY_PHASE_EN.getName() + " = '" + studyPhaseEn + "'";
        return WSC.queryAsUserCached(query, user)[0].getId();
    }
}

