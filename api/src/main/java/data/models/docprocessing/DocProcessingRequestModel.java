package data.models.docprocessing;

import data.models.SourceDocumentModel;
import lombok.Builder;
import lombok.Data;
import lombok.Getter;

import java.util.List;

@Builder
@Data
@Getter
public class DocProcessingRequestModel {
    private String documentExtractionId;
    private String documentExtractionStatus;
    private String sourceGroupTotal;
    private List<SourceDocumentModel> sourceDocuments;
}
