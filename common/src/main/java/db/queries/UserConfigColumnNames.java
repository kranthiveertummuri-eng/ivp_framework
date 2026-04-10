package db.queries;


import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum UserConfigColumnNames {

    PTE_CODE("PTE_CODE"),
    APP_NAME("APP_NAME"),
    CODE("CODE"),
    TEAM_NAME("TEAM_NAME"),
    NAME("NAME"),
    BUSINESS_UNIT("BUSINESS_UNIT"),
    ACTIVE("ACTIVE"),
    USERNAME("USERNAME"),
    EMAIL("EMAIL"),
    PASSWORD("PASSWORD");



    private String columnName;
    }
