package data.models;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@Builder
public class TransmissionErrorReportModelRequest {
    public String report_instance_id;
    public String date_time;
    public String report_status;
    public List<ErrorDetail> errorDetails;

    @Getter
    @Setter
    @Builder
    public static class ErrorDetail{
        public String errorCode;
        public String errorMessage;
        public String errorId;
    }
}