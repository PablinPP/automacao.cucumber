#Author: pablopatrickprado2001@gmail.com

Feature: Fluxo de login
	Como usuário do site de compras sauce demo
	Quero informar os dados de acesso
	Para acessar a área de compras logada
	
	Background: 
		Given que eu esteja na tela de login
	
  Scenario: Login válido
  
    When preencher os dados de login
    And clicar em login
    Then usuário deve acessar home page
    
  Scenario: Login inválido senha
  
    When preencher o username
    And nao preencher a senha
    And clicar em login
    Then usuário deve receber mensagem de erro de senha
    
    
    Scenario: Login inválido user
  
    When nao preencher o username
    And preencher a senha
    And clicar em login
    Then usuário deve receber mensagem de erro usuario
    