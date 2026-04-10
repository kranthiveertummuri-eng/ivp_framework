package web.actinium.dvc.v9;

import data.dto.E2bDto;
import data.dto.SDDto;
import data.enums.AppUser;
import data.enums.E2bType;
import data.enums.caseintake.StorageFileName;
import data.enums.caseintake.UserType;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.InboxComponentModel;
import data.picklists.ACKStatus;
import data.picklists.DocumentExtractionStatusCIIB;
import domain.web.featuresimpl.caseintake.e2b.ProcessE2bInboxFeature;
import domain.web.featuresimpl.caseintake.e2b.SendE2BFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.ClickACKAndVerifyACKFormPreviewFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.WaitUntilInboxDocumentProcessingStatusEqualsFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.WaitUntilInboxProcessedFeature;
import domain.web.featuresimpl.caseintake.intakeitems.ChangeOwnerFromIntakeRecordFeature;
import domain.web.featuresimpl.caseintake.intakeitems.CreateNewCaseFromIntakeFeature;
import domain.web.featuresimpl.caseintake.intakeitems.NavigateToIntake_Impl;
import domain.web.featuresimpl.caseintake.product.VerifyProductInProductsGrid_Impl;
import domain.web.featuresimpl.caseintake.product.VerifyProductOnProductDetailsPage_Impl;
import domain.web.featuresimpl.caseprocessing.NavigateToCase;
import domain.web.featuresimpl.caseprocessing.RouteCaseFromDataEntryToReview;
import domain.web.featuresimpl.caseprocessing.RouteCaseFromReviewToFinalization;
import domain.web.featuresimpl.chromium.CreateCaseFromIntakeWithProceedAnywayFeature;
import domain.web.featuresimpl.globalheader.AssignToSelfThroughMultifunctionalMenu_Impl;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import domain.web.featuresimpl.whole_test.actinium.E2B_R3_Verify_DVC_triggered_when_product_encoded_with_Partial_First_Word_Ignore_match_Impl;
import domain.web.featuresimpl.whole_test.actinium.VerifyAutoCodingReviewForProductNameAsReported_Impl;
import helpers.EnvironmentHelper;
import helpers.SOQLHelpers;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.Test;
import utils.TestContext;
import web.caseintake.CIBaseWebTest;
import web.caseintake.helpers.InboxItemsHelper;
import web.salesforce.NoLoginWebTest;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

import static data.enums.caseintake.ProductEncodingTerms.WONDER_1_VACCINE_Worldwide;
import static utils.E2bFormUtil.getUniqueE2bR3NewForm;

public class E2B_R3_Verify_DVC_triggered_when_product_encoded_with_Partial_First_Word_Ignore_match extends NoLoginWebTest {

    private String productName = WONDER_1_VACCINE_Worldwide;

    private final E2bDto e2bDto = E2bDto.builder()
            .e2bType(E2bType.R3)
            .xmlName("ELEM-168159")
            .build();

    private SDDto getSDModel() {
        return SDDto.builder()
                .storageFileType("XML")
                .documentStatus("Extracted")
                .build();
    }

    @TmsLinks({@TmsLink("ELEM-168159")})
    @Description("V9 | E2B -R3| Verify DVC is triggered when product encoded with Partial/First Word/Ignore match ")
    @Test(groups = {"ELEM-168159", "Actinium_Sanity", "Actinium_V9", "Actinium_Formal"})
    public void ELEM_168159_E2B_R3_Verify_DVC_triggered_when_product_encoded_with_Partial_First_Word_Ignore_match() {

    /*    add(new LoginAndSwitchApp_Impl(AppUser.CASE_INTAKE_EU_USER1, SfAppName.CASE_INTAKE)).trigger();
        File file = getUniqueE2bR3NewForm(StorageFileName.E2B_R3_ELEM_168159_Product_DVC);
        InboxComponentModel inboxItemModel = InboxItemsHelper.InboxItemCompute.createE2BInbox(file);
        add(new WaitUntilInboxDocumentProcessingStatusEqualsFeature(inboxItemModel, DocumentExtractionStatusCIIB.COMPLETE, UserType.EU_STANDARD_USER));
        InboxComponentModel intake = SOQLHelpers.getIntakeFromInboxId(inboxItemModel, UserType.EU_STANDARD_USER);
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_INTAKE_US_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();
        add(new NavigateToIntake_Impl(TestContext.getIntakeId())).trigger();
        add(new ChangeOwnerFromIntakeRecordFeature(intake, AppUser.CASE_INTAKE_US_SUPERVISOR.getName())).trigger();*/


        add(new LoginAndSwitchApp_Impl(AppUser.CASE_INTAKE_EU_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();
        add(new SendE2BFeature(e2bDto)).trigger();
        add(new ProcessE2bInboxFeature(e2bDto.getInboxId(), AppUser.CASE_INTAKE_EU_SUPERVISOR)).trigger();
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_INTAKE_US_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();
        add(new ChangeOwnerFromIntakeRecordFeature(InboxComponentModel.builder().id(TestContext.getIntakeId()).intakeItem(TestContext.getIntakeNumber()).build(),
                AppUser.CASE_INTAKE_US_SUPERVISOR.getName())).trigger();
        add(new NavigateToIntake_Impl(TestContext.getIntakeId())).trigger();
        add(new E2B_R3_Verify_DVC_triggered_when_product_encoded_with_Partial_First_Word_Ignore_match_Impl()).trigger();


        /*  add(new VerifyAutoCodingReviewForProductNameAsReported_Impl(productName)).trigger();
        add(new CreateCaseFromIntakeWithProceedAnywayFeature()).trigger();
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_PROCESSING_SUPERVISOR, SfAppName.CASE_PROCESSING)).trigger();
        add(new NavigateToCase(TestContext.getCaseId())).trigger();
        add(new VerifyAutoCodingReviewForProductNameAsReported_Impl(productName)).trigger();
        add(new RouteCaseFromDataEntryToReview()).trigger();
        add(new AssignToSelfThroughMultifunctionalMenu_Impl()).trigger();
        add(new NavigateToCase(TestContext.getCaseId())).trigger();
        add(new VerifyAutoCodingReviewForProductNameAsReported_Impl(productName)).trigger();
        add(new RouteCaseFromReviewToFinalization()).trigger();
        add(new AssignToSelfThroughMultifunctionalMenu_Impl()).trigger();
        add(new NavigateToCase(TestContext.getCaseId())).trigger();
        add(new VerifyAutoCodingReviewForProductNameAsReported_Impl(productName)).trigger();
        add(new E2B_R3_Verify_DVC_triggered_when_product_encoded_with_Partial_First_Word_Ignore_match_Impl()).trigger();
        */


    }
}
