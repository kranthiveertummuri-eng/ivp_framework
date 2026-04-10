package repository.user;

import data.models.salesforce.UserModel;
import repository.RecordRepository;

@Deprecated
public class ConsumerUserDataRepo {

    public UserModel getCPDataEntryUser() {
        return RecordRepository.getTemplateUserRepository().getCPDataEntryUser();
    }

    public UserModel getCPSupervisorUser() {
        return RecordRepository.getTemplateUserRepository().getCPSupervisorUser();
    }

    public UserModel getCPSponsorUser() {
        return RecordRepository.getTemplateUserRepository().getCPSponsorUser();
    }

    public UserModel getCPUnblindingUser() {
        return RecordRepository.getTemplateUserRepository().getCPUnblindingUser();
    }

    public UserModel getCPReadOnlyUser() {
        return RecordRepository.getTemplateUserRepository().getCPReadOnlyUser();
    }

    public UserModel getCICPEUUser() {
        return RecordRepository.getTemplateUserRepository().getCICPEUUser();
    }
}