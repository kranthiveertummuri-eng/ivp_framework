package data.dto;

import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.ToString;

@Builder
@Getter
@EqualsAndHashCode
@ToString
public class PIISecurityBooleanDto {
    private Boolean containsPII;
    private Boolean addToAll;
    private Boolean addToAllOnEdit;
    private Boolean containsPIIAfterEdit;
    private Boolean addToAllEnabled;
    private Boolean clickOnAddToAll;
    private Boolean containsPIIEnabled;
}
