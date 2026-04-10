package domain.web.featuresimpl.caseintake.intakeitems;

import data.dto.InvalidSDJustificationDto;
import data.dto.SDDto;
import data.enums.caseintake.ItemsCategory;
import data.models.caseintake.InboxComponentModel;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.IAttachmentFullView;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;
import org.apache.commons.lang3.StringUtils;

import java.util.Objects;

public class VerifyDocumentValidityStatusFeature extends IntakeRecordBaseFeature implements Feature {
    private final InboxComponentModel model;
    private SDDto sdDto;
    private InvalidSDJustificationDto justificationModel;

    public VerifyDocumentValidityStatusFeature(InboxComponentModel model, SDDto sdDto, InvalidSDJustificationDto justificationModel) {
        this.model = model;
        this.sdDto = sdDto;
        this.justificationModel = justificationModel;
    }

    @Override
    public void init() {
        openIntakeItemRecordPage(ItemsCategory.GENERAL, model);
    }

    @Override
    public void execute() {
        IAttachmentFullView iAttachmentFullView = UnifiedPageFactory.getCaseDetailsPage()
                .clickOnAttachmentInGrid(sdDto.getFileName())
                .verifyAttachment(sdDto.getFileName());
        if (Objects.nonNull(justificationModel.getValidJustification())) {
            String limit80 = StringUtils.substring(justificationModel.getValidJustification(), 0, 100);
            iAttachmentFullView.verifyDocumentValidity(true);
            iAttachmentFullView.verifyMarkAsValidButtonPresent(false);
            iAttachmentFullView.verifyMarkAsInvalidButtonPresent(true);
            iAttachmentFullView.verifyValidJustificationOther(limit80);

        } else if (Objects.nonNull(justificationModel.getOther())) {
            iAttachmentFullView.verifyDocumentValidity(false);
            iAttachmentFullView.verifyMarkAsValidButtonPresent(true);
            iAttachmentFullView.verifyMarkAsInvalidButtonPresent(false);
            iAttachmentFullView.verifyInvalidJustification("Other");
            iAttachmentFullView.verifyInvalidJustificationOther(StringUtils.substring(justificationModel.getOther(), 0, 100));

        } else {
            iAttachmentFullView.verifyDocumentValidity(false);
            iAttachmentFullView.verifyMarkAsValidButtonPresent(true);
            iAttachmentFullView.verifyMarkAsInvalidButtonPresent(false);
            iAttachmentFullView.verifyInvalidJustification("Not Required");
        }
        UnifiedPageFactory.getWrappedGlobalHeader().closeActiveSubtabForCI();
    }
}
