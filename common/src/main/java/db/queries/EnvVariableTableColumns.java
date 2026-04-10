package db.queries;


import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum EnvVariableTableColumns {


    PTE_CODE("PTE_CODE"),

    VALUE("VALUE"),

    SOURCE_NAME("SOURCE_NAME"),

    KEY("KEY");


    private String envColumnName;
}
