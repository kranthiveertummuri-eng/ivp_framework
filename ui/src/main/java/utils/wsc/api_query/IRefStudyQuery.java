package utils.wsc.api_query;

import data.enums.AppUser;

public interface IRefStudyQuery {
    String getIdByProtocolNum(String protocolNum, AppUser user);
}
