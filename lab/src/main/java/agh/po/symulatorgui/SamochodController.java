package agh.po.symulatorgui;

import agh.po.symulator.*;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Pane;

public class SamochodController {

    // Samochod
    @FXML private TextField modelTextField;
    @FXML private TextField plateTextField;
    @FXML private TextField carWeightTextField;
    @FXML private TextField speedTextField;
    @FXML private Button startButton;
    @FXML private Button stopButton;

    // Skrzynia
    @FXML private TextField gearboxNameTextField;
    @FXML private TextField gearboxPriceTextField;
    @FXML private TextField gearboxWeightTextField;
    @FXML private TextField gearTextField;
    @FXML private Button gearUpButton;
    @FXML private Button gearDownButton;

    // Silnik
    @FXML private TextField engineNameTextField;
    @FXML private TextField enginePriceTextField;
    @FXML private TextField engineWeightTextField;
    @FXML private TextField rpmTextField;
    @FXML private Button throttleUpButton;
    @FXML private Button throttleDownButton;

    // Sprzeglo
    @FXML private TextField clutchNameTextField;
    @FXML private TextField clutchPriceTextField;
    @FXML private TextField clutchWeightTextField;
    @FXML private TextField clutchStateTextField;
    @FXML private Button pressClutchButton;
    @FXML private Button releaseClutchButton;

    // Górny pasek i Mapa
    @FXML private ComboBox<?> carComboBox;
    @FXML private Button addCarButton;
    @FXML private Button removeCarButton;
    @FXML private Pane mapPane;
    @FXML private ImageView carImageView;
    @FXML private Label carMapLabel;

    // Obiekt modelu utworzony w kontrolerze
    private Samochod samochod = new Samochod();

    @FXML
    private void onStartButton() {
        samochod.wlacz();
        System.out.println("Włączono silnik. Obroty: " + samochod.getSilnik().getObroty());
    }

    @FXML
    private void onStopButton() {
        samochod.wylacz();
        System.out.println("Wyłączono silnik. Obroty: " + samochod.getSilnik().getObroty());
    }

    @FXML
    private void onGearUpButton() {
        try {
            samochod.getSkrzyniaBiegow().ZwiekszBieg();
            System.out.println("Bieg zwiększony na: " + samochod.getSkrzyniaBiegow().getAktBieg());
        } catch (Exception e) {
            System.out.println("Błąd zmiany biegu: " + e.getMessage());
        }
    }

    @FXML
    private void onGearDownButton() {
        try {
            samochod.getSkrzyniaBiegow().ZmniejszBieg();
            System.out.println("Bieg zmniejszony na: " + samochod.getSkrzyniaBiegow().getAktBieg());
        } catch (Exception e) {
            System.out.println("Błąd zmiany biegu: " + e.getMessage());
        }
    }

    @FXML
    private void onThrottleUpButton() {
        samochod.getSilnik().zwiekszObroty(500);
        System.out.println("Dodano gazu. Obroty: " + samochod.getSilnik().getObroty());
    }

    @FXML
    private void onThrottleDownButton() {
        samochod.getSilnik().zmniejszObroty(500);
        System.out.println("Ujęto gazu. Obroty: " + samochod.getSilnik().getObroty());
    }

    @FXML
    private void onPressClutchButton() {
        samochod.getSprzeglo().wcisnij();
        System.out.println("Sprzęgło wciśnięte: " + samochod.getSprzeglo().getStanSprzegla());
    }

    @FXML
    private void onReleaseClutchButton() {
        samochod.getSprzeglo().zwolnij();
        System.out.println("Sprzęgło wciśnięte: " + samochod.getSprzeglo().getStanSprzegla());
    }
}
