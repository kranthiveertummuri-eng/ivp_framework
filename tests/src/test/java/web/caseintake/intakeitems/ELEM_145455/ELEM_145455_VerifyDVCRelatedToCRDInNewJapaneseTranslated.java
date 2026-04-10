package web.caseintake.intakeitems.ELEM_145455;

import data.constans.UIStrings;
import data.enums.AppUser;
import data.enums.InterfaceLanguage;
import domain.web.featuresimpl.caseintake.intakeitems.CreateIntakeManuallyFeature;
import domain.web.featuresimpl.caseintake.intakeitems.FillInitialFieldsFeature;
import domain.web.featuresimpl.caseintake.intakeitems.VerifyForBlankDateFieldsErrorIsDisplayedOnUIAndMultifunctionalityPopup;
import domain.web.featuresimpl.caseintake.intakeitems.VerifyForFutureDateFieldsErrorIsDisplayedOnUIAndMultifunctionalityPopup;
import helpers.DateHelper;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import data.models.caseintake.InitialFollowUpComponentModel;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import data.sobjectfields.CSRVersionFields;
import utils.TestContext;
import web.caseintake.CIBaseWebTest;

public class ELEM_145455_VerifyDVCRelatedToCRDInNewJapaneseTranslated extends CIBaseWebTest {

    private InitialFollowUpComponentModel FutureCaseVersionModel;
    private InitialFollowUpComponentModel BlankCaseVersionModel;
    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_145455() {
        TestContext.setCurrentLocalization(InterfaceLanguage.JAPANESE);

        FutureCaseVersionModel = InitialFollowUpComponentModel.builder()
                .localReceiptDate(DateHelper.getCurrentDate())
                .centralReceiptDate(DateHelper.getFutureDate())
                .build();

        BlankCaseVersionModel = InitialFollowUpComponentModel.builder()
                .localReceiptDate(DateHelper.getCurrentDate())
                .centralReceiptDate("")
                .build();
    }

   @TmsLinks({@TmsLink("ELEM-145455")})
    @Description("Full IVP | JP | CRD | Verify the DVC related to CRD displays in the newly translated Japanese.")
    @Test(groups = {"ELEM-145455", "Sanity", "Formal", "Regression", "Japan", "V7.2"})
    public void ELEM_145455_VerifyDVCRelatedToCRDInNewJapaneseTranslated() {
       TestContext.setCurrentLocalization(InterfaceLanguage.JAPANESE);
        add(new CreateIntakeManuallyFeature(BlankCaseVersionModel)).trigger(AppUser.CASE_INTAKE_JAPAN_SUPERVISOR);
        add(new VerifyForBlankDateFieldsErrorIsDisplayedOnUIAndMultifunctionalityPopup(CSRVersionFields.CENTRAL_RECEIPT_DATE.getLabel(), UIStrings.COMPLETE_THIS_FIELD_ERROR,UIStrings.CENTRAL_RECEIPT_DATE_IS_MANDATORY_ERROR)).triggerWithoutLogin();
        add(new FillInitialFieldsFeature(FutureCaseVersionModel)).triggerWithoutLogin();
        add(new VerifyForFutureDateFieldsErrorIsDisplayedOnUIAndMultifunctionalityPopup(CSRVersionFields.CENTRAL_RECEIPT_DATE.getLabel(), UIStrings.CENTRAL_RECEIPT_DATE_CANNOT_BE_A_FUTURE_DATE_ERROR, UIStrings.CENTRAL_RECEIPT_DATE_CANNOT_BE_A_FUTURE_DATE_ERROR)).triggerWithoutLogin();
   }
}