package web.caseintake.inboxitems.ELEM_122590;

import data.models.caseintake.InboxComponentModel;
import data.picklists.ACKStatus;
import domain.web.featuresimpl.caseintake.inboxrecord.ClickACKAndVerifyACKFormPreviewFeature;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.Test;
import web.caseintake.CIBaseWebTest;
import web.caseintake.helpers.InboxItemsHelper;

import java.io.File;

import static utils.E2bFormUtil.getUniqueEMDRForm;

public class EMDRNackDataValidationFailedTest extends CIBaseWebTest {

    @TmsLinks(@TmsLink("ELEM-124833"))
    @Description("eMDR | Verify NACK is getting generated when file is moved to 'Exception : E2B DTD/XSD Validation Failed'")
    @Test(groups = {"Formal", "eMDR", "Regression"})
    public void eMDRNackDataValidationFailedTest() {
        File file = getUniqueEMDRForm("eMDR_data_val.xml");
        InboxComponentModel inbox = InboxItemsHelper.InboxItemCompute.createE2BInbox(file);

        add(new ClickACKAndVerifyACKFormPreviewFeature(inbox, ACKStatus.NEGATIVE_ACK.getName()))
                .trigger();
    }
}
