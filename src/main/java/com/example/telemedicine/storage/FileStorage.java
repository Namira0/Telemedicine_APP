package com.example.telemedicine.storage;

import com.example.telemedicine.model.*;

import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.file.*;
import java.util.List;
import java.util.stream.Collectors;

    public class FileStorage {

        private static final String DATA_FOLDER = "data";

        public FileStorage() {
            try {
                Files.createDirectories(Paths.get(DATA_FOLDER));
            } catch (IOException e) {
                throw new RuntimeException("Could not create data folder.", e);
            }
        }

        // General method for saving records
        private void saveRecord(String fileName, String header,
                                String record) {

            Path filePath = Paths.get(DATA_FOLDER, fileName);

            try {
                boolean writeHeader =
                        !Files.exists(filePath) ||
                                Files.size(filePath) == 0;

                try (BufferedWriter writer = Files.newBufferedWriter(
                        filePath,
                        StandardOpenOption.CREATE,
                        StandardOpenOption.APPEND)) {

                    if (writeHeader) {
                        writer.write(header);
                        writer.newLine();
                    }

                    writer.write(record);
                    writer.newLine();
                }

            } catch (IOException e) {
                throw new RuntimeException(
                        "Error saving data to " + fileName, e
                );
            }
        }

        // CSV formatting helper
        private String csv(String... values) {

            return java.util.Arrays.stream(values)
                    .map(value -> "\"" +
                            (value == null ? "" :
                                    value.replace("\"", "\"\"")) +
                            "\"")
                    .collect(Collectors.joining(","));
        }

        // Save nutritional assessment
        public void saveAssessment(NutritionalAssessment assessment) {

            String record = csv(
                    assessment.getAssessmentId(),
                    assessment.getPatientId(),
                    assessment.getNutritionistId(),
                    String.valueOf(assessment.getWeight()),
                    String.valueOf(assessment.getHeight()),
                    String.valueOf(assessment.getBmi()),
                    assessment.getNutritionalStatus(),
                    assessment.getRecommendations(),
                    assessment.getAssessmentDate().toString()
            );

            saveRecord(
                    "nutritional_assessments.csv",
                    "AssessmentID,PatientID,NutritionistID,Weight,Height,BMI,Status,Recommendations,Date",
                    record
            );
        }

        // Save diet plan
        public void saveDietPlan(DietPlan plan) {

            String meals = plan.getMeals().stream()
                    .map(meal -> meal.getMealType() + ": " +
                            meal.getMealName() + " (" +
                            meal.getCalories() + " calories)")
                    .collect(Collectors.joining("; "));

            String record = csv(
                    plan.getDietPlanId(),
                    plan.getPatientId(),
                    plan.getNutritionistId(),
                    plan.getPlanName(),
                    plan.getDescription(),
                    plan.getStartDate().toString(),
                    plan.getEndDate().toString(),
                    meals
            );

            saveRecord(
                    "diet_plans.csv",
                    "DietPlanID,PatientID,NutritionistID,PlanName,Description,StartDate,EndDate,Meals",
                    record
            );
        }

        // Save patient vital signs
        public void saveVitalSigns(VitalSigns vitalSigns) {

            String record = csv(
                    vitalSigns.getRecordId(),
                    vitalSigns.getPatientId(),
                    vitalSigns.getParamedicId(),
                    String.valueOf(vitalSigns.getTemperature()),
                    String.valueOf(vitalSigns.getHeartRate()),
                    String.valueOf(vitalSigns.getSystolicPressure()),
                    String.valueOf(vitalSigns.getDiastolicPressure()),
                    String.valueOf(vitalSigns.getOxygenLevel()),
                    vitalSigns.getRecordedAt().toString()
            );

            saveRecord(
                    "vital_signs.csv",
                    "RecordID,PatientID,ParamedicID,Temperature,HeartRate,SystolicPressure,DiastolicPressure,OxygenLevel,RecordedAt",
                    record
            );
        }

        // Save emergency care record
        public void saveEmergencyCareRecord(EmergencyCareRecord emergency) {

            String record = csv(
                    emergency.getRecordId(),
                    emergency.getPatientId(),
                    emergency.getParamedicId(),
                    emergency.getEmergencyType(),
                    emergency.getSymptoms(),
                    emergency.getTreatmentProvided(),
                    emergency.getMedicationGiven(),
                    emergency.getPatientCondition(),
                    emergency.getFollowUpInstructions(),
                    emergency.getTreatmentDate().toString()
            );

            saveRecord(
                    "emergency_care_records.csv",
                    "RecordID,PatientID,ParamedicID,EmergencyType,Symptoms,Treatment,Medication,Condition,FollowUpInstructions,TreatmentDate",
                    record
            );
        }

}
