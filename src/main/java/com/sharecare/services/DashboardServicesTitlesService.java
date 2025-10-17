package com.sharecare.services;

import org.bson.types.ObjectId;

import com.sharecare.dto.DashboardServicesTitlesDTO;
import com.sharecare.dto.ResponseDTOforAll;

public interface DashboardServicesTitlesService {
	ResponseDTOforAll saveItem(DashboardServicesTitlesDTO titlesDTO);

	ResponseDTOforAll getItemById(ObjectId id);

	ResponseDTOforAll  getAllItems();

	ResponseDTOforAll deleteItem(ObjectId id);

	ResponseDTOforAll updateItem(ObjectId objId, DashboardServicesTitlesDTO dashboardServicesTitlesDTO);
}