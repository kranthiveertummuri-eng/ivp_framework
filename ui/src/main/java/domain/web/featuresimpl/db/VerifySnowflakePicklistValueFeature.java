package domain.web.featuresimpl.db;

import data.picklists.PicklistFromSnowflake;
import domain.web.featuresimpl.Feature;
import org.testng.Assert;

public class VerifySnowflakePicklistValueFeature implements Feature {
    private final PicklistFromSnowflake snowflakeValue;
    private final String expectedValue;
    private final String message;

    public VerifySnowflakePicklistValueFeature(PicklistFromSnowflake snowflakeValue, String expectedValue, String message) {
        this.snowflakeValue = snowflakeValue;
        this.expectedValue = expectedValue;
        this.message = message;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        Assert.assertEquals(snowflakeValue.getLabelLocalized(), expectedValue, message);
    }
}