package com.example.telemedicine.model;

import java.time.LocalDateTime;

    public class VitalSigns {

        private String recordId;
        private String patientId;
        private String paramedicId;
        private double temperature;
        private int heartRate;
        private int systolicPressure;
        private int diastolicPressure;
        private double oxygenLevel;
        private LocalDateTime recordedAt;

        public VitalSigns(String recordId, String patientId,
                          String paramedicId, double temperature,
                          int heartRate, int systolicPressure,
                          int diastolicPressure, double oxygenLevel) {

            this.recordId = recordId;
            this.patientId = patientId;
            this.paramedicId = paramedicId;
            this.temperature = temperature;
            this.heartRate = heartRate;
            this.systolicPressure = systolicPressure;
            this.diastolicPressure = diastolicPressure;
            this.oxygenLevel = oxygenLevel;
            this.recordedAt = LocalDateTime.now();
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

        public double getTemperature() {
            return temperature;
        }

        public int getHeartRate() {
            return heartRate;
        }

        public int getSystolicPressure() {
            return systolicPressure;
        }

        public int getDiastolicPressure() {
            return diastolicPressure;
        }

        public double getOxygenLevel() {
            return oxygenLevel;
        }

        public LocalDateTime getRecordedAt() {
            return recordedAt;
        }
    }

}
