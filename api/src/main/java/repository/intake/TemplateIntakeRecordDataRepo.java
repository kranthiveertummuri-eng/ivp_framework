package repository.intake;

import data.enums.AppUser;
import data.enums.caseintake.ItemStatus;
import data.models.IntakeStatusModel;
import data.picklists.DocumentExtractionStatusCIIB;
import helpers.DateHelper;
import helpers.SOQLHelpers;
import utils.FileUtil;

import java.util.Date;
import java.util.HashMap;
import java.util.List;

import static data.enums.caseintake.StorageFileName.DUMMY_CIOMS;
import static helpers.EnvironmentHelper.ENV;

public class TemplateIntakeRecordDataRepo implements IIntakeDataRepo {

    private final static String NAMESPACE_CI = ENV.getCINameSpace();
    private final static String NAMESPACE_CORE = ENV.getCoreNameSpace();

    @Override
    public HashMap<String, Object> getBaseCSRObjectMap(String caseId) {
        HashMap<String, Object> map = new HashMap<>();
        map.put(NAMESPACE_CORE + "__CSR__c", caseId);
        return map;
    }

    @Override
    public HashMap<String, Object> getIntakeObjectMap() {
        HashMap<String, Object> map = new HashMap<>();
        map.put(NAMESPACE_CI + "__Status__c", "IN_PROGRESS");
        map.put(NAMESPACE_CI + "__Canonical_Record_Version__c", 1.0);
        return map;
    }

    @Override
    public HashMap<String, Object> getCaseObjectMap(String intakeId, String recordTypeId) {
        HashMap<String, Object> map = new HashMap<>();
        map.put(NAMESPACE_CI + "__Intake__c", intakeId);
        map.put("RecordTypeId", recordTypeId);
        map.put(NAMESPACE_CORE +"__Record_Type_Value__c", "INTAKE");
        map.put(NAMESPACE_CORE + "__CSR_Modified_Date_GMT__c", DateHelper.getCurrentDateTime());
        if (!ENV.getRelease().equalsIgnoreCase("2020R3")) {
            map.put(NAMESPACE_CORE + "__Business_Unit_Code__c", "BU_US_GBL");
        }
        return map;
    }

    @Override
    public HashMap<String, Object> getCSRVersionObjectModel(String caseId) {
        String dateTime = DateHelper.getCurrentDateTime();
        HashMap<String, Object> map = new HashMap<>();
        map.put(NAMESPACE_CORE + "__CSR__c", caseId);
        map.put(NAMESPACE_CORE + "__Central_Receipt_Date__c", dateTime);
        map.put(NAMESPACE_CORE + "__Local_Receipt_Date__c", dateTime);
        map.put(NAMESPACE_CORE + "__Manufacturer_Receipt_Date_v1__c", dateTime);
        return map;
    }

    @Override
    public HashMap<String, Object> getCSRVersionObjectModel(String caseId, String recordTypeId) {
        String dateTime = DateHelper.getPastDateTime();
        HashMap<String, Object> map = new HashMap<>();
        map.put(NAMESPACE_CORE + "__CSR__c", caseId);
        map.put(NAMESPACE_CORE + "__Central_Receipt_Date_v1__c", dateTime);
        map.put(NAMESPACE_CORE + "__Local_Receipt_Date_v1__c", dateTime);
        map.put(NAMESPACE_CORE + "__Manufacturer_Receipt_Date_v1__c", dateTime);
        map.put("RecordTypeId", recordTypeId);
        return map;
    }

    @Override
    public HashMap<String, Object> getCommentsNarrativeObjectModel(String caseId, String value) {
        HashMap<String, Object> map = new HashMap<>();
        //map.put(NAMESPACE_CORE + "__Narrative_Text__c", value);
        map.put(NAMESPACE_CORE + "__Narrative_Text_EN__c", value);
        return map;
    }

    @Override
    public HashMap<String, Object> getPatientFirstNameObjectModel(String caseId, String value) {
        HashMap<String, Object> map = new HashMap<>();
        //map.put(NAMESPACE_CORE + "__First_Name__c", value);
        map.put(NAMESPACE_CORE + "__First_Name_EN__c", value);
        return map;
    }

    @Override
    public HashMap<String, Object> getSDObjectModel(DocumentExtractionStatusCIIB value) {
        HashMap<String, Object> map = new HashMap<>();
        map.put(NAMESPACE_CI + "__Document_Extraction_Status__c", value);
        return map;
    }

    @Override
    public String getUpdatedIntakeStatusApexCode(ItemStatus status, String id) {
        String apexCode = String.format("%s.TriggerHandler.DISABLE_ALL_TRIGGERS = true;\n" +
                "%s__Intake__c i = [SELECT Id, %s__Status__c FROM %s__Intake__C Where id = '%s' limit 1];\n" +
                "i.%s__Status__c = '%s';\n" +
                "update i;", NAMESPACE_CORE, NAMESPACE_CI, NAMESPACE_CI, NAMESPACE_CI, id, NAMESPACE_CI, status.getApiName());
        return apexCode;
    }

    @Override
    public HashMap<String, Object> getIntakeOwnerModel(AppUser model) {
        HashMap<String, Object> map = new HashMap<>();
        map.put("OwnerId", SOQLHelpers.getUserIdByUsername(model.getUsername()));
        return map;
    }

    @Override
    public HashMap<String, Object> getCSRStudyObjectMap(String caseId) {
        HashMap<String, Object> map = getBaseCSRObjectMap(caseId);
        map.put(NAMESPACE_CORE + "__Study_Number__c", "IVP");
        return map;
    }

    @Override
    public HashMap<String, Object> getCSRLiteratureObjectMap(String caseId) {
        HashMap<String, Object> map = getBaseCSRObjectMap(caseId);
        map.put(NAMESPACE_CORE + "__Author_Name__c", "Remark");
        return map;
    }

    @Override
    public HashMap<String, Object> getCSRDocumentObjectMap(String caseId) {
        HashMap<String, Object> map = getBaseCSRObjectMap(caseId);
        map.put(NAMESPACE_CORE + "__Original_File_Name__c", DUMMY_CIOMS.getName());
        return map;
    }

    @Override
    public HashMap<String, Object> getSourceDocumentObjectMap(String intakeId) {
        HashMap<String, Object> map = new HashMap<>();
        map.put(NAMESPACE_CI + "__Intake__c", intakeId);
        map.put(NAMESPACE_CI + "__Storage_File_Name__c", DUMMY_CIOMS.getName());
        map.put(NAMESPACE_CI + "__Storage_File_Type__c", FileUtil.getFileType(DUMMY_CIOMS.getName()));
        return map;
    }

    @Override
    public HashMap<String, Object> getCSREventObjectMap(String caseId) {
        HashMap<String, Object> map = getBaseCSRObjectMap(caseId);
        map.put(NAMESPACE_CORE + "__Medically_Significant__c", true);
        return map;
    }

    @Override
    public HashMap<String, Object> getCaseCPMap(String recordType) {
        String dateTime = DateHelper.getCurrentDateTime();
        HashMap<String, Object> map = new HashMap<>();
        map.put(NAMESPACE_CORE + "__Version_Number__c", 0);
        map.put(NAMESPACE_CORE + "__CSR_Number__c", new Date().getTime());
        map.put("Status", "DATA_ENTRY");
        map.put(NAMESPACE_CORE + "__Manufacturer_Receipt_Date__c", dateTime);
        map.put(NAMESPACE_CORE + "__Record_Type_Value__c", "CSR");
        return map;
    }

    @Override
    public List<HashMap<String, Object>> getIntakeStatusModel(IntakeStatusModel model) {
        HashMap<String, Object> map = new HashMap<>();
        map.put("intakeName", model.getIntakeName());
        map.put("intakeStatus", model.getIntakeStatus());
        map.put("safetyCaseId", model.getSafetyCaseId());
        return List.of(map);
    }

}
