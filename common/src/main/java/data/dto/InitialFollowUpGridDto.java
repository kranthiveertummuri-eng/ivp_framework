package data.dto;

import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.ToString;

@Builder
@Getter
@EqualsAndHashCode
@ToString
public class InitialFollowUpGridDto {
    private String initialFollowUp;
    private String lrd;
    private String crd;
    private String mrd;
    private String significantForIcsrReporting;
}
