package domain.web.featuresimpl.caseintake.intakeitems;

import data.enums.caseintake.ItemsCategory;
import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.overlays.caseintake.recordinformation.parent.IParentFullView;
import domain.web.pageobjects.pages.caseintake.intakeitemrecordpage.IIntakeItemRecordPage;
import data.models.caseintake.InboxComponentModel;
import data.models.caseintake.ParentComponentModel;

import java.util.Objects;

public class VerifyParentAllFieldsFeature extends IntakeRecordBaseFeature implements Feature {
    private final InboxComponentModel model;
    private final ParentComponentModel parentModel;
    private IIntakeItemRecordPage page;

    public VerifyParentAllFieldsFeature(InboxComponentModel model, ParentComponentModel parentModel) {
        this.model = model;
        this.parentModel = parentModel;
    }

    @Override
    public void init() {
        page = openIntakeItemRecordPage(ItemsCategory.GENERAL, model);
    }

    @Override
    public void execute() {
        IParentFullView iParentFullView = page.getParentComponent().clickParentLink();
        if (Objects.nonNull(parentModel.getAge()))
            iParentFullView.verifyAge(parentModel.getAge(), parentModel.getAgeUnit());
        if (Objects.nonNull(parentModel.getInitials()))
            iParentFullView.verifyInitial(parentModel.getInitials());
        if (Objects.nonNull(parentModel.getGender()))
            iParentFullView.verifyGender(parentModel.getGender());
        if (Objects.nonNull(parentModel.getDateOfBirth()))
            iParentFullView.verifyDateOfBirth(parentModel.getDateOfBirth());
        if (Objects.nonNull(parentModel.getHeight()))
            iParentFullView.verifyHeight(parentModel.getHeight());
        if (Objects.nonNull(parentModel.getWeight()))
            iParentFullView.verifyWeight(parentModel.getWeight());
        if (Objects.nonNull(parentModel.getComment()))
            iParentFullView.verifyComments(parentModel.getComment());
    }
}
