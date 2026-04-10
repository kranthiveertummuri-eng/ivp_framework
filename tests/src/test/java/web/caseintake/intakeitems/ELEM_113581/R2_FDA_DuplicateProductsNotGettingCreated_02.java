package web.caseintake.intakeitems.ELEM_113581;

import data.enums.AppUser;
import data.enums.caseintake.UserType;
import data.models.caseintake.InboxComponentModel;
import data.models.caseintake.ProductComponentModel;
import data.picklists.DocumentExtractionStatusCIIB;
import domain.web.featuresimpl.caseintake.inboxrecord.AcceptAllGroupsFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.ChangeOwnerFromRecordFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.WaitUntilInboxDocumentProcessingStatusEqualsFeature;
import domain.web.featuresimpl.caseintake.intakeitems.*;
import helpers.SOQLHelpers;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.Test;
import web.caseintake.CIBaseWebTest;
import web.caseintake.helpers.InboxItemsHelper;

import java.io.File;

import static data.enums.caseintake.ProductEncodingTerms.PARACETMOL;
import static data.enums.caseintake.ProductEncodingTerms.WONDER_DRUG_US;
import static data.enums.caseintake.StorageFileName.R2_FDA_DUPLICATE_PRODUCT_CHECK_02;
import static utils.E2bFormUtil.getUniqueE2bR2Form;

public class R2_FDA_DuplicateProductsNotGettingCreated_02 extends CIBaseWebTest {
    InboxComponentModel inboxItemModel;

    @TmsLinks({@TmsLink("ELEM-114934")})
    @Description("SCN 2: E2B R2 FDA | Verify Duplicate Products not getting created when having same drugcharacterization ,drugstartdate, drugenddate but same/different medicinalproduct, drugdosageform and drugindication")
    @Test(groups = {"Regression", "R2FDA"})
    public void r2_FDA_DuplicateProductsNotGettingCreated_02() {
        File file = getUniqueE2bR2Form(R2_FDA_DUPLICATE_PRODUCT_CHECK_02);
        inboxItemModel = InboxItemsHelper.InboxItemCompute.createE2BInbox(file);
        add(new ChangeOwnerFromRecordFeature(inboxItemModel, AppUser.US_GLOBAL_INTAKE_USER_1.getName()))
                .add(new WaitUntilInboxDocumentProcessingStatusEqualsFeature(inboxItemModel, DocumentExtractionStatusCIIB.COMPLETE, UserType.STANDARD_USER))
                .add(new AcceptAllGroupsFeature(inboxItemModel))
                .trigger();
        InboxComponentModel intake = SOQLHelpers.getIntakesFromInbox(inboxItemModel, UserType.STANDARD_USER).get(0);

        add(new ChangeOwnerFromIntakeRecordFeature(intake, AppUser.US_GLOBAL_INTAKE_USER_1.getName()))
                .add(new OpenProductSectionFeature(intake, getProductModel1()))
                .add(new VerifyProductIndicationCountFeature(intake, 2))
                .add(new VerifyDosageInformationCountFeature(intake,1))
                .add(new CloseSection(intake))
                .add(new OpenProductSectionFeature(intake, getProductModel2()))
                .add(new VerifyProductIndicationCountFeature(intake, 1))
                .add(new VerifyDosageInformationCountFeature(intake,1))
                .add(new CloseSection(intake))
                .triggerWithoutLogin();
    }


    private ProductComponentModel getProductModel1() {
        return ProductComponentModel.builder()
                .productNameAsReported(WONDER_DRUG_US)
                .build();
    }

    private ProductComponentModel getProductModel2() {
        return ProductComponentModel.builder()
                .productNameAsReported(PARACETMOL)
                .build();
    }

}
