package domain.web.featuresimpl.chromium;

import domain.web.featuresimpl.Feature;
import domain.web.featuresimpl.caseintake.intakeitems.IntakeRecordBaseFeature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;

import java.util.List;

public class VerifyProductFieldLabelNotDisplayedOnUIFeature extends IntakeRecordBaseFeature implements Feature {

    private final String recordName;
    private final String subsection;
    private final List<String> labels;

    public VerifyProductFieldLabelNotDisplayedOnUIFeature(String recordName, String subsection, List<String> labels) {
        this.recordName = recordName;
        this.subsection = subsection;
        this.labels = labels;
    }

    @Override
    public void init() {

    }

    @Override
    public void execute() {
        UnifiedPageFactory.getCaseDetailsPage()
                .clickOnProductInGrid(recordName);
        UnifiedPageFactory.getProductFullViewEdit()
                .verifyLabelsNotPresentUnderSection(subsection, labels);
        closeActiveSubtabForCP();
    }
}