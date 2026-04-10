package web.caseintake.intakeitems.ELEM_128503;

import data.dto.SDDto;
import data.enums.AppUser;
import data.models.CaseClassificationModel;
import data.models.caseintake.InboxComponentModel;
import data.picklists.CaseClassificationValues;
import domain.web.featuresimpl.caseintake.inboxrecord.*;
import domain.web.featuresimpl.caseintake.intakeitems.ChangeOwnerFromIntakeRecordFeature;
import domain.web.featuresimpl.caseintake.intakeitems.VerifyCICaseClassificationFeature;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.Test;
import web.caseintake.CIBaseWebTest;
import web.caseintake.helpers.InboxItemsHelper;

import java.util.List;

import static data.enums.caseintake.SourceGroup.GROUP1;
import static data.enums.caseintake.StorageFileName.CIOMS;
import static utils.FileUtil.getSdModelByFileName;

public class VerifyCaseClassificationDropdownTest extends CIBaseWebTest {
    SDDto sdDto;

    @TmsLinks({@TmsLink("ELEM-130891")})
    @Description("CI | US | Verify the presence of Case Classification dropdown under Case overview and able to select multiple values")
    @Test(groups = {"Formal","Regression"})
    public void verifyCaseClassificationDropdownTest() {
        InboxComponentModel inbox = InboxItemsHelper.InboxItem.createRealGlobalEmailInboxItem();
        sdDto = getSdModelByFileName(CIOMS);
        add(new ChangeOwnerFromRecordFeature(inbox, AppUser.US_GLOBAL_INTAKE_USER_1.getName()))
                .add(new SwitchDocumentToProtectedFeature(inbox, sdDto))
                .add(new ValidateDocumentInEphesoftFrameFeature(inbox, sdDto))
                .add(new WaitUntilInboxProcessedFeature(inbox, getExtractedCIOMSModel()))
                .add(new AcceptSourceGroupFeature(inbox, GROUP1))
                .add(new ChangeOwnerFromIntakeRecordFeature(inbox, AppUser.US_GLOBAL_INTAKE_USER_1.getName()))
                .add(new VerifyCICaseClassificationFeature(inbox, dropDownValues1(), caseClassificationModel1()))
                .trigger();
    }
    private CaseClassificationModel caseClassificationModel1(){
        return CaseClassificationModel.builder()
                .isSelectAll(false)
                .isDeselectAll(false)
                .isSelectValues(true)
                .isVerifyValues(true)
                .build();
    }
    private SDDto getExtractedCIOMSModel() {
        return SDDto.builder()
                .documentStatus("Extracted")
                .storageFileType(sdDto.getStorageFileType())
                .build();
    }
    private List<CaseClassificationValues> dropDownValues1(){
        return List.of(CaseClassificationValues.CLINICAL_TRIAL, CaseClassificationValues.INDIVIDUAL_PATIENT_USE);
    }
}
