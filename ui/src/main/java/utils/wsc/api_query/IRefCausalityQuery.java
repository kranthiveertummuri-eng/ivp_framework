package utils.wsc.api_query;

import data.enums.AppUser;

public interface IRefCausalityQuery {
    String getIdByCausalityEn(String causalityEn, AppUser user);
}
