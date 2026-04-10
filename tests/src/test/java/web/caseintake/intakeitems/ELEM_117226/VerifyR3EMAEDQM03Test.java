package web.caseintake.intakeitems.ELEM_117226;

import data.dto.SDDto;
import data.enums.AppUser;
import data.enums.caseintake.UserType;
import data.models.caseintake.DosageComponentModel;
import data.models.caseintake.InboxComponentModel;
import data.models.caseintake.ProductComponentModel;
import data.picklists.DocumentExtractionStatusCIIB;
import domain.web.featuresimpl.caseintake.inboxrecord.AcceptAllGroupsFeature;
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
import org.apache.commons.lang.StringUtils;
import org.testng.annotations.Test;
import web.caseintake.CIBaseWebTest;
import web.caseintake.helpers.InboxItemsHelper;

import java.io.File;
import java.util.HashMap;
import java.util.Map;

import static data.enums.caseintake.ProductEncodingTerms.*;
import static data.enums.caseintake.StorageFileName.R3_EDQM_3;
import static utils.E2bFormUtil.getUniqueE2bR3EmaForm;


public class VerifyR3EMAEDQM03Test extends CIBaseWebTest {
    InboxComponentModel inboxItemModel;

    @TmsLinks({@TmsLink("ELEM-117600")})
    @Description("R3 EMA |EDQM | Verify route of admin attributes are getting imported correctly with xml having multiple products")
    @Test(groups = {"Regression"})
    public void verifyR3EMAEDQM03Test() {
        File file = getUniqueE2bR3EmaForm(R3_EDQM_3);
        inboxItemModel = InboxItemsHelper.InboxItemCompute.createE2BInbox(file);

        add(new WaitUntilInboxDocumentProcessingStatusEqualsFeature(inboxItemModel, DocumentExtractionStatusCIIB.COMPLETE, UserType.EU_STANDARD_USER))
                .add(new VerifyE2BBoxPreviewerDataFeature(inboxItemModel, getSDModel(inboxItemModel), expectedE2BData()))
                .add(new AcceptAllGroupsFeature(inboxItemModel))
                .trigger(AppUser.CASE_INTAKE_EU_USER1);
        InboxComponentModel intakeModel = SOQLHelpers.getIntakeFromInboxId(inboxItemModel, UserType.EU_STANDARD_USER);
        add(new ChangeOwnerFromIntakeRecordFeature(intakeModel, AppUser.CASE_INTAKE_EU_USER1.getName()))
                .add(new OpenProductSectionFeature(intakeModel, getProductModel1()))
                .add(new VerifyDosageInformationFilledFeature(intakeModel, getDosageModel1(), 1))
                .add(new VerifyDosageInformationFilledFeature(intakeModel, getDosageModel2(), 2))
                .add(new CloseSection(intakeModel))
                .add(new OpenProductSectionFeature(intakeModel, getProductModel2()))
                .add(new VerifyDosageInformationFilledFeature(intakeModel, getDosageModel3(), 1))
                .add(new CloseSection(intakeModel))
                .add(new OpenProductSectionFeature(intakeModel, getProductModel3()))
                .add(new VerifyDosageInformationFilledFeature(intakeModel, getDosageModel4(), 1))
                .add(new VerifyDosageInformationFilledFeature(intakeModel, getDosageModel5(), 2))
                .add(new CloseSection(intakeModel))
                .add(new OpenProductSectionFeature(intakeModel, getProductModel4()))
                .add(new VerifyDosageInformationFilledFeature(intakeModel, getDosageModel6(), 1))
                .triggerWithoutLogin();
    }

    private SDDto getSDModel(InboxComponentModel inboxItemModel) {
        return SDDto.builder()
                .fileName(StringUtils.substringBeforeLast(inboxItemModel.getFileName(), ".") + "_001.xml")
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
        expectedData.put("G.k.4.r.10.1", "Oral");
        expectedData.put("Dosage Text", "15 mg, single");
        expectedData.put("Formulation", "Tablet");
        expectedData.put("Formulation Term ID", "PDF-10219000");
        expectedData.put("Route of Administration Term ID", "ROA-X20041000X");
        expectedData.put("Parent Route of Administration Term ID", "ROA-20086000XX");
        expectedData.put("Route of Administration (Free Text)", "Intradiscal use");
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

    private ProductComponentModel getProductModel3() {
        return ProductComponentModel.builder()
                .productNameAsReported(PARACETAMOL)
                .build();
    }

    private ProductComponentModel getProductModel4() {
        return ProductComponentModel.builder()
                .productNameAsReported(CALPOL)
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
                .build();
    }

    private DosageComponentModel getDosageModel4() {
        return DosageComponentModel.builder()
                .routeOfAdministration("Oral")
                .build();
    }

    private DosageComponentModel getDosageModel5() {
        return DosageComponentModel.builder()
                .routeOfAdministration("Intradiscal")
                .build();
    }

    private DosageComponentModel getDosageModel6() {
        return DosageComponentModel.builder()
                .dosageText("UNK")
                .build();
    }
}
