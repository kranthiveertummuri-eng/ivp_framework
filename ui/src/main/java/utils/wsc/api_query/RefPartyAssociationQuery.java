package utils.wsc.api_query;

import com.google.common.collect.ArrayListMultimap;
import com.google.common.collect.ListMultimap;
import com.google.common.collect.Multimap;
import com.sforce.soap.partner.sobject.SObject;
import data.enums.AppUser;
import data.sobjectfields.RefLanguageFields;
import data.sobjectfields.RefPartyAssociationFields;
import utils.wsc.WSC;

import java.util.HashMap;
import java.util.List;
import java.util.Map;


public class RefPartyAssociationQuery implements IRefPartyAssociationQuery {
    @Override
    public String getSenderIdFromPartyAssociation(String receiverId, String formName, AppUser user) {
        String query = "Select "+ RefPartyAssociationFields.SENDER_ID.getName() +" from "+
                RefPartyAssociationFields.REF_PARTY_ASSOCIATION_SOBJECT_NAME+
                " where "+RefPartyAssociationFields.RECEIVER_ID.getName()+" ='"+receiverId+"' and "
                +RefPartyAssociationFields.REPORT_FORM_NAME.getName()+" ='"+formName+"'";
        return WSC.queryAsUserCached(query, user)[0].getField(RefPartyAssociationFields.SENDER_ID.getName()).toString();
    }

    @Override
    public ListMultimap<String, String> getReceiverNameAndReportFormMapForSubmission(List<String> receiverName, AppUser user) {
        ListMultimap<String, String> resultMap = ArrayListMultimap.create();
        for(String name : receiverName) {
            String query = "Select "+RefPartyAssociationFields.RECEIVER_NAME.getName()+", "+RefPartyAssociationFields.REPORT_FORM_NAME.getName()+
                    "  from "+RefPartyAssociationFields.REF_PARTY_ASSOCIATION_SOBJECT_NAME+" where "+RefPartyAssociationFields.RECEIVER_NAME.getName()
                    +" ='"+name+"' and "+RefPartyAssociationFields.APPLICATION_NAME.getName()+" ='Submissions' and " +
                    RefPartyAssociationFields.DISPLAY.getName()+" =true ";

            SObject[] result = WSC.queryAsUserCached(query,user);

            for (SObject resultInstance : result) {
                resultMap.put(resultInstance.getField(RefPartyAssociationFields.RECEIVER_NAME.getName()).toString(),
                        resultInstance.getField(RefPartyAssociationFields.REPORT_FORM_NAME.getName()).toString());
            }
        }
        return resultMap;
    }
}
