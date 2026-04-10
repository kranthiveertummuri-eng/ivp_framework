package data.dto;

import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.ToString;

@Builder
@Getter
@EqualsAndHashCode
@ToString
public class LocalProductVaccineBooleanDto {
    private Boolean vaccineAdminsteredBy;
    private Boolean title;
    private Boolean firstName;
    private Boolean middleName;
    private Boolean lastName;
}
