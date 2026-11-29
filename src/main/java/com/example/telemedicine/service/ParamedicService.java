package com.example.telemedicine.service;
import com.example.telemedicine.model.VitalSigns;
import com.example.telemedicine.model.EmergencyCareRecord;

import java.util.ArrayList;
import java.util.List;

    public class ParamedicService {

        private List<VitalSigns> vitalSignsRecords;
        private List<EmergencyCareRecord> emergencyRecords;

        public ParamedicService() {
            vitalSignsRecords = new ArrayList<>();
            emergencyRecords = new ArrayList<>();
        }

        // Record patient vital signs
        public VitalSigns recordVitalSigns(
                String recordId,
                String patientId,
                String paramedicId,
                double temperature,
                int heartRate,
                int systolicPressure,
                int diastolicPressure,
                double oxygenLevel) {

            VitalSigns record = new VitalSigns(
                    recordId,
                    patientId,
                    paramedicId,
                    temperature,
                    heartRate,
                    systolicPressure,
                    diastolicPressure,
                    oxygenLevel
            );

            vitalSignsRecords.add(record);

            return record;
        }

        // Provide emergency care
        public EmergencyCareRecord provideEmergencyCare(
                EmergencyCareRecord record) {

            emergencyRecords.add(record);

            return record;
        }

        // Retrieve vital signs records
        public List<VitalSigns> getVitalSignsRecords() {
            return vitalSignsRecords;
        }

        // Retrieve emergency care records
        public List<EmergencyCareRecord> getEmergencyRecords() {
            return emergencyRecords;
        }

    }

}
