package utils.wsc.api_query;

import data.enums.AppUser;
import data.sobjectfields.RefPartyAssociationFields;
import data.sobjectfields.RefReportDestinationFields;
import data.sobjectfields.RefReportFormFields;
import utils.wsc.WSC;


public class RefReportDestinationQuery implements IRefReportDestinationQuery {
    @Override
    public String getIdByFormDestinationEn(String destination, AppUser user) {
        String query = "SELECT " + RefReportDestinationFields.ID.getName() + " FROM " + RefReportDestinationFields.REF_REPORT_DESTINATION_SOBJECT_NAME
                + " WHERE " + RefReportDestinationFields.DESTINATION_NAME_EN.getName() + " = '" + destination + "' and " +
                RefReportDestinationFields.ID.getName()+" IN (SELECT "+ RefPartyAssociationFields.RECEIVER_ID.getName() +" FROM " +
                RefPartyAssociationFields.REF_PARTY_ASSOCIATION_SOBJECT_NAME+" WHERE "+RefPartyAssociationFields.REPORT_FORM.getName()+"!=null) " +
                "AND ( NOT "+RefPartyAssociationFields.CODE.getName()+" LIKE '%DUMMY') AND ("+RefPartyAssociationFields.NAME.getName()+"!='' OR " +
                RefPartyAssociationFields.NAME.getName()+"!=null)";
        return WSC.queryAsUserCached(query, user)[0].getId();
    }
}
