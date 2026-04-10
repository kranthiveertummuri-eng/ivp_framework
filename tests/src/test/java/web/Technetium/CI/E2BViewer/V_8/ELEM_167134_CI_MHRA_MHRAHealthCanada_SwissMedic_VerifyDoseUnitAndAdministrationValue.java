package web.Technetium.CI.E2BViewer.V_8;

import data.dto.SDDto;
import data.enums.AppUser;
import data.enums.caseintake.ProductEncodingTerms;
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

public class ELEM_167134_CI_MHRA_MHRAHealthCanada_SwissMedic_VerifyDoseUnitAndAdministrationValue extends NoLoginWebTest {


    @TmsLinks({@TmsLink("ELEM-167134")})
    @Description("E2B R2 MHRA,MHRA Health Canada and SwissMedic | Verify that dose unit and administration value should be mapped correctly while importing in intake")
    @Test(groups = {"ELEM-167134", "Formal", "V8", "Sanity"})
    public void ELEM_167134_CI_MHRA_MHRAHealthCanada_SwissMedic_VerifyDoseUnitAndAdministrationValue() {
        File healthCanada1 = getUniqueE2bBpCanadaForm("ELEM_167134_MHRA_Health_Canada_1.xml");
        File healthCanada2 = getUniqueE2bBpCanadaForm("ELEM_167134_MHRA_Health_Canada_2.xml");
        File healthCanada3 = getUniqueE2bBpCanadaForm("ELEM_167134_MHRA_Health_Canada_3.xml");
        File mhra1 = getUniqueE2bBpMHRAForm("ELEM_167134_MHRA_1.xml");
        File mhra2 = getUniqueE2bBpMHRAForm("ELEM_167134_MHRA_2.xml");
        File mhra3 = getUniqueE2bBpMHRAForm("ELEM_167134_MHRA_3.xml");
        File swissMedic1 = getUniqueE2bHaSwissMedicForm("ELEM_167134_SwissMedic_1.xml");
        File swissMedic2 = getUniqueE2bHaSwissMedicForm("ELEM_167134_SwissMedic_2.xml");
        File swissMedic3 = getUniqueE2bHaSwissMedicForm("ELEM_167134_SwissMedic_3.xml");

        //Uploading MHRA Health Canada xml
        InboxComponentModel healthCanadaInbox1 = InboxItemsHelper.InboxItemCompute.createE2BInbox(healthCanada1);
        InboxComponentModel healthCanadaInbox2 = InboxItemsHelper.InboxItemCompute.createE2BInbox(healthCanada2);
        InboxComponentModel healthCanadaInbox3 = InboxItemsHelper.InboxItemCompute.createE2BInbox(healthCanada3);
        InboxComponentModel mhraInbox1 = InboxItemsHelper.InboxItemCompute.createE2BInbox(mhra1);
        InboxComponentModel mhraInbox2 = InboxItemsHelper.InboxItemCompute.createE2BInbox(mhra2);
        InboxComponentModel mhraInbox3 = InboxItemsHelper.InboxItemCompute.createE2BInbox(mhra3);
        InboxComponentModel swissMedicInbox1 = InboxItemsHelper.InboxItemCompute.createE2BInbox(swissMedic1);
        InboxComponentModel swissMedicInbox2 = InboxItemsHelper.InboxItemCompute.createE2BInbox(swissMedic2);
        InboxComponentModel swissMedicInbox3 = InboxItemsHelper.InboxItemCompute.createE2BInbox(swissMedic3);


        add(new LoginAndSwitchApp_Impl(AppUser.CASE_INTAKE_US_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();

        //MHRA Health Canada case 1
        add(new WaitUntilInboxProcessedFeature(healthCanadaInbox1, getSDModel(healthCanadaInbox1))).trigger();
        add(new VerifyE2BBoxPreviewerDataFeature(healthCanadaInbox1, getSDModel(healthCanadaInbox1), expectedE2BData())).trigger();
        InboxComponentModel healthCanadaIntake1 = SOQLHelpers.getIntakeFromInboxId(healthCanadaInbox1, UserType.STANDARD_USER);
        add(new ChangeOwnerFromIntakeRecordFeature(healthCanadaIntake1, AppUser.CASE_INTAKE_US_SUPERVISOR.getName())).trigger();
        add(new VerifyProductAllFieldsFeature(List.of(getProductModel()))).trigger();
        add(new OpenProductSectionFeature(getProductModel())).trigger();
        add(new VerifyDosageInformationOnDosageInformationDetailsPageFeature(getDosageModel())).trigger();

        //MHRA Health Canada case 2
        add(new WaitUntilInboxProcessedFeature(healthCanadaInbox2, getSDModel(healthCanadaInbox2))).trigger();
        add(new VerifyE2BBoxPreviewerDataFeature(healthCanadaInbox2, getSDModel(healthCanadaInbox2), expectedE2BData())).trigger();
        InboxComponentModel healthCanadaIntake2 = SOQLHelpers.getIntakeFromInboxId(healthCanadaInbox2, UserType.STANDARD_USER);
        add(new ChangeOwnerFromIntakeRecordFeature(healthCanadaIntake2, AppUser.CASE_INTAKE_US_SUPERVISOR.getName())).trigger();
        add(new VerifyProductAllFieldsFeature(List.of(getProductModel()))).trigger();
        add(new OpenProductSectionFeature(getProductModel())).trigger();
        add(new VerifyDosageInformationOnDosageInformationDetailsPageFeature(getDosageModel())).trigger();

        //MHRA Health Canada case 3
        add(new WaitUntilInboxProcessedFeature(healthCanadaInbox3, getSDModel(healthCanadaInbox3))).trigger();
        add(new VerifyE2BBoxPreviewerDataFeature(healthCanadaInbox3, getSDModel(healthCanadaInbox3), expectedE2BData1())).trigger();
        InboxComponentModel healthCanadaIntake3 = SOQLHelpers.getIntakeFromInboxId(healthCanadaInbox3, UserType.STANDARD_USER);
        add(new ChangeOwnerFromIntakeRecordFeature(healthCanadaIntake3, AppUser.CASE_INTAKE_US_SUPERVISOR.getName())).trigger();
        add(new VerifyProductAllFieldsFeature(List.of(getProductModel1()))).trigger();
        add(new OpenProductSectionFeature(getProductModel1())).trigger();
        add(new VerifyDosageInformationOnDosageInformationDetailsPageFeature(getDosageModel1())).trigger();

        //MHRA case 1
        add(new WaitUntilInboxProcessedFeature(mhraInbox1, getSDModel(mhraInbox1))).trigger();
        add(new VerifyE2BBoxPreviewerDataFeature(mhraInbox1, getSDModel(mhraInbox1), expectedE2BData())).trigger();
        InboxComponentModel mhraIntake1 = SOQLHelpers.getIntakeFromInboxId(mhraInbox1, UserType.STANDARD_USER);
        add(new ChangeOwnerFromIntakeRecordFeature(mhraIntake1, AppUser.CASE_INTAKE_US_SUPERVISOR.getName())).trigger();
        add(new VerifyProductAllFieldsFeature(List.of(getProductModel()))).trigger();
        add(new OpenProductSectionFeature(getProductModel())).trigger();
        add(new VerifyDosageInformationOnDosageInformationDetailsPageFeature(getDosageModel())).trigger();

        //MHRA case 2
        add(new WaitUntilInboxProcessedFeature(mhraInbox2, getSDModel(mhraInbox2))).trigger();
        add(new VerifyE2BBoxPreviewerDataFeature(mhraInbox2, getSDModel(mhraInbox2), expectedE2BData())).trigger();
        InboxComponentModel mhraIntake2 = SOQLHelpers.getIntakeFromInboxId(mhraInbox2, UserType.STANDARD_USER);
        add(new ChangeOwnerFromIntakeRecordFeature(mhraIntake2, AppUser.CASE_INTAKE_US_SUPERVISOR.getName())).trigger();
        add(new VerifyProductAllFieldsFeature(List.of(getProductModel()))).trigger();
        add(new OpenProductSectionFeature(getProductModel())).trigger();
        add(new VerifyDosageInformationOnDosageInformationDetailsPageFeature(getDosageModel())).trigger();

        //MHRA case 3
        add(new WaitUntilInboxProcessedFeature(mhraInbox3, getSDModel(mhraInbox3))).trigger();
        add(new VerifyE2BBoxPreviewerDataFeature(mhraInbox3, getSDModel(mhraInbox3), expectedE2BData1())).trigger();
        InboxComponentModel mhraIntake3 = SOQLHelpers.getIntakeFromInboxId(mhraInbox3, UserType.STANDARD_USER);
        add(new ChangeOwnerFromIntakeRecordFeature(mhraIntake3, AppUser.CASE_INTAKE_US_SUPERVISOR.getName())).trigger();
        add(new VerifyProductAllFieldsFeature(List.of(getProductModel1()))).trigger();
        add(new OpenProductSectionFeature(getProductModel1())).trigger();
        add(new VerifyDosageInformationOnDosageInformationDetailsPageFeature(getDosageModel1())).trigger();

        //Swiss Medic case 1
        add(new WaitUntilInboxProcessedFeature(swissMedicInbox1, getSDModel(swissMedicInbox1))).trigger();
        add(new VerifyE2BBoxPreviewerDataFeature(swissMedicInbox1, getSDModel(swissMedicInbox1), expectedE2BData())).trigger();
        InboxComponentModel swissMedicIntake1 = SOQLHelpers.getIntakeFromInboxId(swissMedicInbox1, UserType.STANDARD_USER);
        add(new ChangeOwnerFromIntakeRecordFeature(swissMedicIntake1, AppUser.CASE_INTAKE_US_SUPERVISOR.getName())).trigger();
        add(new VerifyProductAllFieldsFeature(List.of(getProductModel()))).trigger();
        add(new OpenProductSectionFeature(getProductModel())).trigger();
        add(new VerifyDosageInformationOnDosageInformationDetailsPageFeature(getDosageModel())).trigger();

        //Swiss Medic case 2
        add(new WaitUntilInboxProcessedFeature(swissMedicInbox2, getSDModel(swissMedicInbox2))).trigger();
        add(new VerifyE2BBoxPreviewerDataFeature(swissMedicInbox2, getSDModel(swissMedicInbox2), expectedE2BData())).trigger();
        InboxComponentModel swissMedicIntake2 = SOQLHelpers.getIntakeFromInboxId(swissMedicInbox2, UserType.STANDARD_USER);
        add(new ChangeOwnerFromIntakeRecordFeature(swissMedicIntake2, AppUser.CASE_INTAKE_US_SUPERVISOR.getName())).trigger();
        add(new VerifyProductAllFieldsFeature(List.of(getProductModel()))).trigger();
        add(new OpenProductSectionFeature(getProductModel())).trigger();
        add(new VerifyDosageInformationOnDosageInformationDetailsPageFeature(getDosageModel())).trigger();

        //Swiss Medic case 3
        add(new WaitUntilInboxProcessedFeature(swissMedicInbox3, getSDModel(swissMedicInbox3))).trigger();
        add(new VerifyE2BBoxPreviewerDataFeature(swissMedicInbox3, getSDModel(swissMedicInbox3), expectedE2BData1())).trigger();
        InboxComponentModel swissMedicIntake3 = SOQLHelpers.getIntakeFromInboxId(swissMedicInbox3, UserType.STANDARD_USER);
        add(new ChangeOwnerFromIntakeRecordFeature(swissMedicIntake3, AppUser.CASE_INTAKE_US_SUPERVISOR.getName())).trigger();
        add(new VerifyProductAllFieldsFeature(List.of(getProductModel1()))).trigger();
        add(new OpenProductSectionFeature(getProductModel1())).trigger();
        add(new VerifyDosageInformationOnDosageInformationDetailsPageFeature(getDosageModel1())).trigger();

        List<File> pdfFiles = FeatureContext.getObjectFromContext(FeatureContext.Entity.PDF_FILES);
        for(File pdfFile: pdfFiles) {
            DataInsert_ExtentReport.dataInsertion("Downloaded PDF File Name - ", pdfFile.getName());
            TestArtifactsCollection.addingArtifact("ELEM-167134", pdfFile.getName());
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
