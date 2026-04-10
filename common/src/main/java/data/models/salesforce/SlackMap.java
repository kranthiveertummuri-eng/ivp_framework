package data.models.salesforce;


import com.qaprosoft.carina.core.foundation.crypto.CryptoTool;

import java.io.File;
import java.util.HashMap;

public class SlackMap {

    private final static HashMap<String, String> SLACK_MAP = new HashMap<>();

    static {
        SLACK_MAP.put("password_check_channel", "WikjsiNBeEjLbyNZSZ/+VA==");
        SLACK_MAP.put("app_token", "5FP+rUBkJVAsn8Tzt0L6yz+c8Ha3mCvv79i/BmnwtXtIVCY9i5ZPZtNTA0Ht1sKjY5rx9zOM8vNvcu/NVrP5tg==");
    }

    public static String get(String key) {
        return new CryptoTool(System.getProperty("user.dir") + File.separator + "crypto.key").decrypt(SLACK_MAP.get(key));
    }
}
