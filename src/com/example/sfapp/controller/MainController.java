package com.example.sfapp.controller;

import com.example.sfapp.dao.FormationDAO;
import com.example.sfapp.dao.StudentDAO;
import com.example.sfapp.model.Formation;
import com.example.sfapp.model.Student;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Modality;
import javafx.stage.Stage;

import java.io.IOException;
import java.text.DecimalFormat;
import java.util.List;

public class MainController {
    @FXML private ComboBox<Formation> cbFormation;
    @FXML private TableView<Student> tvStudents;
    @FXML private TableColumn<Student,String> colId;
    @FXML private TableColumn<Student,String> colName;
    @FXML private TableColumn<Student,Number> colMoy;
    @FXML private Label lblAvg;
    @FXML private Button btnAdd;

    private final ObservableList<Student> students = FXCollections.observableArrayList();

    @FXML
    public void initialize() {
        cbFormation.setItems(FXCollections.observableArrayList(FormationDAO.findAll()));
        tvStudents.setItems(students);
        colId.setCellValueFactory(c -> new javafx.beans.property.SimpleStringProperty(c.getValue().getId()));
        colName.setCellValueFactory(c -> new javafx.beans.property.SimpleStringProperty(c.getValue().getName()));
        colMoy.setCellValueFactory(c -> new javafx.beans.property.SimpleDoubleProperty(c.getValue().getMoyenne()));

        cbFormation.getSelectionModel().selectedItemProperty().addListener((obs, o, n) -> refresh());
    }

    private void refresh() {
        Formation f = cbFormation.getSelectionModel().getSelectedItem();
        students.clear();
        if (f != null) {
            List<Student> data = StudentDAO.findByFormation(f.getId());
            students.addAll(data);
            double avg = FormationDAO.computeAverageForFormation(f.getId());
            lblAvg.setText("Moyenne Formation: " + new DecimalFormat("0.00").format(avg));
        } else {
            lblAvg.setText("Moyenne Formation: -");
        }
    }

    @FXML
    public void onAddStudent(ActionEvent e) throws IOException {
        Formation f = cbFormation.getSelectionModel().getSelectedItem();
        if (f == null) {
            new Alert(Alert.AlertType.WARNING, "Veuillez sélectionner une formation d'abord.").showAndWait();
            return;
        }
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/views/add_student_dialog.fxml"));
        Parent root = loader.load();
        AddStudentController ctrl = loader.getController();
        ctrl.setFormation(f);

        Stage dialog = new Stage();
        dialog.initModality(Modality.APPLICATION_MODAL);
        dialog.setTitle("Ajouter un étudiant");
        dialog.setScene(new Scene(root));
        dialog.showAndWait();
        refresh();
    }
}