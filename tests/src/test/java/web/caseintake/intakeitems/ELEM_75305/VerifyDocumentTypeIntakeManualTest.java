package web.caseintake.intakeitems.ELEM_75305;

import domain.web.featuresimpl.caseintake.intakeitems.UploadOnIntakeUniqueFileFeature;
import domain.web.featuresimpl.caseintake.intakeitems.VerifyAttachmentTypeFeature;
import helpers.IntakeItemsHelper;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import data.models.caseintake.InboxComponentModel;
import data.dto.SDDto;
import org.testng.annotations.Test;
import utils.FileUtil;
import web.caseintake.CIBaseWebTest;

import java.util.HashMap;

import static data.enums.caseintake.StorageFileName.CIOMS;
import static utils.FileUtil.getSdModelByFileName;

public class VerifyDocumentTypeIntakeManualTest extends CIBaseWebTest {

    @TmsLinks({@TmsLink("ELEM-77126")})
    @Description("Intake item created manually -> Upload any SD manually " +
            "-> Review the Type of uploaded SD in the Attachments section")
    @Test
    public void verifyDocumentTypeIntakeManualTest() {
        InboxComponentModel intake = IntakeItemsHelper.IntakeItem.createIntakeItem();
        add(new UploadOnIntakeUniqueFileFeature(intake, getCIOMSModel(), FileUtil.getFileFromEmailAttachmentsByName(CIOMS)))
                .add(new VerifyAttachmentTypeFeature(intake, getHashSDModel()))
                .trigger();
    }

    private SDDto getCIOMSModel() {
        return getSdModelByFileName(CIOMS);
    }

    private HashMap<SDDto, String> getHashSDModel() {
        HashMap<SDDto, String> map = new HashMap<>();
        map.put(getCIOMSModel(), "Other");
        return map;
    }
}
