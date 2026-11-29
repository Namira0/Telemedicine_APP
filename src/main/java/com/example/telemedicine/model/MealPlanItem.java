package com.example.telemedicine.model;

    public class MealPlanItem {

        private String mealName;
        private String mealType;
        private String description;
        private int calories;

        public MealPlanItem(String mealName, String mealType,
                            String description, int calories) {

            this.mealName = mealName;
            this.mealType = mealType;
            this.description = description;
            this.calories = calories;
        }

        public String getMealName() {
            return mealName;
        }

        public String getMealType() {
            return mealType;
        }

        public String getDescription() {
            return description;
        }

        public int getCalories() {
            return calories;
        }

        public void setMealName(String mealName) {
            this.mealName = mealName;
        }

        public void setMealType(String mealType) {
            this.mealType = mealType;
        }

        public void setDescription(String description) {
            this.description = description;
        }

        public void setCalories(int calories) {
            this.calories = calories;
        }

}
