package domain.web.featuresimpl.caseintake.intakeitems;

import data.enums.caseintake.ItemsCategory;
import domain.web.featuresimpl.Feature;
import domain.web.featuresimpl.caseintake.inboxrecord.AttachmentsTableFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.SDTableFeature;
import domain.web.pageobjects.pages.caseintake.intakeitemrecordpage.IIntakeItemRecordPage;
import data.models.caseintake.InboxComponentModel;
import data.dto.InvalidSDJustificationDto;
import data.dto.SDDto;

import java.util.Objects;

public class VerifyInvalidSDWithoutTableFeature extends IntakeRecordBaseFeature implements Feature {
    private final InboxComponentModel model;
    private SDTableFeature sdTableFeature;
    private IIntakeItemRecordPage page;
    private SDDto sdDto;
    private InvalidSDJustificationDto justificationModel;

    public VerifyInvalidSDWithoutTableFeature(InboxComponentModel model, SDDto sdDto, InvalidSDJustificationDto justificationModel) {
        this.model = model;
        this.sdDto = sdDto;
        this.justificationModel = justificationModel;
    }

    @Override
    public void init() {
        page = openIntakeItemRecordPage(ItemsCategory.GENERAL, model);
    }

    @Override
    public void execute() {
        if (Objects.nonNull(justificationModel.getOther())) {
            sdDto = SDDto.builder()
                    .justification("Other")
                    .build().editOf(sdDto);

        } else {
            sdDto = SDDto.builder()
                    .justification("Not Required")
                    .build().editOf(sdDto);
        }
        sdTableFeature = new SDTableFeature(sdDto);
        sdTableFeature.verifySDDetails();
        sdTableFeature.verifyValidityDocumentStatus(false);
        sdTableFeature.verifyPencilButtonDisplayed(true);
        sdTableFeature.verifyMarkAsInvalidButtonEnabled(false);
        sdTableFeature.verifyMarkAsValidButtonEnabled(true);
        new AttachmentsTableFeature(sdDto).verifyAttachmentTableIsNotExist();
    }
}
