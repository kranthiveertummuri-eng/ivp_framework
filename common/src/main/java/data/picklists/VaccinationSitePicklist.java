package data.picklists;


public enum VaccinationSitePicklist {

    LEFT_ARM  ( "Left Arm" ),
    LEFT_DELTOID  ( "Left Deltoid" ),
    LEFT_GLUTEUS_MEDIUS  ( "Left Gluteus Medius" ),
    LEFT_LOWER_FOREARM  ( "Left Lower Forearm" ),
    LEFT_THIGH  ( "Left Thigh" ),
    LEFT_VASTUS_LATERALIS  ( "Left Vastus Lateralis" ),

    RIGHT_ARM  ( "Right Arm" ),
    RIGHT_DELTOID  ( "Right Deltoid" ),
    RIGHT_GLUTEUS_MEDIUS  ( "Right Gluteus Medius" ),
    RIGHT_LOWER_FOREARM  ( "Right Lower Forearm" ),
    RIGHT_THIGH  ( "Right Thigh" ),
    RIGHT_VASTUS_LATERALIS  ( "Right Vastus Lateralis" );




     String value;

    VaccinationSitePicklist(String value)
    {
        this.value=value;
    }

    public String getValue() {
        return value;
    }
}
