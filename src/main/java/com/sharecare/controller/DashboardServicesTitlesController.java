package com.sharecare.controller;
import static com.sharecare.utils.ShareCareUtils.ADD_TITLE_IMAGE;
import static com.sharecare.utils.ShareCareUtils.DELETE_TITLE_IMAGE_ID;
import static com.sharecare.utils.ShareCareUtils.GET_ALL_TITLE_IMAGE;
import static com.sharecare.utils.ShareCareUtils.GET_TITLE_IMAGE_ID;
import static com.sharecare.utils.ShareCareUtils.SERVIES_TITLES;
import static com.sharecare.utils.ShareCareUtils.UPDATE_TITLE_IMAGE_ID;

import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.sharecare.dto.DashboardServicesTitlesDTO;
import com.sharecare.dto.ResponseDTOforAll;
import com.sharecare.services.DashboardServicesTitlesService;

@RestController
@RequestMapping(value=SERVIES_TITLES)
public class DashboardServicesTitlesController {
	@Autowired
	DashboardServicesTitlesService DashboardServicesTitlesService;

	@PostMapping(value=ADD_TITLE_IMAGE)
	public ResponseEntity<ResponseDTOforAll> create(@RequestBody DashboardServicesTitlesDTO dashboardServicesTitlesDTO) {
		ResponseDTOforAll response=DashboardServicesTitlesService.saveItem(dashboardServicesTitlesDTO);
		return ResponseEntity.status(HttpStatus.OK).body(response);
	}

	@GetMapping(value=GET_TITLE_IMAGE_ID)
	public ResponseEntity<ResponseDTOforAll> getItem(@PathVariable String id) {
		ObjectId objId=new ObjectId(id);
		ResponseDTOforAll response= DashboardServicesTitlesService.getItemById(objId);
		return ResponseEntity.status(HttpStatus.OK).body(response);
	}

	@GetMapping(value = GET_ALL_TITLE_IMAGE)
	public ResponseEntity<ResponseDTOforAll>  getAllItems() {
		ResponseDTOforAll response=DashboardServicesTitlesService.getAllItems();
		return ResponseEntity.status(HttpStatus.OK).body(response);
	}

	@DeleteMapping(value = DELETE_TITLE_IMAGE_ID)
	public ResponseEntity<ResponseDTOforAll> deleteItem(@PathVariable String id) {
		ObjectId objId=new ObjectId(id);
		ResponseDTOforAll response = DashboardServicesTitlesService.deleteItem(objId);
		return ResponseEntity.status(HttpStatus.OK).body(response);
	}
	@PutMapping(value = UPDATE_TITLE_IMAGE_ID)
	public ResponseEntity<ResponseDTOforAll> updateItem(@PathVariable String id, @RequestBody DashboardServicesTitlesDTO dashboardServicesTitlesDTO) {
	    ObjectId objId = new ObjectId(id);
	    ResponseDTOforAll response = DashboardServicesTitlesService.updateItem(objId, dashboardServicesTitlesDTO);
	    return ResponseEntity.status(HttpStatus.OK).body(response);
	}

}