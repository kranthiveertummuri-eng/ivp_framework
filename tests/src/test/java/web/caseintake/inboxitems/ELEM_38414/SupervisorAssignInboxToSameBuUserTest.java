package web.caseintake.inboxitems.ELEM_38414;

import web.caseintake.CIBaseWebTest;

public class SupervisorAssignInboxToSameBuUserTest extends CIBaseWebTest {
//    @TmsLinks(@TmsLink("ELEM-41878"))
//    @Description("After an owner is assigned to an Inbox record -> User \"Intake Supervisor\" with Role can " +
//            "change/update the Owner of record to different owner/user with in same BU")
//    @Test
//    public void supervisorAssignInboxToSameBuUserTest() {
//        InboxItemModel globalInbox = InboxItemsHelper.InboxItem.createGlobalEmailInboxItem();
//        InboxItemModel affiliateInbox = InboxItemsHelper.InboxItem.createAffiliateEmailInboxItem();
//        UserModel globalIntakeUser1 = new ConsumerUserDataRepo().getUsGlobalIntakeUser_1();
//        UserModel globalIntakeUser2 = new ConsumerUserDataRepo().getUsGlobalIntakeUser_2();
//        UserModel globalIntakeSupervisor = new ConsumerUserDataRepo().getUsGlobalIntakeSupervisorUser();
//        UserModel itAffiliateIntakeUser1 = new ConsumerUserDataRepo().getItAffiliateIntakeUser_1();
//        UserModel itAffiliateIntakeUser2 = new ConsumerUserDataRepo().getItAffiliateIntakeUser_2();
//        UserModel itAffiliateIntakeSupervisor = new ConsumerUserDataRepo().getItAffiliateIntakeSupervisorUser();
//        add(new ChangeOwnerFromRecordFeature(globalInbox, globalIntakeUser1.getUserFullName()))
//                .add(new LoginAsUser(globalIntakeSupervisor))
//                .add(new ChangeOwnerFromRecordFeature(globalInbox, globalIntakeUser2.getUserFullName()))
//                .add(new LoginAsUser(itAffiliateIntakeUser1))
//                .add(new ChangeOwnerFromRecordFeature(affiliateInbox, itAffiliateIntakeUser1.getUserFullName()))
//                .add(new LoginAsUser(itAffiliateIntakeSupervisor))
//                .add(new ChangeOwnerFromRecordFeature(affiliateInbox, itAffiliateIntakeUser2.getUserFullName()))
//                .trigger();
//    }
}
