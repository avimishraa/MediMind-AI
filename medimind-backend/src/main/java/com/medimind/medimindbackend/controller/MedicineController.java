package com.medimind.medimindbackend.controller;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.medimind.medimindbackend.model.Medicine;
import com.medimind.medimindbackend.service.MedicineService;

@RestController
@RequestMapping("/api/medicine")
public class MedicineController {

    private final MedicineService medicineService;

    public MedicineController(
            MedicineService medicineService) {
        this.medicineService = medicineService;
    }

    @PostMapping
    public Medicine addMedicine(
            @RequestBody Medicine medicine) {
        return medicineService.addMedicine(medicine);
    }

    @GetMapping("/{email}")
    public List<Medicine> getMedicines(
            @PathVariable String email) {
        return medicineService.getAllMedicines(email);
    }

    @DeleteMapping("/{id}")
    public String deleteMedicine(
            @PathVariable String id) {

        medicineService.deleteMedicine(id);

        return "Deleted";
    }

    @PutMapping("/{id}/take")
    public Medicine takeMedicine(
            @PathVariable String id) {
        return medicineService.markAsTaken(id);
    }
}