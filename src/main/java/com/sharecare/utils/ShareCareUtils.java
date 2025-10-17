package com.sharecare.utils;

public class ShareCareUtils {
//..............................Admin End Points.................................................
	public final static String ADMIN = "/admin";
	public final static String ADMIN_LOGIN = "/login";
	public final static String ADMIN_REGISTER = "/register";
	public final static String ADMIN_GETALLADMINS = "/getAllAdmins";
	public final static String GET_ADMIN_BY_ID ="/getaAdminById/{id}";

//............................Medicine End points...................................................
	public final static String MEDICINE = "/medicine";
	public final static String ADD_MEDICINE = "/addMedicine";
	public final static String GET_ALL_MEDICINE = "/getAllMedicine";
	public final static String UPATE_MEDICINE = "/updateMedicine/{id}";
	public final static String DELETE_MEDICINE = "/deleteMedicine/{id}";
	public final static String DROPDOWN_MEDICINE = "/dropdownMedicine";
	public final static String GET_MEDICINE_BY_ID ="/getMedicineById/{id}";

  //........................ User Managemenet.......................................................
	public final static String USER = "/users";
	public final static String USER_SIGN_UP_OR_SIGN_IN = "/sign-in-or-sign-up";
	public final static String USER_VERIFY_OTP = "/verify-otp";
	public final static String USER_RESEND_OTP = "/resend-otp";
	public final static String USER_BASIC_DETAILS = "/basic-details";
	public final static String USER_SAVE_ADDRESS = "/save-address";
	public final static String GET_ALL_USERS = "/get-all-users";
	public final static String UPDATE_USER="/update-user/{id}";
	public final static String UPDATE_USER_ADDRESS="/update-user-address/{id}";
	public final static String GET_USER_BY_MOBILENUMBER = "/getUserMobileNumber/{mobileNumber}";
	public final static String DELETE_USER_BY_ID = "/deleteUserById/{userId}";
	public final static String USER_FILTER_CITY_OR_GENDER="/filter-city-or-gender";
	
//	.....................MedicineRequest.............................................................
	public final static String MEDICINEREQUEST = "/medicineRequest";
	public final static String REQUEST_MEDICINE = "/request-medicine";
	public final static String GET_ALL_REQUEST_MEDICINE = "/get-all-request-medicine";
	public final static String GET_REQUEST_MEDICINE_BY_ID = "/get-request-medicine-by-id/{id}";
	public final static String DELETE_REQUEST_MEDICINE_BY_ID = "/delete-request-medicine-by-id/{id}";
	public final static String DELETE_ALL_REQUEST_MEDICINE = "/delete-all-request-medicine";
	
	// ............. BloodRequest End Points ........................................................
    public final static String BLOOD_REQUEST = "/blood-requests";
    public final static String CREATE_BLOOD_REQUEST = "/create-blood-request/{mobileNumber}";
    public final static String GET_ALL_BLOOD_REQUESTS = "/get-all-blood-requests";
    public final static String GET_BLOOD_REQUEST_BY_ID = "/get-blood-request-by-id/{id}";
    public final static String GET_BLOOD_REQUEST_BY_ID_AND_MOBILENUMBER = "/get-blood-request-by-id-and-mobile-number/{id}/{mobileNumber}";
    public final static String UPDATE_BLOOD_REQUEST = "/update-blood-request/{id}";
    public final static String GET_BLOOD_REQUEST_BY_MOBILENUMBER = "/get-blood-request-by-mobileNumber/{mobileNumber}";
    public final static String DELETE_BLOOD_REQUEST_BY_ID = "/delete-blood-request-by-id/{id}";
    public final static String DELETE_ALL_BLOOD_REQUESTS = "/delete-all-blood-requests";
//    Send thans to donor and adding reward points
    public final static String ADDING_REWARD_POINTS_TO_DONOR = "/add-reward/donor/{donorId}/notification/{notificationId}";
  //........................Blood Donation Donor................................................
  	public final static String BLOOD_DONATION="/blood-donation";
  	public final static String BLOOD_DONATION_ADD_DONOR="/add-donor";
  	public final static String GET_DONOR_BY_ID_BLOOD_DONATION="/get-donor-by-id/{id}";
  	public final static String GET_ALL_DONORS_BLOOD_DONATION="/get-all-donors";
  	public final static String DELETE_DONOR_BY_ID_BLOOD_DONATION="/delete-donor-by-id/{id}";
  	public final static String UPDATE_DONOR_BLOOD_DONATION="/update-donor-by-id/{id}";

//  .......................Receiver Rating...................................................
  	public final static String RECEIVER_FEEDBACK="/receiver-feedback";
  	public final static String RECEIVER_FEEDBACK_RATING="/rating";
  	public final static String RECEIVER_FEEDBACK_REPORT="/report";
  	public final static String GET_RECEIVER_FEEDBACK="/{receiverID}";
  	
//  	-----------------------------donor-or-receiver-subtitles------------------------------------------
  	public final static String DONOR_OR_RECEIVER_SUBTITLES= "/donor-or-receiver-subtitles";
  	public final static String GET_DONOR_OR_RECEIVER_SUBTITLES_BY_ID= "/get-donor-or-receiver-subtitles/{donorOrReceiverid}";
  	public final static String ADD_SUBTITLES= "/add-subtitles";
  	public final static String GET_SUBTITLE_BY_ID= "/get-subtitle-by-id/{id}";
  	public final static String GET_ALL_SUBTITLES= "/get-all-subtitles";
  	public final static String DELETE_DONOR_OR_RECEIVER_SUBTITLES_BY_ID= "/delete-donor-or-receiver-subtitles-by-id/{id}";
  	public final static String UPDATE_SUBTITLES_BY_ID= "/update-subtitles-by-id/{id}";
  	
  	
  	//---------------------------------dashboard carousellimage----------------------
  	public final static String DASHBOARD_IMAGES= "/dashboard-images";
  	public final static String ADD_IMAGE="/addImage";
  	public final static String GET_ALL_IMAGES="/getAllImages";
  	public final static String GET_IMAGE_BY_CAROUSEL_ID="getImage/{carouselId}";
  	public final static String UPDATE_BY_ID_CAROUSELID="updateById/{carouselId}";
  	public final static String DELETE_BY_ID_CAROUSELID="deleteById/{carouselId}";
  	
  	//------------------------------Dashboard service titles-------------------------
  	public final static String SERVIES_TITLES="/servicesTitles";
  	public final static String ADD_TITLE_IMAGE="/add-titleImage";
  	public final static String GET_TITLE_IMAGE_ID="/get-titleImage/{id}";
  	public final static String GET_ALL_TITLE_IMAGE="/get-all-titleImage";
  	public final static String DELETE_TITLE_IMAGE_ID="delete-titleImage/{id}";
  	public final static String UPDATE_TITLE_IMAGE_ID="update-title_image_by_id/{id}";
  	

  //----------------------------------Bottom Ads Carousel-----------------------------------
      public final static String BOTTOM_ADS_CAROUSEL = "/bottom-ads-carousel";
      public final static String ADD_BOTTOM_ADS_CAROUSEL = "/add-bottom-ads-carousel";
      public final static String GET_ALL_BOTTOM_ADS_CAROUSEL = "/get-all-bottom-ads-carousel";
      public final static String GET_BOTTOM_ADS_CAROUSEL_BY_ID = "/get-bottom-ads-carousel/{carouselId}";
      public final static String UPDATE_BOTTOM_ADS_CAROUSEL_BY_ID = "/update-bottom-ads-carousel/{carouselId}";
      public final static String DELETE_BOTTOM_ADS_CAROUSEL_BY_ID = "/delete-bottom-ads-carousel/{carouselId}";

  //-----------------------------------Donor Carousel---------------------------------------
      public final static String DONOR_CAROUSEL = "/donor-carousel";
      public final static String ADD_DONOR_CAROUSEL = "/add-donor-carousel";
      public final static String GET_ALL_DONOR_CAROUSEL = "/get-all-donor-carousel";
      public final static String GET_DONOR_CAROUSEL_BY_ID = "/get-donor-carousel/{carouselId}";
      public final static String UPDATE_DONOR_CAROUSEL_BY_ID = "/update-donor-carousel/{carouselId}";
      public final static String DELETE_DONOR_CAROUSEL_BY_ID = "/delete-donor-carousel/{carouselId}";

  //-----------------------------------Receiver Carousel---------------------------------------
      public final static String RECEIVER_CAROUSEL = "/receiver-carousel";
      public final static String ADD_RECEIVER_CAROUSEL = "/add-receiver-carousel";
      public final static String GET_ALL_RECEIVER_CAROUSEL = "/get-all-receiver-carousel";
      public final static String GET_RECEIVER_CAROUSEL_BY_ID = "/get-receiver-carousel/{carouselId}";
      public final static String UPDATE_RECEIVER_CAROUSEL_BY_ID = "/update-receiver-carousel/{carouselId}";
      public final static String DELETE_RECEIVER_CAROUSEL_BY_ID = "/delete-receiver-carousel/{carouselId}";
   // -------------- Donation Carousel ----------------
      public static final String DONATION_CAROUSEL = "/donation-carousel";
      public static final String ADD_DONATION_CAROUSEL = "/add-donation-carousel";
      public static final String GET_ALL_DONATION_CAROUSEL = "/get-all-donations-carousel";
      public static final String GET_DONATION_CAROUSEL_BY_ID = "/get-donation-carousel/{carouselId}";
      public static final String UPDATE_DONATION_CAROUSEL_BY_ID = "/update-donation-carousel/{carouselId}";
      public static final String DELETE_DONATION_CAROUSEL_BY_ID = "/delete-donation-carousel/{carouselId}";

      //------------------- Request Carousel -----------------------------------------------------
      public static final String REQUEST_CAROUSEL = "/request-carousel";
      public static final String ADD_REQUEST_CAROUSEL = "/add-request-carousel";
      public static final String GET_ALL_REQUEST_CAROUSEL = "/get-all-requests-carousel";
      public static final String GET_REQUEST_CAROUSEL_BY_ID = "/get-request-carousel/{carouselId}";
      public static final String UPDATE_REQUEST_CAROUSEL_BY_ID = "/update-request-carousel/{carouselId}";
      public static final String DELETE_REQUEST_CAROUSEL_BY_ID = "/delete-request-carousel/{carouselId}";
 
    //--------------------- Media Carousel -------------------------------------------------
      public static final String MEDIA_CAROUSEL = "/media-carousel";
      public static final String ADD_MEDIA_CAROUSEL = "/add-media-carousel";
      public static final String GET_ALL_MEDIA_CAROUSEL = "/get-all-media-carousel";
      public static final String GET_MEDIA_CAROUSEL_BY_ID = "/get-media-carousel-by-id/{carouselId}";
      public static final String UPDATE_MEDIA_CAROUSEL_BY_ID = "/update-media-carousel/{carouselId}";
      public static final String DELETE_MEDIA_CAROUSEL_BY_ID = "/delete-media-carousel/{carouselId}";

  
}
