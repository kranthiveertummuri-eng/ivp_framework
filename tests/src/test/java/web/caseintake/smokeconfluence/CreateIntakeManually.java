package web.caseintake.smokeconfluence;

import data.enums.AppUser;
import domain.web.featuresimpl.caseintake.intakeitems.UploadOnIntakeUniqueFileFeature;
import domain.web.featuresimpl.caseintake.intakeitems.VerifyCreatedIntakeManuallyFeature;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import data.models.caseintake.InboxComponentModel;
import org.testng.annotations.Test;
import utils.FileUtil;
import web.caseintake.CIBaseWebTest;

import static data.enums.caseintake.StorageFileName.JPG_SAMPLE;
import static utils.FileUtil.getSdModelByFileName;

public class CreateIntakeManually extends CIBaseWebTest {

    @TmsLink("6")
    @Description("Create Intake manually and file Upload")
    @Test
    public void createIntakeManuallyAndFileUploadTest() {
        add(new VerifyCreatedIntakeManuallyFeature(AppUser.US_GLOBAL_INTAKE_USER_1)).trigger();

        InboxComponentModel intake = getUpdatedIntakeModel();
        add(new UploadOnIntakeUniqueFileFeature(intake, getSdModelByFileName(JPG_SAMPLE), FileUtil.getDifferentExtensionFileByName(JPG_SAMPLE)))
                .triggerWithoutLogin();
    }
}
