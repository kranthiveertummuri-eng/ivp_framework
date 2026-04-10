package data.enums.casesubmission;

public enum TableLevel {

    FIRST("1"), SECOND("2"), THIRD("3");

    private final String level;

    TableLevel(String level) {
        this.level = level;
    }

    public String getLevel(){
        return level;
    }
}
