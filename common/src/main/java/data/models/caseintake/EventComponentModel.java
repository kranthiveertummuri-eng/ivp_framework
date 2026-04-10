package data.models.caseintake;

import data.picklists.CodingStatus;
import data.picklists.EventOutcomeSnowflake;
import data.picklists.EventSeriousnessSnowflake;
import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;

@Builder
@Data
public class EventComponentModel {
    private String eventAsReported;
    private String eventAsReportedJa;
    private String eventAsReportedTranslated;
    private String nativeLanguage;
    private String fakeEventAsReported;
    private Boolean alwaysSerious;
    private EventSeriousnessSnowflake eventSeriousness;
    private String diagnosis;
    private String startDate;
    private String endDate;
    private String medDraSOC;
    private String medDraHLGT;
    private String medDraHLT;
    private String medDraPT;
    private String medDraLLT;
    private CodingStatus codingStatus;
    private EventOutcomeSnowflake outcome;
    private String causedProlongedHospitalization;
    private Boolean medicallySignificant;
    private Boolean causedProlongedHospitalizationBoolean;
    private Boolean medicallySignificantBoolean;
    private Boolean resultsInDeath;
    private Boolean lifeThreatening;
    private Boolean disablingIncapacitating;
    private Boolean congenitalAnomalyBirthDefect;
    private boolean isCoded;
    private String isTermHighlighted;
    private Double duration;
    private String durationUnit;
    private String meddraVersion;
    private String eventAsReportedInNativeLanguage;
    private String eventAsReportedForTranslation;
    private String meddraCodeValue;

    private Boolean death;
    private Boolean hospitalization;
    private String medDraRefId;
    private LocalDateTime startDateDate;
    private String startDateDateNF;
    private LocalDateTime endDateDate;
    private String endDateDateNF;
    private Boolean iarAndIrr;
    private Boolean dme;
    private Boolean aesiEvent;
    private String aesiEventOverrideJustification;
    private String dmeOverrideJustification;
    private String dateEventBecameSerious;
}
