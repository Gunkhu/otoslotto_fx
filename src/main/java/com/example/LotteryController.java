package com.example;

import java.util.HashSet;
import java.util.Set;

import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.CheckBox;
import javafx.scene.control.TextField;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.layout.GridPane;

public class LotteryController {

    @FXML
    private TextField countField;

    @FXML
    private GridPane gridLottery;

    Set<Integer> numberSet = new HashSet<>();

    @FXML
    void initialize(){
        countField.setText(String.valueOf(0));
        countField.setEditable(false);
        gridLottery.getColumnConstraints().clear();
        gridLottery.getRowConstraints().clear();

        int columnNumber = 7;
        for (int i = 1; i <= 90; i++) {
            CheckBox cb = new CheckBox(String.valueOf(i));
            cb.setPrefWidth(50);
            cb.setOnAction(this::handlerCheckBoxAction);
            int column = (i-1) % columnNumber;
            int row = (i-1) / columnNumber;
            gridLottery.add(cb,column,row);
        }
    }
    private void handlerCheckBoxAction(ActionEvent event){
        CheckBox source = (CheckBox) event.getSource();
        int selectedNumber = Integer.parseInt(source.getText());
        if(source.isSelected()){
            if(numberSet.size()<5){
                numberSet.add(selectedNumber);
            }else{
                source.setSelected(false);
            }
        }else{
                numberSet.remove(selectedNumber);
            }
        countField.setText(String.valueOf(numberSet.size()));
    }
    @FXML
    void onClickAboutButton(ActionEvent event) {
        Alert alert = new Alert(AlertType.INFORMATION);
        alert.setHeaderText("Névjegy");
        alert.setTitle("Ötös Lottó");
        alert.setContentText("Ötös Lottó\nKészítő: Csorba Péter\nCsoport: SZOFT II/N\nDátum: 2026.12.18");
        alert.show();
    }

    @FXML
    void onClickExitButton(ActionEvent event) {
        Platform.exit();
    }

    @FXML
    void onClickSaveButton(ActionEvent event) {
        StringBuffer sb = new StringBuffer();
        int count = 0;
        for(Integer number : numberSet){
            sb.append(number);
            if(count < numberSet.size()-1){
                sb.append(":");
            }
            count++;
        }
        Store.writeNumbers(sb.toString());
    }

}
