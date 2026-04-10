package utils.wsc.api_query;

import data.enums.AppUser;
import utils.wsc.WSC;

import static data.sobjectfields.RecordTypeFields.*;

public class RecordTypeQuery implements IRecordTypeQuery {
    @Override
    public String getRecordTypeIdByRecordTypeName(String sObjectType, String recordTypeName, AppUser user) {
        String query = "SELECT " + ID.getName() + " FROM " + RECORD_TYPE_SOBJECT_NAME
                + " WHERE " + S_OBJECT_TYPE.getName() + " = '" + sObjectType + "' AND " + NAME.getName() + " = '" + recordTypeName + "'";
        return WSC.queryAsUserCached(query, user)[0].getId();
    }
}
