package repository.codings;

import data.models.sfobjects.RecordModel;
import helpers.Environment;
import org.aeonbits.owner.ConfigFactory;
import salesforce.SalesforceController;

public class ConsumerCodingDataRepo {

    private final static Environment ENV = ConfigFactory.create(Environment.class);
    private final static String CI_NAMESPACE = ENV.getCINameSpace();
    private final static String CORE_NAMESPACE = ENV.getCoreNameSpace();

    public RecordModel getMedDraCodingRelatedBackendFields(String intakeId) {
        String query = String.format("SELECT+%s__Coding_Status__c+FROM+%s__CSR_Reaction__c+WHERE+%s__CSR__r.%s__Intake__c='%s'", CORE_NAMESPACE, CORE_NAMESPACE, CORE_NAMESPACE, CI_NAMESPACE, intakeId);
        return SalesforceController.executeQuery(query).getRecords().get(0);
    }

    public RecordModel getProductCodingRelatedBackendFields(String intakeId) {
        String query = String.format("SELECT + %s__Coding_Status__c, %s__Encoding__c+ FROM + %s__CSR_Product__c+WHERE + %s__CSR__r.%s__Intake__c='%s'", CORE_NAMESPACE, CORE_NAMESPACE, CORE_NAMESPACE, CORE_NAMESPACE, CI_NAMESPACE, intakeId);
        return SalesforceController.executeQuery(query).getRecords().get(0);
    }
}
