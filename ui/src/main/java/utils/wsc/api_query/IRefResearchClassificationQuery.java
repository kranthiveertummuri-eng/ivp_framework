package utils.wsc.api_query;

import data.enums.AppUser;

public interface IRefResearchClassificationQuery {
    String getIdByResearchClassEn(String researchClassEn, AppUser user);
}
