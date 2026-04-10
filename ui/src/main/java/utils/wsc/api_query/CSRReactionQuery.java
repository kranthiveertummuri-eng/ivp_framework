package utils.wsc.api_query;

import data.sobjectfields.CSRReactionFields;
import utils.TestContext;
import utils.wsc.WSC;


public class CSRReactionQuery implements ICSRReactionQuery {

    @Override
    public String getIdByCaseIdAndEventAsReported(String csrId, String eventAsReported) {
        String query = "SELECT " + CSRReactionFields.ID.getName() + " FROM " + CSRReactionFields.CSR_REACTION_SOBJECT_NAME
                + " WHERE " + CSRReactionFields.CSR.getName() + " = '" + csrId + "'"
                + " AND " + CSRReactionFields.REPORTED_TERM_TRANSLATED_EN.getName() + " = '" + eventAsReported + "'";
        return WSC.queryAsUser(query, TestContext.getAppUser())[0].getId();
    }
}