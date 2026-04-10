package data.dto;

import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.ToString;

@Builder
@Getter
@EqualsAndHashCode
@ToString
public class LocalProductDeviceBooleanDto {
    private Boolean reprocessorName;
    private Boolean streetAddress;
    private Boolean streetAddress2;
    private Boolean city;
    private Boolean postalCode;
    private Boolean country;
    private Boolean stateOrProvince;
    private Boolean faxNumber;
    private Boolean emailAddress;
}
