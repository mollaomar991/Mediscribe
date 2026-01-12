package com.example.mediscribe;

import com.mysql.cj.x.protobuf.MysqlxPrepare;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Pane;
import javafx.scene.shape.Circle;
import javafx.stage.Stage;

import java.io.IOException;
import java.net.URL;
import java.sql.*;
import java.util.Optional;
import java.util.Random;
import java.util.ResourceBundle;


public class Dashboard implements Initializable {

    public TextArea m_tfdetails;
    public TableColumn pres_tabname;
    public TableColumn pres_tabid;
    public TableColumn pres_tabno;
    public TableView pres_tab;
    public AnchorPane picture;
    public ImageView displaypatientimage;
    public Button insertPatientimage;
    public ComboBox genCombo1;
    public DatePicker tf_pdob1;
    public Button btncancel2;
    private double x, y;
    Stage stage = new Stage();

    public static String session = LoginController.session;
    Prescription p = null;
    Patient pt = null;
    String query = null;
    Connection connection = null;
    ResultSet rset = null;
    PreparedStatement pset = null;
    String pt_name = null;
    String pt_ID = null;
    ObservableList<String> list = FXCollections.observableArrayList("Male", "Female", "Other");
    ObservableList<Prescription> preslist = FXCollections.observableArrayList();
    ObservableList<Patient> patientlist = FXCollections.observableArrayList();
    @FXML
    private Button btnhome;
    @FXML
    private Button btnpres;
    @FXML
    private Button btnptn;
    @FXML
    private Button btnaddmed;
    @FXML
    private Button btnedit;
    @FXML
    private Button btnsignout;
    @FXML
    private Button btnchat1;
    @FXML
    private Button searchButton;
    @FXML
    private TextField searchField;
    @FXML
    private Pane pnMedicine;
    @FXML
    private Circle btnclose1;
    @FXML
    private TextField m_tfname;
    @FXML
    private TextField m_tfgen;
    @FXML
    private Button medsave;
    @FXML
    private Pane pnPatlist;
    @FXML
    private Circle btnclose4;
    @FXML
    private HBox btnaddptn;
    @FXML
    private Pane pnHome;
    @FXML
    private Pane pneditinfo;
    @FXML
    private Circle btnclose21;
    @FXML
    private TextField tfname;
    @FXML
    private TextField tfdepartment;
    @FXML
    private TextField tfemail;
    @FXML
    private Button btnsave;
    @FXML
    private Button btncancel1;
    @FXML
    private TextField tfdes;
    @FXML
    private DatePicker tfdob;
    @FXML
    private ComboBox<String> genCombo;
    @FXML
    private ComboBox<String> genCombo2;
    @FXML


    private Pane pnPrescription;
    @FXML
    private Circle btnclose;
    @FXML
    private HBox btnnewpres;
    @FXML
    private Pane pnNewPres;
    @FXML
    private Label pres_namelabel;
    @FXML
    private Label pres_agelabel;
    @FXML
    private Label pres_genlabel;
    @FXML
    private Label pres_datelabel;
    @FXML
    private TextField med_tfstren;
    @FXML
    private ComboBox<String> medicine_combo;
    @FXML
    private TextField med_tfdose;
    @FXML
    private TextField med_tfduration;
    @FXML
    private TextField med_tfad;
    @FXML
    private Circle btnclose3;
    @FXML
    private Button pres_save;
    @FXML
    private Button pres_add;
    @FXML
    private Pane pnPatuent;
    @FXML
    private Circle btnclose2;
    @FXML
    private TextField tfp_name;
    @FXML
    private TextField tf_pphone;
    @FXML
    private TextField tf__pemail;
    @FXML
    private TextField tf_page;
    @FXML
    private Button btnPsave;
    @FXML
    private Button btncancel;
    @FXML
    private DatePicker tf_pdob;
    @FXML
    private ComboBox<String> pn_combo;
    @FXML
    private Label welcomeText;
    @FXML
    private Label P_welcome;
    @FXML
    private Label home_name;
    @FXML
    private Label home_email;
    @FXML
    private Label home_desig;
    @FXML
    private Label home_dept;
    @FXML
    private Label dob;
    @FXML
    private TableColumn<Prescription, String> m_tabname;
    @FXML
    private TableColumn<Prescription, String> m_tabstrength;
    @FXML
    private TableColumn<Prescription, String> m_tabdose;
    @FXML
    private TableColumn<Prescription, String> m_tabdur;
    @FXML
    private TableColumn<Prescription, String> m_tabad;
    @FXML
    private TableColumn<Prescription, String> m_tabstat;
    @FXML
    private TableView<Prescription> pres_table;
    @FXML
    private TableView<Patient> plist_tab;
    @FXML
    private TableColumn<Patient, String> p_tabname;
    @FXML
    private TableColumn<Patient, String> p_tabdob;
    @FXML
    private TableColumn<Patient, String> p_tabage;
    @FXML
    private TableColumn<Patient, String> p_tabphone;
    @FXML
    private TableColumn<Patient, String> p_tabgen;
    @FXML
    private TableColumn<Patient, String> p_tabid;
    @FXML
    private Button refresh_pres;


    public int generateID() {
        Random rand = new Random();
        int num = rand.nextInt(899999) + 10000;
        return num;
    }

    @FXML
    void handleButtonAction(ActionEvent event) throws IOException {
        if (event.getSource().equals(btnchat1)) {
            // Start the chat
            try {

                Stage chatStage = new Stage();
                DoctorChat doctorChatChat = new DoctorChat();
                doctorChatChat.start(chatStage);
            } catch (Exception e) {

                e.printStackTrace();
            }

        }
        if (event.getSource().equals(btnhome)) {
            try {
                Class.forName("com.mysql.cj.jdbc.Driver");
                Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/Mediscribe", "root", "");
                String sql = "select * from doctor where Email='" + session + "';";

                PreparedStatement ps = con.prepareStatement(sql);
                ResultSet rs = ps.executeQuery();


                if (rs.next()) {
                    welcomeText.setText("Hi, " + rs.getString(1));
                    home_name.setText(rs.getString(1));
                    home_desig.setText(rs.getString(4));
                    home_dept.setText(rs.getString(7));
                    home_email.setText(rs.getString(2));

                }
            } catch (Exception e) {
                e.printStackTrace();
            }

            pnHome.toFront();

        }
        if (event.getSource().equals(btnpres)) {
            pnPrescription.toFront();


            ObservableList<PatientPrescription> patientPrescriptions = FXCollections.observableArrayList();

            try {

                Class.forName("com.mysql.cj.jdbc.Driver");
                Connection co = DriverManager.getConnection("jdbc:mysql://localhost:3306/Mediscribe", "root", "");

                // Query to fetch patient data with prescription count
                String query = "SELECT Pt_name AS Name, " +
                        "Pt_ID AS ID, " +
                        "ROW_NUMBER() OVER (PARTITION BY Pt_ID ORDER BY Pt_name) AS Prescription_Number " +
                        "FROM prescription WHERE doctor = ?";

                PreparedStatement ps = co.prepareStatement(query);
                ps.setString(1, session);
                ResultSet rs = ps.executeQuery();


                while (rs.next()) {
                    String name = rs.getString("Name");
                    String id = rs.getString("ID");
                    int prescriptionNumber = rs.getInt("Prescription_Number");

                    patientPrescriptions.add(new PatientPrescription(name, id, prescriptionNumber));
                }
                pres_tab.setItems(patientPrescriptions);
                pres_tabname.setCellValueFactory(new PropertyValueFactory<>("name"));
                pres_tabid.setCellValueFactory(new PropertyValueFactory<>("id"));
                pres_tabno.setCellValueFactory(new PropertyValueFactory<>("prescriptionNumber"));

            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        if (event.getSource().equals(btnptn)) {
            pnPatlist.toFront();

            //Here goes the patient table

            try {
                Class.forName("com.mysql.cj.jdbc.Driver");
                Connection co = DriverManager.getConnection("jdbc:mysql://localhost:3306/Mediscribe", "root", "");
                PreparedStatement ps;
                ResultSet rs;

                query = "SELECT * FROM patient WHERE doctor=?";
                ps = co.prepareStatement(query);

                ps.setString(1, session);
                rs = ps.executeQuery();

                while (rs.next()) {
                    String id = rs.getString("ID");
                    boolean patientExists = false;
                    for (Patient patient : patientlist) {
                        if (patient.getId().equals(id)) {
                            patientExists = true;
                            break;
                        }
                    }
                    if (!patientExists) {
                        patientlist.add(new Patient(
                                rs.getString("Name"),
                                rs.getString("Age"),
                                rs.getString("Phone"),
                                rs.getString("DOB"),
                                rs.getString("Gender"),
                                id));
                    }
                    plist_tab.setItems(patientlist);
                }

                p_tabname.setCellValueFactory(new PropertyValueFactory<>("name"));
                p_tabdob.setCellValueFactory(new PropertyValueFactory<>("dob"));
                p_tabage.setCellValueFactory(new PropertyValueFactory<>("age"));
                p_tabgen.setCellValueFactory(new PropertyValueFactory<>("gender"));
                p_tabid.setCellValueFactory(new PropertyValueFactory<>("id"));
                p_tabphone.setCellValueFactory(new PropertyValueFactory<>("phone"));

            } catch (Exception e) {
                e.printStackTrace();
            }
            // Add event listener for search button
            searchButton.setOnMouseClicked(e -> {
                String searchTerm = searchField.getText().trim();

                if (searchTerm.isEmpty()) {
                    // If search term is empty, show all patients again
                    patientlist.clear();

                    try {
                        Class.forName("com.mysql.cj.jdbc.Driver");
                        Connection co = DriverManager.getConnection("jdbc:mysql://localhost:3306/Mediscribe", "root", "");
                        PreparedStatement ps;
                        ResultSet rs;

                        query = "SELECT * FROM patient WHERE doctor = ?";
                        ps = co.prepareStatement(query);

                        ps.setString(1, session);
                        rs = ps.executeQuery();

                        while (rs.next()) {
                            patientlist.add(new Patient(
                                    rs.getString("Name"),
                                    rs.getString("Age"),
                                    rs.getString("Phone"),
                                    rs.getString("DOB"),
                                    rs.getString("Gender"),
                                    rs.getString("ID")
                            ));
                        }

                        plist_tab.setItems(patientlist);

                    } catch (Exception ex) {
                        ex.printStackTrace();
                    }
                } else {
                    // If search term is not empty, execute a new query with the search term
                    patientlist.clear();

                    try {
                        Class.forName("com.mysql.cj.jdbc.Driver");
                        Connection co = DriverManager.getConnection("jdbc:mysql://localhost:3306/Mediscribe", "root", "");
                        PreparedStatement ps;
                        ResultSet rs;

                        query = "SELECT * FROM patient WHERE doctor = ? AND (Name LIKE ? OR Phone LIKE ?)";
                        ps = co.prepareStatement(query);

                        ps.setString(1, session);
                        ps.setString(2, "%" + searchTerm + "%");
                        ps.setString(3, "%" + searchTerm + "%");

                        rs = ps.executeQuery();

                        while (rs.next()) {
                            patientlist.add(new Patient(
                                    rs.getString("Name"),
                                    rs.getString("Age"),
                                    rs.getString("Phone"),
                                    rs.getString("DOB"),
                                    rs.getString("Gender"),
                                    rs.getString("ID")
                            ));
                        }

                        plist_tab.setItems(patientlist);

                    } catch (Exception ex) {
                        ex.printStackTrace();
                    }
                }
            });

        }

        if (event.getSource().equals(btnedit)) {
            pneditinfo.toFront();

            System.out.println(session);
        }
        if (event.getSource().equals(btnaddmed)) {
            pnMedicine.toFront();
        }


        if (event.getSource().equals(btnsignout)) {
            // Show a confirmation dialog
            Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
            alert.setTitle("Logout Confirmation");
            alert.setHeaderText(null);
            alert.setContentText("Are you sure you want to logout?");

            // user er response er jonno wait korbe
            Optional<ButtonType> result = alert.showAndWait();
            if (result.isPresent() && result.get() == ButtonType.OK) {
                session = null;

                try {
                    Parent root = FXMLLoader.load(getClass().getResource("Login.fxml"));
                    Scene loginScene = new Scene(root);

                    //bortomanstage a thakbe
                    Stage currentStage = (Stage) btnsignout.getScene().getWindow();

                   // login sccreen show korbe
                    currentStage.setScene(loginScene);
                    currentStage.show();
                } catch (IOException e) {
                    e.printStackTrace();
                }
            } else {
                // User clicked "No" - do nothing
                alert.close();
            }
        }


        if (event.getSource().equals(btncancel)) {
            pnHome.toFront();
        }
        if (event.getSource().equals(btnsave)) {

            Connection con = null;
            PreparedStatement ps = null;

            try {
                Class.forName("com.mysql.cj.jdbc.Driver");
                con = DriverManager.getConnection("jdbc:mysql://localhost:3306/Mediscribe", "root", "");
                String sql = "UPDATE doctor SET Name=?, Email=?, Designation=?, Department=?, Gender=?, DOB=? where Email =?";

                ps = con.prepareStatement(sql);
                ps.setString(1, tfname.getText());
                ps.setString(2, tfemail.getText());
                ps.setString(3, tfdes.getText());
                ps.setString(4, tfdepartment.getText());
                ps.setString(5, genCombo2.getValue());
                ps.setString(6, tfdob.getEditor().getText());
                ps.setString(7, session);

                int i = ps.executeUpdate();

                if (i > 0) {
                    Alert a = new Alert(Alert.AlertType.INFORMATION);
                    a.setTitle("Edit Info");
                    a.setHeaderText("Information Updated Successfully");
                    a.setContentText("Your new information are now stored in the database");
                    a.showAndWait();

                    // Clear fields after saving
                    tfname.clear();
                    tfemail.clear();
                    tfdes.clear();
                    tfdepartment.clear();
                    genCombo2.setValue(null);
                    tfdob.getEditor().clear();
                }
            } catch (Exception e) {
                Alert a = new Alert(Alert.AlertType.ERROR);
                a.setTitle("Error");
                a.setHeaderText("Error in Updating Information");
                a.setContentText("There was an issue updating your information: " + e.getMessage());
                a.showAndWait();
            }
        }

        if (event.getSource().equals(btnPsave)) {
            Connection con = null;
            PreparedStatement ps = null;

            try {
                Class.forName("com.mysql.cj.jdbc.Driver");
                con = DriverManager.getConnection("jdbc:mysql://localhost:3306/Mediscribe", "root", "");
                String sql = "INSERT INTO patient (Name, Age, Phone, Email, DOB, Gender, ID, Doctor) VALUES(?,?,?,?,?,?,?,?)";

                ps = con.prepareStatement(sql);
                ps.setString(1, tfp_name.getText());
                ps.setString(2, tf_page.getText());
                ps.setString(3, tf_pphone.getText());
                ps.setString(4, tf__pemail.getText());
                ps.setString(5, tf_pdob.getEditor().getText());
                ps.setString(6, genCombo.getValue());
                ps.setString(7, String.valueOf(generateID()));
                ps.setString(8, session);

                int i = ps.executeUpdate();

                if (i > 0) {
                    Alert a = new Alert(Alert.AlertType.INFORMATION);
                    a.setTitle("Account Created");
                    a.setHeaderText("Account Created Successfully");
                    a.setContentText("Your Account is created Successfully");
                    a.showAndWait();

                    // Clear fields after saving
                    tfp_name.clear();
                    tf_page.clear();
                    tf_pphone.clear();
                    tf__pemail.clear();
                    tf_pdob.getEditor().clear();
                    genCombo.setValue(null);
                }

            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        if (event.getSource().equals(pres_add)) {
            try {
                Class.forName("com.mysql.cj.jdbc.Driver");
                Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/Mediscribe", "root", "");
                String sql = "select * from patient where Name=?";

                PreparedStatement ps = con.prepareStatement(sql);
                ps.setString(1, pn_combo.getValue());


                ResultSet rs = ps.executeQuery();


                if (rs.next()) {
                    pres_namelabel.setText("Patient Name: " + rs.getString(2));
                    pres_agelabel.setText("Patient Age: " + rs.getString(3));
                    pres_genlabel.setText("Gender: " + rs.getString(7));
                    dob.setText("DOB: " + rs.getString(6));


                    pt_ID = rs.getString(1);
                    pt_name = rs.getString(2);
                }
                pn_combo.setValue(null);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        if (event.getSource().equals(medsave)) {
            Connection con = null;
            PreparedStatement ps = null;
            try {
                Class.forName("com.mysql.cj.jdbc.Driver");
                con = DriverManager.getConnection("jdbc:mysql://localhost:3306/Mediscribe", "root", "");
                String sql = "INSERT INTO medicine (Name, Generic,details,doctor) VALUES(?,?,?,?)";

                ps = con.prepareStatement(sql);

                ps.setString(1, m_tfname.getText());
                ps.setString(2, m_tfgen.getText());
                ps.setString(3, m_tfdetails.getText());
                ps.setString(4 ,session);



                int i = ps.executeUpdate();
                if (i > 0) {
                    Alert a = new Alert(Alert.AlertType.INFORMATION);
                    a.setTitle("Medicine Added");
                    a.setHeaderText("Medicine Added Successfully");
                    a.setContentText("Medicine Added to your precription list");
                    a.showAndWait();

                    m_tfname.clear();
                    m_tfgen.clear();
                    m_tfdetails.clear();
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        if (event.getSource().equals(refresh_pres)) {
            LoadData();
        }

        if (event.getSource().equals(pres_save)) {
            try {
                Class.forName("com.mysql.cj.jdbc.Driver");
                Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/Mediscribe", "root", "");


                String med_name = medicine_combo.getValue();
                String dose = med_tfdose.getText();
                String strength = med_tfstren.getText();
                String advice = med_tfad.getText();
                String Duration = med_tfduration.getText();

                if (med_name.isEmpty() || dose.isEmpty() || strength.isEmpty() || advice.isEmpty() || Duration.isEmpty()) {
                    Alert alert = new Alert(Alert.AlertType.ERROR);
                    alert.setHeaderText(null);
                    alert.setContentText("Please Fill All DATA");
                    alert.showAndWait();
                } else {
                    String sql = "INSERT INTO prescription( pt_name, Medicine_name, Dose, Strength, Advice, Duration, pt_ID, doctor) VALUES (?,?,?,?,?,?,?,?)";

                    PreparedStatement ps = con.prepareStatement(sql);
                    ps.setString(1, pt_name);
                    ps.setString(2, medicine_combo.getValue());
                    ps.setString(3, med_tfdose.getText());
                    ps.setString(4, med_tfstren.getText());
                    ps.setString(5, med_tfad.getText());
                    ps.setString(6, med_tfduration.getText());
                    ps.setString(7, pt_ID);
                    ps.setString(8, session);

                    int i = ps.executeUpdate();
                    if (i > 0) {
                        Alert a = new Alert(Alert.AlertType.INFORMATION);
                        a.setTitle("Medicine Add list");
                        a.setHeaderText("Medicine Added Successfully");
                        a.setContentText("Medicine Added to your precription list");
                        a.showAndWait();


                        //fieldgula clear korar jonne
                        medicine_combo.setValue(null);
                        med_tfdose.clear();
                        med_tfstren.clear();
                        med_tfad.clear();
                        med_tfduration.clear();
                    }



                }

            } catch (Exception e) {

                e.printStackTrace();

            }

        }

    }

    @FXML
    void handleMouseEvent(MouseEvent event) {
        Stage stage= new Stage();

        if(event.getSource()==btnclose||event.getSource()==btnclose1||event.getSource()==btnclose2||event.getSource()==btnclose3||event.getSource()==btnclose4)
        {
            System.exit(0);
        }
        if(event.getSource() == btnclose3){
            stage = (Stage) btnclose3.getScene().getWindow();
            stage.setIconified(true);
        }
        if (event.getSource() == btnnewpres) {
            pnNewPres.toFront();
            try {
                Class.forName("com.mysql.cj.jdbc.Driver");
                Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/Mediscribe", "root", "");

                String doctorName = session;

                PreparedStatement ps = con.prepareStatement("SELECT name FROM patient WHERE Doctor = ?");
                ps.setString(1, doctorName);
                ResultSet rs = ps.executeQuery();
                ObservableList<String> data = FXCollections.observableArrayList();

                PreparedStatement ps1 = con.prepareStatement("SELECT Name FROM medicine WHERE doctor = ?");
                ps1.setString(1, doctorName);
                ResultSet rs1 = ps1.executeQuery();
                ObservableList<String> data2 = FXCollections.observableArrayList();

                while (rs.next()) {
                    data.add(rs.getString("name"));
                }

                while (rs1.next()) {
                    data2.add(rs1.getString("name"));
                }

                pn_combo.setItems(data);
                medicine_combo.setItems(data2);

            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        if (event.getSource().equals(btnaddptn)) {
            pnPatuent.toFront();
        }

    }

    public void initialize(URL url, ResourceBundle rb) {
        genCombo.setItems(list);
        genCombo2.setItems(list);

        LoadData();
    }

    public void LoadData() {

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/Mediscribe", "root", "");

            refresh();
            m_tabname.setCellValueFactory(new PropertyValueFactory<>("name"));
            m_tabstrength.setCellValueFactory(new PropertyValueFactory<>("strength"));
            m_tabdose.setCellValueFactory(new PropertyValueFactory<>("dose"));
            m_tabdur.setCellValueFactory(new PropertyValueFactory<>("duration"));
            m_tabad.setCellValueFactory(new PropertyValueFactory<>("advice"));



        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void refresh() {
        try {

            preslist.clear();

            query = "SELECT * FROM prescription WHERE Pt_ID=?";
            pset = connection.prepareStatement(query);
            pset.setString(1, pt_ID);
            rset = pset.executeQuery();
            while (rset.next()) {
                preslist.add(new Prescription(
                        rset.getString("Medicine_name"),
                        rset.getString("Strength"),
                        rset.getString("Dose"),
                        rset.getString("Duration"),
                        rset.getString("Advice")
                ));
                pres_table.setItems(preslist);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

}
