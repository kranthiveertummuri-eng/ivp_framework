package data.models.salesforce;

import data.enums.salesforce.SharingRoles;
import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;

@Builder
@Getter
@EqualsAndHashCode
public class SharingRuleModel {
    String label;
    String ruleName;
    SharingRoles owner;
    String ownerValue;
    SharingRoles shareWith;
    String shareWithValue;
}