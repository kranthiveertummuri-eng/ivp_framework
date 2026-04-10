package utils.wsc.api_query;

import data.enums.AppUser;

import java.time.ZoneId;

public interface IUserQuery {
    int getTimeZoneSidKeyByName(String name);

    ZoneId getTimeZoneSidKeyByUsername(String name);

    String getUserIdByUsername(String username, AppUser userToQuery);
    String getUserEmail(AppUser appUser);
}
