package repository.token;

import data.models.token.Body;
import data.models.token.Login;
import data.models.token.Token;

import static helpers.EnvironmentHelper.ENV;

public class TokenModel implements ITokenRepo {

    @Override
    public Token getAdminTokenModel() {
        return Token.builder()
                .body(Body.builder()
                        .login(Login.builder()
                                .username(ENV.getAdminUserName())
                                .password(ENV.getAdminPassword())
                                .build())
                        .build())
                .build();
    }

    @Override
    public Token getStandardUserTokenModel() {
        return Token.builder()
                .body(Body.builder()
                        .login(Login.builder()
                                .username(ENV.getUsGlobalUsername1())
                                .password(ENV.getUsGlobalUserPassword1())
                                .build())
                        .build())
                .build();
    }

    @Override
    public Token getCPUserTokenModel() {
        return Token.builder()
                .body(Body.builder()
                        .login(Login.builder()
                                .username(ENV.getCPSupervisorUser())
                                .password(ENV.getCPSupervisorPassword())
                                .build())
                        .build())
                .build();
    }

    @Override
    public Token getCPUserROTokenModel() {
        return Token.builder()
                .body(Body.builder()
                        .login(Login.builder()
                                .username(ENV.getCPReadOnlyUser())
                                .password(ENV.getCPReadOnlyPassword())
                                .build())
                        .build())
                .build();
    }

    @Override
    public Token getCPUserUnblindedTokenModel() {
        return Token.builder()
                .body(Body.builder()
                        .login(Login.builder()
                                .username(ENV.getCPUnblindingUser())
                                .password(ENV.getCPUnblindingPassword())
                                .build())
                        .build())
                .build();
    }

    @Override
    public Token getEuStandardUserTokenModel() {
        return Token.builder()
                .body(Body.builder()
                        .login(Login.builder()
                                .username(ENV.getEuGlobalUsername1())
                                .password(ENV.getEuGlobalUserPassword1())
                                .build())
                        .build())
                .build();
    }
    @Override
    public Token getCPDEUserROTokenModel() {
        return Token.builder()
                .body(Body.builder()
                        .login(Login.builder()
                                .username(ENV.getDEUser())
                                .password(ENV.getDEPassword())
                                .build())
                        .build())
                .build();
    }

    @Override
    public Token getJpStandardUserToken() {
        return Token.builder()
                .body(Body.builder()
                        .login(Login.builder()
                                .username(ENV.getJpGlobalIntakeUser1Username())
                                .password(ENV.getJpGlobalIntakeUser1Password())
                                .build())
                        .build())
                .build();
    }

    @Override
    public Token getCICPEUGlobalUserToken() {
        return Token.builder()
                .body(Body.builder()
                        .login(Login.builder()
                                .username(ENV.getCICPEUUsername())
                                .password(ENV.getCICPEUPassword())
                                .build())
                        .build())
                .build();
    }

    @Override
    public Token getCICPUSGlobalUserToken() {
        return Token.builder()
                .body(Body.builder()
                        .login(Login.builder()
                                .username(ENV.getCICPUSUsername())
                                .password(ENV.getCICPUSPassword())
                                .build())
                        .build())
                .build();
    }
    @Override
    public Token getCPFRGlobalUserToken() {
        return Token.builder()
                .body(Body.builder()
                        .login(Login.builder()
                                .username(ENV.getFRUser())
                                .password(ENV.getFRPassword())
                                .build())
                        .build())
                .build();
    }
    @Override
    public Token getCICPCAUserToken() {
        return Token.builder()
                .body(Body.builder()
                        .login(Login.builder()
                                .username(ENV.getCICPCanadaUserUsername())
                                .password(ENV.getCICPCanadaUserPassword())
                                .build())
                        .build())
                .build();
    }

    @Override
    public Token getUsSupervisorUserToken() {
        return Token.builder()
                .body(Body.builder()
                        .login(Login.builder()
                                .username(ENV.getUsGlobalSupervisorUsername())
                                .password(ENV.getUsGlobalSupervisorPassword())
                                .build())
                        .build())
                .build();
    }
    @Override
    public Token getEuSupervisorUserToken() {
        return Token.builder()
                .body(Body.builder()
                        .login(Login.builder()
                                .username(ENV.getEuGlobalSupervisorUsername())
                                .password(ENV.getEuGlobalSupervisorUserPassword())
                                .build())
                        .build())
                .build();
    }
    @Override
    public Token getLiteratureUserToken() {
        return Token.builder()
                .body(Body.builder()
                        .login(Login.builder()
                                .username(ENV.getLiteratureUserUsername())
                                .password(ENV.getLiteratureUserPassword())
                                .build())
                        .build())
                .build();
    }
}
