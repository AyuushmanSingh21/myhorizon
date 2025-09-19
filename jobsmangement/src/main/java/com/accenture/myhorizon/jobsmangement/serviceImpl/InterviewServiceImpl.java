//package com.accenture.myhorizon.jobsmangement.serviceImpl;
//
//import java.util.List;
//import java.util.stream.Collectors;
//
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.http.HttpStatus;
//import org.springframework.http.ResponseEntity;
//import org.springframework.stereotype.Service;
//
//import com.accenture.myhorizon.jobsmangement.constant.MyHorizonErrorStatus;
//import com.accenture.myhorizon.jobsmangement.dto.InterviewDTO;
//import com.accenture.myhorizon.jobsmangement.entity.InterviewEntity;
//import com.accenture.myhorizon.jobsmangement.mapper.GetCommonModelMapper;
//import com.accenture.myhorizon.jobsmangement.repository.InterviewRepository;
//import com.accenture.myhorizon.jobsmangement.service.InterviewService;
//import com.accenture.myhorizon.jobsmangement.util.ResponseBody;
//
//@Service
//public class InterviewServiceImpl implements InterviewService {
//
//	@Autowired
//	private InterviewRepository repository;
//	
//	@Autowired
//	private GetCommonModelMapper mapper;
//
//	@Override
//	public ResponseEntity<Object> getAllInterviews() {
//
//		ResponseBody response = new ResponseBody();
//
//		List<InterviewEntity> allInterview = repository.getAllInterview();
//
//		if (!allInterview.isEmpty()) {
//			List<InterviewDTO> interviewDTO = allInterview.stream()
//					.map(job -> mapper.interviewEntityToDTO(job)).collect(Collectors.toList());
//
//			if (!interviewDTO.isEmpty()) {
//				response.setResponseObject(interviewDTO);
//				response.setResponseStatus("Data fetched successfully");
//				response.setResponseStatusCode(MyHorizonErrorStatus.Success.getErrorCode());
//				return new ResponseEntity<>(response, HttpStatus.OK);
//			}
//		}
//		response.setResponseObject(null);
//		response.setResponseStatus("No Data found");
//		response.setResponseStatusCode(MyHorizonErrorStatus.DataNotFound.getErrorCode());
//		return new ResponseEntity<>(response, HttpStatus.NO_CONTENT);
//
//	}
//
//	@Override
//	public ResponseEntity<Object> saveInterview(List<InterviewDTO> interviewDTO) {
//
//		ResponseBody response = new ResponseBody();
//		if (interviewDTO != null) {
//
//			interviewDTO.forEach((e) -> {
//				if (e.getInterviewMode().equals("Online")) {
//					e.setAddress(null);
//					e.setZip("000000");
//					e.setCity(null);
//					e.setState(null);
//				}
//				// List<ScheduledInterviewMapping> scheduledInterviewMappings =
//				// e.getScheduledInterviewMappings();
//				// covert to entity
//			});
//
//			List<InterviewEntity> scheduledInterviewerEntityList = interviewDTO
//					.stream().map(scheduledInterviewerModel -> toScheduledInterviewerEntity(scheduledInterviewerModel))
//					.collect(Collectors.toList());
//
////			scheduledInterviewerEntityList.forEach(e->
////				e.addScheduledInterviewMapping(e.getScheduledInterviewMappingEntities())
////					);
//
//			scheduledInterviewerEntityList.forEach(e -> {
//				e.setDeleteFlag('N');
////				e.getScheduledInterviewMappingEntities().forEach(i -> {
////					i.setDeletionIndex('N');
////				});
////				e.addScheduledInterviewMapping(e.getScheduledInterviewMappingEntities());
//			});
//
////
////			InterviewerMasterEntity interviewerEntity = 
////					GetInterviewerMasterModelMapper.INSTANCE.toInterviewerEntity(scheduledInterviewerMasterModel);
//
//			scheduledInterviewerEntityList = repository
//					.saveAll(scheduledInterviewerEntityList);
//
////			if (scheduledInterviewerEntityList != null && !scheduledInterviewerEntityList.isEmpty()) {
////				ScheduledInterviewDetailsEntity scheduledInterview = scheduledInterviewerEntityList.get(0);
////				scheduledInterviewerEntityList.forEach(e -> {
////
////					ApplicationDetailsEntity ad = applicationDetailsRepository
////							.getApplicationById(e.getApplicationDetailsEntity().getApplicantId());
////
////					String emailId = ad.getEmail();
////					String applicantName = ad.getFirstName();
////					String interviewMode = scheduledInterview.getInterviewMode();
////					String meetingLink = scheduledInterview.getInterviewLink();
////
////					String interviewAddress = scheduledInterview.getAddress();
////					String city = scheduledInterview.getCity();
////					String state = scheduledInterview.getState();
////					String zip = scheduledInterview.getZip();
////
////					String fullAddress = interviewAddress + ", " + city + ", " + state + " - " + zip;
////
////					List<String> toEmailIDs = Collections.singletonList(emailId);
////					String emailSubject = "Interview scheduled";
////					String emailBody = "";
////					if ("offline".equalsIgnoreCase(interviewMode)) {
////						// Offline Interview: Include interview address
////						emailBody = "Dear " + (applicantName != null ? applicantName : "Applicant") + ",\n\n"
////								+ "You have been scheduled for an interview. Please refer to the details below:\n\n"
////								+ "Interview Start Date & Time: " + scheduledInterview.getInterviewStartDate() + " "
////								+ scheduledInterview.getInterviewStartTime() + "\n" + "Interview End Date & Time: "
////								+ scheduledInterview.getInterviewEndDate() + " "
////								+ scheduledInterview.getInterviewEndTime() + "\n" + "Interview Address: " + fullAddress
////								+ "\n\n"
////								+ "Please make sure to be on time. If you have any questions or need to reschedule, don't hesitate to contact us.\n\n"
////								+ "Best regards,\nEDII Team";
////					} else if ("online".equalsIgnoreCase(interviewMode)) {
////						// Online Interview: Include meeting link
////						emailBody = "Dear " + (applicantName != null ? applicantName : "Applicant") + ",\n\n"
////								+ "You have been scheduled for an online interview. Please refer to the details below:\n\n"
////								+ "Interview Start Date & Time: " + scheduledInterview.getInterviewStartDate() + " "
////								+ scheduledInterview.getInterviewStartTime() + "\n" + "Interview End Date & Time: "
////								+ scheduledInterview.getInterviewEndDate() + " "
////								+ scheduledInterview.getInterviewEndTime() + "\n" + "Meeting Link: " + meetingLink
////								+ "\n\n"
////								+ "Please make sure to be on time. If you have any questions or need to reschedule, don't hesitate to contact us.\n\n"
////								+ "Best regards,\nEDII Team";
////					}
////
////					ResponseEntity<String> emailResponse = emailService.sendEmail(toEmailIDs, null, emailSubject,
////							emailBody);
////					logger.info("Email send response: {}", emailResponse.getBody());
////				});
////
////				response.setResponseObject(scheduledInterviewerEntityList);
////				response.setResponseStatus("Scheduled Interviewer saved successfully");
////				response.setResponseStatusCode(MyHorizonErrorStatus.DataAddedSuccessfully.getErrorCode());
////				return new ResponseEntity<>(response, HttpStatus.OK);
////			}
//		}
//		response.setResponseObject(null);
//		response.setResponseStatus("Input Scheduled Interviewer data is empty");
//		response.setResponseStatusCode(MyHorizonErrorStatus.DataNotFound.getErrorCode());
//		return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
//	}
//	
//	public InterviewEntity toScheduledInterviewerEntity(
//			InterviewDTO scheduledInterviewerModel) {
////		List<InterviewMapping> scheduledInterviewMappings = scheduledInterviewerModel
////				.getInterviewMappings();
////		List<InterviewMappingEntity> scheduledInterviewMappingEntityList = scheduledInterviewMappings.stream()
////				.map(scheduledInterviewMapping -> mapper
////						.toScheduledInterviewMappingEntity(scheduledInterviewMapping))
////				.collect(Collectors.toList());
//
//		InterviewEntity scheduledInterviewerEntity = mapper
//				.interviewEntity(scheduledInterviewerModel);
////		scheduledInterviewerEntity.setScheduledInterviewMappingEntities(scheduledInterviewMappingEntityList);
//		return scheduledInterviewerEntity;
//	}
//
//	@Override
//	public ResponseEntity<Object> getInterviewById(int interviewId) {
//		
//		ResponseBody response = new ResponseBody();
//
//		 InterviewEntity interviewById = repository.getInterviewById(interviewId);
//
//		if (interviewById != null) {
//			
//			InterviewDTO interviewEntityToDTO = mapper.interviewEntityToDTO(interviewById);
//
//			if (interviewEntityToDTO != null) {
//				response.setResponseObject(interviewEntityToDTO);
//				response.setResponseStatus("Data fetched successfully");
//				response.setResponseStatusCode(MyHorizonErrorStatus.Success.getErrorCode());
//				return new ResponseEntity<>(response, HttpStatus.OK);
//			}
//		}
//		response.setResponseObject(null);
//		response.setResponseStatus("No Data found");
//		response.setResponseStatusCode(MyHorizonErrorStatus.DataNotFound.getErrorCode());
//		return new ResponseEntity<>(response, HttpStatus.NO_CONTENT);
//
//	}
//
//}
