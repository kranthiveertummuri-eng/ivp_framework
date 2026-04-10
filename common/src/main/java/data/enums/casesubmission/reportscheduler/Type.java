package data.enums.casesubmission.reportscheduler;

public enum Type {
    REPORT("Report"),
    CASE("Case"),
    VERSION("Version");

    private final String type;

    Type(String type){
        this.type = type;
    }

    public String getType(){
        return type;
    }
}
