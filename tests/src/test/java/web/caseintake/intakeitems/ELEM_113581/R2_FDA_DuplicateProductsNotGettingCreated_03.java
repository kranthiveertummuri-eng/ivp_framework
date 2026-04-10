package web.caseintake.intakeitems.ELEM_113581;

import data.dto.SDDto;
import data.enums.AppUser;
import data.models.caseintake.InboxComponentModel;
import data.models.caseintake.ProductComponentModel;
import domain.web.featuresimpl.caseintake.inboxrecord.AcceptSourceGroupFeature;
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

import static data.enums.caseintake.ProductEncodingTerms.WONDER_DRUG_US;
import static data.enums.caseintake.SourceGroup.GROUP1;
import static data.enums.caseintake.StorageFileName.R2_FDA_DUPLICATE_PRODUCT_CHECK_03;
import static utils.E2bFormUtil.getUniqueE2bR2Form;

public class R2_FDA_DuplicateProductsNotGettingCreated_03 extends CIBaseWebTest {
    InboxComponentModel inboxItemModel;

    @TmsLinks({@TmsLink("ELEM-114939")})
    @Description("SCN 3: E2B R2 FDA | Verify Duplicate Products not getting created when having same drugcharacterization, medicinalproduct, drugdosageform but having same/different drugindication,drugstartdate and drugenddate")
    @Test(groups = {"Regression", "R2FDA"})
    public void r2_FDA_DuplicateProductsNotGettingCreated_03() {
        File file = getUniqueE2bR2Form(R2_FDA_DUPLICATE_PRODUCT_CHECK_03);
        inboxItemModel = InboxItemsHelper.InboxItemCompute.createE2BInbox(file);
        add(new ChangeOwnerFromRecordFeature(inboxItemModel, AppUser.US_GLOBAL_INTAKE_USER_1.getName()))
                .add(new WaitUntilInboxProcessedFeature(inboxItemModel, getSDModel()))
                .add(new AcceptSourceGroupFeature(inboxItemModel, GROUP1))
                .add(new ChangeOwnerFromIntakeRecordFeature(inboxItemModel, AppUser.US_GLOBAL_INTAKE_USER_1.getName()))
                .add(new OpenProductSectionFeature(inboxItemModel, getProductModel()))
                .add(new VerifyProductIndicationCountFeature(inboxItemModel, 2))
                .add(new VerifyDosageInformationCountFeature(inboxItemModel,2))
                .add(new CloseSection(inboxItemModel))
                .trigger();
    }

    private SDDto getSDModel() {
        return SDDto.builder()
                .storageFileType("XML")
                .documentStatus("Extracted")
                .build();
    }

    private ProductComponentModel getProductModel() {
        return ProductComponentModel.builder()
                .productNameAsReported(WONDER_DRUG_US)
                .build();
    }

}
