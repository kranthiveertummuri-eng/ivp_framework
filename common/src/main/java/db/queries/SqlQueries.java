package db.queries;

import lombok.AllArgsConstructor;
import lombok.Getter;


@Getter
@AllArgsConstructor
public enum SqlQueries {

    TEAMS_DATA("SELECT * FROM REF_USER WHERE TEAM_NAME='Beryllium';"),
    SELECT_ALL("SELECT * FROM REF_USER;"),
    ENV_VARIABLES("SELECT * FROM CFG.ENV_VARIABLES;");


    private String getQuery;


}
