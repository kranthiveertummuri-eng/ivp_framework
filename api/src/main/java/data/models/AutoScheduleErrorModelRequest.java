package data.models;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@Builder
public class AutoScheduleErrorModelRequest {
    public String case_id;
    public String case_status;
    public List<ErrorDetails> errorDetails;

    @Getter
    @Setter
    @Builder
    public static class ErrorDetails {
        public String errorCode;
        public String errorMessage;
        public String errorId;
    }
}