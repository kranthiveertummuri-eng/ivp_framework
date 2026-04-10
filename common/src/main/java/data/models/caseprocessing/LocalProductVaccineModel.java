package data.models.caseprocessing;

import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.ToString;

@Builder
@Getter
@EqualsAndHashCode
@ToString
public class LocalProductVaccineModel {
    private String vaccineAdminsteredBy;
    private String title;
    private String firstName;
    private String middleName;
    private String lastName;
}
