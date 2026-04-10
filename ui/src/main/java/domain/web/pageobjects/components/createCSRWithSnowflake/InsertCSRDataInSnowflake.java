package domain.web.pageobjects.components.createCSRWithSnowflake;

import com.codeborne.selenide.Selenide;
import db.snowflake.ExecuteQuery;
import domain.web.pageobjects.components.createCSRWithSnowflake.snowflakeCSRInsertion.FormInsertQuery;
import domain.web.pageobjects.components.createCSRWithSnowflake.snowflakeCSRInsertion.JSONManipulation;
import domain.web.pageobjects.components.createCSRWithSnowflake.snowflakeCSRInsertion.SetSnowflakeDetailsForEnv;

public class InsertCSRDataInSnowflake {

       /* public static void main(String[] args){
        CSRInsertion csrInsertion = new CSRInsertion();
        Scanner scannerObj = new Scanner(System.in);  // Create a Scanner object

        //Get Environment Name
        csrInsertion.getEnvironment();
        String environment = scannerObj.nextLine().trim();

        if(!(environment.equals("DEV1")) && !(environment.equals("DIT0"))){
            System.out.println("Entered environment name is not available. Exiting...");
            System.exit(0);
        }else
            System.setProperty("dit.env.name", environment);

        //Get Intake Number
        csrInsertion.getIntakeNumber();
        String intakeNumber = scannerObj.nextLine().trim();

        //Fetching Canonical JSON for Intake from DB
        String intakeCanonicalJson = csrInsertion.getIntakeCanonicalJson(intakeNumber);
        System.out.println("Intake Canonical JSON ->" + intakeCanonicalJson);

        //Get Workflow State
        csrInsertion.getWorkflowState();
        String workflowState = scannerObj.nextLine().trim();

        //Fetching Case Number for Intake from DB
        String caseNumber_Intake = csrInsertion.getCaseNumberForIntake(intakeNumber);

        //Forming Case Number for CSR Insert Query
        String caseNumber_Case = caseNumber_Intake + "_CSR";

        //Forming CSR Number for CSR Insert Query
        String csrNumber_Case = "2020EXT_" + intakeNumber.replace("IT-","");

        //Forming Json for CSR
        String formedJsonForCSR = csrInsertion.manipulateIntakeJson(intakeCanonicalJson, caseNumber_Case, csrNumber_Case, workflowState);

        //Form Insert Query
        String insertQuery = csrInsertion.formInsertQuery(formedJsonForCSR, caseNumber_Case, csrNumber_Case);

        //Insert CSR Query in Snowflake
        //csrInsertion.insertCsr(insertQuery);

        //Success Message print
        System.out.println("CSR Record Successfully Inserted with CSR Number -> " + csrNumber_Case);
    }*/

    public String getIntakeCanonicalJson(String intakeNumber) {
        ExecuteQuery executeQuery = new ExecuteQuery();

        String selectQuery = "select * from csr.csr_case_json where intake_number='<IntakeNumber>';";
        String intakeCanonicalJson = null;

        selectQuery = selectQuery.replace("<IntakeNumber>", intakeNumber);

        try {
            for (int i = 0; i <= 20; i++) {
                Selenide.sleep(30000);
                intakeCanonicalJson = executeQuery.executeQuery(selectQuery, "CANONICAL_JSON");
                System.err.println("Intake JSON -->>" + i + " time" + intakeCanonicalJson);
                if (!(intakeCanonicalJson == null))
                    break;
            }
        } catch (Throwable throwable) {
            throwable.printStackTrace();
        }

        return intakeCanonicalJson;
    }

    public String getCaseJSONForCaseInSubmissionState(String caseNumber) {
        ExecuteQuery executeQuery = new ExecuteQuery();

        String selectQuery = "select top 1 * from csr.csr_case_json_stage where csr_number = '<caseNumber>' order by log_date desc;";
        String caseJson = null;

        selectQuery = selectQuery.replace("<caseNumber>", caseNumber);

        try {
            for (int i = 0; i <= 20; i++) {
                Selenide.sleep(30000);
                caseJson = executeQuery.executeQuery(selectQuery, "CANONICAL_JSON");
                System.err.println("Case JSON -->>" + i + " time" + caseJson);
                if (!(caseJson == null))
                    break;
            }
        } catch (Throwable throwable) {
            throwable.printStackTrace();
        }
        return caseJson;
    }

    public String getCaseJSONForCaseInDataEntryState(String caseNumber) {
        ExecuteQuery executeQuery = new ExecuteQuery();

        String selectQuery = "select * from csr.csr_case_json where csr_number='<caseNumber>' and local_version_flag='false' and version_num = 1;";
        String caseJson = null;

        selectQuery = selectQuery.replace("<caseNumber>", caseNumber);

        try {
            for (int i = 0; i <= 20; i++) {
                Selenide.sleep(30000);
                caseJson = executeQuery.executeQuery(selectQuery, "CANONICAL_JSON");
                System.err.println("Case JSON -->>" + i + " time" + caseJson);
                if (!(caseJson == null))
                    break;
            }
        } catch (Throwable throwable) {
            throwable.printStackTrace();
        }
        return caseJson;
    }

    public String getCaseJSONForIntake(String intakeNumber) {
        ExecuteQuery executeQuery = new ExecuteQuery();

        String selectQuery = "select * from csr.csr_case_json where intake_number='<intakeNumber>' and local_version_flag='false';";
        String caseJson = null;

        selectQuery = selectQuery.replace("<intakeNumber>", intakeNumber);

        try {
            for (int i = 0; i <= 20; i++) {
                Selenide.sleep(30000);
                caseJson = executeQuery.executeQuery(selectQuery, "CANONICAL_JSON");
                System.err.println("Case JSON -->>" + i + " time" + caseJson);
                if (!(caseJson == null))
                    break;
            }
        } catch (Throwable throwable) {
            throwable.printStackTrace();
        }
        return caseJson;
    }

    public String getCaseJSONForActiveCaseState(String caseNumber) {
        ExecuteQuery executeQuery = new ExecuteQuery();

        String selectQuery = "select * from csr.csr_case_json where csr_number='<caseNumber>' and local_version_flag='false' and version_num = 0;";
        String caseJson = null;

        selectQuery = selectQuery.replace("<caseNumber>", caseNumber);

        try {
            for (int i = 0; i <= 20; i++) {
                Selenide.sleep(30000);
                caseJson = executeQuery.executeQuery(selectQuery, "CANONICAL_JSON");
                System.err.println("Case JSON -->>" + i + " time" + caseJson);
                if (!(caseJson == null))
                    break;
            }
        } catch (Throwable throwable) {
            throwable.printStackTrace();
        }
        return caseJson;
    }

    public String getCaseNumberForIntake(String intakeNumber) {
        ExecuteQuery executeQuery = new ExecuteQuery();

        SetSnowflakeDetailsForEnv setSnowflakeDetails = new SetSnowflakeDetailsForEnv();
        setSnowflakeDetails.setSnowflakeDBDetails();

        String selectQuery = "select * from csr.csr_case_json where intake_number='<IntakeNumber>';";
        String caseNumber_Intake = null;

        selectQuery = selectQuery.replace("<IntakeNumber>", intakeNumber);

        try {
            caseNumber_Intake = executeQuery.executeQuery(selectQuery, "CASE_NUMBER");
        } catch (Throwable throwable) {
            throwable.printStackTrace();
        }

        return caseNumber_Intake;
    }

    public String manipulateIntakeJson(String intakeJson, String caseNumber, String csrNumber, String workflowState) {
        JSONManipulation jsonManipulation = new JSONManipulation();

        //Fetching ID for Workflow State using SFDX Command
        //       String workflowStateID = getWorkflowStateID(workflowState);
        String workflowStateID = "a5IDp000000cvNJMAY";
        System.out.println("Workflow State ID -> " + workflowStateID);

        //Fetching Code for Workflow State using SFDX Command
//        String workflowStateCode = getWorkflowStateCode(workflowState);
        String workflowStateCode = "DATA_ENTRY";
        System.out.println("Workflow State Code -> " + workflowStateCode);

        String formedJsonForCSR = jsonManipulation.manipulateJSON
                (intakeJson, caseNumber, csrNumber, workflowState, workflowStateID, workflowStateCode);
        return formedJsonForCSR;
    }

    public String formInsertQuery(String manipulatedJson, String caseNumber_Case, String csrNumber_Case) {
        FormInsertQuery formInsertQuery = new FormInsertQuery();
        String insertQuery = formInsertQuery.formInsertQuery(caseNumber_Case, csrNumber_Case, manipulatedJson);
        System.out.println("Formed Insert Query ->" + insertQuery);
        return insertQuery;
    }

    public void insertCsr(String insertQuery, String caseNumber) {
        ExecuteQuery executeQuery = new ExecuteQuery();

        String selectQueryForCase = "select * from csr.csr_case_json where csr_number='" + caseNumber + "';";
        String caseCanonicalJson = null;
        try {
            caseCanonicalJson = executeQuery.executeQuery(selectQueryForCase, "CANONICAL_JSON");
        } catch (Throwable throwable) {
            throwable.printStackTrace();
        }
        if (caseCanonicalJson == null) {
            try {
                executeQuery.insertQuery(insertQuery);
            } catch (Throwable throwable) {
                throwable.printStackTrace();
            }
        }
    }

    public String getWorkflowStateID(String workflowState) {
        GetCaseWorkflowStateDetails getCaseWorkflowStateDetails = new GetCaseWorkflowStateDetails();
        String workflowStateID = getCaseWorkflowStateDetails.getWorkflowStateID(workflowState);
        if (workflowStateID.contains("Unable to get")) {
            System.out.println("Not able to find record with provided Workflow State. Please check and try again. Exiting...");
        } else
            return workflowStateID;
        return workflowStateID;
    }

    public String getWorkflowStateCode(String workflowState) {
        GetCaseWorkflowStateDetails getCaseWorkflowStateDetails = new GetCaseWorkflowStateDetails();
        String workflowStateCode = getCaseWorkflowStateDetails.getWorkflowStateCode(workflowState);
        if (workflowStateCode.contains("Unable to get")) {
            System.out.println("Not able to find record with provided Workflow State. Please check and try again. Exiting...");
        } else
            return workflowStateCode;
        return workflowStateCode;
    }

    public String getCaseJSONForCaseInSubmissionState(String entity, String recordId) {
        ExecuteQuery executeQuery = new ExecuteQuery();

        String selectQuery = "SELECT * FROM ref_stage where snowflake_entity_name = '<entity>' and record_id ='<record-id>';";
        String caseJson = null;

        selectQuery = selectQuery.replace("<entity>", entity);
        selectQuery = selectQuery.replace("<record-id>", recordId);

        try {
            for (int i = 0; i <= 20; i++) {
                Selenide.sleep(30000);
                caseJson = executeQuery.executeQuery(selectQuery, "JSON_DATA");
                System.err.println("Case JSON -->>" + i + " time" + caseJson);
                if (!(caseJson == null))
                    break;
            }
        } catch (Throwable throwable) {
            throwable.printStackTrace();
        }
        return caseJson;
    }


}
