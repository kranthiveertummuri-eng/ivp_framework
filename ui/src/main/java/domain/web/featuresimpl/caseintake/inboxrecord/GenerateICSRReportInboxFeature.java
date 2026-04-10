package domain.web.featuresimpl.caseintake.inboxrecord;

import data.enums.caseintake.ItemsCategory;
import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.pages.caseintake.inboxitemrecordpage.IInboxItemRecordPage;
import data.models.caseintake.InboxComponentModel;
import data.dto.SDDto;
import org.apache.commons.lang.StringUtils;

import static utils.JavaScriptFunction.waitForHTML;
import static utils.WaitUtils.waitForSpinnerToDisappear;

public class GenerateICSRReportInboxFeature extends InboxRecordBaseFeature implements Feature {

    private final InboxComponentModel model;
    private final SDDto sdDto;
    private IInboxItemRecordPage page;

    public GenerateICSRReportInboxFeature(InboxComponentModel model, SDDto sdDto) {
        this.model = model;
        this.sdDto = sdDto;
    }

    @Override
    public void init() {
        page = openInboxItemRecordPage(ItemsCategory.GENERAL, model);
    }

    @Override
    public void execute() {
        SDTableFeature initialSDTableFeature = new SDTableFeature(sdDto);
        initialSDTableFeature.selectSDForPreviewing();
        waitForHTML();
        page.getBoxPreviewerComponent().clickGenerateBtn()
                .verifyGeneratingMessage();
        waitForSpinnerToDisappear(330000);
        page.getUpdateNotificator().refresh();
        waitForHTML();
        new SDTableFeature(generatedModel()).verifySDDetails();
    }

    private SDDto generatedModel() {
        return SDDto.builder()
                .fileName("E2B_Decoded_" + StringUtils.substringBeforeLast(sdDto.getFileName(), ".") + ".pdf")
                .storageFileType("PDF")
                .documentStatus("Extracted")
                .build();
    }
}
