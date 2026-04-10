package domain.web.featuresimpl.caseintake.intakeitems;

import data.enums.caseintake.ItemsCategory;
import domain.web.featuresimpl.Feature;
import domain.web.featuresimpl.caseintake.inboxrecord.SDTableFeature;
import domain.web.pageobjects.overlays.caseintake.IEditJustificationSDOverlay;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import domain.web.pageobjects.pages.caseintake.intakeitemrecordpage.IIntakeItemRecordPage;
import data.models.caseintake.InboxComponentModel;
import data.dto.InvalidSDJustificationDto;
import data.dto.SDDto;
import org.assertj.core.internal.bytebuddy.utility.RandomString;

import java.util.Objects;

import static utils.JavaScriptFunction.waitForHTML;

public class VerifyEditJustificationSDModalWindowFeature extends IntakeRecordBaseFeature implements Feature {
    private static final String NEW_JUSTIFICATION = RandomString.make(3);
    private final InboxComponentModel model;
    private SDTableFeature sdTableFeature;
    private IIntakeItemRecordPage page;
    private InvalidSDJustificationDto invalidJustificationModel;
    private SDDto sdDto;


    public VerifyEditJustificationSDModalWindowFeature(InboxComponentModel model, SDDto sdDto, InvalidSDJustificationDto invalidJustificationModel) {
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
        sdTableFeature = new SDTableFeature(sdDto);
        sdTableFeature.clickEditJustificationButton();

        IEditJustificationSDOverlay justificationWindow = CaseIntakePageFactory.getWrappedEditJustificationSDOverlay();
        waitForHTML();
        if (Objects.nonNull(invalidJustificationModel.getOther())) {
            justificationWindow.verifyCancelBtnVisible()
                    .verifyDropdownValue("Other")
                    .verifyOtherJustificationValue(invalidJustificationModel.getOther(), model.getId(), sdDto.getFileName())
                    .typeInvalidReason(NEW_JUSTIFICATION)
                    .save();
            waitForHTML();
            justificationWindow.verifyOtherJustificationValue(invalidJustificationModel.getOther().concat(NEW_JUSTIFICATION),
                    model.getId(), sdDto.getFileName());
        }
        if (Objects.nonNull(invalidJustificationModel.getValidJustification())) {
            justificationWindow.verifyCancelBtnVisible()
                    .verifyOtherJustificationValue(invalidJustificationModel.getValidJustification(), model.getId(), sdDto.getFileName())
                    .typeInvalidReason(NEW_JUSTIFICATION)
                    .save();
            waitForHTML();
            justificationWindow.verifyOtherJustificationValue(invalidJustificationModel.getValidJustification().concat(NEW_JUSTIFICATION),
                    model.getId(), sdDto.getFileName());
        }
        if (Objects.nonNull(invalidJustificationModel.getNotRequired())) {
            justificationWindow.verifySaveBtnNotVisible()
                    .verifyDropdownValue("Not Required")
                    .cancel()
                    .verifyPopupNotDisplayed();
        }
    }
}
