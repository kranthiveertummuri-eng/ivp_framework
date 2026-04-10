package repository.token;

import data.models.token.Token;

public interface ITokenRepo {
    Token getAdminTokenModel();

    Token getStandardUserTokenModel();

    Token getCPUserTokenModel();

    Token getCPUserROTokenModel();

    Token getCPUserUnblindedTokenModel();

    Token getEuStandardUserTokenModel();
    Token getCPDEUserROTokenModel();

    Token getJpStandardUserToken();

    Token getCICPEUGlobalUserToken();

    Token getCICPUSGlobalUserToken();

    Token getCPFRGlobalUserToken();
    Token getCICPCAUserToken();

    Token getUsSupervisorUserToken();
    Token getEuSupervisorUserToken();
    Token getLiteratureUserToken();
}
