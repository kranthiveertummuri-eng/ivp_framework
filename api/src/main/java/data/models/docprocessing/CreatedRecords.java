package data.models.docprocessing;

import data.models.InboxModel;
import data.models.SourceDocumentModel;
import lombok.Builder;
import lombok.Data;
import lombok.Getter;

import java.util.List;

@Builder
@Data
@Getter
public class CreatedRecords {
    List<InboxModel> inboxes;
    List<SourceGroupModel> sourceGroups;
    List<SourceDocumentModel> sourceDocuments;
}
