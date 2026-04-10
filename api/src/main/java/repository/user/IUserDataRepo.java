package repository.user;

import data.models.salesforce.UserModel;

@Deprecated
public interface IUserDataRepo {

    UserModel getCPDataEntryUser();

    UserModel getCPSupervisorUser();

    UserModel getCPSponsorUser();

    UserModel getCPUnblindingUser();

    UserModel getCPReadOnlyUser();

    UserModel getCICPEUUser();
}
