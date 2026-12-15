package org.openjfx.controllers;

import org.openjfx.Usuario;
import org.openjfx.navigation.UsuarioAware;

import javafx.beans.binding.Bindings;
import javafx.fxml.FXML;
import javafx.scene.control.Label;

public class BienvenidaViewController implements UsuarioAware {
    @FXML
    private Label labelMensaje;

    private Usuario usuario;

    @FXML
    private void initialize() {
        labelMensaje.textProperty().bind(Bindings.createStringBinding(() -> {
            if (usuario == null) {
                return "No se ha seteado el usuario";
            }
            return "Bienvenido, " + usuario.getNombre();
        }, labelMensaje.textProperty()));
    }

    @Override
    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
    }

}
