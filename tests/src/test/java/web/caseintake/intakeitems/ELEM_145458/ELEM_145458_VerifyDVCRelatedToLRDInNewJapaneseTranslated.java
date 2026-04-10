package web.caseintake.intakeitems.ELEM_145458;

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

public class ELEM_145458_VerifyDVCRelatedToLRDInNewJapaneseTranslated extends CIBaseWebTest {
    private InitialFollowUpComponentModel FutureCaseVersionModel;
    private InitialFollowUpComponentModel BlankCaseVersionModel;

    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_145458() {
        TestContext.setCurrentLocalization(InterfaceLanguage.JAPANESE);

        FutureCaseVersionModel = InitialFollowUpComponentModel.builder()
                    .localReceiptDate(DateHelper.getFutureDate())
                    .centralReceiptDate(DateHelper.getCurrentDate())
                    .build();

        BlankCaseVersionModel = InitialFollowUpComponentModel.builder()
                    .localReceiptDate("")
                    .centralReceiptDate(DateHelper.getCurrentDate())
                    .build();
    }

   @TmsLinks({@TmsLink("ELEM-145458")})
    @Description("Full IVP | JP | LRD | Verify the DVC related to LRD displays in the newly translated Japanese.")
    @Test(groups = {"ELEM-145458", "Sanity", "Formal", "Regression", "Japan", "V7.2"})
    public void ELEM_145458_VerifyDVCRelatedToLRDInNewJapaneseTranslated() {
       TestContext.setCurrentLocalization(InterfaceLanguage.JAPANESE);
        add(new CreateIntakeManuallyFeature(BlankCaseVersionModel)).trigger(AppUser.CASE_INTAKE_JAPAN_SUPERVISOR);
        add(new VerifyForBlankDateFieldsErrorIsDisplayedOnUIAndMultifunctionalityPopup(CSRVersionFields.LOCAL_RECEIPT_DATE.getLabel(), UIStrings.COMPLETE_THIS_FIELD_ERROR,UIStrings.LOCAL_RECEIPT_DATE_IS_MANDATORY_ERROR)).triggerWithoutLogin();
        add(new FillInitialFieldsFeature(FutureCaseVersionModel)).triggerWithoutLogin();
        add(new VerifyForFutureDateFieldsErrorIsDisplayedOnUIAndMultifunctionalityPopup(CSRVersionFields.LOCAL_RECEIPT_DATE.getLabel(), UIStrings.LOCAL_RECEIPT_DATE_CANNOT_BE_A_FUTURE_DATE_ERROR, UIStrings.LOCAL_RECEIPT_DATE_CANNOT_BE_A_FUTURE_DATE_ERROR)).triggerWithoutLogin();
   }
}