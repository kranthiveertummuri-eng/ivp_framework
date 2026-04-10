package web.caseintake.intakeitems.ELEM_117226;

import data.dto.SDDto;
import data.enums.AppUser;
import data.enums.caseintake.UserType;
import data.models.caseintake.DosageComponentModel;
import data.models.caseintake.InboxComponentModel;
import data.models.caseintake.ProductComponentModel;
import data.picklists.DocumentExtractionStatusCIIB;
import domain.web.featuresimpl.caseintake.inboxrecord.ChangeOwnerFromRecordFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.VerifyE2BBoxPreviewerDataFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.WaitUntilInboxDocumentProcessingStatusEqualsFeature;
import domain.web.featuresimpl.caseintake.intakeitems.ChangeOwnerFromIntakeRecordFeature;
import domain.web.featuresimpl.caseintake.intakeitems.CloseSection;
import domain.web.featuresimpl.caseintake.intakeitems.OpenProductSectionFeature;
import domain.web.featuresimpl.caseintake.intakeitems.VerifyDosageInformationFilledFeature;
import helpers.SOQLHelpers;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.Test;
import web.caseintake.CIBaseWebTest;
import web.caseintake.helpers.InboxItemsHelper;

import java.io.File;
import java.util.HashMap;
import java.util.Map;

import static data.enums.caseintake.ProductEncodingTerms.OMNIPAQUE;
import static data.enums.caseintake.ProductEncodingTerms.VITAMIN_C;
import static data.enums.caseintake.StorageFileName.R3_EDQM_2;
import static utils.E2bFormUtil.getUniqueE2bR3NewForm;


public class VerifyR3EMAEDQM02Test extends CIBaseWebTest {
    InboxComponentModel inboxItemModel;

    @TmsLinks({@TmsLink("ELEM-117441")})
    @Description("R3 EMA |EDQM | Verify G.k.4.r.9.2b ,G.k.4.r.10.2b and G.k.4.r.11.2b is imported successfully when configured with EDQM codes")
    @Test(groups = {"ELEM-117441","Regression"})
    public void verifyR3EMAEDQM02Test() {
        File inputFile = getUniqueE2bR3NewForm(R3_EDQM_2);
        inboxItemModel = InboxItemsHelper.InboxItemCompute.createE2BInbox(inputFile);

        add(new ChangeOwnerFromRecordFeature(inboxItemModel, AppUser.CASE_INTAKE_EU_USER1.getName()))
                .add(new WaitUntilInboxDocumentProcessingStatusEqualsFeature(inboxItemModel, DocumentExtractionStatusCIIB.COMPLETE, UserType.EU_STANDARD_USER))
                .add(new VerifyE2BBoxPreviewerDataFeature(inboxItemModel, getSDModel(), expectedE2BData()))
                .trigger(AppUser.CASE_INTAKE_EU_USER1);
        InboxComponentModel intakeModel = SOQLHelpers.getIntakeFromInboxId(inboxItemModel, UserType.EU_STANDARD_USER);
        add(new ChangeOwnerFromIntakeRecordFeature(intakeModel, AppUser.CASE_INTAKE_EU_USER1.getName()))
                .add(new OpenProductSectionFeature(intakeModel, getProductModel1()))
                .add(new VerifyDosageInformationFilledFeature(intakeModel, getDosageModel1(), 1))
                .add(new VerifyDosageInformationFilledFeature(intakeModel, getDosageModel2(), 2))
                .add(new CloseSection(intakeModel))
                .add(new OpenProductSectionFeature(intakeModel, getProductModel2()))
                .add(new VerifyDosageInformationFilledFeature(intakeModel, getDosageModel3(), 1))
                .triggerWithoutLogin();
    }

    private SDDto getSDModel() {
        return SDDto.builder()
                .storageFileType("XML")
                .documentStatus("Extracted")
                .build();
    }

    private Map<String, String> expectedE2BData() {
        Map<String, String> expectedData = new HashMap<>();
        expectedData.put("G.k.4.r.8", "10 %, prn");
        expectedData.put("G.k.4.r.9.1", "Solution for injection");
        expectedData.put("G.k.4.r.9.2b", "PDF-11201000");
        expectedData.put("G.k.4.r.10.2b", "ROA-20020000 (Inhalation use)");
        expectedData.put("G.k.4.r.11.2b", "ROA-20051000 (Ocular use)");
        expectedData.put("Dosage Text", "15 mg, single");
        expectedData.put("Pharmaceutical Dose Form (free text)", "Tablet");
        expectedData.put("Pharmaceutical Dose Form TermID", "PDF-10219000");
        expectedData.put("Route of Administration TermID", "ROA-20041000 (Intrasternal use)");
        expectedData.put("Parent Route of Administration TermID", "ROA-20086000 (Intraputaminal)");
        return expectedData;
    }

    private ProductComponentModel getProductModel1() {
        return ProductComponentModel.builder()
                .productNameAsReported(OMNIPAQUE)
                .build();
    }

    private ProductComponentModel getProductModel2() {
        return ProductComponentModel.builder()
                .productNameAsReported(VITAMIN_C)
                .build();
    }

    private DosageComponentModel getDosageModel1() {
        return DosageComponentModel.builder()
                .routeOfAdministration("Inhalation use")
                .dosageText("10 %, prn")
                .parentRouteOfAdministration("Ocular use")
                .build();
    }

    private DosageComponentModel getDosageModel2() {
        return DosageComponentModel.builder()
                .dosageText("UNK")
                .routeOfAdministration("Intrasternal use")
                .parentRouteOfAdministration("Intraputaminal")
                .build();
    }

    private DosageComponentModel getDosageModel3() {
        return DosageComponentModel.builder()
                .dosageText("15 mg, single")
                .routeOfAdministration("Intrasternal use")
                .parentRouteOfAdministration("Intraputaminal")
                .build();
    }
}
