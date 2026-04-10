package domain.web.pageobjects.components.createCSRWithSnowflake.snowflakeCSRInsertion;

public class FormInsertQuery {

    public String formInsertQuery(String CaseNumber, String CSRNumber, String CanonicalJson){
        String insertQuery = "insert into csr.csr_case_json (CASE_NUMBER, CSR_NUMBER, VERSION_NUM, INTAKE_NUMBER, APPLICATION, CANONICAL_JSON," +
                "LATEST_VERSION) select $$<CASE_NUMBER>$$,$$<CSR_NUMBER>$$,0,NULL,$$CSR$$,parse_json($$<CANONICAL_JSON>$$),true;";

        insertQuery = insertQuery.replace("<CASE_NUMBER>",CaseNumber).replace("<CSR_NUMBER>",CSRNumber)
                .replace("<CANONICAL_JSON>",CanonicalJson);
        return insertQuery;
    }
}
