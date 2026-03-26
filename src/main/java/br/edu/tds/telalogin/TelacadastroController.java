/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMLController.java to edit this template
 */
package br.edu.tds.telalogin;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;

public class TelacadastroController {
    
    @FXML 
    private TextField txtNomeUsuario;
    @FXML 
    private TextField txtNomeCompleto;   
    @FXML
    private PasswordField txtSenha;
    @FXML 
    private TextField txtEmail;   
     @FXML 
    private TextField txtCPFl;   
    @FXML 
    private Label lblUsuario;
    @FXML 
    private Label lblSenha;
/**
 * FXML Controller class
 *
 * @author aluno
 */
public class TelacadastroController implements Initializable {

    /**
     * Initializes the controller class.
     * @param url
     * @param rb
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        // TODO
    }    
    @FXML
    private void abrirTelaLogin() throws IOException {
        App.setRoot("TelaLogin");
    }
    @FXML
    
     private void realizarLogin() {

        String NomeUsuario = txtNomeUsuario.getText();
        String NomeCompleto = txtNomeCompleto.getText();
        String Email = txtEmail.getText();
        String CPFl = txtCPFl.getText();

        String senha = txtSenha.getText();
       
        if(NomeCompleto.isEmpty() && senha.isEmpty()){
            lblUsuario.setText("*Campo Usuario é obrigatorio");
            lblSenha.setText("*Campo senha é obrigatorio");
            return;
        }

        if (NomeUsuario.isEmpty()) {
            lblNomeUsuario.setText("*Campo NomeUsuario é obrigatorio");
            lblSenha.setText("");
            System.out.println("Campo usuario é obrigatorio");
            return;
        }

        if (senha.isEmpty()) {
            lblUsuario.setText("");
            lblSenha.setText("*Campo senha é obrigatorio");
            System.out.println("Campo senha é obrigatorio");
            return;
        }

        lblUsuario.setText("");
        lblSenha.setText("");
        System.out.println("Usuario: " + usuario);
        System.out.println("Senha  : " + senha);

    }

}}                                                                                                                             

