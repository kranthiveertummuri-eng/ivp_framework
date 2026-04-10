package web.caseintake.intakeitems;

import domain.web.featuresimpl.caseintake.intakeitems.UploadOnIntakeUniqueFileFeature;
import helpers.IntakeItemsHelper;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import data.models.caseintake.InboxComponentModel;
import data.dto.SDDto;
import org.testng.annotations.Test;
import utils.FileUtil;
import web.caseintake.CIBaseWebTest;

import java.io.File;

import static data.enums.caseintake.StorageFileName.JPG_SAMPLE;
import static utils.FileUtil.getSdModelByFileName;

public class UploadUniqueFileToIntakeInProgressTest extends CIBaseWebTest {
    private File file;

    @TmsLinks(@TmsLink("ELEM-7512"))
    @Description("The file was uploaded by user to the manually created Intake record")
    @Test(groups = {"ELEM-7512", "SanityV7", "FileUpload"})
    public void uploadFileToIntakeInProgressTest() {
        InboxComponentModel intakeItemModel = IntakeItemsHelper.IntakeItem.createIntakeItem();
        file = FileUtil.getDifferentExtensionFileByName(JPG_SAMPLE);
        SDDto sdDto = getSdModelByFileName(JPG_SAMPLE);
        add(new UploadOnIntakeUniqueFileFeature(intakeItemModel, sdDto, file))
                .trigger();
    }
}
