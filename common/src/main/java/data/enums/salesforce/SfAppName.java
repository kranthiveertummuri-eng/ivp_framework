package data.enums.salesforce;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@ToString
@Getter
@AllArgsConstructor
public enum SfAppName {
    CASE_INTAKE("Case Intake", "ケースインテーク"),
    CASE_PROCESSING("Case Processing", "ケース処理"),
    SUBMISSIONS("Submissions", ""),
    VIGILANCE_ADMIN("Vigilance Admin", "");
    private String value;
    private String jpValue;

}
