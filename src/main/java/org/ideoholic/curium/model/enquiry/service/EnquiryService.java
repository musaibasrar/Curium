package org.ideoholic.curium.model.enquiry.service;

import java.util.ArrayList;
import java.util.List;

import org.ideoholic.curium.model.enquiry.dao.EnquiryDAO;
import org.ideoholic.curium.model.enquiry.dto.AdmissionEnquiry;
import org.ideoholic.curium.model.enquiry.dto.AdmissionEnquiryDto;
import org.ideoholic.curium.model.enquiry.dto.AdmissionEnquiryMapper;
import org.ideoholic.curium.model.enquiry.dto.AdmissionEnquiryDto;
import org.ideoholic.curium.model.enquiry.dto.CertificateDto;
import org.ideoholic.curium.model.enquiry.dto.CertificateResponseDto;
import org.ideoholic.curium.model.enquiry.dto.Enquiry;
import org.ideoholic.curium.util.DateUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;


@Service
public class EnquiryService {

	@Autowired
	private EnquiryDAO enquiryDAO;

	public CertificateResponseDto getCertificate(CertificateDto dto) {
		CertificateResponseDto certificateResponseDto = CertificateResponseDto.builder().success(false).build();

		String name = dto.getName();
		String place = dto.getPlace();
		String mobile = dto.getMobile();
		String date = dto.getDate();

		certificateResponseDto.setName(name);
		certificateResponseDto.setPlace(place);
		certificateResponseDto.setMobile(mobile);
		certificateResponseDto.setDate(date);

		Enquiry enquiry = new Enquiry();

		enquiry.setName(name);
		enquiry.setAddress(place);
		enquiry.setMobileno(mobile);
		enquiry.setBranchId(extractIntId(dto.getBranchId()));
		enquiry.setUserId(extractIntId(dto.getUserId()));

		enquiryDAO.create(enquiry);
		certificateResponseDto.setSuccess(true);
		return certificateResponseDto;
	}

	public AdmissionEnquiryDto saveEnquiryForm(AdmissionEnquiryDto admissionEnquiryDto) {
		
		AdmissionEnquiryDto admissionEnquiryResponseDto = new AdmissionEnquiryDto();
		AdmissionEnquiry admissionEnquiry = AdmissionEnquiryMapper.INSTANCE.mapAdmissionEnquiry(admissionEnquiryDto);
	    
	    boolean result = enquiryDAO.add(admissionEnquiry);
	    
	    admissionEnquiryResponseDto.setName(admissionEnquiryDto.getName());
	    admissionEnquiryResponseDto.setGender(admissionEnquiryDto.getGender());
	    admissionEnquiryResponseDto.setCaste(admissionEnquiryDto.getCaste());
	    admissionEnquiryResponseDto.setPlaceOfBirth(admissionEnquiryDto.getPlaceOfBirth());
	    admissionEnquiryResponseDto.setSurName(admissionEnquiryDto.getSurName());
	    admissionEnquiryResponseDto.setPreviousClassPassed(admissionEnquiryDto.getPreviousClassPassed());
	    admissionEnquiryResponseDto.setPreviousSchoolName(admissionEnquiryDto.getPreviousSchoolName());
	    admissionEnquiryResponseDto.setReligion(admissionEnquiryDto.getReligion());
	    admissionEnquiryResponseDto.setFathername(admissionEnquiryDto.getFathername());
	    admissionEnquiryResponseDto.setFatherQualification(admissionEnquiryDto.getFatherQualification());
	    admissionEnquiryResponseDto.setMothername(admissionEnquiryDto.getMothername());
	    admissionEnquiryResponseDto.setMotherQualification(admissionEnquiryDto.getMotherQualification());
	    admissionEnquiryResponseDto.setAdmissionclass(admissionEnquiryDto.getAdmissionclass());
	    admissionEnquiryResponseDto.setBrothereducation(admissionEnquiryDto.getBrothereducation());
	    admissionEnquiryResponseDto.setSistereducation(admissionEnquiryDto.getSistereducation());
	    admissionEnquiryResponseDto.setOccupation(admissionEnquiryDto.getOccupation());
	    admissionEnquiryResponseDto.setDateofbirth(admissionEnquiryDto.getDateofbirth());
	    admissionEnquiryResponseDto.setAddress(admissionEnquiryDto.getAddress());
	    admissionEnquiryResponseDto.setMobileno(admissionEnquiryDto.getMobileno());
	    admissionEnquiryResponseDto.setAcademicYear(admissionEnquiryDto.getAcademicYear());
	    admissionEnquiryResponseDto.setNotes(admissionEnquiryDto.getNotes());
	    
	    admissionEnquiryResponseDto.setSuccess(result);
	    
		return admissionEnquiryResponseDto;
	}


	public AdmissionEnquiryDto getStudentLastEnquiry(String branchId) {
        
		AdmissionEnquiry admissionEnquiry = enquiryDAO.getStudentLastEnquiry(Integer.parseInt(branchId.toString()));
		AdmissionEnquiryDto admissionEnquiryResponseDto = AdmissionEnquiryMapper.INSTANCE.mapAdmissionEnquiryDto(admissionEnquiry);

		return admissionEnquiryResponseDto;
	}


	public AdmissionEnquiryDto viewEnquiry(String branchId) {
  
		AdmissionEnquiryDto admissionEnquiryResponseDto = new AdmissionEnquiryDto();
		List<AdmissionEnquiry> admissionEnquiryList = enquiryDAO.viewEnquiryList(Integer.parseInt(branchId.toString()));
		admissionEnquiryResponseDto.setAdmissionEnquiryList(admissionEnquiryList);
		return admissionEnquiryResponseDto;
	}


	public AdmissionEnquiryDto getStudentEnquiry(AdmissionEnquiryDto admissionEnquiryDto) {

		int id= admissionEnquiryDto.getId();
		AdmissionEnquiry admissionEnquiry = enquiryDAO.getStudentEnquiry(id);

		AdmissionEnquiryDto admissionEnquiryResponseDto = AdmissionEnquiryMapper.INSTANCE.mapAdmissionEnquiryDto(admissionEnquiry);
		return admissionEnquiryResponseDto;
	}


	public AdmissionEnquiryDto updateEnquiry(AdmissionEnquiryDto admissionEnquiryDto) {
		
		AdmissionEnquiryDto admissionEnquiryResponseDto = new AdmissionEnquiryDto();
		AdmissionEnquiry admissionEnquiry = enquiryDAO.getStudentEnquiry(admissionEnquiryDto.getId());

		admissionEnquiry = AdmissionEnquiryMapper.INSTANCE.mapAdmissionEnquiry(admissionEnquiryDto);
		
	    Integer branchId = admissionEnquiryDto.getBranchId();
	    if(branchId != null && !branchId.equals(0)) {
	    	admissionEnquiry.setBranchId(branchId);
	    }
	    admissionEnquiry.setUserId(extractIntId(admissionEnquiryDto.getUserId()));

	    enquiryDAO.update(admissionEnquiry);
	    admissionEnquiryResponseDto.setSuccess(true);
	    return admissionEnquiryResponseDto;
		
	}


	public AdmissionEnquiryDto deleteEnquiry(AdmissionEnquiryDto admissionEnquiryDto) {

		AdmissionEnquiryDto admissionEnquiryResponseDto = new AdmissionEnquiryDto();
		String[] enquiryIds = admissionEnquiryDto.getEnquiryIds();
		if (enquiryIds != null) {
			List<Integer> ids = new ArrayList<>();
			for (String id : enquiryIds) {
				ids.add(Integer.parseInt(id));
			}
			boolean result = enquiryDAO.deleteEnquiry(ids);
			admissionEnquiryResponseDto.setSuccess(result);

		}

		return admissionEnquiryResponseDto;
	}

	private Integer extractIntId(String id) {
		Integer branch = 0;
		if(StringUtils.hasLength(id)) {
			branch = Integer.valueOf(id);
		}
		return branch;
	}

}
