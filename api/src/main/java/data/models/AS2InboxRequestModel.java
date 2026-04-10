package data.models;

import lombok.Builder;
import lombok.Data;

import java.util.List;

@Builder
@Data
public class AS2InboxRequestModel {
    private String dateTimeReceived;
    private String storageFolderId;
    private String ownerId;
    private String sourceOfCase;
    private String AS2messageId;
    private String AS2safetyId;
    private String AS2senderId;
    private String AS2companyNumber;
    private List<SourceDocumentModel> sourceDocuments;
}
