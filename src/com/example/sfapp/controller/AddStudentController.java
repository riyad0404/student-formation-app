package com.example.sfapp.controller;

import com.example.sfapp.dao.StudentDAO;
import com.example.sfapp.model.Formation;
import com.example.sfapp.model.Student;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.stage.Stage;

public class AddStudentController {
    @FXML private TextField tfId;
    @FXML private TextField tfName;
    @FXML private TextField tfMoy;
    @FXML private Label lblFormation;
    @FXML private Button btnSave;
    @FXML private Button btnCancel;

    private Formation formation;

    public void setFormation(Formation formation) {
        this.formation = formation;
        lblFormation.setText("Formation: " + formation.getName());
    }

    @FXML
    public void onSave() {
        try {
            String id = tfId.getText().trim();
            String name = tfName.getText().trim();
            double moy = Double.parseDouble(tfMoy.getText().trim());
            Student s = new Student(id, name, moy, formation.getId());
            StudentDAO.insert(s);
            ((Stage) btnSave.getScene().getWindow()).close();
        } catch (NumberFormatException ex) {
            new Alert(Alert.AlertType.ERROR, "La moyenne doit être un nombre.").showAndWait();
        } catch (Exception ex) {
            new Alert(Alert.AlertType.ERROR, ex.getMessage()).showAndWait();
        }
    }

    @FXML
    public void onCancel() {
        ((Stage) btnCancel.getScene().getWindow()).close();
    }
}