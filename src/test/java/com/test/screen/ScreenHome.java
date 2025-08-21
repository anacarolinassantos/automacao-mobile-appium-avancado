package com.test.screen;

import io.appium.java_client.pagefactory.AndroidFindBy;
import org.openqa.selenium.remote.RemoteWebElement;

public class ScreenHome extends BaseScreen {

    @AndroidFindBy(xpath = "//android.view.ViewGroup[@content-desc=\"address-button\"]/android.view.ViewGroup/android.widget.TextView")
    public RemoteWebElement selecionarEndereco;
}
