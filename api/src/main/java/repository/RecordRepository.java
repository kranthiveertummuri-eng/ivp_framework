package repository;

import repository.box.IBoxDataRepo;
import repository.box.TemplateBoxDataRepo;
import repository.dvr.IDVRDataRepo;
import repository.dvr.TemplateDVRDataRepo;
import repository.inbox.IInboxDataRepo;
import repository.inbox.TemplateInboxRecordDataRepo;
import repository.intake.IIntakeDataRepo;
import repository.intake.TemplateIntakeRecordDataRepo;
import repository.token.ITokenRepo;
import repository.token.TokenModel;
import repository.user.IUserDataRepo;
import repository.user.TemplateUserDataRepo;

public class RecordRepository {
    private RecordRepository() {
    }

    public static IInboxDataRepo getTemplateInboxRepository() {
        return TemplateInboxRecord.INSTANCE_HOLDER;
    }

    public static IUserDataRepo getTemplateUserRepository() {
        return TemplateUser.INSTANCE_HOLDER;
    }

    public static ITokenRepo getSessionToken() {
        return Session.TOKEN;
    }

    public static IDVRDataRepo getTemplateDVR() {
        return TemplateDVR.INSTANCE_HOLDER;
    }

    public static IIntakeDataRepo getTemplateIntakeRepository() {
        return TemplateIntakeRecord.INSTANCE_HOLDER;
    }

    public static IBoxDataRepo getTemplateBoxRepository() {
        return TemplateBox.INSTANCE_HOLDER;
    }

    private static class TemplateInboxRecord {
        static final IInboxDataRepo INSTANCE_HOLDER =
                new TemplateInboxRecordDataRepo();
    }

    private static class TemplateUser {
        static final IUserDataRepo INSTANCE_HOLDER =
                new TemplateUserDataRepo();
    }

    private static class Session {
        static final ITokenRepo TOKEN = new TokenModel();

    }

    private static class TemplateDVR {
        static final IDVRDataRepo INSTANCE_HOLDER =
                new TemplateDVRDataRepo();
    }

    private static class TemplateIntakeRecord {
        static final IIntakeDataRepo INSTANCE_HOLDER =
                new TemplateIntakeRecordDataRepo();
    }

    private static class TemplateBox {
        static final IBoxDataRepo INSTANCE_HOLDER =
                new TemplateBoxDataRepo();
    }
}