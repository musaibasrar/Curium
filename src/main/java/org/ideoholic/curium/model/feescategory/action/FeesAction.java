package org.ideoholic.curium.model.feescategory.action;

import java.io.IOException;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.ideoholic.curium.model.feescollection.action.FeesCollectionActionAdapter;
import org.ideoholic.curium.model.std.action.StandardActionAdapter;
import org.ideoholic.curium.model.student.action.StudentActionAdapter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

@Controller
@RequestMapping("/FeesProcess")
public class FeesAction {
	@Autowired
	private HttpServletRequest request;
	@Autowired
	private HttpServletResponse response;
	@Autowired
	private HttpSession httpSession;
	@Autowired
	private StandardActionAdapter standardActionAdapter;
	@Autowired
	private FeesActionAdapter feesActionAdapter;
	@Autowired
	private StudentActionAdapter studentActionAdapter;
	@Autowired
	private FeesCollectionActionAdapter feesCollectionActionAdapter;

	@PostMapping("/applyConcession")
	public String applyConcession() {
		feesActionAdapter.applyConcession();
		return studentFeePage();
	}

	@PostMapping("/printFeesWaiveoffReport")
	public String printFeesWaiveoffReport() {
		return "printfeeswaiveoffreport";
	}

	@PostMapping("/searchFeesWaiveoffReport")
	public String searchFeesWaiveoffReport() {
		feesActionAdapter.searchFeesWaiveofforConcessionReport("waiveoff");
		return "feeswaiveoffreport";
	}

	@GetMapping("/feesWaiveoffReport")
	public String feesWaiveoffReport() {
		standardActionAdapter.viewClasses();
		return "feeswaiveoffreport";
	}

	@PostMapping("/printFeesConcessionReport")
	public String printFeesConcessionReport() {
		return "printfeesconcessionreport";
	}

	@PostMapping("/searchFeesConcessionReport")
	public String searchFeesConcessionReport() {
		feesActionAdapter.searchFeesWaiveofforConcessionReport("concession");
		return "feesconcessionreport";
	}

	@GetMapping("/feesConcessionReport")
	public String feesConcessionReport() {
		standardActionAdapter.viewClasses();
		return "feesconcessionreport";
	}

	@PostMapping("/waiveOffFees")
	public String waiveOffFees() {
		feesActionAdapter.waiveOffFees();
		return studentFeePage();
	}

	@GetMapping("/feesReport")
	public String feesReport() {
		standardActionAdapter.viewClasses();
		feesActionAdapter.viewFees();
		return "feesreport";
	}

	@GetMapping("/feesStructure")
	public String feesStructure() {
		standardActionAdapter.viewClasses();
		feesActionAdapter.viewAllStudentsList();
		return "feesstructure";
	}

	@PostMapping("/deleteFeesCategory")
	public String deleteFeesCategory() {
		feesActionAdapter.deleteFeesCategory();
		return studentFeePage();
	}

	@PostMapping("/deleteMultiple")
	public String deleteMultiple() {
		 feesActionAdapter.deleteMultiple();
		return viewFees();
	}

	@GetMapping("/feesCollect")
	public String feesCollect() {
		feesActionAdapter.viewFees();
		feesActionAdapter.viewAllStudentsList();
		return "feesCollection";
	}

	@GetMapping("/feesCollectAllBranches")
	public String feesCollectAllBranches() {
		feesActionAdapter.viewFees();
		feesActionAdapter.viewAllBranchStudents();
		return "feesCollection";
	}

	@PostMapping("/addFeesParticular")
	public String addFeesParticular() {
		feesActionAdapter.addFeesParticular();
		return viewFees();
	}

	@GetMapping("/feesView")
	public String viewFees() {
		feesActionAdapter.viewFees();
		standardActionAdapter.viewClasses();
		feesActionAdapter.getFeesMonths();
		return "feesCategory";
	}

	private String studentFeePage() {
		if (studentActionAdapter.viewDetailsOfStudent()) {
			if (httpSession.getAttribute("userType").toString().equalsIgnoreCase("admin")) {
				return "student_details_feesstructure_admin";
			}if (httpSession.getAttribute("userType").toString().equalsIgnoreCase("feescollector")) {
				return "student_details_feesstructure_admin";
			}else if (!httpSession.getAttribute("userType").toString().equalsIgnoreCase("admin")) {
				return "student_details_feesstructure";
			} else {
				return "student_details_feesstructure";
			}
		} else {
			return "viewAll";
		}
	}
	
	
	@GetMapping("/feesDueStampFees")
	public String feesDueStampFees() {
		standardActionAdapter.viewClasses();
		return "feesstampdue";
	}
	
	@PostMapping("/odeleteMultiple")
	public String odeleteMultiple() {
		feesActionAdapter.odeleteMultiple();
		return otherviewFees();
	}
	
	@PostMapping("/addotherFeesParticular")
	public String addotherFeesParticular() {
		feesActionAdapter.addOtherFeesParticular();
		return otherviewFees();
	}
	
	@GetMapping("/otherFeesView")
	public String otherviewFees() {
		feesActionAdapter.viewOtherFees();
		standardActionAdapter.viewClasses();
		return "otherfeecategory";
	}
	
	@GetMapping("/otherfeesCollect")
	public String otherfeesCollect() {
		feesActionAdapter.viewOtherFees();
		feesActionAdapter.viewAllStudentsList();
		return "otherfeesCollection";
	}
	
	@GetMapping("/otherfeesReport")
	public String otherfeesReport() {
		standardActionAdapter.viewClasses();
		feesActionAdapter.viewOtherFees();
		return "otherfeesreport";
	}
	
	@GetMapping("/searchfeecategory")
	public void searchFeeCategory() {
			try {
				feesActionAdapter.getFeeCategory();
			} catch (IOException e) {
				e.printStackTrace();
			}
	}

	public void setHttpobjects(HttpServletRequest request, HttpServletResponse response) {
		this.request = request;
		this.response = response;
	}
	
	@PostMapping("/applyotherConcession")
	public String applyotherConcession() {
		feesActionAdapter.applyotherConcession();
		return studentotherFeePage();
	}
	
	private String studentotherFeePage() {
		if (studentActionAdapter.viewOtherFeesDetailsOfStudent()) {
			if (httpSession.getAttribute("userType").toString().equalsIgnoreCase("superadmin")) {
				return "student_details_other_feesstructure_admin";
			}else if (httpSession.getAttribute("userType").toString().equalsIgnoreCase("admin")) {
				return "student_details_other_feesstructure_admin";
			} else if (!httpSession.getAttribute("userType").toString().equalsIgnoreCase("admin")) {
				return "student_details_other_feesstructure";
			} else {
				return "student_details_other_feesstructure";
			}
		} else {
			return "viewAll";
		}
	}
	
	@GetMapping("/feesDueReportHeadWise")
	public String feesDueReportHeadWise() {
		standardActionAdapter.viewClasses();
		feesActionAdapter.viewFees();
		return "feesdueheadwisereport";
	}
	
	@GetMapping("/searchfeecategoryheadwise")
	public void searchFeeCategoryHeadWise() {
			try {
				feesActionAdapter.getFeeCategoryHeadWise();
			} catch (IOException e) {
				e.printStackTrace();
			}
	}

	@GetMapping("/defaulterReport")
	public String defaulterReport() {
		standardActionAdapter.viewClasses();
		feesActionAdapter.viewFees();
		return "defaultersreport";
	}

	@GetMapping("/dndReport")
	public String dndReport() {
		feesActionAdapter.getDndReport();
		return "dndreport";
	}
	
	@PostMapping("/deleteOtherFeesCategory")
	public String deleteOtherFeesCategory() {
		feesActionAdapter.deleteOtherFeesCategory();
		return studentotherFeePage();
	}
	
	@GetMapping("/feesReportDue")
	public String feesReportDue() {
		standardActionAdapter.viewClasses();
		feesActionAdapter.viewFees();
		return "feesreportdue";
	}
	
	@GetMapping("/searchOtherFeecategory")
	public void searchOtherFeeCategory() {
			try {
				feesActionAdapter.getOtherFeeCategory();
			} catch (IOException e) {
				e.printStackTrace();
			}
	}
	
	@GetMapping("/feesOutstanding")
	public String feesOutstanding() {
		standardActionAdapter.viewClasses();
		feesActionAdapter.viewFees();
		return "feesoutstanding";
	}
	
	@GetMapping("/bulkConcession")
	public String bulkConcession() {
		standardActionAdapter.viewClasses();
		feesActionAdapter.viewFees();
		return "bulkconcession";
	}
	
	
	@PostMapping("/applyBulkConcession")
	public String applyBulkConcession() {
		feesActionAdapter.applyBulkConcession();
		feesCollectionActionAdapter.getFeesReportDue();
		return "bulkconcession";
	}
	
	@GetMapping("/consolidatedFeesReportDue")
	public String consolidatedFeesReportDue() {
		standardActionAdapter.viewClasses();
		feesActionAdapter.viewFees();
		feesActionAdapter.viewOtherFees();
		return "consolidatedfeesreportdue";
	}

	@PostMapping("/searchConsolidatedFeesReportDue")
	public String searchConsolidatedFeesReportDue() {
		// Reload: other pages overwrite "otherfeescategory" in the session with class-wise lists
		feesActionAdapter.viewOtherFees();
		feesCollectionActionAdapter.getConsolidatedFeesReportDue();
		return "consolidatedfeesreportdue";
	}

	@PostMapping("/printConsolidatedFeesReportDue")
	public String printConsolidatedFeesReportDue() {
		loadConsolidatedFeesReportDueForPrint();
		return "printfeesDueReportdetails";
	}

	@PostMapping("/printConsolidatedFeesReportDueSlip")
	public String printConsolidatedFeesReportDueSlip() {
		loadConsolidatedFeesReportDueForPrint();
		return "printfeesDueReportSlip";
	}

	/**
	 * Re-runs the consolidated search when classes are posted; otherwise prints the
	 * "studentfeesreportlist" already stored in the session by the last search.
	 */
	private void loadConsolidatedFeesReportDueForPrint() {
		String[] selectedClasses = request.getParameterValues("classsearch");
		if (selectedClasses != null && selectedClasses.length > 0) {
			feesActionAdapter.viewOtherFees();
			feesCollectionActionAdapter.getConsolidatedFeesReportDue();
		}
	}

	@GetMapping("/feesCategoryClone")
	public String feesCategoryClone() {
		standardActionAdapter.viewClasses();
		return "feescategoryclone";
	}

	@PostMapping("/searchFeesCategoryClone")
	public String searchFeesCategoryClone() {
		standardActionAdapter.viewClasses();
		feesActionAdapter.filterFeesCategoryByClass();
		return "feescategoryclone";
	}

	@PostMapping("/cloneFeesCategory")
	public String cloneFeesCategory() {
		feesActionAdapter.cloneFeesCategory();
		return searchFeesCategoryClone();
	}

	@GetMapping("/otherFeesCategoryClone")
	public String otherFeesCategoryClone() {
		standardActionAdapter.viewClasses();
		return "otherfeescategoryclone";
	}

	@PostMapping("/searchOtherFeesCategoryClone")
	public String searchOtherFeesCategoryClone() {
		standardActionAdapter.viewClasses();
		feesActionAdapter.filterOtherFeesCategoryByClass();
		return "otherfeescategoryclone";
	}

	@PostMapping("/cloneOtherFeesCategory")
	public String cloneOtherFeesCategory() {
		feesActionAdapter.cloneOtherFeesCategory();
		return searchOtherFeesCategoryClone();
	}

	@GetMapping("/bulkConcessionImport")
	public String bulkConcessionImport() {
		httpSession.removeAttribute("concessionimportresult");
		return "bulkconcessionimport";
	}

	@PostMapping(value = "/importBulkConcession", consumes = "multipart/form-data")
	public String importBulkConcession(@RequestParam("fileToImport") MultipartFile uploadedFile) {
		feesActionAdapter.importBulkConcession(uploadedFile);
		return "bulkconcessionimport";
	}

	@GetMapping("/downloadConcessionImportTemplate")
	public ResponseEntity<byte[]> downloadConcessionImportTemplate() throws IOException {
		return excelResponse(feesActionAdapter.getConcessionImportTemplate(), "bulkconcessiontemplate.xlsx");
	}

	@GetMapping("/downloadConcessionImportErrors")
	public ResponseEntity<byte[]> downloadConcessionImportErrors() throws IOException {
		return excelResponse(feesActionAdapter.getConcessionImportErrorFile(), "bulkconcessionerrors.xlsx");
	}

	private ResponseEntity<byte[]> excelResponse(byte[] content, String fileName) {
		return ResponseEntity.ok()
				.header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\"" + fileName + "\"")
				.contentType(MediaType.parseMediaType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet"))
				.body(content);
	}
}
