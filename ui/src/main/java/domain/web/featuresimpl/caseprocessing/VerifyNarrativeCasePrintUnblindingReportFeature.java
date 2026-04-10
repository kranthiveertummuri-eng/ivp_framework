package domain.web.featuresimpl.caseprocessing;

import domain.web.featuresimpl.Feature;
import domain.web.featuresimpl.caseintake.intakeitems.IntakeRecordBaseFeature;
import domain.web.pageobjects.overlays.caseintake.recordinformation.IFormPrintPreviewTab;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import data.models.caseintake.InboxComponentModel;
import data.models.caseintake.NarrativeCaseCommentsModel;

import java.time.Duration;
import java.util.Objects;

import static utils.JavaScriptFunction.waitForHTML;

public class VerifyNarrativeCasePrintUnblindingReportFeature extends IntakeRecordBaseFeature implements Feature {

    private final InboxComponentModel model;
    private NarrativeCaseCommentsModel narrative;
    private boolean isActual;

    public VerifyNarrativeCasePrintUnblindingReportFeature(InboxComponentModel model, NarrativeCaseCommentsModel narrative, boolean isActual) {
        this.model = model;
        this.narrative = narrative;
        this.isActual = isActual;
    }

    @Override
    public void init() {
        waitForHTML(Duration.ofSeconds(60));
    }

    @Override
    public void execute() {
        IFormPrintPreviewTab previewTab = CaseIntakePageFactory.getFormPrintPreviewTab()
                .verifyPrintFormPreviewDisplayed(true);
        if (Objects.nonNull(narrative.getCaseComment()))
            previewTab.verifyCaseNarrativeLabel("Case Narrative", isActual ? narrative.getCaseComment() : "BLINDED");
    }
}