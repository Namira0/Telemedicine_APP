package com.example.telemedicine.model;

    public class Nutritionist extends User {

        private String specialization;
        private String licenseNumber;

        public Nutritionist(String userId, String name, String email,
                            String password, String specialization,
                            String licenseNumber) {

            super(userId, name, email, password, "Nutritionist");

            this.specialization = specialization;
            this.licenseNumber = licenseNumber;
        }

        public String getSpecialization() {
            return specialization;
        }

        public String getLicenseNumber() {
            return licenseNumber;
        }

        public void setSpecialization(String specialization) {
            this.specialization = specialization;
        }

        public void setLicenseNumber(String licenseNumber) {
            this.licenseNumber = licenseNumber;
        }

}
