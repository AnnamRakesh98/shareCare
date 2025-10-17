package com.sharecare.services;

import java.util.Base64;
import java.util.List;
import java.util.stream.Collectors;

import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import com.sharecare.dto.DashboardServicesTitlesDTO;
import com.sharecare.dto.ResponseDTOforAll;
import com.sharecare.entity.DashboardServicesTitles;
import com.sharecare.repository.DashboardServicesTitlesRepository;

@Service
public class DashboardServicesTitlesServiceImpl implements DashboardServicesTitlesService {
	@Autowired
	DashboardServicesTitlesRepository dashboardServicesTitlesRepository;

//----------------------Method For post service tite names------------------------------------------------------------------------
	@Override
	public ResponseDTOforAll saveItem(DashboardServicesTitlesDTO titlesDTO) {
		try {
			// Validate input data
			if (titlesDTO.getTitle() == null || titlesDTO.getTitle().isEmpty() || titlesDTO.getImage() == null
					|| titlesDTO.getImage().isEmpty()) {
				return new ResponseDTOforAll(false, null, "Invalid data: Title and Image are required",
						HttpStatus.BAD_REQUEST.value());
			}

			// Decode Base64 image
			byte[] decodedImage = Base64.getDecoder().decode(titlesDTO.getImage());
			if (decodedImage.length == 0) {
				return new ResponseDTOforAll(false, null, "Invalid image data", HttpStatus.BAD_REQUEST.value());
			}

			// Create entity and save
			DashboardServicesTitles dashboardServicesTitles = new DashboardServicesTitles();
			
//			dashboardServicesTitles.setObjId(new ObjectId(titlesDTO.getId()));
			dashboardServicesTitles.setTitle(titlesDTO.getTitle());
			dashboardServicesTitles.setImage(decodedImage); // Now correctly storing the byte array

			dashboardServicesTitles = dashboardServicesTitlesRepository.save(dashboardServicesTitles);
			 titlesDTO.setId(dashboardServicesTitles.getObjId().toString());  

			// Convert stored image back to Base64 for response
			titlesDTO.setImage(Base64.getEncoder().encodeToString(dashboardServicesTitles.getImage()));

			return new ResponseDTOforAll(true, titlesDTO, "Data uploaded successfully", HttpStatus.OK.value());
		} catch (IllegalArgumentException e) {
			return new ResponseDTOforAll(false, null, "Invalid Base64 image format", HttpStatus.BAD_REQUEST.value());
		} catch (Exception e) {
			return new ResponseDTOforAll(false, null,
					"An error occurred while adding module details: " + e.getMessage(),
					HttpStatus.INTERNAL_SERVER_ERROR.value());
		}
	}

	// ----------------------Method getById service tite
	// names------------------------------------------------------------------------
	@Override
	public ResponseDTOforAll getItemById(ObjectId id) {
		try {
			DashboardServicesTitles dashboardServicesTitles = dashboardServicesTitlesRepository.findById(id)
					.orElse(null);
			if (dashboardServicesTitles != null) {
				DashboardServicesTitlesDTO titlesDTO = new DashboardServicesTitlesDTO();
				titlesDTO.setId(dashboardServicesTitles.getObjId().toString());
				titlesDTO.setTitle(dashboardServicesTitles.getTitle());
				titlesDTO.setImage(Base64.getEncoder().encodeToString(dashboardServicesTitles.getImage()));
				return new ResponseDTOforAll(true, titlesDTO, "Data retrieved successfully", HttpStatus.OK.value());
			} else {
				return new ResponseDTOforAll(false, null, "Data not found", HttpStatus.NOT_FOUND.value());
			}
		} catch (Exception e) {
			return new ResponseDTOforAll(false, null,
					"An error occurred while getting module details by id: " + e.getMessage(),
					HttpStatus.INTERNAL_SERVER_ERROR.value());
		}
	}

	@Override
	public ResponseDTOforAll getAllItems() {
		try {
			List<DashboardServicesTitlesDTO> allData = dashboardServicesTitlesRepository.findAll().stream()
					.map(dashboardServicesTitles -> {
						DashboardServicesTitlesDTO titlesDTO = new DashboardServicesTitlesDTO();
						titlesDTO.setId(dashboardServicesTitles.getObjId().toString());
						titlesDTO.setTitle(dashboardServicesTitles.getTitle());
						titlesDTO.setImage(Base64.getEncoder().encodeToString(dashboardServicesTitles.getImage()));
						return titlesDTO;
					}).collect(Collectors.toList());

			if (!allData.isEmpty()) {
				return new ResponseDTOforAll(true, allData, "Data retrieved successfully", HttpStatus.OK.value());
			} else {
				return new ResponseDTOforAll(false, null, "Data not found", HttpStatus.NOT_FOUND.value());
			}
		} catch (Exception e) {
			return new ResponseDTOforAll(false, null,
					"An error occurred while getting all module details: " + e.getMessage(),
					HttpStatus.INTERNAL_SERVER_ERROR.value());
		}
	}

	@Override
	public ResponseDTOforAll deleteItem(ObjectId id) {
		try {
			if (dashboardServicesTitlesRepository.existsById(id)) {
				dashboardServicesTitlesRepository.deleteById(id);
				return new ResponseDTOforAll(true, null, "Deleted Successfully", HttpStatus.OK.value());
			} else {
				return new ResponseDTOforAll(false, null, "Data not found", HttpStatus.NOT_FOUND.value());
			}
		} catch (Exception e) {
			return new ResponseDTOforAll(false, null,
					"An error occurred while deleting module details: " + e.getMessage(),
					HttpStatus.INTERNAL_SERVER_ERROR.value());
		}
	}

	@Override
	public ResponseDTOforAll updateItem(ObjectId objId, DashboardServicesTitlesDTO dashboardServicesTitlesDTO) {
	    try {
	        // Fetch the existing record from the database
	        DashboardServicesTitles existingItem = dashboardServicesTitlesRepository.findById(objId)
	                .orElse(null);

	        if (existingItem == null) {
	            return new ResponseDTOforAll(false, null, "Data not found", HttpStatus.NOT_FOUND.value());
	        }

	        // Update the fields
	        if (dashboardServicesTitlesDTO.getTitle() != null && !dashboardServicesTitlesDTO.getTitle().isEmpty()) {
	            existingItem.setTitle(dashboardServicesTitlesDTO.getTitle());
	        }

	        if (dashboardServicesTitlesDTO.getImage() != null && !dashboardServicesTitlesDTO.getImage().isEmpty()) {
	            // Decode the new Base64 image
	            byte[] decodedImage = Base64.getDecoder().decode(dashboardServicesTitlesDTO.getImage());
	            if (decodedImage.length == 0) {
	                return new ResponseDTOforAll(false, null, "Invalid image data", HttpStatus.BAD_REQUEST.value());
	            }
	            existingItem.setImage(decodedImage);
	        }

	        // Save the updated record
	        existingItem = dashboardServicesTitlesRepository.save(existingItem);

	        // Prepare the updated DTO for response
	        DashboardServicesTitlesDTO updatedDTO = new DashboardServicesTitlesDTO();
	        updatedDTO.setId(existingItem.getObjId().toString());
	        updatedDTO.setTitle(existingItem.getTitle());
	        updatedDTO.setImage(Base64.getEncoder().encodeToString(existingItem.getImage()));

	        return new ResponseDTOforAll(true, updatedDTO, "Data updated successfully", HttpStatus.OK.value());
	    } catch (IllegalArgumentException e) {
	        return new ResponseDTOforAll(false, null, "Invalid Base64 image format", HttpStatus.BAD_REQUEST.value());
	    } catch (Exception e) {
	        return new ResponseDTOforAll(false, null,
	                "An error occurred while updating module details: " + e.getMessage(),
	                HttpStatus.INTERNAL_SERVER_ERROR.value());
	    }
	}

}