package utils.wsc.api_query;

public interface ISourceDocumentQuery {

    String getCreatedDateByIntakeId(String intakeId);

    String getInboxIdBySourceFileName(String intakeId);
}
