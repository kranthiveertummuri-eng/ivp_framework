package domain.web.featuresimpl.caseintake.intakeitems;

import data.enums.caseintake.ItemsCategory;
import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.overlays.caseintake.itemoverlay.INarrativeOverlay;
import domain.web.pageobjects.pages.caseintake.intakeitemrecordpage.IIntakeItemRecordPage;
import data.models.caseintake.InboxComponentModel;
import data.models.caseintake.NarrativeCaseCommentsModel;

import java.util.stream.Stream;

import static utils.JavaScriptFunction.waitForHTML;

public class FillNarrativeAndCaseCommentsFeature extends IntakeRecordBaseFeature implements Feature {
    private final InboxComponentModel model;
    private final NarrativeCaseCommentsModel[] narrativeModel;
    private IIntakeItemRecordPage page;

    public FillNarrativeAndCaseCommentsFeature(InboxComponentModel model, NarrativeCaseCommentsModel... narrativeModel) {
        this.model = model;
        this.narrativeModel = narrativeModel;
    }

    @Override
    public void init() {
        page = openIntakeItemRecordPage(ItemsCategory.GENERAL, model);
    }

    @Override
    public void execute() {
        waitForHTML();
        Stream.of(narrativeModel).forEach(productComponentModel -> {
            INarrativeOverlay narrativeOverlay = page.getNarrativeCommentsComponent().openNarrativeOverlay();
            narrativeOverlay.save();
        });
    }
}
