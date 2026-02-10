package steps;

import elementos.Elementos;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import metodos.Metodos;
import runner.Executa;

public class AutomacaoTests {
	
	Elementos elementos = new Elementos();
	Metodos metodos = new Metodos();
	
	@Given("que eu esteja na tela de login")
	public void que_eu_esteja_na_tela_de_login() {
		Executa.abrirNavegador();
	}

	@When("preencher os dados de login")
	public void preencher_os_dados_de_login() {
	  metodos.inserirDados(elementos.getUsername(),"standard_user");
	  metodos.inserirDados(elementos.getPassword(), "secret_sauce");
	}

	@When("clicar em login")
	public void clicar_em_login() {
	    metodos.clicar(elementos.getLogin());
	}

	@Then("usuário deve acessar home page")
	public void usuário_deve_acessar_home_page() {
		metodos.validarTexto(elementos.getHomeTxt(), "Products");
	}
	
	@When("nao preencher a senha")
	public void nao_preencher_a_senha() {
	  metodos.inserirDados(elementos.getPassword(), "");
	}
	
	@Then("usuário deve receber uma mensagem de erro")
	public void usuário_deve_receber_mensagem_erro() {
		metodos.validarTexto(elementos.getErrorPass(), "Epic sadface: Password is required");
		}    
	    
}
