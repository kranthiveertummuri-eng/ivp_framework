package data.models;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@Builder
public class ErrorReportModelRequest {
    public String report_instance_id;
    public String file_id;
    public String generation_status;
    public String report_type;
    public List<ErrorDetail> errorDetails;
    public String output_type;
    public UserContext user_context;

    @Getter
    @Setter
    @Builder
    public static class ErrorDetail{
        public String errorCode;
        public String errorMessage;
        public String errorId;
    }

    @Getter
    @Setter
    @Builder
    public static class UserContext{
        public String timezone;
        public String locale;
    }
}