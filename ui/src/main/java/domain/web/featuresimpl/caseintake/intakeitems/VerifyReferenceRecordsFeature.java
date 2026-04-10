package domain.web.featuresimpl.caseintake.intakeitems;

import data.enums.caseintake.ItemsCategory;
import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.components.caseintake.itemcomponents.ICSReferenceComponent;
import domain.web.pageobjects.pages.caseintake.intakeitemrecordpage.IIntakeItemRecordPage;
import data.models.caseintake.InboxComponentModel;
import data.models.caseintake.ReferenceComponentModel;

import java.util.List;

public class VerifyReferenceRecordsFeature extends IntakeRecordBaseFeature implements Feature {
    private final InboxComponentModel model;
    private final List<ReferenceComponentModel> referenceModels;
    private IIntakeItemRecordPage page;

    public VerifyReferenceRecordsFeature(InboxComponentModel model, List<ReferenceComponentModel> referenceModels) {
        this.model = model;
        this.referenceModels = referenceModels;
    }

    @Override
    public void init() {
        page = openIntakeItemRecordPage(ItemsCategory.GENERAL, model);
    }

    @Override
    public void execute() {
        ICSReferenceComponent icsReferenceComponent = page.getReferenceTestComponent().clickViewAll();
        referenceModels.forEach(icsReferenceComponent::verifyReferenceIsShown);
    }
}
