package repository.user;

import data.models.salesforce.UserModel;

import static helpers.EnvironmentHelper.ENV;
import static helpers.SOQLHelpers.getNameByUsername;

@Deprecated
public class TemplateUserDataRepo implements IUserDataRepo {

    @Override
    public UserModel getCPDataEntryUser() {
        return UserModel.builder()
                .username(ENV.getDEUser())
                .password(ENV.getDEPassword())
                .userFullName(getNameByUsername(ENV.getDEUser()))
                .build();
    }

    @Override
    public UserModel getCPSupervisorUser() {
        return UserModel.builder()
                .username(ENV.getCPSupervisorUser())
                .password(ENV.getCPSupervisorPassword())
                .userFullName(getNameByUsername(ENV.getCPSupervisorUser()))
                .build();
    }

    @Override
    public UserModel getCPSponsorUser() {
        return UserModel.builder()
                .username(ENV.getCPSponsorUser())
                .password(ENV.getCPSponsorPassword())
                .userFullName(getNameByUsername(ENV.getCPSponsorUser()))
                .build();
    }

    @Override
    public UserModel getCPReadOnlyUser() {
        return UserModel.builder()
                .username(ENV.getCPReadOnlyUser())
                .password(ENV.getCPReadOnlyPassword())
                .userFullName(getNameByUsername(ENV.getCPReadOnlyUser()))
                .build();
    }

    @Override
    public UserModel getCPUnblindingUser() {
        return UserModel.builder()
                .username(ENV.getCPUnblindingUser())
                .password(ENV.getCPUnblindingPassword())
                .userFullName(getNameByUsername(ENV.getCPUnblindingUser()))
                .build();
    }

    @Override
    public UserModel getCICPEUUser() {
        return UserModel.builder()
                .username(ENV.getCICPEUUsername())
                .password(ENV.getCICPEUPassword())
                .userFullName(getNameByUsername(ENV.getCICPEUUsername()))
                .build();
    }
}
