package utils.wsc.api_query;

import data.enums.AppUser;

public interface IRefReportDestinationQuery {
    String getIdByFormDestinationEn(String destination, AppUser user);
}
