package org.server.resumenlpmatcher.controllers;

import javafx.fxml.FXML;
import javafx.scene.chart.*;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.stage.FileChooser;
import org.server.resumenlpmatcher.helpers.JobDescription;
import org.server.resumenlpmatcher.helpers.PdfExtractor;
import org.server.resumenlpmatcher.nlp.CosineSimilarity;
import org.server.resumenlpmatcher.nlp.TFIDFCalculator;

import java.io.File;
import java.util.*;
import java.util.stream.Collectors;

public class ResumeController {
    @FXML private TextField jobTitleField;
    @FXML private TextArea jobDescField;
    @FXML private ListView<String> jobListView;

    @FXML private Label selectedFileLabel;
    @FXML private VBox resultSection;

    @FXML private BarChart<String, Number> matchChart;
    @FXML private Label bestMatchLabel;

    private String resumeText = "";
    private final List<JobDescription> jobList = new ArrayList<>();

    @FXML
    public void initialize() {
        matchChart.setAnimated(false);
    }

    @FXML
    private void onAddJob() {

        String title = jobTitleField.getText().trim();
        String desc = jobDescField.getText().trim();

        if (title.isEmpty() || desc.isEmpty()) {
            bestMatchLabel.setText("⚠️ Enter job title and description.");
            return;
        }

        jobList.add(new JobDescription(title, desc));
        jobListView.getItems().add(title);

        jobTitleField.clear();
        jobDescField.clear();
    }

    @FXML
    private void onUploadResume() {

        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Select Resume PDF");
        fileChooser.getExtensionFilters().add(
                new FileChooser.ExtensionFilter("PDF Files", "*.pdf")
        );

        File file = fileChooser.showOpenDialog(null);

        if (file != null) {
            selectedFileLabel.setText("Selected: " + file.getName());
            resumeText = PdfExtractor.extractText(file.getAbsolutePath());

            if (resumeText.isBlank()) {
                selectedFileLabel.setText("❌ Failed to read PDF.");
            } else {
                selectedFileLabel.setText("✅ PDF Loaded: " + file.getName());
            }

        } else {
            selectedFileLabel.setText("No file selected.");
        }
    }

    @FXML
    private void onProceed() {

        if (resumeText.isEmpty()) {
            bestMatchLabel.setText("⚠️ Please upload a resume first.");
            return;
        }

        if (jobList.size() < 1) {
            bestMatchLabel.setText("⚠️ Add at least one job description.");
            return;
        }

        generateMatchingGraph();

        resultSection.setVisible(true);
        resultSection.setManaged(true);
    }

    private void generateMatchingGraph() {
        List<String> documents = new ArrayList<>();
        documents.add(resumeText);

        for (JobDescription job : jobList) {
            documents.add(job.getDescription());
        }

        Map<String, Map<String, Double>> tfidf = TFIDFCalculator.computeTFIDF(documents);

        Map<String, Double> resumeVector = tfidf.get(resumeText);

        XYChart.Series<String, Number> series = new XYChart.Series<>();

        double bestScore = -1;
        String bestTitle = "";

        for (int i = 0; i < jobList.size(); i++) {

            JobDescription job = jobList.get(i);
            double similarity = CosineSimilarity.calculate(resumeVector, tfidf.get(job.getDescription())) * 100;

            series.getData().add(new XYChart.Data<>(job.getTitle(), similarity));

            if (similarity > bestScore) {
                bestScore = similarity;
                bestTitle = job.getTitle();
            }
        }

        matchChart.getData().clear();
        matchChart.getData().add(series);

        bestMatchLabel.setText("Best Match: " + bestTitle + " (" + String.format("%.2f", bestScore) + "%)");
    }

}
