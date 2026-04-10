package domain.web.featuresimpl.caseintake.intakeitems;

import data.enums.caseintake.ItemsCategory;
import domain.web.featuresimpl.Feature;
import domain.web.featuresimpl.caseintake.inboxrecord.SDTableFeature;
import domain.web.pageobjects.overlays.caseintake.IMarkAsInvalidSDOverlay;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import domain.web.pageobjects.pages.caseintake.intakeitemrecordpage.IIntakeItemRecordPage;
import data.models.caseintake.InboxComponentModel;
import data.dto.InvalidSDJustificationDto;
import data.dto.SDDto;

import static utils.JavaScriptFunction.waitForHTML;

public class VerifyInvalidJustificationSDModalWindowFeature extends IntakeRecordBaseFeature implements Feature {
    private final InboxComponentModel model;
    private SDTableFeature sdTableFeature;
    private IIntakeItemRecordPage page;
    private InvalidSDJustificationDto invalidJustificationModel;
    private SDDto sdDto;


    public VerifyInvalidJustificationSDModalWindowFeature(InboxComponentModel model, SDDto sdDto, InvalidSDJustificationDto invalidJustificationModel) {
        this.model = model;
        this.sdDto = sdDto;
        this.invalidJustificationModel = invalidJustificationModel;
    }

    @Override
    public void init() {
        page = openIntakeItemRecordPage(ItemsCategory.GENERAL, model);
    }

    @Override
    public void execute() {
        waitForHTML();
        sdTableFeature = new SDTableFeature(sdDto);
        sdTableFeature.expandActions();
        sdTableFeature.markAsInvalid();

        IMarkAsInvalidSDOverlay justificationWindow = CaseIntakePageFactory.getWrappedMarkAsInvalidSDOverlay();
        waitForHTML();
        justificationWindow.save();
        justificationWindow.verifyWarningDropdownMessage()
                .selectInvalidReason("Other")
                .save();
        justificationWindow.verifyWarningOtherMessage()
                .populateComment(invalidJustificationModel.getOther())
                .save()
                .verifyPopupNotDisplayed();
    }
}
