package web.caseintake.intakeitems.ELEM_113581;

import data.dto.SDDto;
import data.enums.AppUser;
import data.models.caseintake.InboxComponentModel;
import data.models.caseintake.ProductComponentModel;
import domain.web.featuresimpl.caseintake.inboxrecord.AcceptAllGroupsFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.ChangeOwnerFromRecordFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.WaitUntilInboxProcessedFeature;
import domain.web.featuresimpl.caseintake.intakeitems.*;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.Test;
import web.caseintake.CIBaseWebTest;
import web.caseintake.helpers.InboxItemsHelper;

import java.io.File;

import static data.enums.caseintake.ProductEncodingTerms.PARACETMOL;
import static data.enums.caseintake.ProductEncodingTerms.WONDER_DRUG_US;
import static data.enums.caseintake.StorageFileName.R2_FDA_DUPLICATE_PRODUCT_CHECK_11;
import static utils.E2bFormUtil.getUniqueE2bR2Form;

public class R2_FDA_DuplicateProductsNotGettingCreated_11Test extends CIBaseWebTest {
    InboxComponentModel inboxItemModel;
    private final static int EXPECTED_PRODUCT_COUNT = 5;

    @TmsLinks({@TmsLink("ELEM-117800")})
    @Description("SCN 11: E2B R2 FDA | Verify Duplicate Products not getting created when in drug we are using active substance instead of medicinal product")
    @Test(groups= {"ELEM-117800", "Regression", "Smoke", "Sanity", "SanityV7"})
    public void r2_FDA_DuplicateProductsNotGettingCreated_11Test() {
        File file = getUniqueE2bR2Form(R2_FDA_DUPLICATE_PRODUCT_CHECK_11);
        inboxItemModel = InboxItemsHelper.InboxItemCompute.createE2BInbox(file);
        add(new ChangeOwnerFromRecordFeature(inboxItemModel, AppUser.US_GLOBAL_INTAKE_USER_1.getName()))
                .add(new WaitUntilInboxProcessedFeature(inboxItemModel, getSDModel()))
                .add(new AcceptAllGroupsFeature(inboxItemModel))
                .add(new ChangeOwnerFromIntakeRecordFeature(inboxItemModel, AppUser.US_GLOBAL_INTAKE_USER_1.getName()))
                .add(new VerifyProductsCountInGridFeature(EXPECTED_PRODUCT_COUNT))
                .add(new OpenProductSectionFeature(inboxItemModel, getProductModel1()))
                .add(new VerifyProductIndicationCountFeature(inboxItemModel, 1))
                .add(new VerifySubstanceInformationCountFeature(inboxItemModel, 2))
                .add(new VerifyDosageInformationCountFeature(inboxItemModel, 1))
                .add(new CloseSection(inboxItemModel))
                .add(new OpenProductSectionFeature(inboxItemModel, getProductModel2()))
                .add(new VerifyProductIndicationCountFeature(inboxItemModel, 1))
                .add(new VerifySubstanceInformationCountFeature(inboxItemModel, 2))
                .add(new VerifyDosageInformationCountFeature(inboxItemModel, 1))
                .trigger();
    }

    private SDDto getSDModel() {
        return SDDto.builder()
                .storageFileType("XML")
                .documentStatus("Extracted")
                .build();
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
