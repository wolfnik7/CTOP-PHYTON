package Autenticacion;

import Http.HttpResponse;

public interface ResponseProcessor {
    void process(HttpResponse response, String testName);
}
