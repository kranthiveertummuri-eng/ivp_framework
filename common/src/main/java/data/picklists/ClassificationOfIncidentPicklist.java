package data.picklists;


public enum ClassificationOfIncidentPicklist {

    INVESTIGATIONAL_TESTING  ( "Investigational Testing" ),
    SPECIAL_ACCESS_PROGRAM  ( "Special Access Program" ),
    RADIATION_EMITTING_DEVICE  ( "Radiation Emitting Device" );




     String value;

    ClassificationOfIncidentPicklist(String value)
    {
        this.value=value;
    }

    public String getValue() {
        return value;
    }
}
