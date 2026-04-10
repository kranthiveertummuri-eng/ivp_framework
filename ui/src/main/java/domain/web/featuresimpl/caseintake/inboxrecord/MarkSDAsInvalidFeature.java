package domain.web.featuresimpl.caseintake.inboxrecord;

import domain.web.pageobjects.pages.CaseIntakePageFactory;
import domain.web.pageobjects.pages.caseintake.inboxitemrecordpage.IInboxItemRecordPage;
import data.dto.SDDto;

import java.util.List;

import static data.enums.caseintake.ItemStatus.ACCEPTED;
import static data.enums.caseintake.ItemStatus.IN_PROGRESS;
import static data.enums.caseintake.SourceGroup.INVALID_DOCUMENTS;
import static data.enums.caseintake.SourceGroup.UNGROUPED_DOCUMENTS;

public abstract class MarkSDAsInvalidFeature extends InboxRecordBaseFeature {

    void markSDAsInvalid(String invalidReason) {
        CaseIntakePageFactory.getWrappedMarkAsInvalidSDOverlay()
                .verifyPopupOpen()
                .verifyCancelBtnVisible()
                .save();
        CaseIntakePageFactory.getWrappedMarkAsInvalidSDOverlay()
                .verifyInboxErrorMessage()
                .populateComment(invalidReason)
                .save()
                .verifyPopupNotDisplayed();
    }

    void verifyDocumentInSourceGroup(IInboxItemRecordPage page, SDDto sdDto, String invalidReason) {
        if (List.of(IN_PROGRESS, ACCEPTED).contains(page.recordPageHeader().getInboxStatus())) {
            page.getSourceGroupsComponent()
                    .expandSourceGroup(INVALID_DOCUMENTS)
                    .verifyDocumentPresentInSourceGroup(INVALID_DOCUMENTS, sdDto.getFileName(), true)
                    .verifyInvalidReason(sdDto.getFileName(), invalidReason)
                    .expandSourceGroup(UNGROUPED_DOCUMENTS)
                    .verifyDocumentPresentInSourceGroup(UNGROUPED_DOCUMENTS, sdDto.getFileName(), false);
        }
    }
}
