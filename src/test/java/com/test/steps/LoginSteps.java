package com.test.steps;

import com.test.screen.ScreenLogin;

public class LoginSteps {

    final ScreenLogin login = new ScreenLogin();

    @Dado("^que estou na página de login$")
    public void que_estou_na_página_de_login() {
        login.botaoLogin.isDisplayed();
    }

    @Quando("^eu preencher meu email e senha corretamente$")
    public void eu_preencher_meu_email_e_senha_corretamente() {
        login.campoEmail.sendKeys("teste@teste.com");
        login.campoSenha.sendKeys("123456");
    }

    @Quando("^clicar em logar$")
    public void clicar_no_botao() {
        login.botaoLogin.click();
    }

    @Então("^devo ser redirecionado para home$")
    public void direcionar_home() {
        home.selecionarEnd.isDisplayed();
    }

    @Dado("^que eu realize login com sucesso$")
    public void logarComSucesso() {
        login.campoEmail.sendKeys("teste@teste.com");
        login.campoSenha.sendKeys("123456");
        login.botaoLogin.click();
        home.selecionarEnd.isDisplayed();
    }
}
