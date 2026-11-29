package com.example.telemedicine.model;

import java.time.LocalDateTime;

    public class EmergencyCareRecord {

        private String recordId;
        private String patientId;
        private String paramedicId;
        private String emergencyType;
        private String symptoms;
        private String treatmentProvided;
        private String medicationGiven;
        private String patientCondition;
        private String followUpInstructions;
        private LocalDateTime treatmentDate;

        public EmergencyCareRecord(String recordId, String patientId,
                                   String paramedicId, String emergencyType,
                                   String symptoms, String treatmentProvided,
                                   String medicationGiven, String patientCondition,
                                   String followUpInstructions) {

            this.recordId = recordId;
            this.patientId = patientId;
            this.paramedicId = paramedicId;
            this.emergencyType = emergencyType;
            this.symptoms = symptoms;
            this.treatmentProvided = treatmentProvided;
            this.medicationGiven = medicationGiven;
            this.patientCondition = patientCondition;
            this.followUpInstructions = followUpInstructions;
            this.treatmentDate = LocalDateTime.now();
        }

        public String getRecordId() {
            return recordId;
        }

        public String getPatientId() {
            return patientId;
        }

        public String getParamedicId() {
            return paramedicId;
        }

        public String getEmergencyType() {
            return emergencyType;
        }

        public String getSymptoms() {
            return symptoms;
        }

        public String getTreatmentProvided() {
            return treatmentProvided;
        }

        public String getMedicationGiven() {
            return medicationGiven;
        }

        public String getPatientCondition() {
            return patientCondition;
        }

        public String getFollowUpInstructions() {
            return followUpInstructions;
        }

        public LocalDateTime getTreatmentDate() {
            return treatmentDate;
        }

        public void setTreatmentProvided(String treatmentProvided) {
            this.treatmentProvided = treatmentProvided;
        }

        public void setPatientCondition(String patientCondition) {
            this.patientCondition = patientCondition;
        }

        public void setFollowUpInstructions(String followUpInstructions) {
            this.followUpInstructions = followUpInstructions;
        }

}
