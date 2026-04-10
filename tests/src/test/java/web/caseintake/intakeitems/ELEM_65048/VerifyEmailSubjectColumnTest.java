package web.caseintake.intakeitems.ELEM_65048;

import domain.web.featuresimpl.caseintake.intakeitems.VerifyInboxTableColumnFeature;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.Test;
import web.caseintake.CIBaseWebTest;

import java.util.List;

import static data.enums.caseintake.ItemsCategory.*;

public class VerifyEmailSubjectColumnTest extends CIBaseWebTest {

    @TmsLinks({@TmsLink("ELEM-41629"), @TmsLink("ELEM-41630"), @TmsLink("ELEM-41631")})
    @Description("Case Intake - Inbox Worklist Enhancements - Addition of Email Subject as default column " +
            "in the Inbox General Worklist")
    @Test
    public void verifyEmailSubjectColumnsTest() {
        add(new VerifyInboxTableColumnFeature(getColumnList1(), GENERAL))
                .add(new VerifyInboxTableColumnFeature(getColumnList2(), MY))
                .add(new VerifyInboxTableColumnFeature(getColumnList2(), ACCEPTED))
                .trigger();
    }

    private List<String> getColumnList1() {
        return List.of("Inbox Item#", "Channel", "Assignee", "Inbox Status",
                "Date Received", "Document Processing Status", "Source of Case", "Email Subject", "Invalid Justification");
    }
    private List<String> getColumnList2() {
        return List.of("Inbox Item#", "Channel", "Assignee", "Inbox Status",
                "Date Received", "Document Processing Status", "Source of Case", "Email Subject");
    }

}
