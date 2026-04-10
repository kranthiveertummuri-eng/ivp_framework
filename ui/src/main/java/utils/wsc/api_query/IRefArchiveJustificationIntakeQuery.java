package utils.wsc.api_query;

import data.enums.AppUser;

public interface IRefArchiveJustificationIntakeQuery {
    String getIdByJustificationEn(String genderEn, AppUser user);
}
