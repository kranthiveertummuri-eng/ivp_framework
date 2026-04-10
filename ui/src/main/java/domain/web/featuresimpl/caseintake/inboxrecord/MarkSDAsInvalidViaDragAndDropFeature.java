package domain.web.featuresimpl.caseintake.inboxrecord;

import data.enums.caseintake.ItemsCategory;
import data.enums.caseintake.SourceGroup;
import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.pages.caseintake.inboxitemrecordpage.IInboxItemRecordPage;
import data.models.caseintake.InboxComponentModel;
import data.dto.SDDto;
import utils.RandomUtil;

import static data.enums.caseintake.SourceGroup.INVALID_DOCUMENTS;

public class MarkSDAsInvalidViaDragAndDropFeature extends MarkSDAsInvalidFeature implements Feature {

    private final InboxComponentModel model;
    private final SourceGroup sourceGroup;
    private final SDDto sdDto;
    private IInboxItemRecordPage page;

    public MarkSDAsInvalidViaDragAndDropFeature(InboxComponentModel model, SourceGroup sourceGroup, SDDto sdDto) {
        this.model = model;
        this.sourceGroup = sourceGroup;
        this.sdDto = sdDto;
    }

    @Override
    public void init() {
        page = openInboxItemRecordPage(ItemsCategory.GENERAL, model);
    }

    @Override
    public void execute() {
        String invalidReason = RandomUtil.getRandomString();
        page.getSourceGroupsComponent()
                .expandSourceGroup(sourceGroup)
                .expandSourceGroup(INVALID_DOCUMENTS)
                .dragAndDropDocument(sourceGroup, sdDto.getFileName(), INVALID_DOCUMENTS);
        markSDAsInvalid(invalidReason);
        page.getSourceGroupsComponent()
                .verifyDocumentPresentInSourceGroup(sourceGroup, sdDto.getFileName(), false);
    }
}
