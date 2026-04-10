package data.picklists;


public enum GenderIdentificationPicklist {


    VALUE_1  ( "Cisgender man/boy (gender corresponds with birth sex)" ),
    VALUE_2  ( "Cisgender woman/girl (gender corresponds with birth sex)" ),
    VALUE_3  ( "Transgender man/trans man/ female-to-male (FTM)" ),

    VALUE_4  ( "Transgender woman/trans woman/ male-to-female (MTF)" ),
    VALUE_5  ( "Other gender category; please specify" ),
    VALUE_6  ( "Decline to answer" );

     String value;

    GenderIdentificationPicklist(String value)
    {
        this.value=value;
    }

    public String getValue() {
        return value;
    }
}
