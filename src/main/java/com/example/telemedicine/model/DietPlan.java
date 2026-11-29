package com.example.telemedicine.model;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

    public class DietPlan {

        private String dietPlanId;
        private String patientId;
        private String nutritionistId;
        private String planName;
        private String description;
        private LocalDate startDate;
        private LocalDate endDate;
        private List<MealPlanItem> meals;

        public DietPlan(String dietPlanId, String patientId,
                        String nutritionistId, String planName,
                        String description, LocalDate startDate,
                        LocalDate endDate) {

            this.dietPlanId = dietPlanId;
            this.patientId = patientId;
            this.nutritionistId = nutritionistId;
            this.planName = planName;
            this.description = description;
            this.startDate = startDate;
            this.endDate = endDate;
            this.meals = new ArrayList<>();
        }

        public void addMeal(MealPlanItem meal) {
            meals.add(meal);
        }

        public void removeMeal(MealPlanItem meal) {
            meals.remove(meal);
        }

        public String getDietPlanId() {
            return dietPlanId;
        }

        public String getPatientId() {
            return patientId;
        }

        public String getNutritionistId() {
            return nutritionistId;
        }

        public String getPlanName() {
            return planName;
        }

        public String getDescription() {
            return description;
        }

        public LocalDate getStartDate() {
            return startDate;
        }

        public LocalDate getEndDate() {
            return endDate;
        }

        public List<MealPlanItem> getMeals() {
            return meals;
        }

        public void setPlanName(String planName) {
            this.planName = planName;
        }

        public void setDescription(String description) {
            this.description = description;
        }

        public void setStartDate(LocalDate startDate) {
            this.startDate = startDate;
        }

        public void setEndDate(LocalDate endDate) {
            this.endDate = endDate;
        }

}
