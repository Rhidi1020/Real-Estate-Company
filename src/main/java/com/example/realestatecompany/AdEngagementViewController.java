package com.example.realestatecompany;

import com.example.realestatecompany.salesExecutive.Advertisement;
import com.example.realestatecompany.salesExecutive.FileManager;
import javafx.event.ActionEvent;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

import java.util.ArrayList;

/** Goal-7: Track and analyze customer engagement and responses to advertisements. */
public class AdEngagementViewController
{
    @javafx.fxml.FXML
    private TextField newViewsTextField;
    @javafx.fxml.FXML
    private TextField newClicksTextField;
    @javafx.fxml.FXML
    private ComboBox<String> platformFilterComboBox;
    @javafx.fxml.FXML
    private TextArea analysisTextArea;
    @javafx.fxml.FXML
    private TableView<Advertisement> engagementTableView;
    @javafx.fxml.FXML
    private TableColumn<Advertisement, String> adIdCol;
    @javafx.fxml.FXML
    private TableColumn<Advertisement, String> propertyIdCol;
    @javafx.fxml.FXML
    private TableColumn<Advertisement, String> adTitleCol;
    @javafx.fxml.FXML
    private TableColumn<Advertisement, String> platformCol;
    @javafx.fxml.FXML
    private TableColumn<Advertisement, Double> adBudgetCol;
    @javafx.fxml.FXML
    private TableColumn<Advertisement, Integer> viewsCountCol;
    @javafx.fxml.FXML
    private TableColumn<Advertisement, Integer> clicksCountCol;
    @javafx.fxml.FXML
    private TableColumn<Advertisement, String> adStatusCol;

    private ArrayList<Advertisement> adList;

    @javafx.fxml.FXML
    public void initialize() {
        adIdCol.setCellValueFactory(new PropertyValueFactory<>("adId"));
        propertyIdCol.setCellValueFactory(new PropertyValueFactory<>("propertyId"));
        adTitleCol.setCellValueFactory(new PropertyValueFactory<>("adTitle"));
        platformCol.setCellValueFactory(new PropertyValueFactory<>("platform"));
        adBudgetCol.setCellValueFactory(new PropertyValueFactory<>("adBudget"));
        viewsCountCol.setCellValueFactory(new PropertyValueFactory<>("viewsCount"));
        clicksCountCol.setCellValueFactory(new PropertyValueFactory<>("clicksCount"));
        adStatusCol.setCellValueFactory(new PropertyValueFactory<>("adStatus"));

        platformFilterComboBox.getItems().addAll("All", "Facebook", "Google Ads", "YouTube", "Company Website", "Newspaper", "Billboard");
        analysisTextArea.setEditable(false);

        adList = FileManager.loadList(FileManager.ADVERTISEMENTS_FILE);
        engagementTableView.getItems().setAll(adList);
    }

    @javafx.fxml.FXML
    public void handleRecordEngagementButton() {
        Advertisement selected = engagementTableView.getSelectionModel().getSelectedItem();
        if (selected == null) {
            ViewUtil.showWarning("No Selection", "Please select an advertisement from the table.");
            return;
        }
        if (!selected.getAdStatus().equals("Published")) {
            ViewUtil.showError("Ad Not Live", "Engagement can only be recorded for published advertisements.");
            return;
        }
        if (ViewUtil.isEmpty(newViewsTextField.getText()) || ViewUtil.isEmpty(newClicksTextField.getText())) {
            ViewUtil.showError("Missing Fields", "Please enter the new views and new clicks (use 0 if none).");
            return;
        }
        int views, clicks;
        try {
            views = Integer.parseInt(newViewsTextField.getText().trim());
            clicks = Integer.parseInt(newClicksTextField.getText().trim());
        } catch (NumberFormatException e) {
            ViewUtil.showError("Invalid Number", "Views and clicks must be whole numbers.");
            return;
        }
        if (views < 0 || clicks < 0) {
            ViewUtil.showError("Invalid Number", "Views and clicks cannot be negative.");
            return;
        }
        if (selected.getClicksCount() + clicks > selected.getViewsCount() + views) {
            ViewUtil.showError("Invalid Data", "Total clicks cannot be more than total views.");
            return;
        }
        selected.setViewsCount(selected.getViewsCount() + views);
        selected.setClicksCount(selected.getClicksCount() + clicks);
        FileManager.saveList(FileManager.ADVERTISEMENTS_FILE, adList);
        engagementTableView.refresh();
        newViewsTextField.clear();
        newClicksTextField.clear();
        ViewUtil.showInfo("Engagement Recorded", "Ad " + selected.getAdId() + " now has " + selected.getViewsCount()
                + " views and " + selected.getClicksCount() + " clicks.");
    }

    @javafx.fxml.FXML
    public void handleFilterButton() {
        String platform = platformFilterComboBox.getValue();
        if (platform == null) {
            ViewUtil.showWarning("No Platform", "Please choose a platform to filter by.");
            return;
        }
        engagementTableView.getItems().setAll(filterByPlatform(platform));
    }

    @javafx.fxml.FXML
    public void handleAnalyzeButton() {
        String platform = platformFilterComboBox.getValue() == null ? "All" : platformFilterComboBox.getValue();
        ArrayList<Advertisement> ads = filterByPlatform(platform);
        if (ads.isEmpty()) {
            ViewUtil.showWarning("No Data", "There are no advertisements to analyze.");
            return;
        }
        int totalViews = 0, totalClicks = 0;
        double totalBudget = 0;
        Advertisement best = null;
        double bestCtr = -1;
        StringBuilder perAd = new StringBuilder();
        for (Advertisement ad : ads) {
            totalViews += ad.getViewsCount();
            totalClicks += ad.getClicksCount();
            totalBudget += ad.getAdBudget();
            double ctr = ad.getViewsCount() == 0 ? 0 : (ad.getClicksCount() * 100.0 / ad.getViewsCount());
            perAd.append(String.format("  %-8s %-14s CTR: %6.2f%%  Cost/Click: %s%n", ad.getAdId(), ad.getPlatform(), ctr,
                    ad.getClicksCount() == 0 ? "N/A" : String.format("%.2f BDT", ad.getAdBudget() / ad.getClicksCount())));
            if (ctr > bestCtr) {
                bestCtr = ctr;
                best = ad;
            }
        }
        double overallCtr = totalViews == 0 ? 0 : totalClicks * 100.0 / totalViews;
        String report = "AD ENGAGEMENT ANALYSIS (" + platform + ")\n"
                + "Ads analysed: " + ads.size() + "\n"
                + "Total views: " + totalViews + "   Total clicks: " + totalClicks + "\n"
                + String.format("Overall click-through rate: %.2f%%%n", overallCtr)
                + String.format("Total ad spend: %.2f BDT%n", totalBudget)
                + "Best performing ad: " + best.getAdId() + " - " + best.getAdTitle() + String.format(" (%.2f%% CTR)%n", bestCtr)
                + "Per-ad breakdown:\n" + perAd;
        analysisTextArea.setText(report);
    }

    @javafx.fxml.FXML
    public void handleShowAllButton() {
        platformFilterComboBox.setValue(null);
        engagementTableView.getItems().setAll(adList);
        analysisTextArea.clear();
    }

    @javafx.fxml.FXML
    public void handleBackButton(ActionEvent event) {
        ViewUtil.switchScene(event, "sales-executive-view.fxml", "Sales Executive Dashboard");
    }

    private ArrayList<Advertisement> filterByPlatform(String platform) {
        ArrayList<Advertisement> result = new ArrayList<>();
        for (Advertisement ad : adList) {
            if (platform.equals("All") || ad.getPlatform().equals(platform)) result.add(ad);
        }
        return result;
    }
}
