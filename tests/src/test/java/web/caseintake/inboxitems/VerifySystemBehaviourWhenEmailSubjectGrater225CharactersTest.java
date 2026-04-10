package web.caseintake.inboxitems;

import domain.web.featuresimpl.caseintake.inboxrecord.VerifyInboxHeaderFeature;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import data.models.caseintake.InboxComponentModel;
import org.testng.annotations.Test;
import web.caseintake.CIBaseWebTest;
import web.caseintake.helpers.InboxItemsHelper;


public class VerifySystemBehaviourWhenEmailSubjectGrater225CharactersTest extends CIBaseWebTest {
    private InboxComponentModel inboxWithShortSubject, inboxWithLongSubject;
    private String subject255Characters, subjectMore255Characters;

    @TmsLinks(@TmsLink("ELEM-56258"))
    @Description("Verify handling scenario when email subject is >255 characters")
    @Test(groups = {"ELEM-56258", "SanityV7", "Inbox"})
    public void verifySystemBehaviourWhenEmailSubjectGrater225CharactersTest() {
        subject255Characters = "This is a subject that contains 309 characters. I am sending this letter to report an " +
                "incident with Wonder Drug that occurred with Mr. James Bond in Portugal. As an adverse event Mr. Bond " +
                "experienced fever, rash, headache, high blood pressure, tachycardia";
        subjectMore255Characters = String.format("%s and nausea", subject255Characters);
        inboxWithShortSubject = InboxItemsHelper.InboxItem.createGlobalEmailInboxItem(subject255Characters);
        inboxWithLongSubject = InboxItemsHelper.InboxItem.createGlobalEmailInboxItem(subjectMore255Characters);
        add(new VerifyInboxHeaderFeature(getInboxWithShortSubject()))
                .add(new VerifyInboxHeaderFeature(getInboxWithLongSubject()))
                .trigger();
    }

    private InboxComponentModel getInboxWithShortSubject() {
        return InboxComponentModel.builder()
                .emailSubject(subject255Characters)
                .build()
                .editOf(inboxWithShortSubject);
    }

    private InboxComponentModel getInboxWithLongSubject() {
        return InboxComponentModel.builder()
                .emailSubject(String.format("%s...", subjectMore255Characters.substring(0, 252)))
                .build()
                .editOf(inboxWithLongSubject);
    }
}
