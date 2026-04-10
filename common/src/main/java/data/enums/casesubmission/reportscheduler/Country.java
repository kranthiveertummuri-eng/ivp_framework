package data.enums.casesubmission.reportscheduler;

public enum  Country {

    USA("United States"),
    EU("EU"),
    ALBANIA("Albania"),
    JAPAN("Japan"),
    UNITED_KINGDOM("United Kingdom"),
    UNITED_STATES("United States"),
    BELGIUM("Belgium"),
    UK("United Kingdom"),
    GERMANY("Germany"),
    FRANCE("France"),
    CANADA("Canada"),
    SPAIN("Spain"),
    ITALY("Italy"),
    WORLD("World"),
    EMPTY_COUNTRY("");

    private final String country;

    Country(String country){
        this.country = country;
    }

    public String getCountry(){
        return country;
    }
}
