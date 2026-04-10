package domain.web.featuresimpl.caseintake.intakeitems;

import data.enums.caseintake.ItemsCategory;
import data.models.caseintake.InboxComponentModel;
import data.models.caseintake.ParentComponentModel;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;
import domain.web.pageobjects.overlays.caseintake.itemoverlay.IParentOverlay;

import java.util.Objects;

import static utils.JavaScriptFunction.waitForHTML;

public class FillParentComponentFeature extends IntakeRecordBaseFeature implements Feature {

    private InboxComponentModel model;
    private final ParentComponentModel parentComponentModel;
    private IParentOverlay parentOverlay;

    public FillParentComponentFeature(InboxComponentModel model, ParentComponentModel parentComponentModel) {
        this.model = model;
        this.parentComponentModel = parentComponentModel;
    }

    public FillParentComponentFeature(ParentComponentModel parentComponentModel) {
        this.parentComponentModel = parentComponentModel;
    }

    @Override
    public void init() {
        if (Objects.nonNull(model)) {
            openIntakeItemRecordPage(ItemsCategory.GENERAL, model);
        }
    }

    @Override
    public void execute() {
        parentOverlay = UnifiedPageFactory.getWrappedIntakeItemRecord().getParentComponent().openParentOverlay();
        if (Objects.nonNull(parentComponentModel.getDateOfBirth()))
            parentOverlay.fillDateOfBirth(parentComponentModel.getDateOfBirth());
        if (Objects.nonNull(parentComponentModel.getAge()))
            parentOverlay.fillAge(parentComponentModel.getAge());
        if (Objects.nonNull(parentComponentModel.getAgeUnit()))
            parentOverlay.fillUnit(parentComponentModel.getAgeUnit());
        if (Objects.nonNull(parentComponentModel.getGender()))
            parentOverlay.fillGender(parentComponentModel.getGender());
        if (Objects.nonNull(parentComponentModel.getPregnant()))
            parentOverlay.fillPregnant();
        if (Objects.nonNull(parentComponentModel.getLastMenstrualPeriod()))
            parentOverlay.fillLastMenstrualPeriod(parentComponentModel.getLastMenstrualPeriod());
        if (Objects.nonNull(parentComponentModel.getDueDate()))
            parentOverlay.fillDueDate(parentComponentModel.getDueDate());
        savePage();
    }

    private void savePage() {
        parentOverlay.save();
        waitForHTML();
    }
}

