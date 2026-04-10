package domain.web.featuresimpl.caseintake.inboxrecord;

import data.dto.SDDto;
import data.enums.caseintake.ItemsCategory;
import data.models.caseintake.InboxComponentModel;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import domain.web.pageobjects.pages.caseintake.inboxitemrecordpage.IInboxItemRecordPage;

import static utils.RandomUtil.getRandomString;

public class MarkSDAsInvalidFromSDGridFeature extends MarkSDAsInvalidFeature implements Feature {
    private final InboxComponentModel model;
    private final SDDto sdDto;
    private final String invalidReason;
    private IInboxItemRecordPage page;

    public MarkSDAsInvalidFromSDGridFeature(InboxComponentModel model, SDDto sdDto) {
        this(model, sdDto, getRandomString());
    }

    public MarkSDAsInvalidFromSDGridFeature(InboxComponentModel model, SDDto sdDto, String invalidReason) {
        this.model = model;
        this.sdDto = sdDto;
        this.invalidReason = invalidReason;
    }

    @Override
    public void init() {
        page = openInboxItemRecordPage(ItemsCategory.GENERAL, model);
    }

    @Override
    public void execute() {
        page.getSourceDocumentsComponent().openDocument(sdDto.getFileName());
        UnifiedPageFactory.getDocumentViewerPage()
                .clickMarkAsInvalid();
        markSDAsInvalid(invalidReason);
    }
}
