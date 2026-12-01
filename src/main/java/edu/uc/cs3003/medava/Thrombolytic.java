package edu.uc.cs3003.medava;

public class Thrombolytic extends Medicine {
    public Thrombolytic() {
        super("Thrombolytic");
    }

    @Override
    public double minimumTemperature() {
        return 39.2;
    }

    @Override
    public double maximumTemperature() {
        return 41.0;
    }

    @Override
    public MedicineSchedule getSchedule() {
        return MedicineSchedule.Uncontrolled;
    }
}