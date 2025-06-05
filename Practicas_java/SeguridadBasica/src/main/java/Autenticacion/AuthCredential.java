package Autenticacion;

public abstract class AuthCredential {
    protected final String value;

    public AuthCredential(String value) {
        this.value = value;
    }

    public abstract String getHeaderName();
    public abstract String getHeaderValue();

    public String getValue() { return value; }
}
