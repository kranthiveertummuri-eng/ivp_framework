package domain.web.featuresimpl.caseintake.e2b;

import data.dto.E2bDto;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;
import domain.web.pageobjects.pages.APIPageFactory;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import groovy.util.logging.Log;
import org.openqa.selenium.InvalidArgumentException;
import org.testng.Assert;
import utils.TimeUtils;
import utils.wsc.api_query.InboxQuery;
import utils.wsc.api_query.SourceDocumentQuery;

@Log
public class SendE2BFeature implements Feature {
    private final E2bDto e2bDto;

    public SendE2BFeature(E2bDto e2bDto) {
        this.e2bDto = e2bDto;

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
        TimeUtils.tryWaitUntil(() -> !SourceDocumentQuery.getInboxIdBySourceFileNameS(attachmentFileNameModified).isEmpty(), TimeUtils.TIMEOUT_XXXL, TimeUtils.TIMEOUT_XL);
        e2bDto.setInboxId(APIPageFactory.getSourceDocumentQuery().getInboxIdBySourceFileName(attachmentFileNameModified));
    }

}