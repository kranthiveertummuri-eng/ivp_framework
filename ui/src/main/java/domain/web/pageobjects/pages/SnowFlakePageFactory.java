package domain.web.pageobjects.pages;

import utils.snowflake.ISnowFlakeVerify;
import utils.snowflake.SnowFlakeVerify;


public class SnowFlakePageFactory extends PageFactory {
    public static ISnowFlakeVerify getSnowFlakeVerify() {
        return wrap(new SnowFlakeVerify(), ISnowFlakeVerify.class);
    }
}
