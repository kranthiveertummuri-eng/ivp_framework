package data.models.dvr;

import lombok.Builder;
import lombok.Data;
import lombok.Getter;

@Builder
@Data
@Getter
public class DVRRequestModel {
    String generated_file_id;
    String source_document_id;
    String file_type;
}
