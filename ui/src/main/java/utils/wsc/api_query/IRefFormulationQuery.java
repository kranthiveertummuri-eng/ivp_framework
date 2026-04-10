package utils.wsc.api_query;

import data.enums.AppUser;

public interface IRefFormulationQuery {
    String getIdByFormulationEn(String formulationEn, AppUser user);
}
