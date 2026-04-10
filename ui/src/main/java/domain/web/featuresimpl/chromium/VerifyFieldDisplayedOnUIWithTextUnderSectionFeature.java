package domain.web.featuresimpl.chromium;

import domain.web.featuresimpl.Feature;
import domain.web.featuresimpl.caseintake.intakeitems.IntakeRecordBaseFeature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;
import domain.web.pageobjects.pages.CaseIntakePageFactory;

import java.util.Objects;

import static data.constans.UIStrings.ADDITIONAL_INFORMATION;

public class VerifyFieldDisplayedOnUIWithTextUnderSectionFeature extends IntakeRecordBaseFeature implements Feature {

    private final String sectionName;
    private final String subsectionName;
    private final String recordName;
    private final int recordOrder;
    private final String fieldLabel;
    private final String fieldText;

    public VerifyFieldDisplayedOnUIWithTextUnderSectionFeature(String sectionName, String subsectionName, String recordName, int recordOrder, String fieldLabel, String fieldText) {
        this.sectionName = sectionName;
        this.subsectionName = subsectionName;
        this.recordName = recordName;
        this.recordOrder = recordOrder;
        this.fieldLabel = fieldLabel;
        this.fieldText = fieldText;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        UnifiedPageFactory.getCaseProcessingComponents().clickOnRecordButtonForRecordUnderSectionWithOrder(sectionName, recordName, recordOrder);
        if(Objects.equals(subsectionName, ADDITIONAL_INFORMATION)) {
            CaseIntakePageFactory.getCaseProcessingComponents()
                    .expandAdditionalInformationSection();
        }
        UnifiedPageFactory.getProductFullViewEdit()
                .verifyFieldTextUnderSectionForExpandedSection(subsectionName, fieldLabel, fieldText);
        closeActiveSubtabForCP();
    }
}