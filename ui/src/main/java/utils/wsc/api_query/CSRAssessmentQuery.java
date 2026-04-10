package utils.wsc.api_query;

import data.sobjectfields.CSRAssessmentFields;
import utils.wsc.WSC;
import utils.TestContext;

public class CSRAssessmentQuery implements ICSRAssessmentQuery {

    @Override
    public String getIdByCSRId(String csrId) {
        String query = "SELECT " + CSRAssessmentFields.ID.getName() + " FROM " + CSRAssessmentFields.CSR_ASSESSMENT_SOBJECT_NAME
                + " WHERE " + CSRAssessmentFields.CSR.getName() + " = '" + csrId + "'";
        return WSC.queryAsUser(query, TestContext.getAppUser())[0].getId();
    }


}
