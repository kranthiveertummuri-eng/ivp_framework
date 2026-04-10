package utility.translations;

import lombok.Builder;
import lombok.Getter;
import lombok.ToString;

@Getter
@Builder
@ToString
public class FieldPicklistTranslationDto {
    private String uniqueId;
    private String salesforceFullName;
    private String sectionOrConfigurability;
    private String labelEn;
    private String labelJa;
}
