package utils.wsc.api_query;

import data.enums.AppUser;

public interface IRefCaseTypeQuery {
    String getCaseTypeIdByCaseTypeName(String caseTypeName, AppUser user);
}
