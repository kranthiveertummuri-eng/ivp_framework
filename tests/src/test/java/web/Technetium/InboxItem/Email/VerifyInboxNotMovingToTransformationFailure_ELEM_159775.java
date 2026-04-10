package web.Technetium.InboxItem.Email;

import data.dto.SDDto;
import data.enums.AppUser;
import data.enums.caseintake.ProductEncodingTerms;
import data.enums.caseintake.UserType;
import data.models.caseintake.*;
import data.picklists.DocumentExtractionStatusCIIB;
import domain.web.featuresimpl.caseintake.inboxrecord.AcceptSourceGroupFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.ChangeOwnerFromRecordFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.ValidateDocumentInEphesoftFrameFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.WaitUntilInboxDocumentProcessingStatusEqualsFeature;
import domain.web.featuresimpl.caseintake.intakeitems.*;
import domain.web.featuresimpl.caseintake.product.dosageinformation.VerifyDosageInformationOnDosageInformationDetailsPageFeature;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.Test;
import utils.FileUtil;
import web.caseintake.CIBaseWebTest;
import web.caseintake.helpers.InboxItemsHelper;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static data.enums.caseintake.SourceGroup.GROUP1;
import static utils.FileUtil.getSdModelByFileName;

public class VerifyInboxNotMovingToTransformationFailure_ELEM_159775 extends CIBaseWebTest {

    SDDto sdDto;

    private static final String ATTACHMENT_FILE_NAME = "AllDates-No-seperator_Cioms.pdf";
    List<MedicalHistoryComponentModel> medicalHistoryComponentModelList = new ArrayList<>();

    @TmsLinks({@TmsLink("ELEM-159775")})
    @Test(groups = {"ELEM-159775", "Sanity", "Formal", "V8"},
            description = "CI | Email Inbox | CIOMS | Verify inbox is not moving to transformation failure when THERAPY DATES, OTHER RELEVANT HISTORY, Type of History/Notes dates has space as a separator in cioms form")
    public void VerifyInboxNotMovingToTransformationFailure_ELEM_159775() {

        InboxComponentModel inbox = InboxItemsHelper.InboxItem.createRealGlobalEmailInboxItem(ciomsAttachment());
        sdDto = getSdModelByFileName(ATTACHMENT_FILE_NAME);
        add(new ChangeOwnerFromRecordFeature(inbox, AppUser.US_GLOBAL_INTAKE_USER_1.getName()))
                .add(new ValidateDocumentInEphesoftFrameFeature(inbox, sdDto))
                .add(new WaitUntilInboxDocumentProcessingStatusEqualsFeature(inbox, DocumentExtractionStatusCIIB.COMPLETE, UserType.STANDARD_USER))
                .add(new AcceptSourceGroupFeature(inbox, GROUP1))
                .add(new ChangeOwnerFromIntakeRecordFeature(inbox, AppUser.US_GLOBAL_INTAKE_USER_1.getName()))
                .add(new OpenPatientRelatedListFeature(inbox))
                .add(new VerifyPatientMedicalHistoryAllFieldsFeature(inbox, medicalHistoryComponentModelList()))
                .add(new CloseSection(inbox))
                .add(new OpenProductSectionFeature(inbox, getProductModel()))
                .add(new VerifyDosageInformationOnDosageInformationDetailsPageFeature(getDosageModel()))
                .trigger();

    }

    private List<MedicalHistoryComponentModel> medicalHistoryComponentModelList() {
        medicalHistoryComponentModelList.add(getMedicalHistoryComponentModel());
        return medicalHistoryComponentModelList;
    }

    private DosageComponentModel getDosageModel(){
        return DosageComponentModel.builder()
                .startDate("01-FEB-2023")
                .endDate("12-FEB-2023")
                .build();
    }



    private MedicalHistoryComponentModel getMedicalHistoryComponentModel(){
        return MedicalHistoryComponentModel.builder()
                .conditionAsReported("Diabetes (Diabetic complications)")
                .startDate("01-FEB-2023")
                .endDate("12-FEB-2023")
                .build();
    }

    private ProductComponentModel getProductModel() {
        return ProductComponentModel.builder()
                .productNameAsReported(ProductEncodingTerms.WONDER_DRUG_US_COMBO)
                .build();
    }

    private Map<File, String> ciomsAttachment() {
        Map<File, String> ciomsAttachment = new HashMap<>();
        ciomsAttachment.put(FileUtil.getFileFromEmailAttachmentsByName(ATTACHMENT_FILE_NAME), "application/pdf");
        return ciomsAttachment;
    }

}
