package utils.wsc.api_query;

import data.enums.AppUser;

public interface IRecordTypeQuery {
    String getRecordTypeIdByRecordTypeName(String sObjectType, String recordTypeName, AppUser user);
}
