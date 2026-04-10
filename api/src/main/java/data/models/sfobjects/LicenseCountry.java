package data.models.sfobjects;

import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;


@Data
public class LicenseCountry {
    @JsonAlias({"DIVPBASE__Region__r"})
    private CountryName region;
    @JsonProperty("DIVPBASE__Country__r")
    private CountryName country;
    @JsonProperty("DIVPBASE__License_Type__r")
    private CountryName licenseType;
}
