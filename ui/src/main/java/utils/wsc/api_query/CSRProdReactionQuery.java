package utils.wsc.api_query;

import data.sobjectfields.CSRProdReactionFields;
import utils.wsc.WSC;
import utils.TestContext;


public class CSRProdReactionQuery implements ICSRProdReactionQuery {

    @Override
    public String getIdByCaseIdProductNameAndEventPT(String csrId, String productName, String eventPT) {
        String query = "SELECT " + CSRProdReactionFields.ID.getName() + " FROM " + CSRProdReactionFields.CSR_PROD_REACTION_SOBJECT_NAME
                + " WHERE " + CSRProdReactionFields.CSR.getName() + " = '" + csrId + "'"
                + " AND " + CSRProdReactionFields.PRODUCT_NAME.getName() + " = '" + productName + "'"
                + " AND " + CSRProdReactionFields.EVENT_PT.getName() + " = '" + eventPT + "'";
        return WSC.queryAsUser(query, TestContext.getAppUser())[0].getId();
    }
}
