package utils.wsc.api_query;

import data.enums.AppUser;

import java.util.List;

public interface IRefPartyQuery {
    List<String> getAllPartyNameForBU(String businessUnitName, AppUser user);
}
