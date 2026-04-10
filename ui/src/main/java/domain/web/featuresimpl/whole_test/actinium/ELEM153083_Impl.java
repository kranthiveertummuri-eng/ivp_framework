package domain.web.featuresimpl.whole_test.actinium;

import com.codeborne.selenide.Selenide;
import data.constans.UIStrings;
import data.enums.caseintake.PatientProductHistoryTooltips;
import db.objects.WhoDrugSnowflake;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.IPatientProductHistoryFullViewEdit;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;
import domain.web.pageobjects.overlays.caseintake.IPatientProductHistoryOverlay;
import domain.web.pageobjects.pages.APIPageFactory;
import org.codehaus.groovy.antlr.java.Java2GroovyConverter;
import utils.JavaScriptFunction;
import utils.TestContext;

import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import static utils.TimeUtils.waitABit;

public class ELEM153083_Impl implements Feature {
    private final String productName = WhoDrugSnowflake.ONE_DAY_2868576.getProduct().getProductName();
    private final String mpid = WhoDrugSnowflake.ONE_DAY_2868576.getProduct().getMedicinalProdId();
    private final String textValue = "Text Field";
    List<String> labels = Stream.of(PatientProductHistoryTooltips.values()).map(tp->tp.getLabel()).collect(Collectors.toList());
    @Override
    public void init() {
    }
    @Override
    public void execute() {
  // Open patient in full view screen
        UnifiedPageFactory.getCaseDetailsPage().clickNewPatient().clickSaveButton();
        UnifiedPageFactory.getCaseDetailsPage().clickOnPatientInGrid(UIStrings.CLICK_TO_VIEW);
        IPatientProductHistoryFullViewEdit iPatientProductHistoryFullViewEdit
                = UnifiedPageFactory.getPatientFullViewPage().clickNewPatientsProductHistory();
        JavaScriptFunction.waitForHTML(); waitABit();
        // verifying field labels, and it's tool tip for all fields
        iPatientProductHistoryFullViewEdit
                .verifyToolTip(PatientProductHistoryTooltips.NAME_PART_INVENTED_NAME.getLabel(), PatientProductHistoryTooltips.NAME_PART_INVENTED_NAME.getTootTip())
                .verifyToolTip(PatientProductHistoryTooltips.NAME_PART_SCIENTIFIC_NAME.getLabel(), PatientProductHistoryTooltips.NAME_PART_SCIENTIFIC_NAME.getTootTip())
                .verifyToolTip(PatientProductHistoryTooltips.NAME_PART_TRADEMARK_NAME.getLabel(), PatientProductHistoryTooltips.NAME_PART_TRADEMARK_NAME.getTootTip())
                .verifyToolTip(PatientProductHistoryTooltips.NAME_PART_STRENGTH_NAME.getLabel(), PatientProductHistoryTooltips.NAME_PART_STRENGTH_NAME.getTootTip())
                .verifyToolTip(PatientProductHistoryTooltips.NAME_PART_FORM_NAME.getLabel(), PatientProductHistoryTooltips.NAME_PART_FORM_NAME.getTootTip())
                .verifyToolTip(PatientProductHistoryTooltips.NAME_PART_CONTAINER_NAME.getLabel(), PatientProductHistoryTooltips.NAME_PART_CONTAINER_NAME.getTootTip())
                .verifyToolTip(PatientProductHistoryTooltips.NAME_PART_DEVICE_NAME.getLabel(), PatientProductHistoryTooltips.NAME_PART_DEVICE_NAME.getTootTip())
                .verifyToolTip(PatientProductHistoryTooltips.NAME_PART_INTENDED_USE_NAME.getLabel(), PatientProductHistoryTooltips.NAME_PART_INTENDED_USE_NAME.getTootTip())
                .verifyToolTip(PatientProductHistoryTooltips.MPID_VERSION_DATE_NUMBER.getLabel(), PatientProductHistoryTooltips.MPID_VERSION_DATE_NUMBER.getTootTip())
                .verifyToolTip(PatientProductHistoryTooltips.MPID.getLabel(), PatientProductHistoryTooltips.MPID.getTootTip());
        IPatientProductHistoryOverlay iPatientProductHistoryOverlay = UnifiedPageFactory.getPatientProductHistoryOverlay();
        iPatientProductHistoryOverlay
                .openWhoDrugBrowser()
                .setProductName(productName)
                .executeSearch()
                .selectFirstRadioButton()
                .clickSelectBtn()
                .clickConfirmSelectionBtn();
        // set values
        iPatientProductHistoryFullViewEdit
                .setNamePartInventedName(textValue)
                .setNamePartScientificName(textValue)
                .setNamePartTrademarkName(textValue)
                .setNamePartStrengthName(textValue)
                .setNamePartFormName(textValue)
                .setNamePartContainerName(textValue)
                .setNamePartDeviceName(textValue)
                .setNamePartIntentedUseName(textValue)
                .setVersionDateNumber(textValue)
                .clickOnSaveButton();
        UnifiedPageFactory.getCaseIntakeComponents().clickGridLink(UIStrings.PRODUCT_NAME_aS_REPORTED, UIStrings.CLICK_TO_VIEW);
        labels.remove(PatientProductHistoryTooltips.MPID.getLabel());
        labels.stream().forEach(label ->
                UnifiedPageFactory.getPatientProductHistoryFullView()
                        .verifyTextInFullView(label, textValue));
        UnifiedPageFactory.getPatientProductHistoryFullView()
                .verifyTextInFullView(PatientProductHistoryTooltips.MPID.getLabel(), mpid);
    }
}
