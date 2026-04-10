package data.picklists;


public enum AvailabilityOfDeviceForEvaluationPicklist {

    DESTROYED  ( "Destroyed" ),
    RETURNED_TO_MANUFACTURE  ( "Returned to Manufacturer" ),
    RETURNED_TO_IMPORTER  ( "Returned to Importer" ),
    Other  ( "Other" );
     String value;

    AvailabilityOfDeviceForEvaluationPicklist(String value)
    {
        this.value=value;
    }

    public String getValue() {
        return value;
    }
}
