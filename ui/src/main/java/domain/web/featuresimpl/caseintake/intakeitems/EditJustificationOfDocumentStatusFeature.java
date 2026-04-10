package domain.web.featuresimpl.caseintake.intakeitems;

import data.enums.caseintake.ItemsCategory;
import domain.web.featuresimpl.Feature;
import domain.web.featuresimpl.caseintake.inboxrecord.SDTableFeature;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import domain.web.pageobjects.pages.caseintake.intakeitemrecordpage.IIntakeItemRecordPage;
import data.models.caseintake.InboxComponentModel;
import data.dto.SDDto;
import utils.RandomUtil;

public class EditJustificationOfDocumentStatusFeature extends IntakeRecordBaseFeature implements Feature {
    private final InboxComponentModel model;
    private final SDTableFeature sdTableFeature;
    private IIntakeItemRecordPage page;
    private SDDto sdDto;
    private String newJustification;

    public EditJustificationOfDocumentStatusFeature(InboxComponentModel model, SDDto sdDto) {
        this.model = model;
        this.sdTableFeature = new SDTableFeature(sdDto);
        this.sdDto = sdDto;
        this.newJustification = RandomUtil.getRandomString(5);
    }

    @Override
    public void init() {
        page = openIntakeItemRecordPage(ItemsCategory.GENERAL, model);
    }

    @Override
    public void execute() {
        sdTableFeature.clickEditJustificationButton();

        CaseIntakePageFactory.getWrappedEditJustificationSDOverlay()
                .verifyPopupOpen()
                .verifyCancelBtnVisible()
                .typeInvalidReason(newJustification)
                .save()
                .verifyPopupNotDisplayed();

        SDDto.builder()
                .justification(newJustification)
                .build()
                .editOf(sdDto);
    }
}
