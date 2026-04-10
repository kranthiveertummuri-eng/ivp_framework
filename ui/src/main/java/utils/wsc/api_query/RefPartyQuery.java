package utils.wsc.api_query;

import com.sforce.soap.partner.sobject.SObject;
import data.enums.AppUser;
import data.sobjectfields.RefPartyAssociationFields;
import data.sobjectfields.RefPartyFields;
import utils.wsc.WSC;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;


public class RefPartyQuery implements IRefPartyQuery {

    @Override
    public List<String> getAllPartyNameForBU(String businessUnitName, AppUser user) {
        String query = "Select "+ RefPartyFields.NAME_EN.getName() +" from "+RefPartyFields.REF_PARTY_SOBJECT_NAME+" where  " +
                RefPartyFields.BUSINESS_UNIT_CODE.getName()+"='"+businessUnitName+"'";
        SObject[] names = WSC.queryAsUserCached(query, user);
        List<String> partyNames =new ArrayList<>();
        for (SObject name : names){
            partyNames.add(name.getSObjectField(RefPartyFields.NAME_EN.getName()).toString());
        }
        return partyNames;
    }
}
