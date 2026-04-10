package utils.wsc.api_query;

import data.enums.AppUser;

public interface IRefReportFormQuery {
    String getIdByFormNameEn(String formNameEn, AppUser user);
}
