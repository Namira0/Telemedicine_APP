package com.example.telemedicine.service;

import com.example.telemedicine.model.NutritionalAssessment;
import com.example.telemedicine.model.DietPlan;
import com.example.telemedicine.model.MealPlanItem;

import java.util.ArrayList;
import java.util.List;

    public class NutritionistService {

        private List<NutritionalAssessment> assessments;
        private List<DietPlan> dietPlans;

        public NutritionistService() {
            assessments = new ArrayList<>();
            dietPlans = new ArrayList<>();
        }

        // Assess patient nutritional status
        public NutritionalAssessment assessPatient(
                String assessmentId,
                String patientId,
                String nutritionistId,
                double weight,
                double height,
                String recommendations) {

            NutritionalAssessment assessment =
                    new NutritionalAssessment(
                            assessmentId,
                            patientId,
                            nutritionistId,
                            weight,
                            height,
                            recommendations
                    );

            assessments.add(assessment);

            return assessment;
        }

        // Create a new diet plan
        public DietPlan createDietPlan(DietPlan dietPlan) {

            dietPlans.add(dietPlan);

            return dietPlan;
        }

        // Add a meal to an existing diet plan
        public void addMealToDietPlan(
                String dietPlanId,
                MealPlanItem meal) {

            for (DietPlan plan : dietPlans) {

                if (plan.getDietPlanId().equals(dietPlanId)) {
                    plan.addMeal(meal);
                    return;
                }
            }

            throw new IllegalArgumentException("Diet plan not found.");
        }

        // Retrieve all assessments
        public List<NutritionalAssessment> getAssessments() {
            return assessments;
        }

        // Retrieve all diet plans
        public List<DietPlan> getDietPlans() {
            return dietPlans;
        }

}
