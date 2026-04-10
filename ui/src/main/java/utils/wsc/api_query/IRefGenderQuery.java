package utils.wsc.api_query;

import data.enums.AppUser;

public interface IRefGenderQuery {
    String getIdByGenderEn(String genderEn, AppUser user);
}
