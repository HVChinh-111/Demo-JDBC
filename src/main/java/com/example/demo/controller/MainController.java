package com.example.demo.controller;

import com.example.demo.model.Student;
import com.example.demo.model.StudentDAO;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;

public class MainController {

    @FXML
    private TableView<Student> tableView;
    @FXML
    private TableColumn<Student, Integer> colId;
    @FXML
    private TableColumn<Student, String> colName;
    @FXML
    private TableColumn<Student, String> colEmail;
    @FXML
    private TableColumn<Student, Integer> colAge;

    @FXML
    private TextField nameField;
    @FXML
    private TextField emailField;
    @FXML
    private TextField ageField;

    private final StudentDAO studentDAO = new StudentDAO();
    private final ObservableList<Student> students = FXCollections.observableArrayList();

    @FXML
    public void initialize() {
        colId.setCellValueFactory(new PropertyValueFactory<>("id"));
        colName.setCellValueFactory(new PropertyValueFactory<>("name"));
        colEmail.setCellValueFactory(new PropertyValueFactory<>("email"));
        colAge.setCellValueFactory(new PropertyValueFactory<>("age"));
        tableView.setItems(students);
        loadTable();

        tableView.getSelectionModel().selectedItemProperty().addListener((obs, oldSel, newSel) -> {
            if (newSel != null) {
                nameField.setText(newSel.getName());
                emailField.setText(newSel.getEmail());
                ageField.setText(String.valueOf(newSel.getAge()));
            }
        });
    }

    @FXML
    public void onReload() {
        loadTable();
    }

    @FXML
    public void onAdd() {
        String name = nameField.getText();
        String email = emailField.getText();
        String ageText = ageField.getText();
        if (name == null || name.isBlank() || email == null || email.isBlank() || ageText == null || ageText.isBlank()) {
            showError("Vui lòng nhập đủ Tên, Email, Tuổi");
            return;
        }
        int age;
        try {
            age = Integer.parseInt(ageText.trim());
        } catch (NumberFormatException e) {
            showError("Tuổi phải là số nguyên");
            return;
        }
        Student student = new Student(name, email, age);
        studentDAO.insertStudent(student);
        clearForm();
        loadTable();
    }

    @FXML
    public void onUpdate() {
        Student selected = tableView.getSelectionModel().getSelectedItem();
        if (selected == null) {
            showError("Hãy chọn một sinh viên để sửa");
            return;
        }
        String name = nameField.getText();
        String email = emailField.getText();
        String ageText = ageField.getText();
        if (name == null || name.isBlank() || email == null || email.isBlank() || ageText == null || ageText.isBlank()) {
            showError("Vui lòng nhập đủ Tên, Email, Tuổi");
            return;
        }
        int age;
        try {
            age = Integer.parseInt(ageText.trim());
        } catch (NumberFormatException e) {
            showError("Tuổi phải là số nguyên");
            return;
        }
        selected.setName(name);
        selected.setEmail(email);
        selected.setAge(age);
        studentDAO.updateStudent(selected);
        clearForm();
        loadTable();
    }

    @FXML
    public void onDelete() {
        Student selected = tableView.getSelectionModel().getSelectedItem();
        if (selected == null) {
            showError("Hãy chọn một sinh viên để xóa");
            return;
        }
        studentDAO.deleteStudent(selected.getId());
        clearForm();
        loadTable();
    }

    private void loadTable() {
        students.setAll(studentDAO.getAllStudents());
    }

    private void clearForm() {
        nameField.clear();
        emailField.clear();
        ageField.clear();
        tableView.getSelectionModel().clearSelection();
    }

    private void showError(String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}


