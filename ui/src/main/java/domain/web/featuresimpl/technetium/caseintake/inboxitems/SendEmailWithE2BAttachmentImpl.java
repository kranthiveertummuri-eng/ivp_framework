package domain.web.featuresimpl.technetium.caseintake.inboxitems;

import data.dto.EmailDto;
import data.enums.AppUser;
import data.enums.salesforce.SfAppName;
import domain.web.featuresimpl.Feature;
import domain.web.featuresimpl.caseintake.SendEmail.EmailUtil;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;
import domain.web.pageobjects.pages.APIPageFactory;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import org.testng.Assert;
import utils.TestContext;
import utils.TimeUtils;
import utils.wsc.api_query.SourceDocumentQuery;

public class SendEmailWithE2BAttachmentImpl implements Feature {
    private final EmailDto emailDto;
    private final AppUser appUser;
    private final SfAppName sfAppName;

    String emailSubject;
    String attachmentFileName;

    public SendEmailWithE2BAttachmentImpl(EmailDto emailDto, AppUser appUser, SfAppName sfAppName, String emailSubject, String attachmentFileName) {
        this.emailDto = emailDto;
        this.appUser = appUser;
        this.sfAppName = sfAppName;
        this.emailSubject=emailSubject;
        this.attachmentFileName = attachmentFileName;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        EmailUtil.sendEmailWithE2BAttachment(emailSubject, emailDto.getAttachmentFileName());
        CaseIntakePageFactory.getWrappedLoginPage()
                .performLoginAndSwitchApp(appUser, sfAppName);
        TimeUtils.tryWaitUntil(() -> !SourceDocumentQuery.getInboxIdBySourceFileNameS(attachmentFileName).isEmpty(), TimeUtils.TIMEOUT_XXXL, TimeUtils.TIMEOUT_XL);
        emailDto.setInboxId(APIPageFactory.getSourceDocumentQuery().getInboxIdBySourceFileName(attachmentFileName));
        Assert.assertFalse(emailDto.getInboxId().isEmpty(), "Inbox was not created");
        TestContext.setInboxId(emailDto.getInboxId());

        UnifiedPageFactory.getWrappedGlobalHeader()
                .closeAllTabs();

    }
}
