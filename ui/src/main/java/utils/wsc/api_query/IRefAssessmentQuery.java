package utils.wsc.api_query;

import data.enums.AppUser;

public interface IRefAssessmentQuery {
    String getIdByAssessmentNameEn(String assessmentNameEn, AppUser user);
}
