package org.ideoholic.curium.model.feescategory.action;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.ideoholic.curium.dto.ResultResponse;
import org.ideoholic.curium.model.documents.dto.SearchStudentDto;
import org.ideoholic.curium.model.documents.dto.SearchStudentResponseDto;
import org.ideoholic.curium.model.feescategory.dto.ConcessionDto;
import org.ideoholic.curium.model.feescategory.dto.ConcessionImportResponseDto;
import org.ideoholic.curium.model.feescategory.dto.FeesCategoryDto;
import org.ideoholic.curium.model.feescategory.dto.FeescategoryResponseDto;
import org.ideoholic.curium.model.feescategory.dto.IdFeescategoryDto;
import org.ideoholic.curium.model.feescategory.dto.OtherFeecategoryDto;
import org.ideoholic.curium.model.feescategory.dto.OtherFeesCategoryResponseDto;
import org.ideoholic.curium.model.feescategory.dto.SearchFeesResponseDto;
import org.ideoholic.curium.model.feescategory.dto.StudentListResponseDto;
import org.ideoholic.curium.model.feescategory.service.FeesService;
import org.ideoholic.curium.model.parents.dto.ParentListResponseDto;
import org.ideoholic.curium.model.student.dto.StudentIdDto;
import org.ideoholic.curium.util.Constants;
import org.ideoholic.curium.util.DataUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;
import org.ideoholic.curium.util.DataUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

@Service
public class FeesActionAdapter {

	@Autowired
	private HttpServletRequest request;

	@Autowired
	private HttpServletResponse response;

	@Autowired
	private HttpSession httpSession;
	
	@Autowired
	private FeesService feesService;
	

	public String applyConcession() {
		ConcessionDto concessionDto = new ConcessionDto();
		concessionDto.setSfsid(request.getParameterValues("sfsid"));
		concessionDto.setId(request.getParameter("id"));
		Map<String, String> allRequestParameters = new HashMap<>();
			Enumeration<String> enumeration = request.getParameterNames();
			while (enumeration.hasMoreElements()) {
				String fieldName = enumeration.nextElement();
				String fieldValue = request.getParameter(fieldName);
				allRequestParameters.put(fieldName, fieldValue);
			}
			concessionDto.setRequestParams(allRequestParameters);

		
			StudentIdDto studentIdDto = feesService.applyConcession(concessionDto,DataUtil.getSessionAttributeOrElseNull(httpSession, Constants.CURRENTACADEMICYEAR),DataUtil.getSessionAttributeOrElseNull(httpSession, Constants.BRANCHID),DataUtil.getSessionAttributeOrElseNull(httpSession, Constants.USERID));
			 String studentId = studentIdDto.getStudentId();
			 return studentId;
			 
	}

	public void searchFeesWaiveofforConcessionReport(String waiveoff) {
		SearchStudentDto searchStudentDto = new SearchStudentDto();
		searchStudentDto.setNameSearch(request.getParameter("namesearch"));
		searchStudentDto.setClassesSearch(request.getParameterValues("classsearch"));
		searchStudentDto.setSecSearch(request.getParameter("secsearch"));
		searchStudentDto.setAcademicyear(request.getParameter("academicyear"));
		SearchFeesResponseDto searchFeesResponseDto = feesService.searchFeesWaiveofforConcessionReport(searchStudentDto,waiveoff,DataUtil.getSessionAttributeOrElseNull(httpSession, Constants.BRANCHID));
		httpSession.setAttribute("currentyearfromservice",searchFeesResponseDto.getCurrentYearFromService());
		httpSession.setAttribute("studentsfeesstructuredetailswaiveoff", searchFeesResponseDto.getStudentsFeesStructureDetailsWaiveoff());
		httpSession.setAttribute("studentsfeesstructuredetailsconcession", searchFeesResponseDto.getStudentsFeesStructureDetailsConcession());
	}

	public String waiveOffFees() {
		ConcessionDto concessionDto = new ConcessionDto();
		concessionDto.setSfsid(request.getParameterValues("sfsid"));
		concessionDto.setId(request.getParameter("id"));
		Map<String, String> allRequestParameters = new HashMap<>();
			Enumeration<String> enumeration = request.getParameterNames();
			while (enumeration.hasMoreElements()) {
				String fieldName = enumeration.nextElement();
				String fieldValue = request.getParameter(fieldName);
				allRequestParameters.put(fieldName, fieldValue);
			}
			concessionDto.setRequestParams(allRequestParameters);

		
			StudentIdDto studentIdDto = feesService.waiveOffFees(concessionDto,DataUtil.getSessionAttributeOrElseNull(httpSession, Constants.CURRENTACADEMICYEAR),DataUtil.getSessionAttributeOrElseNull(httpSession, Constants.BRANCHID),DataUtil.getSessionAttributeOrElseNull(httpSession, Constants.USERID));
			 String studentId = studentIdDto.getStudentId();
			 return studentId;

	}

	public boolean viewFees() {
		FeescategoryResponseDto feescategoryResponseDto = feesService.viewFees(DataUtil.getSessionAttributeOrElseNull(httpSession, Constants.BRANCHID),DataUtil.getSessionAttributeOrElseNull(httpSession, Constants.CURRENTACADEMICYEAR));
		httpSession.setAttribute("feescategory", feescategoryResponseDto.getFeescategory());
		return feescategoryResponseDto.isSuccess();
	}

	public String deleteFeesCategory() {
		ConcessionDto concessionDto = new ConcessionDto();
		concessionDto.setSfsid(request.getParameterValues("sfsid"));
		concessionDto.setId(request.getParameter("id"));
		StudentIdDto studentIdDto = feesService.deleteFeesCategory(concessionDto,DataUtil.getSessionAttributeOrElseNull(httpSession, Constants.BRANCHID),DataUtil.getSessionAttributeOrElseNull(httpSession, Constants.USERID));
		String studentId  = studentIdDto.getStudentId();
		return studentId;
	}

	public void deleteMultiple() {
		IdFeescategoryDto idFeescategoryDto = new IdFeescategoryDto();
		idFeescategoryDto.setIdFeesCategory(request.getParameterValues("idfeescategory"));
		feesService.deleteMultiple(idFeescategoryDto);
		
	}

	public boolean viewAllStudentsList() {
		ParentListResponseDto parentListResponseDto = feesService.viewAllStudentsList(DataUtil.getSessionAttributeOrElseNull(httpSession, Constants.BRANCHID));
		request.setAttribute("studentListFeesCollection", parentListResponseDto.getParentsList());
		return parentListResponseDto.isSuccess();
	}

	public void viewAllBranchStudents() {
		StudentListResponseDto studentListResponseDto = feesService.viewAllBranchStudents();
		request.setAttribute("studentListFeesCollection", studentListResponseDto.getStudentList());
	}

	public void addFeesParticular() {
		FeesCategoryDto feesCategoryDto = new FeesCategoryDto();
		feesCategoryDto.setFromClass(request.getParameterValues("fromclass"));
		feesCategoryDto.setFeesCategory(request.getParameter("feescategory"));
		feesCategoryDto.setAmount(request.getParameter("amount"));
		feesCategoryDto.setCategoryYear(request.getParameter("categoryyear"));
		String installments = request.getParameter("totalinstallments");
		if (StringUtils.hasLength(installments)) {
			feesCategoryDto.setTotalInstallments(Integer.parseInt(installments));
		} else {
			feesCategoryDto.setTotalInstallments(1);
		}

		feesCategoryDto.setMonths(request.getParameterValues("months"));
		feesService.addFeesParticular(feesCategoryDto, DataUtil.getSessionAttributeOrElseNull(httpSession, Constants.BRANCHID), DataUtil.getSessionAttributeOrElseNull(httpSession, Constants.USERID));
	}

	public void odeleteMultiple() {
		IdFeescategoryDto idFeescategoryDto = new IdFeescategoryDto();
		idFeescategoryDto.setIdFeesCategory(request.getParameterValues("idfeescategory"));
		feesService.odeleteMultiple(idFeescategoryDto);
	}

	public void addOtherFeesParticular() {
		OtherFeecategoryDto otherFeecategoryDto = new OtherFeecategoryDto();
		otherFeecategoryDto.setFromClass(request.getParameterValues("fromclass"));
		otherFeecategoryDto.setFeesCategory(request.getParameter("feescategory"));
		otherFeecategoryDto.setAmount(request.getParameter("amount"));
		otherFeecategoryDto.setCategoryYearOf(request.getParameter("categoryyearof"));
		feesService.addOtherFeesParticular(otherFeecategoryDto,DataUtil.getSessionAttributeOrElseNull(httpSession, Constants.BRANCHID),DataUtil.getSessionAttributeOrElseNull(httpSession, Constants.USERID));
		
	}

	public boolean viewOtherFees() {
		OtherFeesCategoryResponseDto otherFeesCategoryResponseDto = feesService.viewOtherFees(
				DataUtil.getSessionAttributeOrElseNull(httpSession, Constants.BRANCHID),
				DataUtil.getSessionAttributeOrElseNull(httpSession, Constants.CURRENTACADEMICYEAR));
		httpSession.setAttribute("otherfeescategory", otherFeesCategoryResponseDto.getOtherFeesCategory());
		return otherFeesCategoryResponseDto.isSuccess();
	}

	public void getFeeCategory() throws IOException {
		String classname = request.getParameter("classstudying");
    	String yearofAdmission = request.getParameter("yearofadmission");
    	String feesCategories = request.getParameter("feescategories");
    	FeescategoryResponseDto feescategoryResponseDto = feesService.getFeeCategory(classname,yearofAdmission,DataUtil.getSessionAttributeOrElseNull(httpSession, Constants.CURRENTACADEMICYEAR),DataUtil.getSessionAttributeOrElseNull(httpSession, Constants.BRANCHID),feesCategories);
    	httpSession.setAttribute("feescategory", feescategoryResponseDto.getFeescategory());
	}

	public String applyotherConcession() {
		ConcessionDto concessionDto = new ConcessionDto();
		concessionDto.setSfsid(request.getParameterValues("sfsid"));
		concessionDto.setId( request.getParameter("id"));
		Map<String, String> allRequestParameters = new HashMap<>();
		Enumeration<String> enumeration = request.getParameterNames();
		while (enumeration.hasMoreElements()) {
			String fieldName = enumeration.nextElement();
			String fieldValue = request.getParameter(fieldName);
			allRequestParameters.put(fieldName, fieldValue);
		}
		concessionDto.setRequestParams(allRequestParameters);
		StudentIdDto studentIdDto = feesService.applyotherConcession(concessionDto);
		String studentId = studentIdDto.getStudentId();
		return studentId;
	}

	public void getFeeCategoryHeadWise() throws IOException {
		String classname = request.getParameter("classstudying");
    	String yearofAdmission = request.getParameter("yearofadmission");
    	String studentType = request.getParameter("studenttype");
    	FeescategoryResponseDto feescategoryResponseDto = feesService.getFeeCategoryHeadWise(classname,yearofAdmission,studentType,httpSession.getAttribute(Constants.CURRENTACADEMICYEAR).toString(),httpSession.getAttribute(Constants.BRANCHID).toString());
    	httpSession.setAttribute("feescategory", feescategoryResponseDto.getFeescategory());
    	httpSession.setAttribute("feesduesearchyear", feescategoryResponseDto.getFeesDueSearchYear());
    	httpSession.setAttribute("feesduesearchclass", feescategoryResponseDto.getFeesDueSearchClass());
	}

	public void getDndReport() {
		SearchStudentResponseDto searchStudentResponseDto = feesService.getDndReport(DataUtil.getSessionAttributeOrElseNull(httpSession, Constants.BRANCHID));
		request.setAttribute("dndStudentList", searchStudentResponseDto.getSearchStudentList());
	}

	public String deleteOtherFeesCategory() {
		ConcessionDto concessionDto = new ConcessionDto();
		concessionDto.setSfsid(request.getParameterValues("sfsid"));
		concessionDto.setId(request.getParameter("id"));
		StudentIdDto studentIdDto = feesService.deleteOtherFeesCategory(concessionDto);
		return studentIdDto.getStudentId();
	}

	public void viewFeesYearly() throws IOException {
		String academicYear = request.getParameter("year");
		FeescategoryResponseDto feescategoryResponseDto = feesService.viewFeesForReport(academicYear,
				httpSession.getAttribute(Constants.BRANCHID).toString(), httpSession.getAttribute(Constants.CURRENTACADEMICYEAR).toString());
		httpSession.setAttribute("feescategory", feescategoryResponseDto.getFeescategory());
	}

	public boolean downlaodFile() {
		ResultResponse resultResponse = feesService.downlaodFile();
		return resultResponse.isSuccess();
	}

	public void getOtherFeeCategory()  throws IOException{
		String classname = request.getParameter("classstudying");
    	String yearofAdmission = request.getParameter("yearofadmission");
    	OtherFeesCategoryResponseDto feescategoryResponseDto = feesService.getOtherFeeCategory(classname,yearofAdmission,DataUtil.getSessionAttributeOrElseNull(httpSession, Constants.CURRENTACADEMICYEAR),DataUtil.getSessionAttributeOrElseNull(httpSession, Constants.BRANCHID));
    	httpSession.setAttribute("otherfeescategory", feescategoryResponseDto.getOtherFeesCategory());
	}

	public void getFeesMonths() {
		FeescategoryResponseDto feescategoryResponseDto = new FeescategoryResponseDto();
		feescategoryResponseDto = feesService.getFeesMonths(DataUtil.getSessionAttributeOrElseNull(httpSession, Constants.BRANCHID));
    	request.setAttribute("feesmonths", feescategoryResponseDto.getFeesMonths());
	}
	
	public void applyBulkConcession() {
		List<ConcessionDto> concessionDtoList = new ArrayList<ConcessionDto>();
		Map<String, String> allRequestParameters = new HashMap<>();
			List<String> sfsIdsList = new ArrayList<>();
			String[] selectedStudents = request.getParameterValues("studentIDs");

			if (selectedStudents != null) {

			    for (String studentId : selectedStudents) {
			    	ConcessionDto concessionDto = new ConcessionDto();
			    	String[] stdId = studentId.split("_");
			    	
			        Enumeration<String> parameterNames = request.getParameterNames();

			        while (parameterNames.hasMoreElements()) {

			            String paramName = parameterNames.nextElement();
			            // concession_101_55
			            if (paramName.startsWith("concession_" + stdId[1] + "_")) {

			                String concessionValue = request.getParameter(paramName);

			                String[] parts = paramName.split("_");

			                String sfsId = parts[2];
			                sfsIdsList.add(sfsId);
			                
			                String fieldNameConcession = "concession:"+sfsId;			                
			                allRequestParameters.put(fieldNameConcession, concessionValue);
			                
			                
			                // Build old concession field name
			                String oldConcessionField = "concessionold_" + stdId[1] + "_" + sfsId;
			                String oldConcessionValue =  request.getParameter(oldConcessionField);
			                
			                String fieldNameConcessionold = "concessionold:"+sfsId;			                
			                allRequestParameters.put(fieldNameConcessionold, oldConcessionValue);
			                
			                // Build Due Amount field name
			                String dueAmountField = "dueamount_" + stdId[1] + "_" + sfsId;
			                String dueAmountValue =  request.getParameter(dueAmountField);
			                
			                String fieldNameDueAmount = "dueamount:"+sfsId;			                
			                allRequestParameters.put(fieldNameDueAmount, dueAmountValue);
			            }
			        }
			        String[] sfsIds = sfsIdsList.toArray(new String[0]);
					concessionDto.setSfsid(sfsIds);
					concessionDto.setId(stdId[0]);
					concessionDto.setRequestParams(allRequestParameters);
					concessionDtoList.add(concessionDto);
			    }
			}
		
			feesService.applyConcessionBulk(concessionDtoList,httpSession.getAttribute(Constants.CURRENTACADEMICYEAR).toString(),httpSession.getAttribute(Constants.BRANCHID).toString(),httpSession.getAttribute(Constants.USERID).toString());
	}

	public void filterFeesCategoryByClass() {
		String[] classNames = request.getParameterValues("classsearch");
		String academicYear = request.getParameter("academicyear");
		FeescategoryResponseDto feescategoryResponseDto = feesService.filterFeesCategoryByClass(
				httpSession.getAttribute(Constants.BRANCHID).toString(),
				httpSession.getAttribute(Constants.CURRENTACADEMICYEAR).toString(), classNames, academicYear);
		httpSession.setAttribute("feescategory", feescategoryResponseDto.getFeescategory());
		request.setAttribute("selectedClassList", classNames);
		request.setAttribute("selectedacademicyear", academicYear);
	}

	public void cloneFeesCategory() {
		String[] selectedIds = request.getParameterValues("cloneidfeescategory");
		Map<String, String> amounts = new HashMap<>();
		Map<String, String> installments = new HashMap<>();
		if (selectedIds != null) {
			for (String id : selectedIds) {
				amounts.put(id, request.getParameter("cloneamount_" + id));
				installments.put(id, request.getParameter("cloneinstallments_" + id));
			}
		}
		ResultResponse resultResponse = feesService.cloneFeesCategory(selectedIds, amounts, installments,
				request.getParameter("clonetoyear"), httpSession.getAttribute(Constants.BRANCHID).toString(),
				httpSession.getAttribute(Constants.CURRENTACADEMICYEAR).toString(), httpSession.getAttribute(Constants.USERID).toString(),
				request.getParameter("academicyear"));
		request.setAttribute("clonemessage", resultResponse.getMessage());
	}

	public void filterOtherFeesCategoryByClass() {
		String[] classNames = request.getParameterValues("classsearch");
		String academicYear = request.getParameter("academicyear");
		OtherFeesCategoryResponseDto otherFeesCategoryResponseDto = feesService.filterOtherFeesCategoryByClass(
				httpSession.getAttribute(Constants.BRANCHID).toString(),
				httpSession.getAttribute(Constants.CURRENTACADEMICYEAR).toString(), classNames, academicYear);
		httpSession.setAttribute("otherfeescategory", otherFeesCategoryResponseDto.getOtherFeesCategory());
		request.setAttribute("selectedClassList", classNames);
		request.setAttribute("selectedacademicyear", academicYear);
	}

	public void cloneOtherFeesCategory() {
		String[] selectedIds = request.getParameterValues("cloneidfeescategory");
		Map<String, String> amounts = new HashMap<>();
		if (selectedIds != null) {
			for (String id : selectedIds) {
				amounts.put(id, request.getParameter("cloneamount_" + id));
			}
		}
		ResultResponse resultResponse = feesService.cloneOtherFeesCategory(selectedIds, amounts,
				request.getParameter("clonetoyear"), httpSession.getAttribute(Constants.BRANCHID).toString(),
				httpSession.getAttribute(Constants.CURRENTACADEMICYEAR).toString(), httpSession.getAttribute(Constants.USERID).toString(),
				request.getParameter("academicyear"));
		request.setAttribute("clonemessage", resultResponse.getMessage());
	}

	public void importBulkConcession(MultipartFile uploadedFile) {
		String academicYear = DataUtil.emptyString(request.getParameter("academicyear"));
		if (academicYear.isEmpty()) {
			academicYear = httpSession.getAttribute(Constants.CURRENTACADEMICYEAR).toString();
		}
		ConcessionImportResponseDto importResult = feesService.importConcessionFromExcel(uploadedFile, academicYear,
				httpSession.getAttribute(Constants.BRANCHID).toString(), httpSession.getAttribute(Constants.USERID).toString());
		// kept in session so that the failed records can be downloaded afterwards
		httpSession.setAttribute("concessionimportresult", importResult);
		request.setAttribute("concessionimportresult", importResult);
	}

	public byte[] getConcessionImportTemplate() throws IOException {
		String academicYear = DataUtil.emptyString(request.getParameter("academicyear"));
		if (academicYear.isEmpty()) {
			academicYear = httpSession.getAttribute(Constants.CURRENTACADEMICYEAR).toString();
		}
		return feesService.getConcessionImportTemplate(academicYear, httpSession.getAttribute(Constants.BRANCHID).toString());
	}

	public byte[] getConcessionImportErrorFile() throws IOException {
		return feesService.getConcessionImportErrorFile(
				(ConcessionImportResponseDto) httpSession.getAttribute("concessionimportresult"));
	}

}
