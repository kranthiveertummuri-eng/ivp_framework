package utils.wsc.api_query;

import data.sobjectfields.RefAssessmentFields;
import data.enums.AppUser;
import utils.wsc.WSC;


public class RefAssessmentQuery implements IRefAssessmentQuery {
    @Override
    public String getIdByAssessmentNameEn(String assessmentNameEn, AppUser user) {
        String query = "SELECT " + RefAssessmentFields.ID.getName() + " FROM " + RefAssessmentFields.REF_ASSESSMENT_SOBJECT_NAME
                + " WHERE " + RefAssessmentFields.ASSESSMENT_NAME_EN.getName() + " = '" + assessmentNameEn + "'";
        return WSC.queryAsUserCached(query, user)[0].getId();
    }
}
