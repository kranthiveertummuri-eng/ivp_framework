package domain.web.featuresimpl.caseintake.intakeitems;

import data.enums.caseintake.ItemsCategory;
import data.models.caseintake.InboxComponentModel;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;

import java.util.Objects;

public class OpenPatientRelatedListFeature extends IntakeRecordBaseFeature implements Feature {

    private InboxComponentModel model;

    public OpenPatientRelatedListFeature(InboxComponentModel model) {
        this.model = model;
    }

    public OpenPatientRelatedListFeature() {
    }

    @Override
    public void init() {
        if (Objects.nonNull(model)) {
            openIntakeItemRecordPage(ItemsCategory.GENERAL, model);
        }
    }

    @Override
    public void execute() {
        UnifiedPageFactory.getWrappedIntakeItemRecord().getPatientComponent().clickPatientLink();
    }
}