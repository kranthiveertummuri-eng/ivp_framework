package data.models.token.response;

import lombok.Setter;
import org.simpleframework.xml.Element;
import org.simpleframework.xml.Root;

@Setter
@Root(name = "userInfo")
public class UserInfo {
    @Element(name = "accessibilityMode")
    boolean accessibilityMode;
    @Element(name = "chatterExternal")
    boolean chatterExternal;
    @Element(name = "currencySymbol")
    String currencySymbol;
    @Element(name = "orgAttachmentFileSizeLimit")
    String orgAttachmentFileSizeLimit;
    @Element(name = "orgDefaultCurrencyIsoCode")
    String orgDefaultCurrencyIsoCode;
    @Element(name = "orgDefaultCurrencyLocale")
    String orgDefaultCurrencyLocale;
    @Element(name = "orgDisallowHtmlAttachments")
    boolean orgDisallowHtmlAttachments;
    @Element(name = "orgHasPersonAccounts")
    boolean orgHasPersonAccounts;
    @Element(name = "organizationId")
    String organizationId;
    @Element(name = "organizationMultiCurrency")
    boolean organizationMultiCurrency;
    @Element(name = "organizationName")
    String organizationName;
    @Element(name = "profileId")
    String profileId;
    @Element(name = "roleId", required = false)
    String roleId;
    @Element(name = "sessionSecondsValid")
    String sessionSecondsValid;
    @Element(name = "userDefaultCurrencyIsoCode", required = false)
    String userDefaultCurrencyIsoCode;
    @Element(name = "userEmail")
    String userEmail;
    @Element(name = "userFullName")
    String userFullName;
    @Element(name = "userId")
    String userId;
    @Element(name = "userLanguage")
    String userLanguage;
    @Element(name = "userLocale")
    String userLocale;
    @Element(name = "userName")
    String userName;
    @Element(name = "userTimeZone")
    String userTimeZone;
    @Element(name = "userType")
    String userType;
    @Element(name = "userUiSkin")
    String userUiSkin;
}
