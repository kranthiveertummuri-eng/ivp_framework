package domain.web.featuresimpl.whole_test.actinium;

import com.codeborne.selenide.Selenide;
import data.constans.UIStrings;
import data.picklists.GenderIdentificationPicklist;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import synapsert.models.TestArtifactsCollection;
import utils.FileUtils;

public class ELEM_166811_Validate_the_presence_of_field_Gender_Identification_Patient_In_Audit_Trail_Impl implements Feature {

    String originalValue = GenderIdentificationPicklist.VALUE_3.getValue();
    String changedValue = GenderIdentificationPicklist.VALUE_4.getValue();

    String caseNumber;

    public ELEM_166811_Validate_the_presence_of_field_Gender_Identification_Patient_In_Audit_Trail_Impl(String caseNumber) {
        this.caseNumber = caseNumber;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {

        UnifiedPageFactory.getCaseDetailsPage()
                .clickNewPatient()
                .verifyGenderIdentificationLabel()
                .selectGenderIdentificationPickListValue(originalValue)
                .clickSaveButton();
        UnifiedPageFactory.getCaseDetailsPage()
                .clickPatientEditIcon(UIStrings.CLICK_TO_VIEW)
                .selectGenderIdentificationPickListValue(changedValue)
                .clickSaveButton();

        CaseIntakePageFactory.getWrappedNavigationMenu().openAuditTrail().pageHeader();
        UnifiedPageFactory.getAuditTrailPage()
                .switchToFrame()
                .clickOnResetFilters()
                .clickOnActionPerformedLabel()
                .selectingActionPerformedCheckBox("Update")
                .clickOnObjectIdLabel()
                .selectingAndInsertingObjectIDName("is", caseNumber)
                .verifyOriginalValueColumnTextWithAttributeName(originalValue,UIStrings.GENDER_IDENTIFICATION)
                .verifyChangedValueColumnTextWithAttributeName(changedValue,UIStrings.GENDER_IDENTIFICATION)
                .downloadInCSVFormat();


        TestArtifactsCollection.addingArtifact("ELEM-166811", FileUtils.getLastModifiedFileForReport().getName() );

    }
}
