/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package supplemental.practice;

import java.net.URL;
import java.util.ResourceBundle;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;

/**
 * FXML Controller class
 *
 * @author xtian
 */
public class supplemental implements Initializable {

    @FXML
    private Button btnNewTransaction;
    @FXML
    private Button btnLoadTransaction;
    @FXML
    private Button btnInsertScope;
    @FXML
    private Button btnRemoveScopeItem;
    @FXML
    private Button btnSave;
    @FXML
    private Button btnProcess;
    @FXML
    private Button btnRefresh;
    @FXML
    private Button btnCancel;
    @FXML
    private TableView<ScopeItem> tblScopeItem;
    @FXML
    private TableColumn<ScopeItem, String> colScopeItem;
    @FXML
    private TableColumn<ScopeItem, Double> colScopeAmt;
    @FXML
    private TableColumn<ScopeItem, Double> colScopeSupplemental;
    @FXML
    private TableColumn<ScopeItem, Double> colNewBudgetAmt;
    @FXML
    private TableColumn<ScopeItem, String> colScopeItemExplanation;

    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        ButtonUtils.addClickAnimation(btnNewTransaction);
        ButtonUtils.addClickAnimation(btnLoadTransaction);
        ButtonUtils.addClickAnimation(btnInsertScope);
        ButtonUtils.addClickAnimation(btnRemoveScopeItem);
        ButtonUtils.addClickAnimation(btnSave);
        ButtonUtils.addClickAnimation(btnProcess);
        ButtonUtils.addClickAnimation(btnRefresh);
        ButtonUtils.addClickAnimation(btnCancel);

        // Set cell value factories
        colScopeItem.setCellValueFactory(new PropertyValueFactory<>("scopeItem"));
        colScopeAmt.setCellValueFactory(new PropertyValueFactory<>("scopeAmt"));
        colScopeSupplemental.setCellValueFactory(new PropertyValueFactory<>("scopeSupplemental"));
        colNewBudgetAmt.setCellValueFactory(new PropertyValueFactory<>("newBudgetAmt"));
        colScopeItemExplanation.setCellValueFactory(new PropertyValueFactory<>("explanation"));

        // Add dummy data
        tblScopeItem.getItems().addAll(
                new ScopeItem("Road Repair", 50000, 10000, 60000, "Extra cost for materials"),
                new ScopeItem("School Building", 200000, 50000, 250000, "Added new classrooms"),
                new ScopeItem("Health Center", 100000, 20000, 120000, "Expanded facility"),
                new ScopeItem("Community Hall", 150000, 30000, 180000, "Upgraded design")
        );
    }

    // Model class
    public class ScopeItem {

        private final String scopeItem;
        private final double scopeAmt;
        private final double scopeSupplemental;
        private final double newBudgetAmt;
        private final String explanation;

        public ScopeItem(String scopeItem, double scopeAmt, double scopeSupplemental, double newBudgetAmt, String explanation) {
            this.scopeItem = scopeItem;
            this.scopeAmt = scopeAmt;
            this.scopeSupplemental = scopeSupplemental;
            this.newBudgetAmt = newBudgetAmt;
            this.explanation = explanation;
        }

        public String getScopeItem() {
            return scopeItem;
        }

        public double getScopeAmt() {
            return scopeAmt;
        }

        public double getScopeSupplemental() {
            return scopeSupplemental;
        }

        public double getNewBudgetAmt() {
            return newBudgetAmt;
        }

        public String getExplanation() {
            return explanation;
        }
    }

}
