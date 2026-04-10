package repository.caserepo;

import helpers.DateHelper;

import java.util.HashMap;

import static helpers.EnvironmentHelper.ENV;


public class TemplateIntakeRecordDataRepo implements IIntakeDataRepo {

    private final static String NAMESPACE_CI = ENV.getCINameSpace();
    private final static String NAMESPACE_CORE = ENV.getCoreNameSpace();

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
}
