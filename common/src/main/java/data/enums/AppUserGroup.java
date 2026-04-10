package data.enums;

public enum AppUserGroup {

    QU_EU_INTAKE("QU-EU-INTAKE"),
    QU_US_MED_REVIEW("QU-US-Med Review"),
    QU_US_FINALIZATION("QU-US-Finalization"),
    QU_US_SUBMISSION("QU-US-Submission"),
    QU_US_DATA_ENTRY("QU-US-Data Entry"),
    QU_US_INTAKE("QU-US-INTAKE"),
    QU_US_INBOX("QU-US-INBOX"),
    QU_SAFETY_INBOX("QU-Safety-INBOX"),
    QU_SAFETY_INTAKE("QU-Safety-INTAKE"),
    QU_EU_DATA_ENTRY("QU-EU-Data Entry");

    final String name;

    AppUserGroup(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

}