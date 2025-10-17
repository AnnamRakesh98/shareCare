package com.sharecare.services;

import java.util.List;

import org.bson.types.ObjectId;

import com.sharecare.dto.DashboardServiceDonorOrReceiverSubTitlesDTO;
import com.sharecare.dto.ResponseDTOforAll;

public interface DashboardServiceDonorOrReceiverSubTitlesService {

	List<DashboardServiceDonorOrReceiverSubTitlesDTO> getDonorOrReceiverSubtitlesByDonorId(String donorId);

	ResponseDTOforAll saveDonorOrReceiverSubtitle(DashboardServiceDonorOrReceiverSubTitlesDTO dto);

	ResponseDTOforAll getDonorOrReceiverSubtitleById(ObjectId id);

	ResponseDTOforAll getAllDonorAndReceiverSubtitles();

	ResponseDTOforAll deleteDonorOrReceiverSubtitle(ObjectId id);

	ResponseDTOforAll updateDonorOrReceiverSubtitle(ObjectId id, DashboardServiceDonorOrReceiverSubTitlesDTO dto);
}
