package data.enums.caseintake;

import java.util.Arrays;

public enum EventsAsReported {

    FEVER("FEVER", ""),
    FEVER_LOWERCASE("Fever", ""),
    RASH("Rash", "10037844"),
    PYREXIA("Pyrexia", ""),
    HEADACHE("Headache", ""),
    HIVES("Hives", "10020197"),
    RHINITIS("Rhinitis", "10039083"),
    SEIZURE("Seizure", "10039906");

    private final String events;
    private final String code;

    EventsAsReported(String events, String code) {
        this.events = events;
        this.code = code;
    }

    public String getEventValue() {
        return events;
    }

    public String getEventCode() {
        return code;
    }

    public static EventsAsReported getEventByCode(String code) {
        return Arrays.stream(values())
                .filter(item -> item.getEventCode().equals(code))
                .findFirst()
                .orElse(null);
    }
}