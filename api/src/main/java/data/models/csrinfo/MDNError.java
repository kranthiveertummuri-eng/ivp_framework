package data.models.csrinfo;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class MDNError {
    private String errorCode;
    private String errorMessage;
    private String errorDescription;
}