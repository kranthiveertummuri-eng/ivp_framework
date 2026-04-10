package data.enums.casesubmission.reportscheduler;

public enum ProfileName {
    FDA_R2("FDA_R2"),
    EMA_R2("EMA_R2"),
    FDA_R3("FDA_R3"),
    EMA_R3("EMA_R3");

    private final String profileName;

    ProfileName(String profileName){
        this.profileName = profileName;
    }

    public String getProfileName(){
        return profileName;
    }
}
