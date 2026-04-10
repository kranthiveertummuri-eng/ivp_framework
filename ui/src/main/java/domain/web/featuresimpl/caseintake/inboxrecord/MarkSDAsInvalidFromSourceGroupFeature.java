package domain.web.featuresimpl.caseintake.inboxrecord;

import data.enums.caseintake.ItemsCategory;
import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.pages.caseintake.inboxitemrecordpage.IInboxItemRecordPage;
import data.models.caseintake.InboxComponentModel;
import data.dto.SDDto;

import static data.enums.caseintake.SourceGroup.UNGROUPED_DOCUMENTS;
import static utils.RandomUtil.getRandomString;

public class MarkSDAsInvalidFromSourceGroupFeature extends MarkSDAsInvalidFeature implements Feature {
    private final InboxComponentModel model;
    private final SDDto sdDto;
    private IInboxItemRecordPage page;

    public MarkSDAsInvalidFromSourceGroupFeature(InboxComponentModel model, SDDto sdDto) {
        this.model = model;
        this.sdDto = sdDto;
    }

    @Override
    public void init() {
        page = openInboxItemRecordPage(ItemsCategory.GENERAL, model);
    }

    @Override
    public void execute() {
        String invalidReason = getRandomString();
        page.getSourceGroupsComponent()
                .expandSourceGroup(UNGROUPED_DOCUMENTS)
                .markDocumentAsInvalid(sdDto.getFileName());
        markSDAsInvalid(invalidReason);
        verifyDocumentInSourceGroup(page, sdDto, invalidReason);
    }
}
