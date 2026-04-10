package data.dto;

import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.ToString;

@Builder
@Getter
@EqualsAndHashCode
@ToString
public class SubmissionsReportFormDto {

    private String reportingDestination;
    private String reportForm;
    private String product;
    private String licenseNameCountryRegionNumberCategory;
    private String reportTimeline;

}
