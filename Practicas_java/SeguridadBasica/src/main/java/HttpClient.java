import Autenticacion.AuthCredential;
import Http.HttpResponse;

import java.io.IOException;

public interface ResponseProcessor {
    void process(HttpResponse response, String testName);
}

