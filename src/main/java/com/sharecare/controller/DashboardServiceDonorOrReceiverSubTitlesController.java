package com.sharecare.controller;
import static com.sharecare.utils.ShareCareUtils.*;

import java.util.List;

import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.sharecare.dto.DashboardServiceDonorOrReceiverSubTitlesDTO;
import com.sharecare.dto.ResponseDTOforAll;
import com.sharecare.services.DashboardServiceDonorOrReceiverSubTitlesService;

@RestController
@RequestMapping(value = DONOR_OR_RECEIVER_SUBTITLES)
public class DashboardServiceDonorOrReceiverSubTitlesController {

    @Autowired
    private DashboardServiceDonorOrReceiverSubTitlesService donorSubTitlesService;

    // ---------------------- Endpoint to get donor or receiver subtitles by donor ID --------------------------
    @GetMapping(value=GET_DONOR_OR_RECEIVER_SUBTITLES_BY_ID)
    public List<DashboardServiceDonorOrReceiverSubTitlesDTO> getDonorSubtitlesByDonorId(@PathVariable("donorOrReceiverid") String donorOrReceiverid) {
        return donorSubTitlesService.getDonorOrReceiverSubtitlesByDonorId(donorOrReceiverid);
    }

    //--------------------------- Endpoint to save a new donor or receiver subtitle -----------------------------
    @PostMapping(value = ADD_SUBTITLES)
    public ResponseDTOforAll saveDonorSubtitle(@RequestBody DashboardServiceDonorOrReceiverSubTitlesDTO dto) {
        return donorSubTitlesService.saveDonorOrReceiverSubtitle(dto);
    }

    // --------------------------- Endpoint to get donor or receiversubtitle by ID --------------------------------
    @GetMapping(value = GET_SUBTITLE_BY_ID)
    public ResponseDTOforAll getDonorOrReceiverSubtitleById(@PathVariable("id") String id) {
    	ObjectId objId=new ObjectId (id);
        return donorSubTitlesService.getDonorOrReceiverSubtitleById(objId);
    }

    // --------------------- Endpoint to get alldonor and receiversubtitles ----------------------------------------
    @GetMapping(value = GET_ALL_SUBTITLES)
    public ResponseDTOforAll getAllDonorAndReceiverSubtitles() {
        return donorSubTitlesService.getAllDonorAndReceiverSubtitles();
    }

    // ------------------------ Endpoint to delete a donor or receiver subtitle by ID --------------------------------
    @DeleteMapping(value=DELETE_DONOR_OR_RECEIVER_SUBTITLES_BY_ID)
    public ResponseDTOforAll deleteDonorOrReceiverSubtitle(@PathVariable("id") ObjectId id) {
        return donorSubTitlesService.deleteDonorOrReceiverSubtitle(id);
    }
 // --------------------- Endpoint to update an existing donor or receiver subtitle -----------------------------
    @PutMapping(value=UPDATE_SUBTITLES_BY_ID)
    public ResponseDTOforAll updateDonorOrReceiverSubtitle(@PathVariable("id") String id, @RequestBody DashboardServiceDonorOrReceiverSubTitlesDTO dto) {
        try {
            ObjectId objId = new ObjectId(id);
            return donorSubTitlesService.updateDonorOrReceiverSubtitle(objId, dto);
        } catch (IllegalArgumentException e) {
            return new ResponseDTOforAll(false, null, "Invalid ID format", HttpStatus.BAD_REQUEST.value());
        }
    }
}
