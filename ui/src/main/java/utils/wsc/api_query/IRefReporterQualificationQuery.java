package utils.wsc.api_query;

import data.enums.AppUser;

public interface IRefReporterQualificationQuery {
    String getIdByReporterQualificationEn(String reporterQualificationEn, AppUser user);
}
