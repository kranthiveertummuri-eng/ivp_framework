package utils.wsc.api_query;

public interface ICSRVersionQuery {

    String getMRDById(String id);

    String getLRDById(String id);

    String getCRDById(String id);

    String getMRDByCaseId(String caseId);

    String getLRDByIntakeId(String intakeId);

    String getInitialPartnerReceiptDateByIntakeId(String intakeId);

    String getLatestPartnerReceiptDateByIntakeId(String intakeId);

    String getMRDByIntakeId(String intakeId);

    String getCRDByIntakeId(String intakeId);

}
