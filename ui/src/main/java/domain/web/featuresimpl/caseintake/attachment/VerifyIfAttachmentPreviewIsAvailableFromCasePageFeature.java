package domain.web.featuresimpl.caseintake.attachment;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.WebDriverRunner;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;
import org.openqa.selenium.WebDriver;
import utils.TimeUtils;

import java.util.ArrayList;

public class VerifyIfAttachmentPreviewIsAvailableFromCasePageFeature implements Feature {

    private String attachmentName;
    private boolean shouldPreviewBeAvailable;

    public VerifyIfAttachmentPreviewIsAvailableFromCasePageFeature(String attachmentName, boolean shouldPreviewBeAvailable) {
        this.attachmentName = attachmentName;
        this.shouldPreviewBeAvailable = shouldPreviewBeAvailable;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        UnifiedPageFactory.getCaseDetailsPage()
                .clickOnAttachmentInGrid(attachmentName)
                .clickAttachmentHyperLink(attachmentName)
                .verifyIfDocumentPreviewIsAvailable(shouldPreviewBeAvailable);
        UnifiedPageFactory.getWrappedGlobalHeader()
                .closeActiveSubtabForCI();
    }
}

