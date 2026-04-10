package domain.web.featuresimpl.whole_test.actinium;

import data.constans.UIStrings;
import data.enums.caseintake.ProductEncodingTerms;
import data.picklists.DoseSequenceSnowflake;
import data.picklists.PatientDropOutReasonSnowflake;
import db.labels.UiSheetLabelsFromSnowflake_D_L;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;

import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class ELEM152856_Impl implements Feature {

    private List<String> dropOutValues = Stream.of(PatientDropOutReasonSnowflake.values()).map(tp -> tp.getLabelLocalized()).collect(Collectors.toList());
    private List<String> doseSequence = Stream.of(DoseSequenceSnowflake.values()).map(tp -> tp.getLabelLocalized()).collect(Collectors.toList());

    private String doseSequenceLabel = UiSheetLabelsFromSnowflake_D_L.DOSE_SEQUENCE__DRUG_VACCINE_COSMETIC__DOSAGE_INFORMATION.getLocalizedLabel();
    private String dropoutReasonLabel = UiSheetLabelsFromSnowflake_D_L.DROPOUT_REASON__PATIENT__PATIENT_DETAILS.getLocalizedLabel();

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        // Adding patient Drop Out Reason
        UnifiedPageFactory.getCaseDetailsPage()
                .clickNewPatient()
                .verifyDropOutReasonPickListValue(dropoutReasonLabel, dropOutValues)
                .clickSaveButton();

        // Open patient in full view screen DropOutReason
        UnifiedPageFactory.getCaseDetailsPage()
                .clickOnPatientInGrid(UIStrings.CLICK_TO_VIEW);
        UnifiedPageFactory.getPatientFullViewPage()
                .verifyDropOutReasonLabel()
                .clickOnEditButtonFullView();
        UnifiedPageFactory.getPatientFullViewEditPage().
                verifyDropOutReasonPickListValue(dropoutReasonLabel, dropOutValues)
                .clickSaveButton();
        UnifiedPageFactory.getCaseProcessingComponents().closeAllCaseTabs();

        // verifying Dose Sequence
        UnifiedPageFactory.getCaseDetailsPage()
                .expandProducts()
                .clickOnProductInGrid(ProductEncodingTerms.CREAM);
        UnifiedPageFactory.getProdDosageFullViewEditPage()
                .clickProdDosageNewButton()
                .verifyDoseSequencePickListValue(doseSequenceLabel, doseSequence);
    }
}
