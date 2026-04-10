package domain.web.featuresimpl.caseintake.intakeitems;

import data.enums.caseintake.ItemsCategory;
import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.components.caseintake.IRecordPageHeader;
import domain.web.pageobjects.pages.caseintake.intakeitemrecordpage.IIntakeItemRecordPage;
import domain.web.pageobjects.pages.caseintake.intakeitemrecordpage.IntakeItemRecordPage;
import data.models.caseintake.InboxComponentModel;

import java.util.Objects;

public class VerifyIntakeHeaderFeature extends IntakeRecordBaseFeature implements Feature {

    private final InboxComponentModel model;
    private IIntakeItemRecordPage page;

    public VerifyIntakeHeaderFeature(InboxComponentModel model) {
        this.model = model;
    }

    @Override
    public void init() {
        page = openIntakeItemRecordPage(ItemsCategory.GENERAL, InboxComponentModel.builder()
                .id(model.getId())
                .intakeItem(model.getIntakeItem())
                .build());
    }

    @Override
    public void execute() {
        IRecordPageHeader<IntakeItemRecordPage> pageHeader = page.recordPageHeader();
        if (Objects.nonNull(model.getInboxItem()))
            pageHeader.verifyInboxName(model.getIntakeItem());
        if (Objects.nonNull(model.getItemStatus()))
            pageHeader.verifyIntakeStatus(model.getItemStatus());
        if (Objects.nonNull(model.getOwnerLastName()))
            pageHeader.verifyOwner(model.getOwnerLastName());
        if (Objects.nonNull(model.getComment()))
            pageHeader.verifyComment(model.getComment());
        if (Objects.nonNull(model.getAckStatus()))
            pageHeader.verifyIntakeACKStatus(model.getAckStatus().getName());
    }
}