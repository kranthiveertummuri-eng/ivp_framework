package domain.web.featuresimpl.salesforce.login;

import data.dto.E2bDto;
import data.enums.AppUser;
import data.enums.salesforce.SfAppName;
import domain.web.featuresimpl.Feature;
import domain.web.featuresimpl.caseintake.e2b.E2BUtil;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;
import domain.web.pageobjects.pages.APIPageFactory;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import lombok.extern.java.Log;
import org.openqa.selenium.InvalidArgumentException;
import utils.TimeUtils;
import utils.wsc.api_query.SourceDocumentQuery;

@Log
public class LoginAndSendE2B_Impl implements Feature {
    private final E2bDto e2bDto;
    private final AppUser appUser;
    private final SfAppName sfAppName;

    public LoginAndSendE2B_Impl(E2bDto e2bDto, AppUser appUser, SfAppName sfAppName) {
        this.e2bDto = e2bDto;
        this.appUser = appUser;
        this.sfAppName = sfAppName;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        String attachmentFileNameModified;
        switch (e2bDto.getE2bType()) {
            case R2:
                attachmentFileNameModified = E2BUtil.sendE2BAttachmentR2ToCompute(e2bDto.getXmlName());
                break;
            case R3:
            case PMDA:
                attachmentFileNameModified = E2BUtil.sendE2BAttachmentR3ToCompute(e2bDto.getXmlName());
                break;
            case R2_PVI:
                attachmentFileNameModified = E2BUtil.sendE2BAttachmentR2PVIToCompute(e2bDto.getXmlName());
                break;
            default:
                throw new InvalidArgumentException("Unexpected argument: " + e2bDto.getE2bType());
        }
        CaseIntakePageFactory.getWrappedLoginPage()
                .performLoginAndSwitchApp(appUser, sfAppName);
        TimeUtils.tryWaitUntil(() -> !SourceDocumentQuery.getInboxIdBySourceFileNameS(attachmentFileNameModified).isEmpty(), TimeUtils.TIMEOUT_XXXL, TimeUtils.TIMEOUT_XL);
        e2bDto.setInboxId(APIPageFactory.getSourceDocumentQuery().getInboxIdBySourceFileName(attachmentFileNameModified));
    }

}