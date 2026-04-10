package utils.wsc.api_query;

import data.sobjectfields.RefStudyFields;
import data.enums.AppUser;
import utils.wsc.WSC;

public class RefStudyQuery implements IRefStudyQuery {

    @Override
    public String getIdByProtocolNum(String protocolNum, AppUser user) {
        String query = "SELECT " + RefStudyFields.ID.getName() + " FROM " + RefStudyFields.REF_STUDY_SOBJECT_NAME
                + " WHERE " + RefStudyFields.PROTOCOL_NUM.getName() + " = '" + protocolNum + "'";
        return WSC.queryAsUserCached(query, user)[0].getId();
    }
}

