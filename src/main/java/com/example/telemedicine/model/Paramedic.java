package com.example.telemedicine.model;


    public class Paramedic extends User {

        private String certification;
        private String emergencyUnit;

        public Paramedic(String userId, String name, String email,
                         String password, String certification,
                         String emergencyUnit) {

            super(userId, name, email, password, "Paramedic");

            this.certification = certification;
            this.emergencyUnit = emergencyUnit;
        }

        public String getCertification() {
            return certification;
        }

        public String getEmergencyUnit() {
            return emergencyUnit;
        }

        public void setCertification(String certification) {
            this.certification = certification;
        }

        public void setEmergencyUnit(String emergencyUnit) {
            this.emergencyUnit = emergencyUnit;
        }

}
