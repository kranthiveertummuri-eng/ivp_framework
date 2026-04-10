package domain.web.pageobjects.components.createCSRWithSnowflake.snowflakeCSRInsertion;

import org.json.JSONArray;
import org.json.JSONObject;

public class JSONManipulation {
    public String manipulateJSON(String jsonToUpdate, String caseNumber, String csrNumber, String workFlowStatus, String workFlowStatusId, String workflowStatusCode) {
        JSONObject jsonObject = new JSONObject(jsonToUpdate);

        jsonObject.put("casenumber", caseNumber);
        jsonObject.put("csr_number", csrNumber);
        jsonObject.remove("intake");

        if (jsonObject.getJSONObject("record_type_value") instanceof JSONObject) {
            jsonObject.getJSONObject("record_type_value").put("code", "CSR");
            jsonObject.getJSONObject("record_type_value").getJSONObject("name").put("text_en", "CSR");
        }

        jsonObject.put("version_flag", "DRAFT");
        jsonObject.put("version_number", 0);

        if (jsonObject.getJSONObject("workflow_status") instanceof JSONObject) {
            jsonObject.getJSONObject("workflow_status").put("code", workflowStatusCode);
            jsonObject.getJSONObject("workflow_status").getJSONObject("name").put("text_en", workFlowStatus);
            jsonObject.getJSONObject("workflow_status").put("id", workFlowStatusId);
        }

        if (jsonObject.getJSONArray("csr_version") instanceof JSONArray) {
            jsonObject.getJSONArray("csr_version").getJSONObject(0).put("follow_up_number", 0);
            jsonObject.getJSONArray("csr_version").getJSONObject(0).put("version_number",0);
        }

        //SUB JSON FOR INITIAL FOLLOW UP
        JSONObject initialFollowUpObj_name = new JSONObject();
        initialFollowUpObj_name.put("text_en", "Initial");

        //JSON OBJECT FOR INITIAL FOLLOW UP
        JSONObject initialFollowUpObj = new JSONObject();
        initialFollowUpObj.put("code", "I");
        initialFollowUpObj.put("display", true);
        initialFollowUpObj.put("standard", true);
        initialFollowUpObj.put("name", initialFollowUpObj_name);

        jsonObject.getJSONArray("csr_version").getJSONObject(0).put("initial_followup", initialFollowUpObj);
        return jsonObject.toString();
    }
}
