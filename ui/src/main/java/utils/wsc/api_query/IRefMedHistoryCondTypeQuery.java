package utils.wsc.api_query;

import data.enums.AppUser;

public interface IRefMedHistoryCondTypeQuery {
    String getIdByConditionTypeEn(String conditionTypeEn, AppUser user);
}
