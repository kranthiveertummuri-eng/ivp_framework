package data.picklists;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
@Deprecated
//TODO To be replaced with InvalidJustificationSnowflake.class
public enum InboxInvalidReason {
    PATIENT_INFORMATION_MISSING("Patient Information missing"),
    NOT_VALID_AE_INFORMATION("Not Valid AE information"),
    REPORTER_INFORMATION_MISSING("Reporter Information missing"),
    EVENT_INFORMATION_MISSING("Event Information missing"),
    SUSPECT_PRODUCT_INFORMATION_MISSING("Suspect Product Information missing"),
    OTHER("Other"),
    NO_AUTHOR("No Author (Lit Only)"),
    INVALID_LIT_META_ANALYSIS("No Lit_Meta-analysis"),
    NO_AE_W_SPECIAL_SITUATION("No AE w Special Situation"),
    NO_COMPANY_PRODUCT_SIGNAL("No Company Product Signal"),
    DEVICE_VAR_LICENSED("No Device Var. Licensed"),
    COMPOUNDED_NON_VALID("Compounded Non-valid");

    private String name;
}