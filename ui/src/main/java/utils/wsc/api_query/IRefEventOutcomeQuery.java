package utils.wsc.api_query;

import data.enums.AppUser;

public interface IRefEventOutcomeQuery {
    String getIdByEventOutcomeEn(String eventOutcomeEn, AppUser user);
}
