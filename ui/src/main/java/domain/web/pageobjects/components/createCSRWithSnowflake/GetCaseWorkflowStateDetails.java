package domain.web.pageobjects.components.createCSRWithSnowflake;

import component.GenerateSessionID;
import component.sfdxExecute_GetCaseWorkflowStateCode;
import component.sfdxExecute_GetCaseWorkflowStateID;
import component.sfdxExecute_SetInstanceUrl;
import data.SystemProperties;

public class GetCaseWorkflowStateDetails {

    public String getWorkflowStateID(String workflowState){
        GenerateSessionID generateSessionID = new GenerateSessionID();
        String sessionID = generateSessionID.generateSessionId();

        sfdxExecute_SetInstanceUrl setInstanceUrl = new sfdxExecute_SetInstanceUrl();
        setInstanceUrl.executeSfdx();

        sfdxExecute_GetCaseWorkflowStateID getCaseWorkflowStateID = new sfdxExecute_GetCaseWorkflowStateID();
        String getWorkflowStateID = getCaseWorkflowStateID.executeSfdx(sessionID, workflowState, SystemProperties.CORE_PACKAGE);
        return getWorkflowStateID;
    }

    public String getWorkflowStateCode(String workflowState){
        GenerateSessionID generateSessionID = new GenerateSessionID();
        String sessionID = generateSessionID.generateSessionId();

        sfdxExecute_SetInstanceUrl setInstanceUrl = new sfdxExecute_SetInstanceUrl();
        setInstanceUrl.executeSfdx();

        sfdxExecute_GetCaseWorkflowStateCode getCaseWorkflowStateCode = new sfdxExecute_GetCaseWorkflowStateCode();
        String getWorkflowStateCode = getCaseWorkflowStateCode.executeSfdx(sessionID, workflowState, SystemProperties.CORE_PACKAGE);
        return getWorkflowStateCode;
    }
}
