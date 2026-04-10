package web.beryllium.CI.cpd.v_7;

import data.dto.LicenseForAdditionalProductCategoriesGridDto;
import data.enums.AppUser;
import data.picklists.ActivityIndicator;
import data.picklists.CountrySnowflake;
import data.picklists.LicenseProductTypeSnowflake;
import domain.web.featuresimpl.caseintake.inboxrecord.*;
import domain.web.featuresimpl.caseintake.intakeitems.ChangeOwnerFromIntakeRecordFeature;
import domain.web.featuresimpl.whole_test.beryllium.cpd.ELEM140286_Impl;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import data.models.caseintake.InboxComponentModel;
import data.models.caseintake.ProductComponentModel;
import data.dto.SDDto;
import org.testng.annotations.Test;
import utils.FileUtil;
import web.caseintake.CIBaseWebTest;
import web.caseintake.helpers.InboxItemsHelper;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

import static data.enums.caseintake.SourceGroup.GROUP1;
import static utils.FileUtil.getSdModelByFileName;

public class ELEM_140286_CI_Email_AdditionalProductLicenseCiomsCpdEncodingMultipleMatchesWithTheSamePvCodesAreFoundForApprovalNameCoi extends CIBaseWebTest {
    SDDto sdDto;
    private static final String ATTACHMENT_FILE_NAME = "CIOMS_ELEM_140286.pdf";


    @TmsLinks({@TmsLink("ELEM-140286")})
    @Test(groups = {"Beryllium", "ELEM-140286", "Regression", "English", "V7"},
            description = "CI | Additional Product License | CIOMS | CPD Encoding | Multiple matches with the same PV-codes are found for Approval Name + COI -> Verify main product license with linked products in \"Additional Product Categories\" section")
    public void ELEM140286_CI() {

        ProductComponentModel mainProduct = ProductComponentModel.builder()
                .approvalName("Wonder Flosser_Cosmetic")
                .licenseNumber("MHRA-MKT-4001")
                .licenseName("MHRA-MKT-4001")
                .licenseCountryRegion(CountrySnowflake.GB.getLabelLocalized())
                .licenseCodeType("MAH")
                .licenseType(LicenseProductTypeSnowflake.COSMETIC.getLabelLocalized())
                .build();
        LicenseForAdditionalProductCategoriesGridDto additionalLicense1 = LicenseForAdditionalProductCategoriesGridDto.builder()
                .productName("Wonder Flosser US")
                .licenseProductType(LicenseProductTypeSnowflake.DEVICE)
                .active(ActivityIndicator.Y)
                .build();
        LicenseForAdditionalProductCategoriesGridDto additionalLicense2 = LicenseForAdditionalProductCategoriesGridDto.builder()
                .productName("Wonder Flosser_Drug_1")
                .licenseProductType(LicenseProductTypeSnowflake.DRUG)
                .active(ActivityIndicator.Y)
                .build();
        LicenseForAdditionalProductCategoriesGridDto additionalLicense3 = LicenseForAdditionalProductCategoriesGridDto.builder()
                .productName("Wonder Flosser_Vaccine1")
                .licenseProductType(LicenseProductTypeSnowflake.VACCINE)
                .active(ActivityIndicator.Y)
                .build();
        ArrayList<LicenseForAdditionalProductCategoriesGridDto> additionalLicenses = new ArrayList<>() {{
            add(additionalLicense1);
            add(additionalLicense2);
            add(additionalLicense3);
        }};


        InboxComponentModel inbox = InboxItemsHelper.InboxItem.createRealGlobalEmailInboxItem(ciomsAttachment());
        sdDto = getSdModelByFileName(ATTACHMENT_FILE_NAME);
        add(new ChangeOwnerFromRecordFeature(inbox, AppUser.US_GLOBAL_INTAKE_USER_1.getName()))
                .add(new SwitchDocumentToProtectedFeature(inbox, sdDto))
                .add(new ValidateDocumentInEphesoftFrameFeature(inbox, sdDto))
                .add(new WaitUntilInboxProcessedFeature(inbox, getExtractedCIOMSModel()))
                .add(new AcceptSourceGroupFeature(inbox, GROUP1))
                .add(new ChangeOwnerFromIntakeRecordFeature(inbox, AppUser.US_GLOBAL_INTAKE_USER_1.getName()))
                .add(new ELEM140286_Impl(
                        CountrySnowflake.GB.getLabelLocalized(),
                        mainProduct,
                        true,
                        additionalLicenses
                )).trigger();
    }

    private SDDto getExtractedCIOMSModel() {
        return SDDto.builder()
                .documentStatus("Extracted")
                .storageFileType(sdDto.getStorageFileType())
                .build();
    }

    private Map<File, String> ciomsAttachment() {
        Map<File, String> ciomsAttachment = new HashMap<>();
        ciomsAttachment.put(FileUtil.getFileFromEmailAttachmentsByName(ATTACHMENT_FILE_NAME), "application/pdf");
        return ciomsAttachment;
    }

}
