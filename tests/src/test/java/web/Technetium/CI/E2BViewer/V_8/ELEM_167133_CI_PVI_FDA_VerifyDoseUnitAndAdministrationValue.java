package web.Technetium.CI.E2BViewer.V_8;

import data.dto.SDDto;
import data.enums.AppUser;
import data.enums.caseintake.ProductEncodingTerms;
import data.enums.caseintake.StorageFileName;
import data.enums.caseintake.UserType;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.DosageComponentModel;
import data.models.caseintake.InboxComponentModel;
import data.models.caseintake.ProductComponentModel;
import data.picklists.CumulativeDoseFirstEventUnit;
import data.picklists.RouteOfAdministration;
import domain.web.FeatureContext;
import domain.web.featuresimpl.caseintake.inboxrecord.VerifyE2BBoxPreviewerDataFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.WaitUntilInboxProcessedFeature;
import domain.web.featuresimpl.caseintake.intakeitems.ChangeOwnerFromIntakeRecordFeature;
import domain.web.featuresimpl.caseintake.intakeitems.OpenProductSectionFeature;
import domain.web.featuresimpl.caseintake.intakeitems.VerifyProductAllFieldsFeature;
import domain.web.featuresimpl.caseintake.product.dosageinformation.VerifyDosageInformationOnDosageInformationDetailsPageFeature;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import helpers.SOQLHelpers;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.apache.commons.lang.StringUtils;
import org.testng.annotations.Test;
import reporting.CustomOperations.DataInsert_ExtentReport;
import synapsert.models.TestArtifactsCollection;
import web.caseintake.helpers.InboxItemsHelper;
import web.salesforce.NoLoginWebTest;

import java.io.File;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static utils.E2bFormUtil.*;

public class ELEM_167133_CI_PVI_FDA_VerifyDoseUnitAndAdministrationValue extends NoLoginWebTest {


    @TmsLinks({@TmsLink("ELEM-167133")})
    @Description("E2B R2 FDA, PVI | Verify that dose unit and administration value should be mapped correctly while importing in intake")
    @Test(groups = {"ELEM-167133", "Formal", "V8", "Sanity"})
    public void ELEM_167133_CI_PVI_FDA_VerifyDoseUnitAndAdministrationValue() {
        File pvi1 = getUniqueE2bPviForm(StorageFileName.E2B_ELEM_167133_PVI_1);
        File pvi2 = getUniqueE2bPviForm(StorageFileName.E2B_ELEM_167133_PVI_2);
        File pvi3 = getUniqueE2bPviForm(StorageFileName.E2B_ELEM_167133_PVI_3);
        File fda1 = getUniqueE2bPviForm(StorageFileName.E2B_ELEM_167133_R2_FDA_1);
        File fda2 = getUniqueE2bPviForm(StorageFileName.E2B_ELEM_167133_R2_FDA_2);
        File fda3 = getUniqueE2bPviForm(StorageFileName.E2B_ELEM_167133_R2_FDA_3);


        //Uploading MHRA Health Canada xml
        InboxComponentModel pviInbox1 = InboxItemsHelper.InboxItemCompute.createE2BInbox(pvi1);
        InboxComponentModel pviInbox2 = InboxItemsHelper.InboxItemCompute.createE2BInbox(pvi2);
        InboxComponentModel pviInbox3 = InboxItemsHelper.InboxItemCompute.createE2BInbox(pvi3);
        InboxComponentModel fdaInbox1 = InboxItemsHelper.InboxItemCompute.createE2BInbox(fda1);
        InboxComponentModel fdaInbox2 = InboxItemsHelper.InboxItemCompute.createE2BInbox(fda2);
        InboxComponentModel fdaInbox3 = InboxItemsHelper.InboxItemCompute.createE2BInbox(fda3);


        add(new LoginAndSwitchApp_Impl(AppUser.CASE_INTAKE_US_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();

        //PVI case 1
        add(new WaitUntilInboxProcessedFeature(pviInbox1, getSDModel(pviInbox1))).trigger();
        add(new VerifyE2BBoxPreviewerDataFeature(pviInbox1, getSDModel(pviInbox1), expectedE2BData())).trigger();
        InboxComponentModel pviIntake1 = SOQLHelpers.getIntakeFromInboxId(pviInbox1, UserType.STANDARD_USER);
        add(new ChangeOwnerFromIntakeRecordFeature(pviIntake1, AppUser.CASE_INTAKE_US_SUPERVISOR.getName())).trigger();
        add(new VerifyProductAllFieldsFeature(List.of(getProductModel()))).trigger();
        add(new OpenProductSectionFeature(getProductModel())).trigger();
        add(new VerifyDosageInformationOnDosageInformationDetailsPageFeature(getDosageModel())).trigger();

        //PVI case 2
        add(new WaitUntilInboxProcessedFeature(pviInbox2, getSDModel(pviInbox2))).trigger();
        add(new VerifyE2BBoxPreviewerDataFeature(pviInbox2, getSDModel(pviInbox2), expectedE2BData())).trigger();
        InboxComponentModel pviIntake2 = SOQLHelpers.getIntakeFromInboxId(pviInbox2, UserType.STANDARD_USER);
        add(new ChangeOwnerFromIntakeRecordFeature(pviIntake2, AppUser.CASE_INTAKE_US_SUPERVISOR.getName())).trigger();
        add(new VerifyProductAllFieldsFeature(List.of(getProductModel()))).trigger();
        add(new OpenProductSectionFeature(getProductModel())).trigger();
        add(new VerifyDosageInformationOnDosageInformationDetailsPageFeature(getDosageModel())).trigger();

        //PVI case 3
        add(new WaitUntilInboxProcessedFeature(pviInbox3, getSDModel(pviInbox3))).trigger();
        add(new VerifyE2BBoxPreviewerDataFeature(pviInbox3, getSDModel(pviInbox3), expectedE2BData1())).trigger();
        InboxComponentModel pviIntake3 = SOQLHelpers.getIntakeFromInboxId(pviInbox3, UserType.STANDARD_USER);
        add(new ChangeOwnerFromIntakeRecordFeature(pviIntake3, AppUser.CASE_INTAKE_US_SUPERVISOR.getName())).trigger();
        add(new VerifyProductAllFieldsFeature(List.of(getProductModel1()))).trigger();
        add(new OpenProductSectionFeature(getProductModel1())).trigger();
        add(new VerifyDosageInformationOnDosageInformationDetailsPageFeature(getDosageModel1())).trigger();

        //FDA case 1
        add(new WaitUntilInboxProcessedFeature(fdaInbox1, getSDModel(fdaInbox1))).trigger();
        add(new VerifyE2BBoxPreviewerDataFeature(fdaInbox1, getSDModel(fdaInbox1), expectedE2BData())).trigger();
        InboxComponentModel fdaIntake1 = SOQLHelpers.getIntakeFromInboxId(fdaInbox1, UserType.STANDARD_USER);
        add(new ChangeOwnerFromIntakeRecordFeature(fdaIntake1, AppUser.CASE_INTAKE_US_SUPERVISOR.getName())).trigger();
        add(new VerifyProductAllFieldsFeature(List.of(getProductModel()))).trigger();
        add(new OpenProductSectionFeature(getProductModel())).trigger();
        add(new VerifyDosageInformationOnDosageInformationDetailsPageFeature(getDosageModel())).trigger();

        //FDA case 2
        add(new WaitUntilInboxProcessedFeature(fdaInbox2, getSDModel(fdaInbox2))).trigger();
        add(new VerifyE2BBoxPreviewerDataFeature(fdaInbox2, getSDModel(fdaInbox2), expectedE2BData())).trigger();
        InboxComponentModel fdaIntake2 = SOQLHelpers.getIntakeFromInboxId(fdaInbox2, UserType.STANDARD_USER);
        add(new ChangeOwnerFromIntakeRecordFeature(fdaIntake2, AppUser.CASE_INTAKE_US_SUPERVISOR.getName())).trigger();
        add(new VerifyProductAllFieldsFeature(List.of(getProductModel()))).trigger();
        add(new OpenProductSectionFeature(getProductModel())).trigger();
        add(new VerifyDosageInformationOnDosageInformationDetailsPageFeature(getDosageModel())).trigger();

        //FDA case 3
        add(new WaitUntilInboxProcessedFeature(fdaInbox3, getSDModel(fdaInbox3))).trigger();
        add(new VerifyE2BBoxPreviewerDataFeature(fdaInbox3, getSDModel(fdaInbox3), expectedE2BData1())).trigger();
        InboxComponentModel fdaIntake3 = SOQLHelpers.getIntakeFromInboxId(fdaInbox3, UserType.STANDARD_USER);
        add(new ChangeOwnerFromIntakeRecordFeature(fdaIntake3, AppUser.CASE_INTAKE_US_SUPERVISOR.getName())).trigger();
        add(new VerifyProductAllFieldsFeature(List.of(getProductModel1()))).trigger();
        add(new OpenProductSectionFeature(getProductModel1())).trigger();
        add(new VerifyDosageInformationOnDosageInformationDetailsPageFeature(getDosageModel1())).trigger();
        List<File> pdfFiles = FeatureContext.getObjectFromContext(FeatureContext.Entity.PDF_FILES);
        for(File pdfFile: pdfFiles) {
            DataInsert_ExtentReport.dataInsertion("Downloaded PDF File Name - ", pdfFile.getName());
            TestArtifactsCollection.addingArtifact("ELEM-167133", pdfFile.getName());
        }


    }


    private SDDto getSDModel(InboxComponentModel inboxItemModel) {
        return SDDto.builder()
                .fileName("Unredacted_"+StringUtils.substringBeforeLast(inboxItemModel.getFileName(), ".") + "_001.xml")
                .storageFileType("XML")
                .documentStatus("Extracted")
                .build();
    }



    private ProductComponentModel getProductModel() {
        return ProductComponentModel.builder()
                .productNameAsReported(ProductEncodingTerms.A_VITON_WORLDWIDE)
                .cumulativeDose("3.0000")
                .cumulativeDoseUnit(CumulativeDoseFirstEventUnit.MG.getValue())
                .build();
    }

    private ProductComponentModel getProductModel1() {
        return ProductComponentModel.builder()
                .productNameAsReported(ProductEncodingTerms.A_VITON_WORLDWIDE)
                .cumulativeDose("3.0000")
                .cumulativeDoseUnit(CumulativeDoseFirstEventUnit.DF.getValue())
                .build();
    }



    private DosageComponentModel getDosageModel(){
        return DosageComponentModel.builder()
                .doseUnit(CumulativeDoseFirstEventUnit.MG.getValue())
                .routeOfAdministration(RouteOfAdministration.CUTANEOUS.getText())
                .parentRouteOfAdministration(RouteOfAdministration.CUTANEOUS.getText())
                .build();
    }

    private DosageComponentModel getDosageModel1(){
        return DosageComponentModel.builder()
                .doseUnit(CumulativeDoseFirstEventUnit.DF.getValue())
                .routeOfAdministration(RouteOfAdministration.OTHER.getText())
                .parentRouteOfAdministration(RouteOfAdministration.OTHER.getText())
                .build();
    }

    private Map<String, String> expectedE2BData() {
        Map<String, String> expectedData = new HashMap<>();
        expectedData.put("B.4.k.5.2", "mg");
        expectedData.put("B.4.k.5.7", "mg");
        expectedData.put("B.4.k.8", "Cutaneous");
        expectedData.put("B.4.k.9", "Cutaneous");
        return expectedData;
    }

    private Map<String, String> expectedE2BData1() {
        Map<String, String> expectedData = new HashMap<>();
        expectedData.put("B.4.k.5.2", "DF");
        expectedData.put("B.4.k.5.7", "DF");
        expectedData.put("B.4.k.8", "Other");
        expectedData.put("B.4.k.9", "Other");
        return expectedData;
    }

}
