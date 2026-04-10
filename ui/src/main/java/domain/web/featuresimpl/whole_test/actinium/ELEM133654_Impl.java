package domain.web.featuresimpl.whole_test.actinium;

import data.constans.UIStrings;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.*;
import utils.LocalizationUtils;

public class ELEM133654_Impl implements Feature {

    final String emailID = "abc---@gmail.com";
    final String emailDVC = LocalizationUtils.translate("Incorrect Email DVC Message");
    final String emailAddressLabel = LocalizationUtils.translate(UIStrings.EMAIL_ADDRESS);
    @Override
    public void init() {}

    @Override
    public void execute() {

        // Verifying in Reporter
        IReporterFullViewEdit iReporterFullViewEdit =
                UnifiedPageFactory.getCaseDetailsPage().clickNewReporter()
                        .enterEmailAddress(emailID);
        UnifiedPageFactory.getCaseProcessingComponents().verifyDVC(
                emailAddressLabel,
                "warnings",
                emailDVC);
        iReporterFullViewEdit.clickSave();


        // Verifying in patient
        IPatientFullViewEdit iPatientFullViewEdit = UnifiedPageFactory.getCaseDetailsPage()
                .clickNewPatient()
                .setInitial("Miss").setEmail(emailID);

        UnifiedPageFactory.getCaseProcessingComponents().verifyDVC(
                emailAddressLabel,
                "warnings",
                emailDVC);
        iPatientFullViewEdit.clickSaveButton();



        // Verifying in DVC
        UnifiedPageFactory.getCaseDetailsPage().clickNewProduct()
                .selectProductIndicator(LocalizationUtils.translate("Device"))
                .enterEmailAddress(LocalizationUtils.translate(UIStrings.MANUFACTURER_DETAILS), emailID)
                .enterEmailAddress(LocalizationUtils.translate(UIStrings.INVESTIGATOR_SITE_DETAILS), emailID)
                .enterEmailAddress(LocalizationUtils.translate(UIStrings.INVESTIGATOR_CONTACT_DETAILS), emailID)

                .verifyEmailAddressDVC(LocalizationUtils.translate(UIStrings.MANUFACTURER_DETAILS), "warnings", emailDVC)
                .verifyEmailAddressDVC(LocalizationUtils.translate(UIStrings.INVESTIGATOR_SITE_DETAILS), "warnings", emailDVC)
                .verifyEmailAddressDVC(LocalizationUtils.translate(UIStrings.INVESTIGATOR_CONTACT_DETAILS), "warnings", emailDVC);


    }
}
