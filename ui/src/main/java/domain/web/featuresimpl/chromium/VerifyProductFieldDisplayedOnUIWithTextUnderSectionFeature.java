package domain.web.featuresimpl.chromium;

import data.picklists.Section;
import domain.web.featuresimpl.Feature;
import domain.web.featuresimpl.caseintake.intakeitems.IntakeRecordBaseFeature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;
import domain.web.pageobjects.pages.CaseIntakePageFactory;

import java.util.Objects;

import static data.constans.UIStrings.ADDITIONAL_INFORMATION;

public class VerifyProductFieldDisplayedOnUIWithTextUnderSectionFeature extends IntakeRecordBaseFeature implements Feature {

    private final String recordName;
    private final int rowOrder;
    private final String subsection;
    private final String fieldLabel;
    private final String fieldText;

    public VerifyProductFieldDisplayedOnUIWithTextUnderSectionFeature(String recordName, int rowOrder, String subsection, String fieldLabel, String fieldText) {
        this.recordName = recordName;
        this.rowOrder = rowOrder;
        this.subsection = subsection;
        this.fieldLabel = fieldLabel;
        this.fieldText = fieldText;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        UnifiedPageFactory.getCaseDetailsPage()
                .clickOnProductInGridWithOrder(Section.PRODUCT.getValue(), recordName, rowOrder);
        if (Objects.equals(subsection, ADDITIONAL_INFORMATION)) {
            CaseIntakePageFactory.getCaseProcessingComponents()
                    .expandAdditionalInformationSection();
        }
        UnifiedPageFactory.getProductFullViewEdit()
                .verifyFieldTextUnderSectionForExpandedSection(subsection, fieldLabel, fieldText);
        closeActiveSubtabForCP();
    }
}