package data.dto;

import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.ToString;

import java.util.Map;

@Builder
@Getter
@EqualsAndHashCode
@ToString
public class SubmissionsSearchParametersDto {

    private String caseNumber;
    private String manufacturerReceiptStartDate;
    private String manufacturerReceiptEndDate;
    private String reportStatus;
    private String countryOfIncidence;
    private Map<String, Boolean> destination;
    private String product;
    private String reportForm;
    private String reportType;
    private Map<String, Boolean> significantForISCRReporting;
    private String followUpType;

}
