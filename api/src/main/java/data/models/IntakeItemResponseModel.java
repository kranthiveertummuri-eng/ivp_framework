package data.models;

import lombok.Data;
import lombok.Setter;

import java.util.List;

@Data
@Setter
public class IntakeItemResponseModel {
    private List<SourceDocumentModel> sourceDocuments;
    private List<InboxModel> inboxes;

}
