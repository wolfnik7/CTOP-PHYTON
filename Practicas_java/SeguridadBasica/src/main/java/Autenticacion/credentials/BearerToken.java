package Autenticacion.credentials;

import Autenticacion.AuthCredential;

class BearerToken extends AuthCredential {
    public BearerToken(String token) {
        super(token);
    }

    @Override
    public String getHeaderName() {
        return "Authorization";
    }

    @Override
    public String getHeaderValue() {
        return "Bearer " + value;
    }
}
