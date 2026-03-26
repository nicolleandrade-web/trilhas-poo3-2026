package br.edu.tds.telalogin;

import java.io.IOException;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;

public class TelaLoginController {
    
    @FXML 
    private TextField txtUsuario;
    @FXML
    private PasswordField txtSenha;
    @FXML 
    private Label lblUsuario;
    @FXML 
    private Label lblSenha;
    

    @FXML
    private void abrirTelaCadastroUsuario() throws IOException {
        App.setRoot("Telacadastro");
    }
    @FXML
    private void realizarLogin() {

        String usuario = txtUsuario.getText();
        String senha = txtSenha.getText();
       
        if(usuario.isEmpty() && senha.isEmpty()){
            lblUsuario.setText("*Campo Usuario é obrigatorio");
            lblSenha.setText("*Campo senha é obrigatorio");
            return;
        }

        if (usuario.isEmpty()) {
            lblUsuario.setText("*Campo Usuario é obrigatorio");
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

}

