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
import static data.enums.caseintake.StorageFileName.R2_FDA_DUPLICATE_PRODUCT_CHECK_06;
import static data.picklists.ProductTypeSnowflake.CONCOMITANT;
import static data.picklists.ProductTypeSnowflake.COMPANY_SUSPECT;
import static utils.E2bFormUtil.getUniqueE2bR2Form;

public class R2_FDA_DuplicateProductsNotGettingCreated_06 extends CIBaseWebTest {
    InboxComponentModel inboxItemModel;

    @TmsLinks({@TmsLink("ELEM-114959")})
    @Description("SCN 6: E2B R2 FDA | Verify Duplicate Products not getting created when having same drugstartdate and drugenddate but having same/different drugcharacterization, medicinalproduct, drugdosageform, drugindication")
    @Test(groups= {"ELEM-114959","Regression", "Sanity"})
    public void r2_FDA_DuplicateProductsNotGettingCreated_06() {
        File file = getUniqueE2bR2Form(R2_FDA_DUPLICATE_PRODUCT_CHECK_06);
        inboxItemModel = InboxItemsHelper.InboxItemCompute.createE2BInbox(file);
        add(new ChangeOwnerFromRecordFeature(inboxItemModel, AppUser.US_GLOBAL_INTAKE_USER_1.getName()))
                .add(new WaitUntilInboxProcessedFeature(inboxItemModel, getSDModel()))
                .add(new AcceptAllGroupsFeature(inboxItemModel))
                .add(new ChangeOwnerFromIntakeRecordFeature(inboxItemModel, AppUser.US_GLOBAL_INTAKE_USER_1.getName()))
                .add(new OpenProductSectionFeature(inboxItemModel, getProductModel1()))
                .add(new VerifyProductIndicationCountFeature(inboxItemModel, 1))
                .add(new VerifyDosageInformationCountFeature(inboxItemModel,1))
                .add(new CloseSection(inboxItemModel))
                .add(new OpenProductSectionFeature(inboxItemModel, getProductModel2()))
                .add(new VerifyProductIndicationCountFeature(inboxItemModel, 1))
                .add(new VerifyDosageInformationCountFeature(inboxItemModel,1))
                .add(new CloseSection(inboxItemModel))
                .add(new OpenProductSectionFeature(inboxItemModel, getProductModel3()))
                .add(new VerifyProductIndicationCountFeature(inboxItemModel, 1))
                .add(new VerifyDosageInformationCountFeature(inboxItemModel,1))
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
                .productType(COMPANY_SUSPECT)
                .build();
    }
    private ProductComponentModel getProductModel2() {
        return ProductComponentModel.builder()
                .productNameAsReported(WONDER_DRUG_US)
                .productType(CONCOMITANT)
                .build();
    }
    private ProductComponentModel getProductModel3() {
        return ProductComponentModel.builder()
                .productNameAsReported(PARACETMOL)
                .build();
    }
}
