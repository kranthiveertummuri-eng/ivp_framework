package web.caseprocessing.ELEM_141883;

import data.enums.AppUser;
import domain.web.FeatureContext;
import domain.web.featuresimpl.caseintake.intakeitems.CreateIntakeManuallyFeature;
import domain.web.featuresimpl.caseintake.intakeitems.CreateNewCaseFromIntakeFeature;
import domain.web.featuresimpl.caseintake.intakeitems.FillProductsComponentFeature;
import domain.web.featuresimpl.caseprocessing.*;
import domain.web.featuresimpl.chromium.ChangeCaseOwnerFeature;
import domain.web.featuresimpl.salesforce.login.LoginAnotherUserFeature;
import helpers.DateHelper;
import helpers.SOQLHelpers;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import data.models.caseintake.InboxComponentModel;
import data.models.caseintake.InitialFollowUpComponentModel;
import data.dto.PrintDto;
import data.models.caseintake.ProductComponentModel;
import org.testng.annotations.Test;
import reporting.CustomOperations.DataInsert_ExtentReport;
import synapsert.models.TestArtifactsCollection;
import web.caseintake.CIBaseWebTest;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

import static data.picklists.CountrySnowflake.US;
import static data.enums.caseintake.ProductEncodingTerms.ALCOHOL_PAD;
import static data.enums.caseintake.ProductEncodingTerms.CREAM;


public class VerifyGlobalFormsCaseBulkPrintTest extends CIBaseWebTest {

    @TmsLinks(@TmsLink("ELEM-146554"))
    @Description("UAT | Case print functionality to include all the global form fields for cosmetics and devices")
    @Test(groups={"UAT","V7.2", "ELEM-146554"})
    public void verifyGlobalFormsCaseBulkPrintTest() {
        add(new CreateIntakeManuallyFeature(getCaseModel()))
                .trigger();
        InboxComponentModel intake = getUpdatedIntakeModel();

        add(new FillProductsComponentFeature(intake, getInitialProductModel1()))
                .add(new FillProductsComponentFeature(intake, getInitialProductModel2()))
                .add(new CreateNewCaseFromIntakeFeature(intake))
                .triggerWithoutLogin();

        InboxComponentModel caseModel = SOQLHelpers.getCaseModelByIntakeId(intake.getId());
        add(new ChangeCaseOwnerFeature(caseModel.getId(), AppUser.CASE_PROCESSING_SUPERVISOR)).triggerWithoutLogin();
        add(new LoginAnotherUserFeature(AppUser.CASE_PROCESSING_SUPERVISOR)).triggerWithoutLogin();

        add(new GenerateCaseBulkPrintWithSingleCaseFeature(caseModel, true, true))
                .add(new VerifyCaseBulkPrintBellNotificationMessage(caseModel.getCaseNumber(), true))
                .add(new VerifyDataOnPrintReportFeature(getVerifyPrintModel()))
                .add(new ClosePrintReportWindowFeature())
                .add(new GenerateCasePrintFeature(caseModel, true, true))
                .add(new VerifyCasePrintReportNotificationFeature(caseModel))
                .add(new VerifyDataOnPrintReportFeature(getVerifyPrintModel()))
                .triggerWithoutLogin();

        List<File> pdfFiles = FeatureContext.getObjectFromContext(FeatureContext.Entity.PDF_FILES);
        for(File pdfFile: pdfFiles) {
            DataInsert_ExtentReport.dataInsertion("Downloaded PDF File Name - ", pdfFile.getName());
            TestArtifactsCollection.addingArtifact("ELEM-146554", pdfFile.getName());
        }
    }
    private InitialFollowUpComponentModel getCaseModel() {
        return InitialFollowUpComponentModel.builder()
                .localReceiptDate(DateHelper.getPastDate())
                .centralReceiptDate(DateHelper.getPastDate())
                .countryOfIncidence(US)
                .build();
    }
    private ProductComponentModel getInitialProductModel1() {
        return ProductComponentModel.builder()
                .productNameAsReported(CREAM)
                .build();
    }
    private ProductComponentModel getInitialProductModel2() {
        return ProductComponentModel.builder()
                .productNameAsReported(ALCOHOL_PAD)
                .build();
    }
    private List<PrintDto> getVerifyPrintModel() {
        List<PrintDto> model = new ArrayList<>();
        model.add(new PrintDto("Global Forms > Global Product(s) - 1", "Product Name", "Cream"));
        model.add(new PrintDto("Global Forms > Global Product(s) - 1", "Product Type", "Suspect"));
        model.add(new PrintDto("Global Forms > Global Product(s) - 1", "Product Category", "Cosmetic"));
        model.add(new PrintDto("Global Forms > Device Details - 1", "Product Category", "Cream"));
        model.add(new PrintDto("Drug+Device+Vaccine+Cosmetic > Additional Information - 1", "Manufacturer", "Drugs R Us"));
        model.add(new PrintDto("Drug+Device+Vaccine+Cosmetic > Additional Information - 1", "License Country / Region", "United States"));
        model.add(new PrintDto("Drug+Device+Vaccine+Cosmetic > Additional Information - 1", "License Code Type", "NDA"));
        model.add(new PrintDto("Drug+Device+Vaccine+Cosmetic > Additional Information - 1", "License Name", "CREAM-US"));
        model.add(new PrintDto("Drug+Device+Vaccine+Cosmetic > Additional Information - 1", "License Number", "NDA-WD1234"));
        model.add(new PrintDto("Drug+Device+Vaccine+Cosmetic > Additional Information - 1", "License Product Type", "Cosmetic"));
        model.add(new PrintDto("Drug+Device+Vaccine+Cosmetic > Additional Information - 1", "Approval Name", "Cream"));
        model.add(new PrintDto("Device > Investigation Details - 1", "Additional Manufacturer", "false"));
        model.add(new PrintDto("Device > Investigation Details - 1", "Corrected Data", "false"));
        model.add(new PrintDto("Drug+Vaccine+Cosmetic > Product Information - 1", "Country Where Drug was", "United States"));
        model.add(new PrintDto("Drug+Vaccine+Cosmetic > Product Information - 1", "Drug Authorization Country", "United States"));
        model.add(new PrintDto("Drug+Vaccine+Cosmetic > Product Information - 1", "Formulation", "Unknown (NOS)"));
        model.add(new PrintDto("Drug+Cosmetic > Product Administration - 1", "Continuing", "false"));
        model.add(new PrintDto("Drug+Device+Vaccine > Product Information - 2", "Product Indicator", "Device"));
        model.add(new PrintDto("Drug+Device+Vaccine > Product Information - 2", "Product Identifier", "Non-Study Product"));
        model.add(new PrintDto("Global Forms > Global Product(s) - 2", "Product Name", "Alcohol Pad"));
        model.add(new PrintDto("Global Forms > Global Product(s) - 2", "Product Category", "Device"));
        model.add(new PrintDto("Global Forms > Global Product(s) - 2", "Product Type", "Suspect"));
        model.add(new PrintDto("Global Forms > Device Details - 2", "Product Category", "Alcohol Pad"));
        model.add(new PrintDto("Drug+Device+Vaccine+Cosmetic > Additional Information - 2", "Manufacturer", "Drugs R Us"));
        model.add(new PrintDto("Drug+Device+Vaccine+Cosmetic > Additional Information - 2", "License Country / Region", "United States"));
        model.add(new PrintDto("Drug+Device+Vaccine+Cosmetic > Additional Information - 2", "License Code Type", "NDA"));
        model.add(new PrintDto("Drug+Device+Vaccine+Cosmetic > Additional Information - 2", "License Name", "PAD-US"));
        model.add(new PrintDto("Drug+Device+Vaccine+Cosmetic > Additional Information - 2", "License Number", "NDA-WD1234"));
        model.add(new PrintDto("Drug+Device+Vaccine+Cosmetic > Additional Information - 2", "License Product Type", "Device"));
        model.add(new PrintDto("Drug+Device+Vaccine+Cosmetic > Additional Information - 2", "Approval Name", "Alcohol Pad"));



        return model;
    }
}