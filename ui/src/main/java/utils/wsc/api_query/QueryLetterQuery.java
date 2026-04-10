package utils.wsc.api_query;

import data.enums.AppUser;
import data.sobjectfields.QueryLetterFields;
import utils.wsc.WSC;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class QueryLetterQuery implements IQueryLetterQuery {

    @Override
    public List<String> getNamesListByParentId(String parentId) {
        String query = "SELECT " + QueryLetterFields.NAME.getName() + " FROM " + QueryLetterFields.QUERY_LETTER_OBJECT_NAME
                + " WHERE " + QueryLetterFields.PARENT_ID.getName() + " = '" + parentId + "'";
        return Arrays.stream(WSC.queryAsUser(query, AppUser.CASE_PROCESSING_SUPERVISOR)).map(e -> e.getField(QueryLetterFields.NAME.getName()).toString()).collect(Collectors.toList());
    }

}
