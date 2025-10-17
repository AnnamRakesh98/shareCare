package com.sharecare.repository;

import java.util.Optional;

import org.bson.types.ObjectId;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import com.sharecare.entity.Medicine;

@Repository
public interface MedicineRepository extends MongoRepository<Medicine, ObjectId> {
 Optional<Medicine> findByMedicineNameAndManufacturerName(String medicineName, String manufacturerName);

}
