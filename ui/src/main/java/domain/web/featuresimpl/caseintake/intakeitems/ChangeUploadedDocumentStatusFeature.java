package domain.web.featuresimpl.caseintake.intakeitems;

import data.enums.caseintake.ItemsCategory;
import domain.web.featuresimpl.Feature;
import domain.web.featuresimpl.caseintake.inboxrecord.SDTableFeature;
import domain.web.page_objects_unified.pages.IAttachmentFullView;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;
import domain.web.pageobjects.overlays.caseintake.IMarkAsInvalidSDOverlay;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import domain.web.pageobjects.pages.caseintake.intakeitemrecordpage.IIntakeItemRecordPage;
import data.models.caseintake.InboxComponentModel;
import data.dto.InvalidSDJustificationDto;
import data.dto.SDDto;
import org.apache.commons.lang3.StringUtils;

import java.util.Objects;

import static org.testng.Assert.assertEquals;
import static utils.JavaScriptFunction.waitForHTML;

public class ChangeUploadedDocumentStatusFeature extends IntakeRecordBaseFeature implements Feature {
    private final InboxComponentModel model;
    private SDTableFeature sdTableFeature;
    private IIntakeItemRecordPage page;
    private boolean markInvalid;
    private InvalidSDJustificationDto invalidJustificationModel;
    private SDDto sdDto;


    public ChangeUploadedDocumentStatusFeature(InboxComponentModel model, SDDto sdDto, boolean markInvalid,
                                               InvalidSDJustificationDto invalidJustificationModel) {
        this.model = model;
        this.markInvalid = markInvalid;
        this.sdDto = sdDto;
        this.invalidJustificationModel = invalidJustificationModel;
    }

    @Override
    public void init() {
        page = openIntakeItemRecordPage(ItemsCategory.GENERAL, model);
    }

    @Override
    public void execute() {
        IAttachmentFullView iAttachmentFullView = UnifiedPageFactory.getCaseDetailsPage()
                .clickOnAttachmentInGrid(sdDto.getFileName());
        if (markInvalid) {
            iAttachmentFullView.clickMarkAsInvalid();
            markAsInvalid();
        } else {
            iAttachmentFullView.clickMarkAsValid();
            markAsValid();
        }
        waitForHTML();
        UnifiedPageFactory.getWrappedGlobalHeader().closeActiveSubtabForCI();
    }

    private void markAsValid() {
        IMarkAsInvalidSDOverlay invalidOverlay = CaseIntakePageFactory.getWrappedMarkAsInvalidSDOverlay();
        waitForHTML();
        invalidOverlay.save();
        invalidOverlay.verifyWarningValidMessage()
                .populateComment(invalidJustificationModel.getValidJustification())
                .save();
    }

    private void markAsInvalid() {
        if (Objects.nonNull(invalidJustificationModel.getOther())) {
            String limit80 = StringUtils.substring(invalidJustificationModel.getOther(), 0, 120);
            CaseIntakePageFactory.getWrappedMarkAsInvalidSDOverlay()
                    .selectInvalidReason("Other")
                    .populateComment(limit80)
                    .save()
                    .verifyPopupNotDisplayed();
//            String dbValue = SOQLHelpers.getInvalidOtherJustificationByIntakeId(getIntakeByInbox(model).getId(), sdModel.getFileName());
//            assertEquals(dbValue, limit80, "Count of characters is wrong!");
        } else {
            CaseIntakePageFactory.getWrappedMarkAsInvalidSDOverlay()
                    .selectInvalidReason("Not Required")
                    .save()
                    .verifyPopupNotDisplayed();
        }
    }
}
