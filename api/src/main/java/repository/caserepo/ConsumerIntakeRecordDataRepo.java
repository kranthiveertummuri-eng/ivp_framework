package repository.caserepo;

import data.models.sfobjects.IntakeInformationResponseModel;
import repository.RecordRepository;
import salesforce.SalesforceController;


public class ConsumerIntakeRecordDataRepo {

    public IntakeInformationResponseModel getIntake() {
        String intakeId = getIntakeId();
        String caseId = createCase(intakeId, getRecordType());
        createCSRVersion(caseId);
        return getIntakeById(intakeId);
    }

    public void cleanUpIntakes(String id) {
        SalesforceController.deleteIntake(id);
    }

    private String getIntakeId() {
        return SalesforceController.createIntakeItem(RecordRepository.getTemplateIntakeRepository()
                .getIntakeObjectMap()).getId();
    }

    private String createCase(String intakeId, String recordTypeId) {
        return SalesforceController.createCase(RecordRepository.getTemplateIntakeRepository()
                .getCaseObjectMap(intakeId, recordTypeId)).getId();
    }

    private IntakeInformationResponseModel getIntakeById(String intakeId) {
        return SalesforceController.getIntakeById(intakeId);
    }

    private String getRecordType() {
        return SalesforceController.executeQuery(
                "SELECT+Id+from+RecordType+WHERE+SobjectType='Case'+AND+DeveloperName='INTAKE'")
                .getRecords()
                .get(0)
                .getId();
    }

    private void createCSRVersion(String caseId) {
        SalesforceController.createCsrVersion(RecordRepository.getTemplateIntakeRepository()
                .getCSRVersionObjectModel(caseId));
    }
}
