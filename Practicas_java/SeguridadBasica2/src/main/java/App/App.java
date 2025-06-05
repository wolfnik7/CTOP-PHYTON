package App;

import App.Menu.InteractiveMenu;
import HttpClient.Service.HttpClientService;


import java.io.IOException;

public class App {
    public static void main (String[] args) {
        InteractiveMenu menu = new InteractiveMenu();
        menu.start();

    }
    }

