package utils.wsc.api_query;

import data.enums.AppUser;
import utils.wsc.WSC;

import java.time.ZoneId;
import java.util.Date;
import java.util.TimeZone;

import static data.sobjectfields.UserFields.*;

public class UserQuery implements IUserQuery {
    @Deprecated
    public static int getTimeZoneSidKeyByNameD(String name) {
        String query = "SELECT " + TIME_ZONE_SID_KEY.getName() + " FROM " + S_OBJECT_NAME + " WHERE " + NAME.getName() + " = '" + name + "'";
        String timezone_city = WSC.queryAsIntakeSupervisor(query)[0].getField(TIME_ZONE_SID_KEY.getName()).toString();
        return TimeZone.getTimeZone(timezone_city).getOffset(new Date().getTime());
    }

    @Deprecated
    public static ZoneId getTimeZoneSidKeyByUsernameD(String name) {
        String query = "SELECT " + TIME_ZONE_SID_KEY.getName() + " FROM " + S_OBJECT_NAME + " WHERE " + USERNAME.getName() + " = '" + name + "'";
        String timeZone = WSC.queryAsUserCached(query, AppUser.CASE_INTAKE_US_SUPERVISOR)[0].getField(TIME_ZONE_SID_KEY.getName()).toString();
        return ZoneId.of(timeZone);
    }

    @Deprecated
    public static String getUserIdByUsernameD(String username, AppUser userToQuery) {
        String query = "SELECT " + ID.name() + " FROM " + S_OBJECT_NAME + " WHERE " + USERNAME.getName() + " = '" + username + "'";
        return WSC.queryAsUserCached(query, userToQuery)[0].getId();
    }

    @Override
    public int getTimeZoneSidKeyByName(String name) {
        return getTimeZoneSidKeyByNameD(name);
    }

    @Override
    public ZoneId getTimeZoneSidKeyByUsername(String name) {
        return getTimeZoneSidKeyByUsernameD(name);
    }

    @Override
    public String getUserIdByUsername(String username, AppUser userToQuery) {
        return getUserIdByUsernameD(username, userToQuery);
    }

    @Override
    public String getUserEmail(AppUser appUser) {
        String query = "SELECT " + EMAIL.getName() + " FROM " + S_OBJECT_NAME + " WHERE " + USERNAME.getName() + " = '" + appUser.getUsername() + "'";
        return WSC.queryAsUserCached(query, appUser)[0].getField(EMAIL.getName()).toString();
    }
}
