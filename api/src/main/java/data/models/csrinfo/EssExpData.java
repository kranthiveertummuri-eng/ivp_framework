package data.models.csrinfo;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class EssExpData {
    public String createdDate;
    public String application;
    public String payloadType;
    public String originalTransactionId;
    public String identifierValue;
    public String identifierType;
    public String source;
    public String reportStatus;
}