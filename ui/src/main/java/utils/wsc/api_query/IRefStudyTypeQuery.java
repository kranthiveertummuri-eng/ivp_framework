package utils.wsc.api_query;

import data.enums.AppUser;

public interface IRefStudyTypeQuery {
    String getIdByStudyTypeEn(String studyTypeEn, AppUser user);
}
