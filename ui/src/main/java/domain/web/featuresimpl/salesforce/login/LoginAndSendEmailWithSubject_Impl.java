package domain.web.featuresimpl.salesforce.login;

import data.dto.EmailDto;
import data.enums.AppUser;
import data.enums.salesforce.SfAppName;
import domain.web.featuresimpl.Feature;
import domain.web.featuresimpl.caseintake.SendEmail.EmailUtil;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;
import domain.web.pageobjects.pages.APIPageFactory;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import lombok.extern.java.Log;
import org.testng.Assert;
import utils.TestContext;
import utils.TimeUtils;
import utils.wsc.api_query.InboxQuery;

@Log
public class LoginAndSendEmailWithSubject_Impl implements Feature {
    private final EmailDto emailDto;
    private final AppUser appUser;
    private final SfAppName sfAppName;

    private final String emailSubject;

    public LoginAndSendEmailWithSubject_Impl(EmailDto emailDto, String emailSubject, AppUser appUser, SfAppName sfAppName) {
        this.emailDto = emailDto;
        this.emailSubject = emailSubject;
        this.appUser = appUser;
        this.sfAppName = sfAppName;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        EmailUtil.sendEmailWithAttachment(emailSubject, emailDto.getAttachmentFileName());

        CaseIntakePageFactory.getWrappedLoginPage()
                .performLoginAndSwitchApp(appUser, sfAppName);
        TimeUtils.tryWaitUntil(() -> !new InboxQuery().getInboxIdByEmailSubject(emailSubject).isEmpty(), TimeUtils.TIMEOUT_XXXL, TimeUtils.TIMEOUT_XL);

        emailDto.setInboxId(APIPageFactory.getInboxQuery().getInboxIdByEmailSubject(emailSubject));

        Assert.assertFalse(emailDto.getInboxId().isEmpty(), "Inbox was not created");
        TestContext.setInboxId(emailDto.getInboxId());
        UnifiedPageFactory.getWrappedGlobalHeader()
                .closeAllTabs();
    }

}