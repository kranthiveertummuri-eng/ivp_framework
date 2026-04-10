package web.caseintake.japan.ELEM_117415;

import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import data.models.caseintake.InboxComponentModel;
import repository.e2b.E2BR3;
import util.e2b.E2BXMLSerializer;
import util.e2b.E2BXmlDeserializer;
import web.caseintake.CIBaseWebTest;
import web.caseintake.helpers.InboxItemsHelper;

import java.io.File;

public class R3PMDAJapanE2BReportStatusForAmendmentTest extends CIBaseWebTest {

    @TmsLinks({@TmsLink("ELEM-113716")})
    @Description("E2B R3 PMDA Japan - Verify E2B report status for Amendment scenarios")
//    @Test(groups = {"Japan", "R3PMDA", "Amendment"})
    public void r3pmdaJapanE2BReportStatusForAmendmentTest() {
        E2BR3 obj = E2BXmlDeserializer.deserializeR3Xml(new File("src/test/resources/R3-PMDA_encoded_amd.xml"));
        File xmlFile = E2BXMLSerializer.serializeE2BR3(obj);
        InboxComponentModel inboxItemModel = InboxItemsHelper.InboxItem.createAs2R3InboxItem("R3-PMDA_encoded_amd.xml");

    }
}
