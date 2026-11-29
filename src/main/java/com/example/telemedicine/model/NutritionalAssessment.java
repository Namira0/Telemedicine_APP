package com.example.telemedicine.model;

import java.time.LocalDate;

    public class NutritionalAssessment {

        private String assessmentId;
        private String patientId;
        private String nutritionistId;
        private double weight;
        private double height;
        private double bmi;
        private String nutritionalStatus;
        private String recommendations;
        private LocalDate assessmentDate;

        public NutritionalAssessment(String assessmentId, String patientId,
                                     String nutritionistId, double weight,
                                     double height, String recommendations) {

            this.assessmentId = assessmentId;
            this.patientId = patientId;
            this.nutritionistId = nutritionistId;
            this.weight = weight;
            this.height = height;
            this.recommendations = recommendations;
            this.assessmentDate = LocalDate.now();

            calculateBMI();
        }

        public void calculateBMI() {

            if (height <= 0 || weight <= 0) {
                throw new IllegalArgumentException(
                        "Weight and height must be greater than zero."
                );
            }

            double heightInMeters = height / 100.0;
            bmi = weight / (heightInMeters * heightInMeters);

            determineNutritionalStatus();
        }

        private void determineNutritionalStatus() {

            if (bmi < 18.5) {
                nutritionalStatus = "Underweight";
            } else if (bmi < 25) {
                nutritionalStatus = "Normal";
            } else if (bmi < 30) {
                nutritionalStatus = "Overweight";
            } else {
                nutritionalStatus = "Obese";
            }
        }

        public String getAssessmentId() {
            return assessmentId;
        }

        public String getPatientId() {
            return patientId;
        }

        public String getNutritionistId() {
            return nutritionistId;
        }

        public double getWeight() {
            return weight;
        }

        public double getHeight() {
            return height;
        }

        public double getBmi() {
            return bmi;
        }

        public String getNutritionalStatus() {
            return nutritionalStatus;
        }

        public String getRecommendations() {
            return recommendations;
        }

        public LocalDate getAssessmentDate() {
            return assessmentDate;
        }

        public void setRecommendations(String recommendations) {
            this.recommendations = recommendations;
        }

}
