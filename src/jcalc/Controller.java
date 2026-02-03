package jcalc;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.TextField;
import javafx.scene.text.Text;

public class Controller {

    @FXML
    private TextField textField;

    @FXML
    private Text savedNumbers;

    private String firstNumber = "";

    private String currentNumber = "";

    private String calculationType;

    @FXML
    void addAction(ActionEvent event) {
        calculationSetup("+");
    }

    @FXML
    void minusAction(ActionEvent event) {
        calculationSetup("-");
    }

    @FXML
    void divideAction(ActionEvent event) {
        calculationSetup("/");
    }

    @FXML
    void multiplyAction(ActionEvent event) {
        calculationSetup("*");
    }

    public void calculationSetup(String calculationType) {
        this.calculationType = calculationType;
        firstNumber = currentNumber;
        currentNumber = "";
        savedNumbers.setText(firstNumber + " " + calculationType);
    }

    @FXML
    void buttonEqualsClicked(ActionEvent event) {
        int firstNumberInt = Integer.parseInt(firstNumber);
        int secondNumberInt = Integer.parseInt(currentNumber);
        String leftOperand = firstNumber;
        String rightOperand = currentNumber;

        switch (calculationType) {
            case "+" -> {
                int calculatedNumber = firstNumberInt + secondNumberInt;
                currentNumber = String.valueOf(calculatedNumber);
                firstNumber = currentNumber;
                savedNumbers.setText(leftOperand + " + " + rightOperand + " = " + calculatedNumber);
                textField.setText(currentNumber);
            }
            case "-" -> {
                int calculatedNumber = firstNumberInt - secondNumberInt;
                currentNumber = String.valueOf(calculatedNumber);
                firstNumber = currentNumber;
                savedNumbers.setText(leftOperand + " - " + rightOperand + " = " + calculatedNumber);
                textField.setText(currentNumber);
            }
            case "/" -> {
                double calculatedNumber = firstNumberInt / (double) secondNumberInt;
                currentNumber = String.valueOf(calculatedNumber);
                firstNumber = currentNumber;
                savedNumbers.setText(leftOperand + " / " + rightOperand + " = " + calculatedNumber);
                textField.setText(currentNumber);
            }
            case "*" -> {
                int calculatedNumber = firstNumberInt * secondNumberInt;
                currentNumber = String.valueOf(calculatedNumber);
                firstNumber = currentNumber;
                savedNumbers.setText(leftOperand + " * " + rightOperand + " = " + calculatedNumber);
                textField.setText(currentNumber);
            }
        }
    }

    @FXML
    void buttonClearClicked(ActionEvent event) {
        currentNumber = "";
        textField.setText("");
        savedNumbers.setText("");
    }

    @FXML
    void button0Clicked(ActionEvent event) {
        addNumber("0");
    }

    @FXML
    void button1Clicked(ActionEvent event) {
        addNumber("1");
    }

    @FXML
    void button2Clicked(ActionEvent event) {
        addNumber("2");
    }

    @FXML
    void button3Clicked(ActionEvent event) {
        addNumber("3");
    }

    @FXML
    void button4Clicked(ActionEvent event) {
        addNumber("4");
    }

    @FXML
    void button5Clicked(ActionEvent event) {
        addNumber("5");
    }

    @FXML
    void button6Clicked(ActionEvent event) {
        addNumber("6");
    }

    @FXML
    void button7Clicked(ActionEvent event) {
        addNumber("7");
    }

    @FXML
    void button8Clicked(ActionEvent event) {
        addNumber("8");
    }

    @FXML
    void button9Clicked(ActionEvent event) {
        addNumber("9");
    }

    public void updateTextField() {
        textField.setText(currentNumber);
    }

    public void addNumber(String number) {
        currentNumber += number;
        updateTextField();
    }

}