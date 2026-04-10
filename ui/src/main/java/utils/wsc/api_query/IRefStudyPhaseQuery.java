package utils.wsc.api_query;

import data.enums.AppUser;

public interface IRefStudyPhaseQuery {
    String getIdByStudyPhaseEn(String studyPhaseEn, AppUser user);
}
