package org.ideoholic.curium.model.enquiry.action;

import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import javax.servlet.http.HttpServletRequest;

import org.ideoholic.curium.model.enquiry.dto.AdmissionEnquiryDto;
import org.ideoholic.curium.model.enquiry.service.EnquiryService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class EnquiryActionAdapterTest {

	@Mock
	private HttpServletRequest request;

	@Mock
	private EnquiryService enquiryService;

	@InjectMocks
	private EnquiryActionAdapter adapter;

	@Test
	void deleteEnquiryDelegatesOnlyOnce() {
		AdmissionEnquiryDto response = new AdmissionEnquiryDto();
		response.setSuccess(true);
		when(request.getParameterValues("id")).thenReturn(new String[] { "2" });
		when(enquiryService.deleteEnquiry(org.mockito.ArgumentMatchers.any(AdmissionEnquiryDto.class)))
				.thenReturn(response);

		adapter.deleteEnquiry();

		verify(enquiryService).deleteEnquiry(org.mockito.ArgumentMatchers.any(AdmissionEnquiryDto.class));
	}
}
