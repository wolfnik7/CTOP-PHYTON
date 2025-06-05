package Autenticacion.credentials;

import Autenticacion.AuthCredential;

class ApiKey extends AuthCredential {
    private final String headerName;

    public ApiKey(String key, String headerName) {
        super(key);
        this.headerName = headerName;
    }

    public ApiKey(String key) {
        this(key, "X-API-Key");
    }

    @Override
    public String getHeaderName() {
        return headerName;
    }

    @Override
    public String getHeaderValue() {
        return value;
    }
}
