package agh.po.symulatorgui;

import agh.po.symulator.Samochod;
import agh.po.symulator.Silnik;
import agh.po.symulator.SkrzyniaBiegow;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextField;
import javafx.scene.image.ImageView;

import java.util.List;

public class SamochodController {
    public TextField tfModel;
    public TextField tfNrRejestracyjny;
    public TextField tfWagaSamochodu;
    public TextField tfPredkosc;

    public Button btnDodajNowy;
    public ComboBox<Samochod> cbSamochod;
    public Button btnUsun;
    public ImageView ivCar;

    public TextField tfNazwaSilnika;
    public TextField tfCenaSilnika;
    public TextField tfWagaSilnika;
    public TextField tfObroty;

    public TextField tfNazwaSprzegla;
    public TextField tfCenaSprzegla;
    public TextField tfWagaSprzegla;
    public TextField tfStanSprzegla;

    public TextField tfNazwaSkrzyni;
    public TextField tfCenaSkrzyni;
    public TextField tfWagaSkrzyni;
    public TextField tfBieg;

    private ObservableList<Samochod> samochody = FXCollections.observableArrayList();
    private Samochod samochod;


    @FXML
    public void initialize() {
        cbSamochod.setOnAction(event -> {
            samochod = cbSamochod.getSelectionModel().getSelectedItem();
            refresh();
        });

        samochody.add( new Samochod("Honda CIVIC", "K1 CIVIC", 1100, new Silnik("1.8 V-TEC", 200, 12000, 9500), new SkrzyniaBiegow("Manualna", 100, 8000, 6, List.of(3.600, 0.0, 3.778, 2.063, 1.455, 1.107, 1.107, 0.725))));
        samochody.add( new Samochod("Subaru IMPREZA", "K4 EJ257", 1200, new Silnik("EJ257", 200, 20000, 8500), new SkrzyniaBiegow("Manualna", 100, 12000, 6, List.of(3.600, 0.0, 3.778, 2.063, 1.455, 1.107, 1.107, 0.725))));
        cbSamochod.setItems(samochody);
        cbSamochod.getSelectionModel().selectFirst();
        samochod = cbSamochod.getSelectionModel().getSelectedItem();

        refresh();
    }

    @FXML
    public void onBtnWlacz(ActionEvent actionEvent) {
        samochod.wlacz();
        refresh();
    }
    @FXML
    public void onBtnWylacz(ActionEvent actionEvent) {
        samochod.wylacz();
        refresh();
    }

    private void refresh() {
        tfModel.setText(String.valueOf(samochod.getModel()));
        tfNrRejestracyjny.setText(String.valueOf(samochod.getNumerRejestracyjny()));
        tfWagaSamochodu.setText(String.valueOf(samochod.getWaga()));
        tfPredkosc.setText(String.valueOf(samochod.getAktualnaPredkosc()));

        tfNazwaSilnika.setText(String.valueOf(samochod.silnik.getNazwa()));
        tfCenaSilnika.setText(String.valueOf(samochod.silnik.getCena()));
        tfWagaSilnika.setText(String.valueOf(samochod.silnik.getWaga()));
        tfObroty.setText(String.valueOf(samochod.silnik.getObroty()));

        tfNazwaSkrzyni.setText(String.valueOf(samochod.skrzyniaBiegow.getNazwa()));
        tfCenaSkrzyni.setText(String.valueOf(samochod.skrzyniaBiegow.getCena()));
        tfWagaSkrzyni.setText(String.valueOf(samochod.skrzyniaBiegow.getWaga()));
        tfBieg.setText(String.valueOf(samochod.skrzyniaBiegow.getAktualnyBieg()));

        tfNazwaSprzegla.setText(String.valueOf(samochod.skrzyniaBiegow.sprzeglo.getNazwa()));
        tfCenaSprzegla.setText(String.valueOf(samochod.skrzyniaBiegow.sprzeglo.getCena()));
        tfWagaSprzegla.setText(String.valueOf(samochod.skrzyniaBiegow.sprzeglo.getWaga()));
        tfStanSprzegla.setText(String.valueOf(samochod.skrzyniaBiegow.sprzeglo.getStanSpzregla()));

        ivCar.setTranslateX(samochod.pozycja.getX());
        ivCar.setTranslateY(samochod.pozycja.getY());
    }

    @FXML
    public void onBtnNacisnij(ActionEvent actionEvent) {
        samochod.skrzyniaBiegow.sprzeglo.wcisnij();
        refresh();
    }

    @FXML
    public void onBtnZwolnij(ActionEvent actionEvent) {
        samochod.skrzyniaBiegow.sprzeglo.zwolnij();
        refresh();
    }

    public void onBtnZwiekszBieg(ActionEvent actionEvent) {
        try {
            samochod.skrzyniaBiegow.zwiekszBieg();
        } catch (Exception e){
            pokazBlad(e.getMessage());
        }
        refresh();
    }

    public void onBtnZmniejszBieg(ActionEvent actionEvent) {
        try {
            samochod.skrzyniaBiegow.zmniejszBieg();
        } catch (Exception e){
            pokazBlad(e.getMessage());
        }
        refresh();
    }

    public void onDodajGazu(ActionEvent actionEvent) {
        samochod.silnik.zwiekszObroty();
        refresh();
    }

    public void onUjmijGazu(ActionEvent actionEvent) {
        samochod.silnik.zmnijeszObroty();
        refresh();
    }

    private void pokazBlad(String wiadomosc) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Błąd");
        alert.setHeaderText(null);
        alert.setContentText(wiadomosc);
        alert.showAndWait();
    }

}
