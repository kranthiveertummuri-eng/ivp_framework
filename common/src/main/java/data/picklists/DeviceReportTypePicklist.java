package data.picklists;


public enum DeviceReportTypePicklist {

    ADVERSE_EVENT  ( "Adverse Event" ),
    PRODUCT_PROBLEM  ( "Product Problem" ),
    ADVERSE_EVENT_AND_PRODUCT_PROBLEM  ( "Adverse Event & Product Problem" );
     String value;

    DeviceReportTypePicklist(String value)
    {
        this.value=value;
    }

    public String getValue() {
        return value;
    }
}
