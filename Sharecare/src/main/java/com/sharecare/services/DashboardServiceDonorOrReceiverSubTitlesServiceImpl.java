package com.sharecare.services;

import java.util.Base64;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import com.sharecare.dto.DashboardServiceDonorOrReceiverSubTitlesDTO;
import com.sharecare.dto.ResponseDTOforAll;
import com.sharecare.entity.DashboardServiceDonorOrReceiverSubTitles;
import com.sharecare.repository.DashboardServiceDonorOrReceiverSubTitlesRepository;

@Service
public class DashboardServiceDonorOrReceiverSubTitlesServiceImpl
		implements DashboardServiceDonorOrReceiverSubTitlesService {

	@Autowired
//	private DashboardServiceDonorOrReceiverSubTitlesRepository repository;
	 private  DashboardServiceDonorOrReceiverSubTitlesRepository repository;
	    public DashboardServiceDonorOrReceiverSubTitlesServiceImpl(DashboardServiceDonorOrReceiverSubTitlesRepository repository) {
	        this.repository = repository;
	    }
	@Override
	public List<DashboardServiceDonorOrReceiverSubTitlesDTO> getDonorOrReceiverSubtitlesByDonorId(String donorOrReceiverId) {
		List<DashboardServiceDonorOrReceiverSubTitles> subtitles = repository.findByDonorOrReceiverId(donorOrReceiverId);
		return subtitles.stream().map(sub -> {
			DashboardServiceDonorOrReceiverSubTitlesDTO dto = new DashboardServiceDonorOrReceiverSubTitlesDTO();
			dto.setId(sub.getObjId().toString());
			dto.setSubtitle(sub.getSubtitle());
			dto.setImage(Base64.getEncoder().encodeToString(sub.getImage()));
			dto.setDonorOrReceiverId(sub.getDonorOrReceiverId());
			return dto;
		}).collect(Collectors.toList());
	}

	@Override
	public ResponseDTOforAll saveDonorOrReceiverSubtitle(DashboardServiceDonorOrReceiverSubTitlesDTO dto) {
		try {
			if (dto.getSubtitle() == null || dto.getSubtitle().isEmpty() || dto.getImage() == null
					|| dto.getImage().isEmpty()) {
				return new ResponseDTOforAll(false, null, "Invalid data: Subtitle and Image are required",
						HttpStatus.BAD_REQUEST.value());
			}

			byte[] decodedImage = Base64.getDecoder().decode(dto.getImage());
			if (decodedImage.length == 0) {
				return new ResponseDTOforAll(false, null, "Invalid image data", HttpStatus.BAD_REQUEST.value());
			}

			DashboardServiceDonorOrReceiverSubTitles donorSubtitle = new DashboardServiceDonorOrReceiverSubTitles();
			donorSubtitle.setSubtitle(dto.getSubtitle());
			donorSubtitle.setImage(decodedImage);
			donorSubtitle.setDonorOrReceiverId(dto.getDonorOrReceiverId());

			donorSubtitle = repository.save(donorSubtitle);

			dto.setId(donorSubtitle.getObjId().toString());
			dto.setImage(Base64.getEncoder().encodeToString(donorSubtitle.getImage()));

			return new ResponseDTOforAll(true, dto, "Donor Subtitle saved successfully", HttpStatus.OK.value());
		} catch (Exception e) {
			return new ResponseDTOforAll(false, null, "Error saving donor subtitle: " + e.getMessage(),
					HttpStatus.INTERNAL_SERVER_ERROR.value());
		}
	}

	@Override
	public ResponseDTOforAll getDonorOrReceiverSubtitleById(ObjectId id) {
		try {
			DashboardServiceDonorOrReceiverSubTitles subtitle = repository.findById(id).orElse(null);
			if (subtitle != null) {
				DashboardServiceDonorOrReceiverSubTitlesDTO dto = new DashboardServiceDonorOrReceiverSubTitlesDTO();
				dto.setId(subtitle.getObjId().toString());
				dto.setSubtitle(subtitle.getSubtitle());
				dto.setImage(Base64.getEncoder().encodeToString(subtitle.getImage()));
				dto.setDonorOrReceiverId(subtitle.getDonorOrReceiverId());
				return new ResponseDTOforAll(true, dto, "Donor Subtitle retrieved successfully", HttpStatus.OK.value());
			} else {
				return new ResponseDTOforAll(false, null, "Donor Subtitle not found", HttpStatus.NOT_FOUND.value());
			}
		} catch (Exception e) {
			return new ResponseDTOforAll(false, null, "Error retrieving donor subtitle: " + e.getMessage(),
					HttpStatus.INTERNAL_SERVER_ERROR.value());
		}
	}

	@Override
	public ResponseDTOforAll getAllDonorAndReceiverSubtitles() {
		try {
			List<DashboardServiceDonorOrReceiverSubTitlesDTO> allData = repository.findAll().stream().map(sub -> {
				DashboardServiceDonorOrReceiverSubTitlesDTO dto = new DashboardServiceDonorOrReceiverSubTitlesDTO();
				dto.setId(sub.getObjId().toString());
				dto.setSubtitle(sub.getSubtitle());
				dto.setImage(Base64.getEncoder().encodeToString(sub.getImage()));
				dto.setDonorOrReceiverId(sub.getDonorOrReceiverId().toString());
				return dto;
			}).collect(Collectors.toList());

			if (!allData.isEmpty()) {
				return new ResponseDTOforAll(true, allData, "All Donor Subtitles retrieved successfully",
						HttpStatus.OK.value());
			} else {
				return new ResponseDTOforAll(false, null, "No Donor Subtitles found", HttpStatus.NOT_FOUND.value());
			}
		} catch (Exception e) {
			return new ResponseDTOforAll(false, null, "Error retrieving all donor subtitles: " + e.getMessage(),
					HttpStatus.INTERNAL_SERVER_ERROR.value());
		}
	}

	@Override
	public ResponseDTOforAll deleteDonorOrReceiverSubtitle(ObjectId id) {
		try {
			if (repository.existsById(id)) {
				repository.deleteById(id);
				return new ResponseDTOforAll(true, null, "Donor Subtitle deleted successfully", HttpStatus.OK.value());
			} else {
				return new ResponseDTOforAll(false, null, "Donor Subtitle not found", HttpStatus.NOT_FOUND.value());
			}
		} catch (Exception e) {
			return new ResponseDTOforAll(false, null, "Error deleting donor subtitle: " + e.getMessage(),
					HttpStatus.INTERNAL_SERVER_ERROR.value());
		}
	}

	@Override
	public ResponseDTOforAll updateDonorOrReceiverSubtitle(ObjectId id,
			DashboardServiceDonorOrReceiverSubTitlesDTO dto) {
		try {
			Optional<DashboardServiceDonorOrReceiverSubTitles> existingSubtitle = repository.findById(id);
			if (existingSubtitle.isPresent()) {
				DashboardServiceDonorOrReceiverSubTitles subtitle = existingSubtitle.get();
				subtitle.setSubtitle(dto.getSubtitle());
				byte[] decodedImage = Base64.getDecoder().decode(dto.getImage());
				if (decodedImage.length != 0) {
					subtitle.setImage(decodedImage);
				}
				subtitle.setDonorOrReceiverId(dto.getDonorOrReceiverId());

				DashboardServiceDonorOrReceiverSubTitles updatedSubtitle = repository.save(subtitle);

				dto.setId(updatedSubtitle.getObjId().toString());
				dto.setImage(Base64.getEncoder().encodeToString(updatedSubtitle.getImage()));

				return new ResponseDTOforAll(true, dto, "Donor Subtitle updated successfully", HttpStatus.OK.value());
			} else {
				return new ResponseDTOforAll(false, null, "Donor Subtitle not found", HttpStatus.NOT_FOUND.value());
			}
		} catch (Exception e) {
			return new ResponseDTOforAll(false, null, "Error updating donor subtitle: " + e.getMessage(),
					HttpStatus.INTERNAL_SERVER_ERROR.value());
		}
	}
}
