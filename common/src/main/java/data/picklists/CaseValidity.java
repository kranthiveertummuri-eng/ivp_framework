package data.picklists;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum CaseValidity {
    VALID_CASE("Valid Case"),
    INVALID_CASE("Invalid Case"),
    NON_CASE("Non-Case"),
    PASS_THROUGH_CASE("Pass-Through Case");

    private String validity;
}