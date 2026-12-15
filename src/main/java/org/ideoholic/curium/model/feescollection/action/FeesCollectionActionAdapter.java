package org.ideoholic.curium.model.feescollection.action;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.ideoholic.curium.dto.ResultResponse;
import org.ideoholic.curium.model.feescategory.dto.Feescategory;
import org.ideoholic.curium.model.feescategory.dto.OtherFeecategory;
import org.ideoholic.curium.model.feescollection.dto.AddFeesCollectionDto;
import org.ideoholic.curium.model.feescollection.dto.CancelledReceiptsDto;
import org.ideoholic.curium.model.feescollection.dto.CancelledReceiptsResponseDto;
import org.ideoholic.curium.model.feescollection.dto.DetailsResponseDto;
import org.ideoholic.curium.model.feescollection.dto.FeesCategoryDto;
import org.ideoholic.curium.model.feescollection.dto.FeesCategoryResponseDto;
import org.ideoholic.curium.model.feescollection.dto.FeesDashboardResponseDto;
import org.ideoholic.curium.model.feescollection.dto.FeesDetailsResponseDto;
import org.ideoholic.curium.model.feescollection.dto.FeesReportDto;
import org.ideoholic.curium.model.feescollection.dto.Otherreceiptinfo;
import org.ideoholic.curium.model.feescollection.dto.Receiptinfo;
import org.ideoholic.curium.model.feescollection.dto.StampFeeDto;
import org.ideoholic.curium.model.feescollection.dto.StampFeeResponseDto;
import org.ideoholic.curium.model.feescollection.dto.StudentFeesDto;
import org.ideoholic.curium.model.feescollection.dto.StudentFeesReport;
import org.ideoholic.curium.model.feescollection.dto.Studentotherfeesreport;
import org.ideoholic.curium.model.feescollection.service.FeesCollectionService;
import org.ideoholic.curium.model.sendsms.service.SmsService;
import org.ideoholic.curium.model.std.dto.ClassesHierarchyDto;
import org.ideoholic.curium.model.std.dto.Classsec;
import org.ideoholic.curium.model.std.service.StandardService;
import org.ideoholic.curium.util.Constants;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

@Service
public class FeesCollectionActionAdapter {

    @Autowired
    private HttpServletRequest request;

    @Autowired
    private HttpServletResponse response;

    @Autowired
    private HttpSession httpSession;
    
    @Autowired
	private StandardService standardService;
    
    @Autowired
	private SmsService smsService;

    private String BRANCHID = "branchid";
    private String USERID = "userloginid";
    private String USERNAME = "username";
    private String CURRENTACADEMICYEAR = "currentAcademicYear";

    /** Default radio selections on the fees report page. */
    private static final String DEFAULT_CLASS_SCOPE = "SINGLE";
    private static final String DEFAULT_FEE_SCOPE = "ALL";



    public void getFeesReport() {
        FeesCollectionService feesCollectionService = new FeesCollectionService(request, response, standardService, smsService);

        String classScope = valueOrDefault(request.getParameter("classScope"), DEFAULT_CLASS_SCOPE);
        String feeScope = valueOrDefault(request.getParameter("feeScope"), DEFAULT_FEE_SCOPE);

        // Both lists are loaded into the session when the fees report page is opened
        @SuppressWarnings("unchecked")
        List<Classsec> allClasses = (List<Classsec>) httpSession.getAttribute("classdetailslist");
        @SuppressWarnings("unchecked")
        List<Feescategory> allFeeCategories = (List<Feescategory>) httpSession.getAttribute("feescategory");

        FeesReportDto dto = new FeesReportDto();
        dto.setAcademicYear(request.getParameter("academicyear"));
        dto.setStudentType(request.getParameter("studenttype"));
        dto.setAddClass(feesCollectionService.resolveClassSelection(
                request.getParameterValues("classsearch"), classScope, allClasses));
        dto.setFeesCat(feesCollectionService.resolveFeesCategorySelection(
                request.getParameterValues("feescategory"), feeScope, allFeeCategories));

        ResultResponse resultResponse = feesCollectionService.getFeesReport(dto, httpSession.getAttribute(BRANCHID).toString(), httpSession.getAttribute(CURRENTACADEMICYEAR).toString());
        httpSession.setAttribute("studentfeesreportlist", resultResponse.getResultList());

        // Sent back so the page re-opens with the same selections
        request.setAttribute("selectedClassList", dto.getAddClass());
        request.setAttribute("selectedFeesCategoryList", dto.getFeesCat());
        request.setAttribute("classScope", classScope);
        request.setAttribute("feeScope", feeScope);
    }

    private static String valueOrDefault(String value, String defaultValue) {
        return (value == null || value.trim().isEmpty()) ? defaultValue : value;
    }

    public void undoFeesReceipt() {
    	FeesCollectionService feesCollectionService = new FeesCollectionService(request, response, standardService, smsService);

        String receiptId = request.getParameter("id");
        
        ResultResponse resultResponse = feesCollectionService.undoFeesReceipt(receiptId, httpSession.getAttribute(Constants.CURRENTACADEMICYEAR).toString());
        request.setAttribute("cancelreceiptresult", resultResponse.isSuccess());
    }

    public void viewCancelledReceipts() {
        FeesCollectionService feesCollectionService = new FeesCollectionService(request, response, standardService, smsService);

        CancelledReceiptsDto dto = new CancelledReceiptsDto();
        dto.setBranchId(request.getParameter("selectedbranchid"));
        dto.setToDate(request.getParameter("todate"));
        dto.setFromDate(request.getParameter("fromdate"));
        dto.setOneDay(request.getParameter("oneday"));

        CancelledReceiptsResponseDto responseDto = feesCollectionService.viewCancelledReceipts(dto, httpSession.getAttribute(Constants.BRANCHID).toString());
        httpSession.setAttribute("feesdetailsbranchname", responseDto.getFeesDetailsBranchName());
        httpSession.setAttribute("searchfeesdetailslistcancelled", responseDto.getFeesDetailsList());
        httpSession.setAttribute("sumofdetailsfeescancelled", responseDto.getSumOfFees());
        httpSession.setAttribute("dayonecancel", responseDto.getDayOneCancel());
        httpSession.setAttribute("datefromcancel", responseDto.getDateFromCancel());
        httpSession.setAttribute("datetocancel", responseDto.getDateToCancel());
    }

    public void getStampFees() {
        FeesCollectionService feesCollectionService = new FeesCollectionService(request, response, standardService, smsService);

        StampFeeDto dto = new StampFeeDto();
        dto.setAcademicYear(request.getParameter("academicyear"));
        dto.setId(request.getParameter("studentId"));
        dto.setStudentName(request.getParameter("studentname"));
        dto.setAdmissionNo(request.getParameter("admissionno"));
        dto.setClassAndSec(request.getParameter("classandsec"));
        dto.setStudentId(request.getParameter("studentId"));
        dto.setDateOfFees(request.getParameter("dateoffees"));
        dto.setFatherName(request.getParameter("fathername"));

        StampFeeResponseDto responseDto = feesCollectionService.getStampFees(dto, httpSession.getAttribute(Constants.CURRENTACADEMICYEAR).toString());
        request.setAttribute("studentfeesdetailspreviousyear", responseDto.getPreviousYearFeesMap());
        request.setAttribute("previousyear", responseDto.getPreviousYear());
        request.setAttribute("studentfeesdetails", responseDto.getFeesMap());
        request.setAttribute("studentNameDetails", responseDto.getStudentNameDetails());
        request.setAttribute("admnoDetails", responseDto.getAdmNoDetails());
        request.setAttribute("classandsecDetails", responseDto.getClassAndSecDetails());
        request.setAttribute("studentIdDetails", responseDto.getStudentIdDetails());
        request.setAttribute("dateoffeesDetails", responseDto.getDateOfFeesDetails());
        request.setAttribute("fatherNameDetails", responseDto.getFatherName());
        request.setAttribute("feesSequenceGroup", responseDto.getFeesSequenceGroupMap());
        request.setAttribute("feesSequenceOrder", responseDto.getFeesSequenceOrderMap());
    }

    public void getFeesDetails() {
        FeesCollectionService feesCollectionService = new FeesCollectionService(request, response, standardService, smsService);

        FeesReportDto dto = new FeesReportDto();
        dto.setStudentId(request.getParameter("studentId"));
        dto.setAcademicYear(request.getParameter("academicyear"));

        FeesDetailsResponseDto responseDto = feesCollectionService.getFeesDetails(dto);
        request.setAttribute("receiptinfo", responseDto.getReceiptInfo());
        request.setAttribute("feesstructure", responseDto.getFeesStructure());
        request.setAttribute("sumoffees", responseDto.getTotalSum());
        request.setAttribute("dueamount", responseDto.getDueAmount());
        request.setAttribute("totalfees", responseDto.getTotalFeesAmount());
        request.setAttribute("academicPerYear", responseDto.getAcademicPerYear());
        request.setAttribute("currentAcademicYear", responseDto.getCurrentAcademicYear());
    }

    public void previewFeesDetails() {
        FeesCollectionService feesCollectionService = new FeesCollectionService(request, response, standardService, smsService);

        String sId = request.getParameter("sid");
        String receiptNo = request.getParameter("id");

        DetailsResponseDto responseDto = feesCollectionService.previewFeesDetails(sId, receiptNo, httpSession.getAttribute(Constants.CURRENTACADEMICYEAR).toString());
        httpSession.setAttribute("student", responseDto.getStudent());
        request.setAttribute("receiptdate", responseDto.getReceiptDate());
        request.setAttribute("receiptinfo", responseDto.getReceiptInfo());
        request.setAttribute("feescatmap", responseDto.getFeeCatMap());
        request.setAttribute("duplicate", responseDto.getDuplicate());
    }

    public void previewDetails() {
        FeesCollectionService feesCollectionService = new FeesCollectionService(request, response, standardService, smsService);

        String receiptNumber = request.getParameter("id");
        String duplicate = request.getParameter("duplicate");

        DetailsResponseDto responseDto = feesCollectionService.previewDetails(receiptNumber, duplicate, httpSession.getAttribute(Constants.CURRENTACADEMICYEAR).toString());
        httpSession.setAttribute("parents", responseDto.getParents());
        httpSession.setAttribute("student", responseDto.getStudent());
        request.setAttribute("receiptdate", responseDto.getReceiptDate());
        request.setAttribute("receiptinfo", responseDto.getReceiptInfo());
        request.setAttribute("feescatmap", responseDto.getFeeCatMap());
        request.setAttribute("duplicate", responseDto.getDuplicate());
        request.setAttribute("user", responseDto.getUserLogin());
        httpSession.setAttribute("grandTotal", responseDto.getGrandTotal());
        request.setAttribute("narrationreceipt", responseDto.getNarration());
    }

    public void getotherStampFees() {
        FeesCollectionService feesCollectionService = new FeesCollectionService(request, response, standardService, smsService);

        StampFeeDto dto = new StampFeeDto();
        dto.setAcademicYear(request.getParameter("academicyear"));
        dto.setStudentId(request.getParameter("studentId"));
        dto.setStudentName(request.getParameter("studentname"));
        dto.setAdmissionNo(request.getParameter("admissionno"));
        dto.setClassAndSec(request.getParameter("classandsec"));
        dto.setDateOfFees(request.getParameter("dateoffees"));
        StampFeeResponseDto responseDto = feesCollectionService.getotherStampFees(dto, httpSession.getAttribute(Constants.CURRENTACADEMICYEAR).toString());
        request.setAttribute("studentotherfeesdetails", responseDto.getOtherFeesMap());
        request.setAttribute("studentNameDetails", responseDto.getStudentNameDetails());
        request.setAttribute("admnoDetails", responseDto.getAdmNoDetails());
        request.setAttribute("classandsecDetails", responseDto.getClassAndSecDetails());
        request.setAttribute("studentIdDetails", responseDto.getStudentIdDetails());
        request.setAttribute("dateoffeesDetails", responseDto.getDateOfFeesDetails());
    }

    public void getotherFeesDetails() {
        FeesCollectionService feesCollectionService = new FeesCollectionService(request, response, standardService, smsService);

        FeesReportDto dto = new FeesReportDto();
        dto.setStudentId(request.getParameter("studentId"));
        dto.setAcademicYear(request.getParameter("academicyear"));

        FeesDetailsResponseDto responseDto = feesCollectionService.getotherFeesDetails(dto);
        request.setAttribute("receiptinfo", responseDto.getReceiptInfo());
        httpSession.setAttribute("feesstructure", responseDto.getFeesStructure());
        httpSession.setAttribute("sumoffees", responseDto.getTotalSum());
        httpSession.setAttribute("dueamount", responseDto.getDueAmount());
        httpSession.setAttribute("totalfees", responseDto.getTotalFeesAmount());
        httpSession.setAttribute("academicPerYear", responseDto.getAcademicPerYear());
        httpSession.setAttribute(Constants.CURRENTACADEMICYEAR, responseDto.getCurrentAcademicYear());
    }

    public void getotherFeesReport() {
        FeesCollectionService feesCollectionService = new FeesCollectionService(request, response, standardService, smsService);

        FeesReportDto dto = new FeesReportDto();
        dto.setAcademicYear(request.getParameter("academicyear"));
        dto.setFeesCat(request.getParameterValues("otherfeescategory"));
        dto.setAddClass(request.getParameterValues("classsearch"));

        ResultResponse resultResponse = feesCollectionService.getotherFeesReport(dto, httpSession.getAttribute(Constants.BRANCHID).toString(), httpSession.getAttribute(Constants.CURRENTACADEMICYEAR).toString());
        httpSession.setAttribute("studentotherfeesreportlist", resultResponse.getResultList());
    }

    public void otherpreviewDetails() {
        FeesCollectionService feesCollectionService = new FeesCollectionService(request, response, standardService, smsService);

        String receiptNumber = request.getParameter("id");
        String duplicate = request.getParameter("duplicate");

        DetailsResponseDto responseDto = feesCollectionService.otherpreviewDetails(receiptNumber, duplicate, httpSession.getAttribute(Constants.CURRENTACADEMICYEAR).toString());
        httpSession.setAttribute("parents", responseDto.getParents());
        httpSession.setAttribute("student", responseDto.getStudent());
        request.setAttribute("receiptdate", responseDto.getReceiptDate());
        request.setAttribute("receiptinfo", responseDto.getOtherReceiptInfo());
        request.setAttribute("feescatmap", responseDto.getFeeCatMap());
        request.setAttribute("duplicate", responseDto.getDuplicate());
        request.setAttribute("user", responseDto.getUserLogin());
        httpSession.setAttribute("grandTotal", responseDto.getGrandTotal());
    }

    public void searchOtherFeesCollection() {
        FeesCollectionService feesCollectionService = new FeesCollectionService(request, response, standardService, smsService);

        CancelledReceiptsDto dto = new CancelledReceiptsDto();
        dto.setBranchId(request.getParameter("selectedbranchid"));
        dto.setToDate(request.getParameter("todate"));
        dto.setFromDate(request.getParameter("fromdate"));
        dto.setOneDay(request.getParameter("oneday"));
        dto.setModeOfPayment(request.getParameter("modeofpayment"));

        CancelledReceiptsResponseDto responseDto = feesCollectionService.searchOtherFeesCollection(dto, httpSession.getAttribute(Constants.BRANCHID).toString());
        httpSession.setAttribute("feesdetailsbranchname", responseDto.getFeesDetailsBranchName());
        httpSession.setAttribute("dayone", responseDto.getDayOneCancel());
        httpSession.setAttribute("datefrom", responseDto.getDateFromCancel());
        httpSession.setAttribute("dateto", responseDto.getDateToCancel());
        httpSession.setAttribute("searchotherfeesdetailslist", responseDto.getFeesMap());
        httpSession.setAttribute("sumofotherdetailsfees", responseDto.getSumOfFees());
    }

    public void previewOtherFeesDetails() {
        FeesCollectionService feesCollectionService = new FeesCollectionService(request, response, standardService, smsService);

        String sId= request.getParameter("sid");
        String receiptNo = request.getParameter("id");

        DetailsResponseDto responseDto = feesCollectionService.previewOtherFeesDetails(sId, receiptNo, httpSession.getAttribute(Constants.CURRENTACADEMICYEAR).toString());
        httpSession.setAttribute("student", responseDto.getStudent());
        request.setAttribute("receiptdate", responseDto.getReceiptDate());
        request.setAttribute("receiptinfo", responseDto.getOtherReceiptInfo());
        request.setAttribute("feescatmap", responseDto.getFeeCatMap());
        request.setAttribute("duplicate", responseDto.getDuplicate());
    }

    public void cancelOtherFeesReceipt() {
        FeesCollectionService feesCollectionService = new FeesCollectionService(request, response, standardService, smsService);

        String receiptId = request.getParameter("receiptid");
        String journalId = request.getParameter("journalid");
        String feesReceiptId = request.getParameter("id");

        ResultResponse resultResponse = feesCollectionService.cancelOtherFeesReceipt(receiptId, journalId, feesReceiptId, httpSession.getAttribute(Constants.CURRENTACADEMICYEAR).toString());
        request.setAttribute("cancelreceiptresult", resultResponse.isSuccess());
    }

    public void getFeesDetailsDashBoard() {
        FeesCollectionService feesCollectionService = new FeesCollectionService(request, response, standardService, smsService);
        
        ResultResponse resultResponse = standardService.viewClasses(httpSession.getAttribute(Constants.BRANCHID).toString());
        httpSession.setAttribute("classdetailslist", resultResponse.getResultList());

        ClassesHierarchyDto dto = new ClassesHierarchyDto();
        dto.setSelectedBranchId(request.getParameter("selectedbranchid"));
        dto.setClasssecList((List<Classsec>)httpSession.getAttribute("classdetailslist"));

        FeesDashboardResponseDto responseDto = feesCollectionService.getFeesDetailsDashBoard(dto, httpSession.getAttribute(Constants.BRANCHID).toString(), httpSession.getAttribute(Constants.CURRENTACADEMICYEAR).toString());
        request.setAttribute("totalFeesAmountDashBoard", responseDto.getTotalFeesAmount());
        request.setAttribute("totalPaidAmountDashBoard", responseDto.getTotalPaidAmount());
        request.setAttribute("totalDueAmountDashBoard", responseDto.getTotalDueAmount());
        httpSession.setAttribute("feesdetailsbranchname", responseDto.getBranchIdName());
        httpSession.setAttribute("sumOfFeesDaily", responseDto.getSumOfFeesDaily());
        httpSession.setAttribute("sumOfFeesMonthly", responseDto.getSumOfFeesMonthly());
        httpSession.setAttribute("Currentmonth", responseDto.getCurrentMonth());
    }

    public void getDefaultersReport() {
        FeesCollectionService feesCollectionService = new FeesCollectionService(request, response, standardService, smsService);

        FeesReportDto dto = new FeesReportDto();
        dto.setAcademicYear(request.getParameter("academicyear"));
        dto.setFeesCat(request.getParameterValues("feescategory"));
        dto.setAddClass(request.getParameterValues("classsearch"));

        ResultResponse resultResponse = feesCollectionService.getDefaultersReport(dto, httpSession.getAttribute(Constants.BRANCHID).toString(), httpSession.getAttribute(Constants.CURRENTACADEMICYEAR).toString());
        httpSession.setAttribute("studentfeesreportlist", resultResponse.getResultList());
    }

    public void getFeesReportDue() {
        FeesCollectionService feesCollectionService = new FeesCollectionService(request, response, standardService, smsService);

        // No default here: bulk concession and print also call this method without a feeScope,
        // and they must keep using only the ticked fee categories
        String feeScope = request.getParameter("feeScope");
        @SuppressWarnings("unchecked")
        List<Feescategory> allFeeCategories = (List<Feescategory>) httpSession.getAttribute("feescategory");

        FeesReportDto dto = new FeesReportDto();
        dto.setAcademicYear(request.getParameter("academicyear"));
        dto.setFeesCat(feesCollectionService.resolveFeesCategorySelection(
                request.getParameterValues("feescategory"), feeScope, allFeeCategories));
        dto.setAddClass(request.getParameterValues("classsearch"));

        ResultResponse resultResponse = feesCollectionService.getFeesReportDue(dto, httpSession.getAttribute(Constants.BRANCHID).toString(), httpSession.getAttribute(Constants.CURRENTACADEMICYEAR).toString());
        httpSession.setAttribute("studentfeesreportlist", resultResponse.getResultList());
        request.setAttribute("selectedFeesCategoryList", dto.getFeesCat());
        request.setAttribute("selectedClassList", dto.getAddClass());
        request.setAttribute("deadline", request.getParameter("deadline"));
        request.setAttribute("feeScope", feeScope);
    }

    public void getFeesStampDueReport() {
        FeesCollectionService feesCollectionService = new FeesCollectionService(request, response, standardService, smsService);

        FeesReportDto dto = new FeesReportDto();
        dto.setAcademicYear(request.getParameter("academicyear"));
        dto.setAddClass(request.getParameterValues("classsearch"));

        ResultResponse resultResponse = feesCollectionService.getFeesStampDueReport(dto, httpSession.getAttribute(Constants.BRANCHID).toString(), httpSession.getAttribute(Constants.CURRENTACADEMICYEAR).toString());
        httpSession.setAttribute("studentfeesreportlist", resultResponse.getResultList());
    }

    public boolean printOtherDataForFees() {
        FeesCollectionService feesCollectionService = new FeesCollectionService(request, response, standardService, smsService);

        CancelledReceiptsDto dto = new CancelledReceiptsDto();
        dto.setFeesIds(request.getParameterValues("feesIDs"));
        dto.setToDate(request.getParameter("todate"));
        dto.setFromDate(request.getParameter("fromdate"));
        dto.setOneDay(request.getParameter("oneday"));

        CancelledReceiptsResponseDto responseDto = feesCollectionService.printOtherDataForFees(dto);
        request.setAttribute("feesmap", responseDto.getFeesMap());
        request.setAttribute("sumofdetailsfees", responseDto.getSumOfFees());
        httpSession.setAttribute("daterangefeescollection", responseDto.getDateToCancel());

        return responseDto.isSuccess();
    }

    public void viewCancelledOtherFeesReceipts() {
        FeesCollectionService feesCollectionService = new FeesCollectionService(request, response, standardService, smsService);

        CancelledReceiptsDto dto = new CancelledReceiptsDto();
        dto.setBranchId(request.getParameter("selectedbranchid"));
        dto.setToDate(request.getParameter("todate"));
        dto.setFromDate(request.getParameter("fromdate"));
        dto.setOneDay(request.getParameter("oneday"));

        CancelledReceiptsResponseDto responseDto = feesCollectionService.viewCancelledOtherFeesReceipts(dto, httpSession.getAttribute(Constants.BRANCHID).toString());
        httpSession.setAttribute("feesdetailsbranchname", responseDto.getFeesDetailsBranchName());
        httpSession.setAttribute("dayonecancel", responseDto.getDayOneCancel());
        httpSession.setAttribute("datefromcancel", responseDto.getDateFromCancel());
        httpSession.setAttribute("datetocancel", responseDto.getDateToCancel());
        httpSession.setAttribute("searchfeesdetailslistcancelled", responseDto.getOtherfeesDetailsList());
        httpSession.setAttribute("sumofdetailsfeescancelled", responseDto.getSumOfFees());
    }

    public void getFeesCollectionCategory() {
        FeesCollectionService feesCollectionService = new FeesCollectionService(request, response, standardService, smsService);

        FeesCategoryDto dto = new FeesCategoryDto();
        dto.setBranchId(request.getParameter("selectedbranchid"));
        dto.setToDate(request.getParameter("todate"));
        dto.setFromDate(request.getParameter("fromdate"));
        dto.setToDateOtherFees(request.getParameter("todate"));
        dto.setFromDateOtherFees(request.getParameter("fromdate"));
        dto.setOneDayOtherFees(request.getParameter("oneday"));

        FeesCategoryResponseDto responseDto = feesCollectionService.getFeesCollectionCategory(dto, httpSession.getAttribute(Constants.BRANCHID).toString());
        httpSession.setAttribute("feesdetailsbranchname", responseDto.getFeesDetailsBranchName());
        httpSession.setAttribute("dayone", responseDto.getDayOne());
        httpSession.setAttribute("datefrom", responseDto.getDateFrom());
        httpSession.setAttribute("dateto", responseDto.getDateTo());
        httpSession.setAttribute("feeCategoryCollectionMap", responseDto.getFeeCategoryCollectionMapReport());
        httpSession.setAttribute("feesbycash", responseDto.getFeesByCash());
        httpSession.setAttribute("feesbybank", responseDto.getFeesByBank());
        httpSession.setAttribute("feesbycashotherfees", responseDto.getFeesByCashOtherFees());
        httpSession.setAttribute("feesbycashotherfees", responseDto.getFeesByBankOtherFees());
    }

    public boolean downlaod() {
        FeesCollectionService feesCollectionService = new FeesCollectionService(request, response, standardService, smsService);

        ResultResponse resultResponse = feesCollectionService.downlaod();

        return resultResponse.isSuccess();
    }

    public void exportDataForStudentsOtherFeesReport() {
        FeesCollectionService feesCollectionService = new FeesCollectionService(request, response, standardService, smsService);

        StudentFeesDto dto = new StudentFeesDto();
        dto.setStudentotherfeesreportList((List<Studentotherfeesreport>) httpSession.getAttribute("studentotherfeesreportlist"));

        ResultResponse resultResponse = feesCollectionService.exportDataForStudentsOtherFeesReport(dto);
    }

    public void printFeesDueHeadWiseReport() {
        FeesCollectionService feesCollectionService = new FeesCollectionService(request, response, standardService, smsService);

        StudentFeesDto dto = new StudentFeesDto();
        dto.setStudentFeesReportList((List<StudentFeesReport>) httpSession.getAttribute("studentfeesreportlist"));

        feesCollectionService.printFeesDueHeadWiseReport(dto);
    }

    public void cancelFeesReceipt() {
        FeesCollectionService feesCollectionService = new FeesCollectionService(request, response, standardService, smsService);

        String receiptId = request.getParameter("receiptid");
        String journalId = request.getParameter("journalid");
        String feesReceiptId = request.getParameter("id");

        ResultResponse resultResponse = feesCollectionService.cancelFeesReceipt(receiptId, journalId, feesReceiptId, httpSession.getAttribute(Constants.CURRENTACADEMICYEAR).toString());
        request.setAttribute("cancelreceiptresult", resultResponse.isSuccess());
    }

    public void exportDataForStudentsFeesReport() {
        FeesCollectionService feesCollectionService = new FeesCollectionService(request, response, standardService, smsService);

        StudentFeesDto dto = new StudentFeesDto();
        dto.setStudentFeesReportList((List<StudentFeesReport>) httpSession.getAttribute("studentfeesreportlist"));

        ResultResponse resultResponse = feesCollectionService.exportDataForStudentsFeesReport(dto);
    }

    public Receiptinfo add() {
        FeesCollectionService feesCollectionService = new FeesCollectionService(request, response, standardService, smsService);

        AddFeesCollectionDto dto = new AddFeesCollectionDto();
        dto.setStudentId(request.getParameter("studentIdDetails"));
        dto.setAmountPaying(request.getParameterValues("amountpaying"));
        dto.setFineAmount(request.getParameter("fineamount"));
        dto.setMiscAmount(request.getParameter("miscamount"));
        dto.setStudentSfsIds(request.getParameterValues("studentsfsids"));
        dto.setPaymentMethod(request.getParameter("paymentmethod"));
        dto.setAckNo(request.getParameter("ackno"));
        dto.setTransferDate(request.getParameter("transferdate"));
        dto.setTransferBankName(request.getParameter("transferbankname"));
        dto.setChequeNo(request.getParameter("chequeno"));
        dto.setChequeDate(request.getParameter("chequedate"));
        dto.setChequeBankName(request.getParameter("chequebankname"));
        dto.setAcademicYear(request.getParameter("academicyear"));
        dto.setDateOfFeesDetails(request.getParameter("dateoffeesDetails"));
        dto.setClassAndSecDetails(request.getParameter("classandsecDetails"));
        dto.setNarrationReceipt(request.getParameter("narrationreceipt"));

        Receiptinfo receiptinfo = feesCollectionService.add(dto, httpSession.getAttribute(Constants.CURRENTACADEMICYEAR).toString(), httpSession.getAttribute(Constants.BRANCHID).toString(), httpSession.getAttribute(Constants.USERID).toString(), httpSession.getAttribute(Constants.USERNAME).toString());
        return receiptinfo;
    }

    public void preview(Receiptinfo receiptInfo) {
        FeesCollectionService feesCollectionService = new FeesCollectionService(request, response, standardService, smsService);

        DetailsResponseDto responseDto = feesCollectionService.preview(receiptInfo, httpSession.getAttribute(Constants.CURRENTACADEMICYEAR).toString());
        httpSession.setAttribute("student", responseDto.getStudent());
        request.setAttribute("receiptdate", responseDto.getReceiptDate());
        request.setAttribute("receiptinfo", responseDto.getReceiptInfo());
        request.setAttribute("feescatmap", responseDto.getFeeCatMap());
        request.setAttribute("narrationreceipt", responseDto.getNarration());
    }

    public Otherreceiptinfo addother() {
        FeesCollectionService feesCollectionService = new FeesCollectionService(request, response, standardService, smsService);

        AddFeesCollectionDto dto = new AddFeesCollectionDto();
        dto.setStudentId(request.getParameter("studentIdDetails"));
        dto.setAmountPaying(request.getParameterValues("amountpaying"));
        dto.setFine(request.getParameterValues("fine"));
        dto.setStudentSfsIds(request.getParameterValues("studentsfsids"));
        dto.setPaymentMethod(request.getParameter("paymentmethod"));
        dto.setAckNo(request.getParameter("ackno"));
        dto.setTransferDate(request.getParameter("transferdate"));
        dto.setTransferBankName(request.getParameter("transferbankname"));
        dto.setChequeNo(request.getParameter("chequeno"));
        dto.setChequeDate(request.getParameter("chequedate"));
        dto.setChequeBankName(request.getParameter("chequebankname"));
        dto.setAcademicYear(request.getParameter("academicyear"));
        dto.setDateOfFeesDetails(request.getParameter("dateoffeesDetails"));
        dto.setClassAndSecDetails(request.getParameter("classandsecDetails"));

        Otherreceiptinfo otherreceiptinfo = feesCollectionService.addother(dto, httpSession.getAttribute(Constants.CURRENTACADEMICYEAR).toString(), httpSession.getAttribute(Constants.BRANCHID).toString(), httpSession.getAttribute(Constants.USERID).toString(), httpSession.getAttribute(Constants.USERNAME).toString());
        return otherreceiptinfo;
    }

    public void otherpreview(Otherreceiptinfo receiptInfo) {
        FeesCollectionService feesCollectionService = new FeesCollectionService(request, response, standardService, smsService);

        DetailsResponseDto responseDto = feesCollectionService.otherpreview(receiptInfo, httpSession.getAttribute(Constants.CURRENTACADEMICYEAR).toString());
        httpSession.setAttribute("student", responseDto.getStudent());
        request.setAttribute("receiptdate", responseDto.getReceiptDate());
        request.setAttribute("receiptinfo", responseDto.getOtherReceiptInfo());
        request.setAttribute("feescatmap", responseDto.getFeeCatMap());
    }

	public boolean readFileForFees(MultipartFile uploadedFiles) throws FileNotFoundException, IOException {
		FeesCollectionService feesCollectionService = new FeesCollectionService(request, response, standardService, smsService);
		ResultResponse result = feesCollectionService.readFileForFees(uploadedFiles);
		return result.isSuccess();
	}

	public Receiptinfo feesPaymentTypeModify() {
        FeesCollectionService feesCollectionService = new FeesCollectionService(request, response, standardService, smsService);

        AddFeesCollectionDto dto = new AddFeesCollectionDto();
        dto.setStudentId(request.getParameter("receiptnumber"));
        dto.setPaymentMethod(request.getParameter("paymentmethod"));
        dto.setAckNo(request.getParameter("ackno"));
        dto.setTransferDate(request.getParameter("transferdate"));
        dto.setTransferBankName(request.getParameter("transferbankname"));
        dto.setChequeNo(request.getParameter("chequeno"));
        dto.setChequeDate(request.getParameter("chequedate"));
        dto.setChequeBankName(request.getParameter("chequebankname"));
        
        Receiptinfo receiptinfo = feesCollectionService.feesPaymentTypeModify(dto, httpSession.getAttribute(Constants.CURRENTACADEMICYEAR).toString(), httpSession.getAttribute(Constants.BRANCHID).toString(), httpSession.getAttribute(Constants.USERID).toString(), httpSession.getAttribute(Constants.USERNAME).toString());
        return receiptinfo;
    }

	public void getFeesReportOutstanding() {
        FeesCollectionService feesCollectionService = new FeesCollectionService(request, response, standardService, smsService);

        FeesReportDto dto = new FeesReportDto();
        dto.setAcademicYearArray(request.getParameterValues("academicyear"));
        dto.setAddClass(request.getParameterValues("classsearch"));
        													  	
        ResultResponse resultResponse = feesCollectionService.getFeesReportOutsanding(dto, httpSession.getAttribute(Constants.BRANCHID).toString(), httpSession.getAttribute(Constants.CURRENTACADEMICYEAR).toString());
        httpSession.setAttribute("studentfeesreportlist", resultResponse.getResultList());
    }
	
	public void getConsolidatedFeesReportDue() {
        FeesCollectionService feesCollectionService = new FeesCollectionService(request, response, standardService, smsService);

        String feeScope = request.getParameter("feeScope");
        @SuppressWarnings("unchecked")
        List<Feescategory> allFeeCategories = (List<Feescategory>) httpSession.getAttribute("feescategory");
        @SuppressWarnings("unchecked")
        List<OtherFeecategory> otherFeeCategories = (List<OtherFeecategory>) httpSession.getAttribute("otherfeescategory");

        FeesReportDto dto = new FeesReportDto();
        dto.setAcademicYear(request.getParameter("academicyear"));
        dto.setFeesCat(feesCollectionService.resolveFeesCategorySelection(
                request.getParameterValues("feescategory"), feeScope, allFeeCategories));
        dto.setAddClass(request.getParameterValues("classsearch"));

        // FEW: only the ticked other fees categories; otherwise every loaded other fees category
        List<String> otherFeesCat = new ArrayList<>();
        if ("FEW".equalsIgnoreCase(feeScope)) {
            String[] selectedOtherFeesCat = request.getParameterValues("otherfeescategory");
            if (selectedOtherFeesCat != null) {
                otherFeesCat.addAll(Arrays.asList(selectedOtherFeesCat));
            }
        } else if (otherFeeCategories != null) {
            for (OtherFeecategory otherFeeCategory : otherFeeCategories) {
                if (otherFeeCategory != null && otherFeeCategory.getIdfeescategory() != null) {
                    otherFeesCat.add(String.valueOf(otherFeeCategory.getIdfeescategory()));
                }
            }
        }

        ResultResponse resultResponse = feesCollectionService.getConsolidatedFeesReportDue(dto, otherFeesCat.toArray(new String[0]),
                httpSession.getAttribute(BRANCHID).toString(), httpSession.getAttribute(CURRENTACADEMICYEAR).toString());
        httpSession.setAttribute("studentfeesreportlist", resultResponse.getResultList());
        request.setAttribute("selectedFeesCategoryList", dto.getFeesCat());
        request.setAttribute("selectedOtherFeesCategoryList", otherFeesCat);
        request.setAttribute("selectedClassList", dto.getAddClass());
        request.setAttribute("deadline", request.getParameter("deadline"));
        request.setAttribute("feeScope", feeScope);
    }
	
	public void getFeesReportDueByStudents() {
        FeesCollectionService feesCollectionService = new FeesCollectionService(request, response, standardService, smsService);

        // No default here: bulk concession and print also call this method without a feeScope,
        // and they must keep using only the ticked fee categories
        String feeScope = request.getParameter("feeScope");
        @SuppressWarnings("unchecked")
        List<Feescategory> allFeeCategories = (List<Feescategory>) httpSession.getAttribute("feescategory");

        FeesReportDto dto = new FeesReportDto();
        dto.setAcademicYear(request.getParameter("academicyear"));
        dto.setFeesCat(feesCollectionService.resolveFeesCategorySelection(
                request.getParameterValues("feescategory"), feeScope, allFeeCategories));
        dto.setAddClass(request.getParameterValues("classsearch"));
        String[] checkedStudentIds = request.getParameterValues("studentIDs");
        
        ResultResponse resultResponse = feesCollectionService.getFeesReportDueByStudents(dto, checkedStudentIds, httpSession.getAttribute(BRANCHID).toString(), httpSession.getAttribute(CURRENTACADEMICYEAR).toString());

        // Print / print slip: keep only the students ticked in the report (studentIDs = student sid).
        // Search and bulk concession still get the full list.
        List<StudentFeesReport> studentFeesReportList = resultResponse.getResultList();

        
            List<String> selectedStudentIds = checkedStudentIds != null ? Arrays.asList(checkedStudentIds) : new ArrayList<String>();
            List<StudentFeesReport> selectedStudentFeesReportList = new ArrayList<>();
            if (studentFeesReportList != null) {
                for (StudentFeesReport studentFeesReport : studentFeesReportList) {
                    if (studentFeesReport != null && studentFeesReport.getParents() != null
                            && studentFeesReport.getParents().getStudent() != null
                            && selectedStudentIds.contains(String.valueOf(studentFeesReport.getParents().getStudent().getSid()))) {
                        selectedStudentFeesReportList.add(studentFeesReport);
                    }
                }
            }
            studentFeesReportList = selectedStudentFeesReportList;

        httpSession.setAttribute("studentfeesreportlist", studentFeesReportList);
        request.setAttribute("selectedFeesCategoryList", dto.getFeesCat());
        request.setAttribute("selectedClassList", dto.getAddClass());
        request.setAttribute("deadline", request.getParameter("deadline"));
        request.setAttribute("feeScope", feeScope);
    }
}
