package org.ideoholic.curium.model.feescollection.service;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.math.BigDecimal;
import java.sql.Timestamp;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.Period;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.ideoholic.curium.dto.ResultResponse;
import org.ideoholic.curium.model.account.dao.AccountDAO;
import org.ideoholic.curium.model.account.dto.Accountdetails;
import org.ideoholic.curium.model.account.dto.VoucherEntrytransactions;
import org.ideoholic.curium.model.feescategory.dao.FeesCategoryDAO;
import org.ideoholic.curium.model.feescategory.dto.Feescategory;
import org.ideoholic.curium.model.feescollection.dao.feesCollectionDAO;
import org.ideoholic.curium.model.feescollection.dto.AddFeesCollectionDto;
import org.ideoholic.curium.model.feescollection.dto.CancelledReceiptsDto;
import org.ideoholic.curium.model.feescollection.dto.CancelledReceiptsResponseDto;
import org.ideoholic.curium.model.feescollection.dto.DetailsResponseDto;
import org.ideoholic.curium.model.feescollection.dto.FeesCategoryDto;
import org.ideoholic.curium.model.feescollection.dto.FeesCategoryResponseDto;
import org.ideoholic.curium.model.feescollection.dto.FeesDashboardResponseDto;
import org.ideoholic.curium.model.feescollection.dto.FeesDetailsResponseDto;
import org.ideoholic.curium.model.feescollection.dto.FeesReportDto;
import org.ideoholic.curium.model.feescollection.dto.Feescollection;
import org.ideoholic.curium.model.feescollection.dto.Otherfeescollection;
import org.ideoholic.curium.model.feescollection.dto.Otherreceiptinfo;
import org.ideoholic.curium.model.feescollection.dto.PreviewDto;
import org.ideoholic.curium.model.feescollection.dto.PreviewResponseDto;
import org.ideoholic.curium.model.feescollection.dto.Receiptinfo;
import org.ideoholic.curium.model.feescollection.dto.StampFeeDto;
import org.ideoholic.curium.model.feescollection.dto.StampFeeResponseDto;
import org.ideoholic.curium.model.feescollection.dto.StudentFeesDto;
import org.ideoholic.curium.model.feescollection.dto.StudentFeesReport;
import org.ideoholic.curium.model.feescollection.dto.Studentotherfeesreport;
import org.ideoholic.curium.model.feesdetails.dao.feesDetailsDAO;
import org.ideoholic.curium.model.feesdetails.dto.Feesdetails;
import org.ideoholic.curium.model.parents.dao.parentsDetailsDAO;
import org.ideoholic.curium.model.parents.dto.Parents;
import org.ideoholic.curium.model.sendsms.service.SmsService;
import org.ideoholic.curium.model.std.dto.ClassesHierarchyDto;
import org.ideoholic.curium.model.std.dto.Classsec;
import org.ideoholic.curium.model.std.service.StandardService;
import org.ideoholic.curium.model.student.dao.StudentDetailsDAO;
import org.ideoholic.curium.model.student.dto.Student;
import org.ideoholic.curium.model.student.dto.Studentfeesstructure;
import org.ideoholic.curium.model.student.dto.Studentotherfeesstructure;
import org.ideoholic.curium.model.user.dao.UserDAO;
import org.ideoholic.curium.model.user.dto.Login;
import org.ideoholic.curium.util.Constants;
import org.ideoholic.curium.util.DataUtil;
import org.ideoholic.curium.util.DateUtil;
import org.ideoholic.curium.util.FeeSequenceUtil;
import org.ideoholic.curium.util.NumberToWord;
import org.ideoholic.curium.util.PropertiesUtil;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;
import org.springframework.web.multipart.MultipartFile;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
@RequiredArgsConstructor
public class FeesCollectionService {

	private final StandardService standardService;

	private final StudentDetailsDAO studentDetailsDao;
	
	private final SmsService smsService;
	
    private final AccountDAO accountDao;
    
	private final UserDAO userDao;
	
	private final feesDetailsDAO feesDetailsDao;
	
	private final feesCollectionDAO feesCollectionDAO;
	
	private final FeesCategoryDAO feesCategoryDao;
	
	private final parentsDetailsDAO parentsDetailsDao;
	
	private final PropertiesUtil propertiesUtil;
	
    private final HttpServletRequest request;
	private final HttpServletResponse response;
	private final HttpSession httpSession;

	private static final String SCOPE_ALL = "ALL";
	
	public Feescollection add(Feesdetails feesdetails) {

		Feescollection feescollection = new Feescollection();
		//Feesdetails feesdetails = new Feesdetails();
		String months = null;
		String amount = null;
		String feesCategory = null;

		String sid = request.getParameter("studentId");
		String[] feesIDS = request.getParameterValues("feesIDS");
		String[] feesMonths = request.getParameterValues("feesQuantities");
		String[] feesAmounts = request.getParameterValues("feesAmounts");
		String[] feesCat = request.getParameterValues("feesNames");
		if(feesIDS!=null && feesMonths!=null && feesAmounts!=null && feesCat!=null){
		/*for (int i = 0; i < feesIDS.length; i++) {
			feescollection.setFeeid(DataUtil.parseInt(feesIDS[i]));
			months = DataUtil.emptyString(feesMonths[i]);
			amount = DataUtil.emptyString(feesAmounts[i]);
			feesCategory = DataUtil.emptyString(feesCat[i]);

			feescollection.setFeescategory(feesCategory);
			feescollection.setFeesamount(amount);
			feescollection.setFormonth(months);
			feescollection.setSid(DataUtil.parseInt(sid));
			feescollection.setFeesdetailsid(feesdetails.getFeesdetailsid());
			feescollection = feesCollectionDAO.create(feescollection);
		}*/

		}

		return feescollection;
	}

	public void preview(Feescollection feescollection) {

		/*if(feescollection != null){
    List<Feescollection> list = feesCollectionDAO
				.readListOfObject(feescollection.getFeesdetailsid());
		httpSession.setAttribute("feescollection", list);
		Student student = studentDetailsDao
				.readUniqueObject(feescollection.getSid());
		httpSession.setAttribute("student", student);
		Feesdetails feesdetails = new feesDetailsDAO()
				.readUniqueObject(feescollection.getFeesdetailsid().longValue());
		httpSession.setAttribute("feesdetails", feesdetails);
		}*/
	}

	public PreviewResponseDto preview(PreviewDto dto) {
		PreviewResponseDto result = new PreviewResponseDto();
		 int sid=dto.getSid();
		 int id=dto.getId();
		 int idFees=dto.getIdFees();
		    List<Feescollection> list = feesCollectionDAO.readListOfObject(id);

				result.setFeesCollections(list);
				Student student = studentDetailsDao
						.readUniqueObject(sid);

				result.setStudent(student);
				Parents parents = parentsDetailsDao.readUniqueObject(sid);

				result.setParents(parents);
				Feesdetails feesdetails =  feesDetailsDao
						.readUniqueObject(idFees);
				NumberToWord toWord = new NumberToWord();
				String grandTotal = "";
				if(feesdetails.getGrandtotal() != null || !feesdetails.getGrandtotal().equalsIgnoreCase("")){
					String gTotal = feesdetails.getGrandtotal();
					gTotal =  gTotal.substring(0, gTotal.indexOf('.'));
					grandTotal = toWord.convert(Integer.parseInt(gTotal));
				}
				
				StringBuffer res = new StringBuffer();
				String[] strArr = grandTotal.split(" ");
				
				for(String str : strArr){
					char[] stringArray = str.trim().toCharArray();
					stringArray[0] = Character.toUpperCase(stringArray[0]);
					str = new String(stringArray);
					res.append(str).append(" ");
				}
				grandTotal = res.toString().trim();
				result.setGrandTotal(grandTotal);
				result.setFeesdetails(feesdetails);
		return  result;
	}

	public StampFeeResponseDto getStampFees(StampFeeDto dto, String currentAcademicYear) {
		StampFeeResponseDto result = StampFeeResponseDto.builder().build();

		if(StringUtils.hasLength(currentAcademicYear) && StringUtils.hasLength(dto.getId())) {
			String academicYear = dto.getAcademicYear();
			
			int id = Integer.parseInt(dto.getId());
			List<Studentfeesstructure> feesstructure = studentDetailsDao.getStudentFeesStructure(id, academicYear);
			//List<Feescollection> feesCollection = feesCollectionDAO.getFeesForTheCurrentYear(id, DataUtil.getSessionAttributeOrElseNull(httpSession, Constants.CURRENTACADEMICYEAR));
			Map<Studentfeesstructure,Long> feesMap = new LinkedHashMap<Studentfeesstructure, Long>();
			
			for (Map.Entry<Studentfeesstructure, Long> feescollection2 : feesMap.entrySet()) {
				Studentfeesstructure sf = feescollection2.getKey();
				sf.getFeescategory().getFeescategoryname();
			}
			
			for (Studentfeesstructure singleFeesStructure : feesstructure) {
				Long totalAmountPerCategory = 0L;
				/*for (Feescollection singleFeescollection : feesCollection) {
				
					if(singleFeescollection.getSfsid() == singleFeesStructure.getSfsid()){
						totalAmountPerCategory = totalAmountPerCategory + singleFeescollection.getAmountpaid();
					}
				
				}*/
				Long totalDueAmount = singleFeesStructure.getFeesamount() - singleFeesStructure.getFeespaid()
						- singleFeesStructure.getConcession() - singleFeesStructure.getWaiveoff();
	
				if (totalDueAmount > 0) {
					feesMap.put(singleFeesStructure, totalDueAmount);
				}
	
			}
			
			//previous  10 years
			String[] parts = academicYear.split("/");
			int startYear = Integer.parseInt(parts[0]);
	
			List<String> academicYears = new ArrayList<>();
			for (int i = 1; i <= 10; i++) {
				int year1 = startYear - i;
				int year2 = year1 + 1;
				academicYears.add(year1 + "/" + (String.valueOf(year2).substring(2)));
			}
			Map<Studentfeesstructure,Long> feesMapPreviousYear = new LinkedHashMap<Studentfeesstructure, Long>();
			 for (String previousAcademicYear : academicYears) {
			List<Studentfeesstructure> feesstructurePreviousYear = studentDetailsDao.getStudentFeesStructure(id, previousAcademicYear);
			//List<Feescollection> feesCollection = new feesCollectionDAO().getFeesForTheCurrentYear(id, httpSession.getAttribute(CURRENTACADEMICYEAR).toString());
			
			for (Studentfeesstructure singleFeesStructure : feesstructurePreviousYear) {
				Long totalAmountPerCategory = 0L;
				/*for (Feescollection singleFeescollection : feesCollection) {
				
					if(singleFeescollection.getSfsid() == singleFeesStructure.getSfsid()){
						totalAmountPerCategory = totalAmountPerCategory + singleFeescollection.getAmountpaid();
					}
				
				}*/
				long totalDueAmount = singleFeesStructure.getFeesamount() - singleFeesStructure.getFeespaid()
						- singleFeesStructure.getConcession() - singleFeesStructure.getWaiveoff();
	
				if (totalDueAmount > 0) {
					feesMapPreviousYear.put(singleFeesStructure, totalDueAmount);
				}
	
			}
			 }
		// sequence (month-wise / exam-wise) of the outstanding fee categories, used to enforce sequential selection
		Map<Integer,String> feesSequenceGroupMap = new HashMap<Integer, String>();
		Map<Integer,Integer> feesSequenceOrderMap = new HashMap<Integer, Integer>();
		Map<Integer,Integer> sequenceOrders = getFeesSequenceOrders(feesstructure);
		for (Studentfeesstructure singleFeesStructure : feesMap.keySet()) {
			String feesCategoryName = singleFeesStructure.getFeescategory() != null ? singleFeesStructure.getFeescategory().getFeescategoryname() : null;
			feesSequenceGroupMap.put(singleFeesStructure.getSfsid(), FeeSequenceUtil.getSequenceGroup(feesCategoryName));
			feesSequenceOrderMap.put(singleFeesStructure.getSfsid(), sequenceOrders.containsKey(singleFeesStructure.getSfsid()) ? sequenceOrders.get(singleFeesStructure.getSfsid()) : -1);
		}
		result.setFeesSequenceGroupMap(feesSequenceGroupMap);
		result.setFeesSequenceOrderMap(feesSequenceOrderMap);
		//request.setAttribute("admnoDetails", request.getParameter("admno"));
		result.setPreviousYearFeesMap(feesMapPreviousYear);
		//result.setPreviousYear(previousYear);
		result.setFeesMap(feesMap);
		result.setStudentNameDetails(dto.getStudentName());
		result.setAdmNoDetails(dto.getAdmissionNo());
		result.setClassAndSecDetails(dto.getClassAndSec());
		result.setStudentIdDetails(dto.getStudentId());
		result.setDateOfFeesDetails(dto.getDateOfFees());
		result.setFatherName(dto.getFatherName());
		result.setSuccess(true);
		}
		return result;
	}

	public Receiptinfo add(AddFeesCollectionDto dto, String currentAcademicYear, String branchId, String userId,
			String userName) {

		List<Feescollection> feescollection = new ArrayList<>();
		Receiptinfo receiptInfo = new Receiptinfo();
		boolean createFeesCollection = false;
		if (currentAcademicYear != null) {

			String sid = dto.getStudentId();
			Student student = studentDetailsDao.readUniqueObject(DataUtil.parseInt(sid));
			String[] amountPaying = dto.getAmountPaying();
			Long fineAmount = DataUtil.parseLong(dto.getFineAmount());
			Long miscAmount = DataUtil.parseLong(dto.getMiscAmount());
			String[] studentSfsIds = dto.getStudentSfsIds();

			// Get Payment Details
			String paymentMethod = dto.getPaymentMethod();
			String ackNo = dto.getAckNo();
			String ackNoVoucherNarration = "";
			String transferDate = dto.getTransferDate();
			String transferBankname = dto.getTransferBankName();
			String chequeNo = dto.getChequeNo();
			String chequeNoVoucherNarration = "";
			String chequeDate = dto.getChequeDate();
			String chequeBankname = dto.getChequeBankName();
			String paymentType = "Cash";

			if ("banktransfer".equalsIgnoreCase(paymentMethod)) {
				ackNoVoucherNarration = " acknowledgement number: " + ackNo + " , Amount transfer date: " + transferDate;
				paymentType = "Bank Transfer";
			} else if ("chequetransfer".equalsIgnoreCase(paymentMethod)) {
				chequeNoVoucherNarration = " cheque number: " + chequeNo + " , Amount clearance date: " + chequeDate;
				paymentType = "Cheque";
			}
				
		//End Payment Details
		
		// month-wise / exam-wise fee categories must be selected in sequence
		if(studentSfsIds!=null && !isSequentialFeesSelection(sid, dto.getAcademicYear(), studentSfsIds)) {
			return receiptInfo;
		}
		
		if(studentSfsIds!=null || miscAmount!=0 || fineAmount!=0){
			
			// create receipt information
			receiptInfo.setAcademicyear(dto.getAcademicYear());
			receiptInfo.setDate(DateUtil.indiandateParser(dto.getDateOfFeesDetails()));
			receiptInfo.setStudent(student);
			receiptInfo.setBranchid(Integer.parseInt(branchId));
			receiptInfo.setUserid(Integer.parseInt(userId));
			receiptInfo.setClasssec(dto.getClassAndSecDetails());
			Long grantTotal = 0l;
			
			/* new feesCollectionDAO().createReceipt(receiptInfo); */
			if(studentSfsIds!=null) {
				for (int i = 0; i < studentSfsIds.length; i++) {
					Feescollection feesCollect = new Feescollection();
					String[] studentSfsIdamount = studentSfsIds[i].split("_");
					feesCollect.setSfsid(DataUtil.parseInt(studentSfsIdamount[0]));
					feesCollect.setAmountpaid(DataUtil.parseLong(amountPaying[Integer.parseInt(studentSfsIdamount[1])]));
					feesCollect.setSid(DataUtil.parseInt(sid));
					feesCollect.setFine(Long.parseLong("0"));
					feesCollect.setDate(DateUtil.indiandateParser(dto.getDateOfFeesDetails()));
					feesCollect.setAcademicyear(dto.getAcademicYear());
					//feesCollect.setReceiptnumber(receiptInfo.getReceiptnumber());
					feesCollect.setBranchid(Integer.parseInt(branchId));
					feesCollect.setUserid(Integer.parseInt(userId));
					feescollection.add(feesCollect);
					
					String[] totalAmount = studentSfsIds[i].split("_");
					grantTotal+=DataUtil.parseLong(amountPaying[Integer.parseInt(totalAmount[1])]);
				}
				receiptInfo.setPaymenttype(paymentType);
				receiptInfo.setFine(fineAmount);
				receiptInfo.setMisc(miscAmount);
				receiptInfo.setTotalamount(grantTotal + fineAmount + miscAmount);
				receiptInfo.setCancelreceipt(0);
				/* createFeesCollection = feesCollectionDAO.create(feescollection); */

				// Pass Receipt : Credit the student Fees Receivable & debit the cash

				BigDecimal onlyTotalFee = new BigDecimal(receiptInfo.getTotalamount() - receiptInfo.getFine() - receiptInfo.getMisc());
				BigDecimal onlyTotalFineMiscFee = new BigDecimal(receiptInfo.getFine() + receiptInfo.getMisc());

				if (onlyTotalFee.compareTo(BigDecimal.ZERO) > 0) {

					int crFees = getLedgerAccountId("studentfeesreceivable" + Integer.parseInt(branchId));
					int drAccount = 0;

					if ("cashpayment".equalsIgnoreCase(paymentMethod)) {
						drAccount = getLedgerAccountId(userName + Integer.parseInt(branchId));
					} else if ("banktransfer".equalsIgnoreCase(paymentMethod)) {
						drAccount = getLedgerAccountId(transferBankname + Integer.parseInt(branchId));
					} else if ("chequetransfer".equalsIgnoreCase(paymentMethod)) {
						drAccount = getLedgerAccountId(chequeBankname + Integer.parseInt(branchId));
					}

					VoucherEntrytransactions transactions = new VoucherEntrytransactions();

					transactions.setDraccountid(drAccount);
					transactions.setCraccountid(crFees);
					transactions.setDramount(onlyTotalFee);
					transactions.setCramount(onlyTotalFee);
					transactions.setVouchertype(4);
					transactions.setTransactiondate(receiptInfo.getDate());
					transactions.setEntrydate(DateUtil.todaysDate());
					transactions.setNarration(dto.getNarrationReceipt() + ": Towards Fees Payment:  " + ackNoVoucherNarration + " " + chequeNoVoucherNarration);
					transactions.setCancelvoucher("no");
					transactions.setFinancialyear(accountDao.getCurrentFinancialYear(Integer.parseInt(branchId)).getFinancialid());
					transactions.setBranchid(Integer.parseInt(branchId));
					transactions.setUserid(Integer.parseInt(userId));

					String updateDrAccount = "update Accountdetailsbalance set currentbalance=currentbalance+" + onlyTotalFee + " where accountdetailsid=" + drAccount;

					String updateCrAccount = "update Accountdetailsbalance set currentbalance=currentbalance-" + onlyTotalFee + " where accountdetailsid=" + crFees;

					// End Receipt

					// Pass J.V. : Credit the student Fees as Income & debit the unearned revenue

					int crFeesIncome = getLedgerAccountId("studentfeesincome" + Integer.parseInt(branchId));
					int drAccountIncome = getLedgerAccountId("unearnedstudentfeesincome" + Integer.parseInt(branchId));

					VoucherEntrytransactions transactionsIncome = new VoucherEntrytransactions();

					transactionsIncome.setDraccountid(drAccountIncome);
					transactionsIncome.setCraccountid(crFeesIncome);
					transactionsIncome.setDramount(onlyTotalFee);
					transactionsIncome.setCramount(onlyTotalFee);
					transactionsIncome.setVouchertype(1);
					transactionsIncome.setTransactiondate(receiptInfo.getDate());
					transactionsIncome.setEntrydate(DateUtil.todaysDate());
					transactionsIncome.setNarration("Towards Fees Payment:  " + ackNoVoucherNarration + " " + chequeNoVoucherNarration);
					transactionsIncome.setCancelvoucher("no");
					transactionsIncome.setFinancialyear(accountDao.getCurrentFinancialYear(Integer.parseInt(branchId)).getFinancialid());
					transactionsIncome.setBranchid(Integer.parseInt(branchId));
					transactionsIncome.setUserid(Integer.parseInt(userId));

					String updateDrAccountIncome = "update Accountdetailsbalance set currentbalance=currentbalance-" + onlyTotalFee + " where accountdetailsid=" + drAccountIncome;

					String updateCrAccountIncome = "update Accountdetailsbalance set currentbalance=currentbalance+" + onlyTotalFee + " where accountdetailsid=" + crFeesIncome;

					// End J.V

					createFeesCollection = feesCollectionDAO.create(receiptInfo, feescollection, transactions, updateDrAccount, updateCrAccount, transactionsIncome, updateDrAccountIncome, updateCrAccountIncome);
				} else if (onlyTotalFineMiscFee.compareTo(BigDecimal.ZERO) > 0) {
					int crFees = getLedgerAccountId("otherincome" + Integer.parseInt(branchId));
					int drAccount = 0;

					if ("cashpayment".equalsIgnoreCase(paymentMethod)) {
						drAccount = getLedgerAccountId(userName + Integer.parseInt(branchId));
					} else if ("banktransfer".equalsIgnoreCase(paymentMethod)) {
						drAccount = getLedgerAccountId(transferBankname + Integer.parseInt(branchId));
					} else if ("chequetransfer".equalsIgnoreCase(paymentMethod)) {
						drAccount = getLedgerAccountId(chequeBankname + Integer.parseInt(branchId));
					}

					VoucherEntrytransactions transactions = new VoucherEntrytransactions();

					transactions.setDraccountid(drAccount);
					transactions.setCraccountid(crFees);
					transactions.setDramount(onlyTotalFineMiscFee);
					transactions.setCramount(onlyTotalFineMiscFee);
					transactions.setVouchertype(1);
					transactions.setTransactiondate(receiptInfo.getDate());
					transactions.setEntrydate(DateUtil.todaysDate());
					transactions.setNarration(dto.getNarrationReceipt() + ": Towards Fine/Misc Payment:  " + ackNoVoucherNarration + " " + chequeNoVoucherNarration);
					transactions.setCancelvoucher("no");
					transactions.setFinancialyear(accountDao.getCurrentFinancialYear(Integer.parseInt(branchId)).getFinancialid());
					transactions.setBranchid(Integer.parseInt(branchId));
					transactions.setUserid(Integer.parseInt(userId));

					String updateDrAccount = "update Accountdetailsbalance set currentbalance=currentbalance+" + onlyTotalFineMiscFee + " where accountdetailsid=" + drAccount;

					String updateCrAccount = "update Accountdetailsbalance set currentbalance=currentbalance+" + onlyTotalFineMiscFee + " where accountdetailsid=" + crFees;

					// End Receipt
					createFeesCollection = feesCollectionDAO.create(receiptInfo, transactions, updateDrAccount, updateCrAccount);
				}

				if (createFeesCollection) {
					getFeesDetails(sid, dto.getAcademicYear());
					Parents parent = studentDetailsDao.readUniqueObjectParents(Integer.parseInt(sid));
					String studentName = parent.getStudent().getName().substring(0, Math.min(parent.getStudent().getName().length(), 17));
					smsService.sendSMS(parent.getContactnumber(), "of " + studentName + ",Rs." + receiptInfo.getTotalamount(), "fees");
					// new SmsService(request, response).sendSMS(parent.getContactnumber(), "Total
					// "+String.valueOf(receiptInfo.getTotalamount()) , "fees");
				}

			}
		}
		}
		return receiptInfo;
	}

	private boolean isSequentialFeesSelection(String sid, String academicYear, String[] studentSfsIds) {
		Set<Integer> selectedSfsIds = new HashSet<Integer>();
		for (String studentSfsId : studentSfsIds) {
			selectedSfsIds.add(DataUtil.parseInt(studentSfsId.split("_")[0]));
		}
		
		Map<Integer,String> outstandingFees = new LinkedHashMap<Integer, String>();
		List<Studentfeesstructure> feesstructure = studentDetailsDao.getStudentFeesStructure(DataUtil.parseInt(sid), academicYear);
		for (Studentfeesstructure singleFeesStructure : feesstructure) {
			Long totalDueAmount = singleFeesStructure.getFeesamount() - singleFeesStructure.getFeespaid() - singleFeesStructure.getConcession() - singleFeesStructure.getWaiveoff();
			if(totalDueAmount>0 && singleFeesStructure.getFeescategory() != null) {
				outstandingFees.put(singleFeesStructure.getSfsid(), singleFeesStructure.getFeescategory().getFeescategoryname());
			}
		}
		
		String error = FeeSequenceUtil.validateSequentialSelection(outstandingFees, getFeesSequenceOrders(feesstructure), selectedSfsIds);
		if(error != null) {
			request.setAttribute("feessequenceerror", error);
			return false;
		}
		return true;
	}

	/**
	 * Sequence order (sfsid -> order) of the student's fee categories. All the categories (paid and due) are
	 * taken in their insertion order (idfeescategory) so that the first inserted month-wise category of each
	 * fee type decides the starting month of that fee type.
	 */
	private Map<Integer,Integer> getFeesSequenceOrders(List<Studentfeesstructure> feesstructure) {
		List<Studentfeesstructure> insertionOrder = new ArrayList<Studentfeesstructure>(feesstructure);
		Collections.sort(insertionOrder, new Comparator<Studentfeesstructure>() {
			@Override
			public int compare(Studentfeesstructure first, Studentfeesstructure second) {
				int result = Integer.compare(first.getFeescategory().getIdfeescategory() != null ? first.getFeescategory().getIdfeescategory() : 0,
						second.getFeescategory().getIdfeescategory() != null ? second.getFeescategory().getIdfeescategory() : 0);
				return result != 0 ? result : Integer.compare(first.getSfsid(), second.getSfsid());
			}
		});
		
		Map<Integer,String> feesCategories = new LinkedHashMap<Integer, String>();
		for (Studentfeesstructure singleFeesStructure : insertionOrder) {
			if(singleFeesStructure.getFeescategory() != null) {
				feesCategories.put(singleFeesStructure.getSfsid(), singleFeesStructure.getFeescategory().getFeescategoryname());
			}
		}
		return FeeSequenceUtil.getSequenceOrders(feesCategories);
	}

	private FeesDetailsResponseDto getFeesDetails(String sid, String academicYear) {
		
	    FeesDetailsResponseDto result = FeesDetailsResponseDto.builder().build();

		try {
			Integer id = Integer.parseInt(sid);
			
			List<Receiptinfo> rinfo = feesCollectionDAO.getReceiptDetailsPerStudent(id,academicYear);
			result.setReceiptInfo(rinfo);
			List<Studentfeesstructure> feesstructure = studentDetailsDao.getStudentFeesStructure(id, academicYear);
			
			long totalSum = 0L;
			for (Receiptinfo receiptInfoSingle : rinfo) {
				totalSum = totalSum + receiptInfoSingle.getTotalamount()-receiptInfoSingle.getMisc()-receiptInfoSingle.getFine();
			}
			
			long totalFeesAmount = 0L;
			for (Studentfeesstructure studentfeesstructureSingle : feesstructure) {
				totalFeesAmount = totalFeesAmount+studentfeesstructureSingle.getFeesamount()-studentfeesstructureSingle.getWaiveoff()-studentfeesstructureSingle.getConcession();
			}
			

				result.setFeesStructure(feesstructure);
				result.setTotalSum(totalSum);
				result.setDueAmount(totalFeesAmount-totalSum);
				result.setTotalFeesAmount(totalFeesAmount);
				result.setAcademicPerYear(academicYear);
				result.setCurrentAcademicYear(academicYear);
				
		} catch (Exception e) {
			e.printStackTrace();
		}
		return result;
	}

	public DetailsResponseDto preview(Receiptinfo receiptInfo, String currentAcademicYear) {
		DetailsResponseDto result = DetailsResponseDto.builder().build();
		
		if(currentAcademicYear!=null){
		
			Receiptinfo rinfo = feesCollectionDAO.getReceiptInfoDetails(receiptInfo.getReceiptnumber());
			Set<Feescollection> setFeesCollection = rinfo.getFeesCollectionRecords();
			Map<String,Long> feeCatMap = new HashMap<>();

			for (Feescollection feescollectionSingle : setFeesCollection) {
				List<Studentfeesstructure> studentfeesstructure = studentDetailsDao.getStudentFeesStructureDetails(feescollectionSingle.fetchSfsid());
				feeCatMap.put(studentfeesstructure.get(0).getFeescategory().getFeescategoryname(), feescollectionSingle.getAmountpaid());
			}
			Date receiptDate = receiptInfo.getDate();
			String reDate = new SimpleDateFormat("dd/MM/yyyy").format(receiptDate);
			Student student = studentDetailsDao.readUniqueObject(receiptInfo.fetchSid());
			result.setStudent(student);
			result.setReceiptDate(reDate);
			result.setReceiptInfo(receiptInfo);
			result.setFeeCatMap(feeCatMap);
			result.setSuccess(true);
		}
		return result;
	}

	public DetailsResponseDto previewDetails(String strReceiptNumber, String duplicate, String currentAcademicYear) {
		DetailsResponseDto result = DetailsResponseDto.builder().build();
		
		if(currentAcademicYear!=null){
            Receiptinfo rinfo = feesCollectionDAO.getReceiptInfoDetails(Integer.parseInt(strReceiptNumber));
			List<Feescollection> feesCollectionList = new ArrayList<Feescollection>(rinfo.getFeesCollectionRecords());
			Map<String,Long> feeCatMap = new LinkedHashMap<String, Long>();

			// print the fee categories in the same order as the fees collect page (see getStampFees)
			List<Integer> sfsIdsInOrder = new ArrayList<Integer>();
			for (Studentfeesstructure singleFeesStructure : studentDetailsDao.getStudentFeesStructure(rinfo.getStudent().getSid(), rinfo.getAcademicyear())) {
				sfsIdsInOrder.add(singleFeesStructure.getSfsid());
			}
			feesCollectionList.sort(Comparator.comparingInt(feesCollection -> sfsIdsInOrder.indexOf(feesCollection.getSfsid())));

			for (Feescollection feescollectionSingle : feesCollectionList) {
				List<Studentfeesstructure> studentfeesstructure = studentDetailsDao.getStudentFeesStructureDetails(feescollectionSingle.getSfsid());
				feeCatMap.put(studentfeesstructure.get(0).getFeescategory().getFeescategoryname(), feescollectionSingle.getAmountpaid());
			}
			Date receiptDate = rinfo.getDate();
			String reDate = new SimpleDateFormat("dd/MM/yyyy").format(receiptDate);
			Student student = studentDetailsDao.readUniqueObject(rinfo.fetchSid());
			Parents parents = parentsDetailsDao.readUniqueObject(rinfo.fetchSid());
			Login userLogin = userDao.getUniqueObject(rinfo.getUserid());
			result.setParents(parents);
			result.setStudent(student);
			result.setReceiptDate(reDate);
			result.setReceiptInfo(rinfo);
			result.setFeeCatMap(feeCatMap);
			result.setDuplicate(duplicate);
			result.setUserLogin(userLogin);
			NumberToWord toWord = new NumberToWord();
			String grandTotal = toWord.convert(rinfo.getTotalamount().intValue());
			result.setGrandTotal(grandTotal + " " + "Only");

			VoucherEntrytransactions voucherEntryTransaction = accountDao.getVoucherDetails(rinfo.getReceiptvoucher().toString());
			String[] narration = voucherEntryTransaction.getNarration().split(":");
			result.setNarration(narration[0]);

			result.setSuccess(true);

			getFeesDetails(String.valueOf(rinfo.fetchSid()), rinfo.getAcademicyear());
		}
		return result;
	}

	public DetailsResponseDto previewFeesDetails(String sId, String strReceiptNo, String currentAcademicYear) {
		DetailsResponseDto result = DetailsResponseDto.builder().build();
		
		if(currentAcademicYear!=null){
			int sid=DataUtil.parseInt(sId);
			int receiptNo = DataUtil.parseInt(strReceiptNo);
			 
			Receiptinfo rinfo = feesCollectionDAO.getReceiptInfoDetails(receiptNo);
			Set<Feescollection> setFeesCollection = rinfo.getFeesCollectionRecords();
			Map<String,Long> feeCatMap = new HashMap<String, Long>();

			for (Feescollection feescollectionSingle : setFeesCollection) {
				List<Studentfeesstructure> studentfeesstructure = studentDetailsDao.getStudentFeesStructureDetails(feescollectionSingle.fetchSfsid());
				feeCatMap.put(studentfeesstructure.get(0).getFeescategory().getFeescategoryname(), feescollectionSingle.getAmountpaid());
			}
			Date receiptDate = rinfo.getDate();
			String reDate = new SimpleDateFormat("yyyy-MM-dd").format(receiptDate);
			Student student = studentDetailsDao.readUniqueObject(sid);
			result.setStudent(student);
			result.setReceiptDate(reDate);
			result.setReceiptInfo(rinfo);
			result.setFeeCatMap(feeCatMap);
			result.setDuplicate("duplicate");
			result.setFeesDetailsResponse(getFeesDetails(String.valueOf(rinfo.fetchSid()), rinfo.getAcademicyear()));
			result.setSuccess(true);
			
		}
		return result;
	}

	public ResultResponse cancelFeesReceipt(String strReceiptId, String strJournalId, String strFeesReceiptId, String currentAcademicYear) {
		ResultResponse resultResponse = ResultResponse.builder().build();
		
		if(currentAcademicYear!=null){

            int feesReceiptId = DataUtil.parseInt(strFeesReceiptId);
			boolean result=false;
			List<Feescollection> feesCollection = feesCollectionDAO.getFeesCollectionDetails(feesReceiptId);
			Date now = new Date();
	        String pattern = "yyyy-MM-dd";
	        SimpleDateFormat formatter = new SimpleDateFormat(pattern);
			String todaysDate = formatter.format(now);
			
			int receiptId = DataUtil.parseInt(strReceiptId);
			int journalId = DataUtil.parseInt(strJournalId);

			String updateReceiptDrAccount = null;
			String updateReceiptCrAccount = null;
			String cancelReceiptVoucher = null;
			String updateJournalDrAccount = null;
			String updateJournalCrAccount = null;
			String cancelJournalVoucher = null;

			// Cancel Receipt Voucher
			if (receiptId > 0) {
				VoucherEntrytransactions receiptVoucherTransaction = accountDao.getVoucherDetails(String.valueOf(receiptId));
				if (receiptVoucherTransaction != null) {
					updateReceiptDrAccount="update Accountdetailsbalance set currentbalance=currentbalance-"+receiptVoucherTransaction.getDramount()+" where accountdetailsid="+receiptVoucherTransaction.getDraccountid();
					Accountdetails accountDetailsCr = accountDao.getAccountDetails(receiptVoucherTransaction.getCraccountid());
					if(accountDetailsCr.getAccountGroupMaster().getAccountgroupid()==4) {
						updateReceiptCrAccount="update Accountdetailsbalance set currentbalance=currentbalance-"+receiptVoucherTransaction.getCramount()+" where accountdetailsid="+receiptVoucherTransaction.getCraccountid();
					}else {
						updateReceiptCrAccount="update Accountdetailsbalance set currentbalance=currentbalance+"+receiptVoucherTransaction.getCramount()+" where accountdetailsid="+receiptVoucherTransaction.getCraccountid();
					}
					cancelReceiptVoucher = "update VoucherEntrytransactions set cancelvoucher='yes', vouchercancellationdate='"+todaysDate+"' where transactionsid="+receiptId;
				}
			}

			// Cancel Journal Voucher - only when a journal voucher exists (not empty / zero)
			if (journalId > 0) {
				VoucherEntrytransactions journalVoucherTransaction = accountDao.getVoucherDetails(String.valueOf(journalId));
				if (journalVoucherTransaction != null) {
					// Dr
					Accountdetails accountDetailsDr = accountDao.getAccountDetails(journalVoucherTransaction.getDraccountid());
					if(accountDetailsDr.getAccountGroupMaster().getAccountgroupid()==1 || accountDetailsDr.getAccountGroupMaster().getAccountgroupid()==5) {
						updateJournalDrAccount="update Accountdetailsbalance set currentbalance=currentbalance-"+journalVoucherTransaction.getDramount()+" where accountdetailsid="+journalVoucherTransaction.getDraccountid();
					}else {
						updateJournalDrAccount="update Accountdetailsbalance set currentbalance=currentbalance+"+journalVoucherTransaction.getDramount()+" where accountdetailsid="+journalVoucherTransaction.getDraccountid();
					}

					//Cr
					Accountdetails accountDetailsCr = accountDao.getAccountDetails(journalVoucherTransaction.getCraccountid());
					if(accountDetailsCr.getAccountGroupMaster().getAccountgroupid()==2 || accountDetailsCr.getAccountGroupMaster().getAccountgroupid()==3 || accountDetailsCr.getAccountGroupMaster().getAccountgroupid()==4) {
						updateJournalCrAccount="update Accountdetailsbalance set currentbalance=currentbalance-"+journalVoucherTransaction.getCramount()+" where accountdetailsid="+journalVoucherTransaction.getCraccountid();
					}else {
						updateJournalCrAccount="update Accountdetailsbalance set currentbalance=currentbalance+"+journalVoucherTransaction.getCramount()+" where accountdetailsid="+journalVoucherTransaction.getCraccountid();
					}

					cancelJournalVoucher = "update VoucherEntrytransactions set cancelvoucher='yes', vouchercancellationdate='"+todaysDate+"' where transactionsid="+journalId;
				}
			}
			// End Cancel Voucher

			result = feesDetailsDao.cancelFeesReceipt(feesReceiptId, feesCollection, updateReceiptDrAccount, updateReceiptCrAccount, cancelReceiptVoucher,
					updateJournalDrAccount, updateJournalCrAccount, cancelJournalVoucher);

			resultResponse.setSuccess(result);
		}
		return resultResponse;
	}

	public CancelledReceiptsResponseDto viewCancelledReceipts(CancelledReceiptsDto dto, String strBranchId) {
		CancelledReceiptsResponseDto result = CancelledReceiptsResponseDto.builder().build();

		List<Receiptinfo> feesDetailsList = new ArrayList<Receiptinfo>();
		String branchId = dto.getBranchId();
		int idBranch = 0;
               
		if(strBranchId!=null){
		

	        if(branchId!=null) {
	        	String[] branchIdName = branchId.split(":");
	        	idBranch = Integer.parseInt(branchIdName[0]);
				result.setFeesDetailsBranchName(branchIdName[1]);
				result.setBranchName("Branch Name:");
	        }else {
	        	idBranch = Integer.parseInt(strBranchId);
	        }
	        
		String queryMain ="From Receiptinfo as feesdetails where cancelreceipt=1 and feesdetails.branchid="+idBranch+" AND";
		String toDate= DataUtil.emptyString(dto.getToDate());
		String fromDate = DataUtil.emptyString(dto.getFromDate());
		String oneDay = DataUtil.emptyString(dto.getOneDay());
		
		
			String querySub = "";
			
			if(!oneDay.equalsIgnoreCase("")){
				querySub = " feesdetails.date = '"+oneDay+"'" ;
				 result.setDayOneCancel(oneDay);
				 result.setDateFromCancel("");
				 result.setDateToCancel("");
			}
			
			if(!fromDate.equalsIgnoreCase("")  && !toDate.equalsIgnoreCase("")){
				querySub = " feesdetails.date between '"+fromDate+"' AND '"+toDate+"'";
				result.setDateFromCancel(fromDate);
				result.setDateToCancel(toDate);
				 result.setDayOneCancel("");
				
			}
			
			queryMain = queryMain+querySub;
			/*queryMain = "FROM Parents as parents where  parents.student.dateofbirth = '2006-04-06'"; */
			feesDetailsList = userDao.getReceiptDetailsList(queryMain);
			
	}
			long sumOfFees = 0l;
			for (Receiptinfo receiptinfo : feesDetailsList) {
				sumOfFees = sumOfFees + receiptinfo.getTotalamount();
			}

			result.setFeesDetailsList(feesDetailsList);
			result.setSumOfFees(sumOfFees);
			result.setSuccess(true);

			return result;
	}

	public ResultResponse undoFeesReceipt(String strReceiptId, String currentAcademicYear) {
		ResultResponse resultResponse = ResultResponse.builder().success(true).build();

		if(currentAcademicYear!=null){
			
			int receiptId = DataUtil.parseInt(strReceiptId);
			List<Feescollection> feesCollection = feesCollectionDAO.getFeesCollectionDetails(receiptId);
			boolean result = feesDetailsDao.undoFeesReceipt(receiptId, feesCollection);
			
			resultResponse.setSuccess(result);
				
		}
		return resultResponse;
	}

	public ResultResponse getFeesReport(FeesReportDto dto, String branchId, String currentAcademicYear) {
		ResultResponse result = ResultResponse.builder().success(true).build();


		String[] feesCat = dto.getFeesCat();
		
		//Get Students
		
		List<Parents> searchStudentList = new ArrayList<Parents>();
		
		if(branchId!=null){
		
		String queryMain = "From Parents as parents where";
		String[] addClass = dto.getAddClass();
		StringBuffer conClassStudying = new StringBuffer();

			int i = 0;
			for (String classOne : addClass) {
				
				if(i>0) {
					conClassStudying.append("' OR parents.student.classstudying LIKE '"+classOne+"--"+"%");
				}else {
					conClassStudying.append(classOne+"--"+"%");
				}
				
				i++;
			}
		
		String classStudying = DataUtil.emptyString(conClassStudying.toString());
		String querySub = "";

		switch (dto.getStudentType()) {
		case "Active":
			if (!classStudying.equalsIgnoreCase("")) {
				querySub = querySub + " (parents.student.classstudying like '"
						+ classStudying + "') AND parents.student.archive=0 and parents.student.passedout=0 AND parents.student.droppedout=0 and parents.student.leftout=0 AND parents.student.branchid="+Integer.parseInt(branchId)+" order by parents.student.admissionnumber ASC";
			}
			break;
			
		case "InActive":
			if (!classStudying.equalsIgnoreCase("")) {
				querySub = querySub + " (parents.student.classstudying like '"
						+ classStudying + "') AND (parents.student.archive=1 or parents.student.passedout=1 or parents.student.droppedout=1 or parents.student.leftout=1) AND parents.student.branchid="+Integer.parseInt(branchId)+" order by parents.student.admissionnumber ASC";
			}
			break;
			
		case "Passedout":
			if (!classStudying.equalsIgnoreCase("")) {
				querySub = querySub + " (parents.Student.classstudying like '"
						+ classStudying + "') AND (parents.Student.archive=1 or parents.Student.passedout=1 or parents.Student.droppedout=1 or parents.Student.leftout=1) AND parents.Student.branchid="+Integer.parseInt(branchId)+" order by parents.Student.admissionnumber ASC";
			}
			break;
			
		case "All":
			if (!classStudying.equalsIgnoreCase("")) {
				querySub = querySub + " (parents.student.classstudying like '"
						+ classStudying + "') AND parents.student.branchid="+Integer.parseInt(branchId)+" order by parents.student.admissionnumber ASC";
			}
			break;	
			
		default:
			if (!classStudying.equalsIgnoreCase("")) {
				querySub = querySub + " (parents.student.classstudying like '"
						+ classStudying + "') AND parents.student.archive=0 and parents.student.passedout=0 AND parents.student.droppedout=0 and parents.student.leftout=0 AND parents.student.branchid="+Integer.parseInt(branchId)+" order by parents.student.admissionnumber ASC";
			}
			break;	
			
			
		}

		if(!"".equalsIgnoreCase(querySub)) {
			queryMain = queryMain + querySub;
			searchStudentList = studentDetailsDao.getStudentsList(queryMain);
		}
		
	}
		//End Students
		
		
		if(currentAcademicYear!=null){
			
			List<StudentFeesReport> studentFeesReportList = new ArrayList<StudentFeesReport>();
			
			for (Parents parents : searchStudentList) {
				
				StudentFeesReport studentFeesReport = new StudentFeesReport();
				
				Integer id = parents.getStudent().getSid();
				
				List<Integer> feesCatList = new ArrayList<>(); 
				for (String feescat : feesCat) {
					feesCatList.add(Integer.parseInt(feescat));
				}
				List<Studentfeesstructure> feesstructure = studentDetailsDao.getStudentFeesStructurebyFeesCategory(id,feesCatList);
				
				if (feesstructure.size() > 0) {
					
					studentFeesReport.setParents(parents);
					studentFeesReport.setStudentFeesStructure(feesstructure);
					
					studentFeesReportList.add(studentFeesReport);
					
				}
			}

			result.setResultList(studentFeesReportList);
		}

		return result;
	  }
	
	
	
	public FeesDashboardResponseDto getFeesDetailsDashBoard(ClassesHierarchyDto dto, String strBranchId, String currentAcademicYear) {
		FeesDashboardResponseDto result = FeesDashboardResponseDto.builder().build();

		Long totalFeesAmount = 0l;
		Long totalPaidAmount = 0l;
		Long totalDueAmount = 0l;
		

		// Get Students

		List<Parents> searchStudentList = new ArrayList<Parents>();

		if (strBranchId != null) {

			String queryMain = "From Parents as parents where parents.student.branchid="+Integer.parseInt(strBranchId)+" AND ";
			ResultResponse resultResponse = standardService.viewClasses(strBranchId);
			result.setClasssecList(resultResponse.getResultList());
			List<Classsec> classList = dto.getClasssecList();
			
			
			StringBuffer conClassStudying = new StringBuffer();

			int i = 0;
			for (Classsec classOne : classList) {

				if (i > 0) {
					conClassStudying.append("' OR parents.student.classstudying LIKE '" + classOne.getClassdetails() + "--" + "%");
				} else {
					conClassStudying.append(classOne.getClassdetails() + "--" + "%");
				}

				i++;
			}

			String classStudying = DataUtil.emptyString(conClassStudying.toString());
			String querySub = "";

			if (!classStudying.equalsIgnoreCase("")) {
				querySub = querySub + " (parents.student.classstudying like '"
						+ classStudying	+ "') AND parents.student.archive=0 and parents.student.passedout=0 AND parents.student.droppedout=0 and parents.student.leftout=0 "
						+ " order by parents.student.admissionnumber ASC";
			}

			if (!"".equalsIgnoreCase(querySub)) {
				queryMain = queryMain + querySub;
				searchStudentList = studentDetailsDao.getStudentsList(queryMain);
			}

		}
		// End Students

		if (currentAcademicYear != null) {

			List<StudentFeesReport> studentFeesReportList = new ArrayList<StudentFeesReport>();

			for (Parents parents : searchStudentList) {

				StudentFeesReport studentFeesReport = new StudentFeesReport();

				Integer id = parents.getStudent().getSid();
				List<Studentfeesstructure> feesstructure = studentDetailsDao.getStudentFeesStructure(id,
						currentAcademicYear);

				studentFeesReport.setParents(parents);
				studentFeesReport.setStudentFeesStructure(feesstructure);

				studentFeesReportList.add(studentFeesReport);
			}
			
			
			for (StudentFeesReport studentFeesReport : studentFeesReportList) {
				
				for (Studentfeesstructure studentFeesStructure : studentFeesReport.getStudentFeesStructure()) {
					totalFeesAmount+=studentFeesStructure.getFeesamount() - studentFeesStructure.getConcession() - studentFeesStructure.getWaiveoff();
					totalPaidAmount+=studentFeesStructure.getFeespaid();
					totalDueAmount = totalDueAmount + (studentFeesStructure.getFeesamount()-studentFeesStructure.getFeespaid()  - studentFeesStructure.getConcession() - studentFeesStructure.getWaiveoff());
				}
			}
;
			result.setTotalFeesAmount(totalFeesAmount);
			result.setTotalPaidAmount(totalPaidAmount);
			result.setTotalDueAmount(totalDueAmount);
		}
		
		
		
		//get monthly and daily fees details
		 
		List<Receiptinfo> feesDetailsListDaily = new ArrayList<Receiptinfo>();
		List<Receiptinfo> feesDetailsListMonthly = new ArrayList<Receiptinfo>();
		String branchId = dto.getSelectedBranchId();
		int idBranch = 0;
		String Currentmonth = null;        
		
		if(strBranchId!=null){
			if (branchId != null) {
				String[] branchIdName = branchId.split(":");
				idBranch = Integer.parseInt(branchIdName[0]);
				if (branchIdName.length > 1) result.setBranchIdName(branchIdName[1]);
				result.setBranchName("Branch Name:");
			} else {
				idBranch = Integer.parseInt(strBranchId);
			}
	        
		String queryMainDaily ="From Receiptinfo as feesdetails where feesdetails.cancelreceipt=0 and feesdetails.branchid="+idBranch+" AND";
		String queryMainMonthly ="From Receiptinfo as feesdetails where feesdetails.cancelreceipt=0 and feesdetails.branchid="+idBranch+" AND";


		Date monthOf = new Date();
		 
		Calendar cStart = Calendar.getInstance();
		cStart.setTime(monthOf);
		cStart.set(Calendar.DAY_OF_MONTH, cStart.getActualMinimum(Calendar.DAY_OF_MONTH));
		monthOf = cStart.getTime();
		Timestamp dateFrom = new Timestamp(monthOf.getTime());
		String TimestampFrom = new SimpleDateFormat("YYYY-MM-dd").format(dateFrom);
		
		cStart.set(Calendar.DAY_OF_MONTH, cStart.getActualMaximum(Calendar.DAY_OF_MONTH));
		Date lastDayOfMonth = cStart.getTime();
		Timestamp dateto = new Timestamp(lastDayOfMonth.getTime());
		String Timestampto = new SimpleDateFormat("YYYY-MM-dd").format(dateto);
		
		Currentmonth = cStart.getDisplayName(Calendar.MONTH, Calendar.LONG, Locale.getDefault());
		
		
		String pattern = "yyyy-MM-dd";
		String todaysDate =new SimpleDateFormat(pattern).format(new Date());
		
			String querySubDaily = "";
			String querySubMonthly = "";
			// Daily Fees
			querySubDaily = " feesdetails.date = '"+todaysDate+"'" ;
			queryMainDaily = queryMainDaily+querySubDaily;
			/*queryMain = "FROM Parents as parents where  parents.student.dateofbirth = '2006-04-06'"; */
			System.out.println("SEARCH QUERY ***** "+queryMainDaily);
			feesDetailsListDaily = userDao.getReceiptDetailsList(queryMainDaily);
			
			// Monthly Fees
			    querySubMonthly = " feesdetails.date between '"+TimestampFrom+"' AND '"+Timestampto+"'";
			    queryMainMonthly = queryMainMonthly+querySubMonthly;
			/*queryMain = "FROM Parents as parents where  parents.student.dateofbirth = '2006-04-06'"; */
			System.out.println("SEARCH QUERY ***** "+queryMainMonthly);
			feesDetailsListMonthly = userDao.getReceiptDetailsList(queryMainMonthly);
			
				}
			long sumOfFeesDaily = 0l;
			for (Receiptinfo receiptinfo : feesDetailsListDaily) {
				sumOfFeesDaily = sumOfFeesDaily + receiptinfo.getTotalamount();
			}
			
			long sumOfFeesMonthly = 0l;
			for (Receiptinfo receiptinfo : feesDetailsListMonthly) {
				sumOfFeesMonthly = sumOfFeesMonthly + receiptinfo.getTotalamount();
			}

			result.setSumOfFeesDaily(sumOfFeesDaily);
			result.setSumOfFeesMonthly(sumOfFeesMonthly);
			result.setCurrentMonth(Currentmonth+"'s");
			result.setSuccess(true);

			return result;
	}
	
	private Integer getLedgerAccountId(String itemAccount) {
		
		int result = 0;

        	String ItemLedgerId = propertiesUtil.getPropertiesValue(itemAccount);

		    if(ItemLedgerId!=null) {
		    	result = Integer.parseInt(ItemLedgerId);
		    }else {
		    	String ItemLedger = propertiesUtil.getPropertiesValue(itemAccount.toLowerCase());
		    	result = Integer.parseInt(ItemLedger.toLowerCase());
		    }

		    return result;
	}

	public FeesDetailsResponseDto getFeesDetails(FeesReportDto dto) {
		FeesDetailsResponseDto result = FeesDetailsResponseDto.builder().build();
		
		try {
			String academicYear = dto.getAcademicYear();
			String studentId = dto.getStudentId();
			if(StringUtils.hasLength(studentId) && StringUtils.hasLength(academicYear)) {
				Integer id = Integer.parseInt(studentId);
				
				//Currentacademicyear currentYear = new YearDAO().showYear();
				//httpSession.setAttribute("currentyearfromservice",currentYear.getCurrentacademicyear());
				
				List<Receiptinfo> rinfo = feesCollectionDAO.getReceiptDetailsPerStudent(id,academicYear);
				result.setReceiptInfo(rinfo);
				List<Studentfeesstructure> feesstructure = studentDetailsDao.getStudentFeesStructure(id, academicYear);
				
				long totalSum = 0l;
				for (Receiptinfo receiptInfoSingle : rinfo) {
					totalSum = totalSum + receiptInfoSingle.getTotalamount();
				}
				
				long totalFeesAmount = 0l;
				for (Studentfeesstructure studentfeesstructureSingle : feesstructure) {
					totalFeesAmount = totalFeesAmount+studentfeesstructureSingle.getFeesamount()-studentfeesstructureSingle.getWaiveoff()-studentfeesstructureSingle.getConcession();
				}

				result.setFeesStructure(feesstructure);
				result.setTotalSum(totalSum);
				result.setDueAmount(totalFeesAmount-totalSum);
				result.setTotalFeesAmount(totalFeesAmount);
				result.setAcademicPerYear(academicYear);
				result.setCurrentAcademicYear(academicYear);
				result.setSuccess(true);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return result;
	}

	public ResultResponse exportDataForStudentsFeesReport(StudentFeesDto dto) {

		ResultResponse result = ResultResponse.builder().build();

		try (XSSFWorkbook workbook = new XSSFWorkbook()) {

			List<StudentFeesReport> studentFeesReportList = dto.getStudentFeesReportList();
			XSSFSheet sheet = workbook.createSheet("ListOfStudents");

			// Pass 1: Collect all unique fee category names in insertion order for dynamic columns
			Set<String> feeCategoryColumns = new LinkedHashSet<>();
			for (StudentFeesReport studentFeesReport : studentFeesReportList) {
				List<Studentfeesstructure> sfs = studentFeesReport.getStudentFeesStructure();
				if (sfs != null) {
					for (Studentfeesstructure studentFee : sfs) {
						feeCategoryColumns.add(studentFee.getFeescategory().getFeescategoryname());
					}
				}

				List<Studentotherfeesstructure> otherSfs = studentFeesReport.getStudentOtherFeesStructure();
				if (otherSfs != null) {
					for (Studentotherfeesstructure otherFee : otherSfs) {
						feeCategoryColumns.add(otherFee.getOtherfeescategory().getFeescategoryname() + " (Other)");
					}
				}
			}

			// Build dynamic header list
			List<Object> headers = new ArrayList<>();
			headers.add("UID");
			headers.add("Admission Number");
			headers.add("Student Name");
			headers.add("Class & Sec");
			headers.add("Father Name");
			headers.add("Contact Number");
			headers.addAll(feeCategoryColumns);
			headers.add("Total Paid Summary");
			headers.add("Total Due Summary");
			headers.add("Total Fees Summary");

			// Pass 2: Build student rows with each fee category's due amount in its own column
			List<Object[]> rows = new ArrayList<>();
			for (StudentFeesReport studentFeesReport : studentFeesReportList) {

				Map<String, Long> categoryDueMap = new HashMap<>();
				long paidAmount = 0L;
				long dueAmount = 0L;
				long totalAmount = 0L;

				List<Studentfeesstructure> sfs = studentFeesReport.getStudentFeesStructure();
				if (sfs != null) {
					for (Studentfeesstructure studentFee : sfs) {
						long feesTotal = studentFee.getFeesamount() - studentFee.getConcession() - studentFee.getWaiveoff();
						long feesPaid = studentFee.getFeespaid();
						long feesDue = feesTotal - feesPaid;
						paidAmount += feesPaid;
						dueAmount += feesDue;
						totalAmount += feesTotal;

						String categoryName = studentFee.getFeescategory().getFeescategoryname();
						categoryDueMap.merge(categoryName, feesDue, Long::sum);
					}
				}

				// Other fees: only filled by the consolidated fees due report
				List<Studentotherfeesstructure> otherSfs = studentFeesReport.getStudentOtherFeesStructure();
				if (otherSfs != null) {
					for (Studentotherfeesstructure otherFee : otherSfs) {
						long feesTotal = toLong(otherFee.getFeesamount()) - toLong(otherFee.getConcession()) - toLong(otherFee.getWaiveoff());
						long feesPaid = toLong(otherFee.getFeespaid());
						long feesDue = feesTotal - feesPaid;
						paidAmount += feesPaid;
						dueAmount += feesDue;
						totalAmount += feesTotal;

						String otherCategoryName = otherFee.getOtherfeescategory().getFeescategoryname() + " (Other)";
						categoryDueMap.merge(otherCategoryName, feesDue, Long::sum);
					}
				}

				List<Object> rowData = new ArrayList<>();
				rowData.add(DataUtil.emptyString(studentFeesReport.getParents().getStudent().getStudentexternalid()));
				rowData.add(DataUtil.emptyString(studentFeesReport.getParents().getStudent().getAdmissionnumber()));
				rowData.add(DataUtil.emptyString(studentFeesReport.getParents().getStudent().getName()));
				rowData.add(DataUtil.emptyString(studentFeesReport.getParents().getStudent().getClassstudying().replace("--", " ")));
				rowData.add(DataUtil.emptyString(studentFeesReport.getParents().getFathersname()));
				rowData.add(DataUtil.emptyString(studentFeesReport.getParents().getContactnumber()));

				// Add due amount for each dynamic fee category column (0 if not applicable to this student)
				for (String category : feeCategoryColumns) {
					rowData.add(categoryDueMap.getOrDefault(category, 0L));
				}

				rowData.add(paidAmount);
				rowData.add(dueAmount);
				rowData.add(totalAmount);

				rows.add(rowData.toArray());
			}

			// Write header row
			Row headerRow = sheet.createRow(0);
			int headerCellNum = 0;
			for (Object obj : headers) {
				Cell cell = headerRow.createCell(headerCellNum++);
				if (obj instanceof String) {
					cell.setCellValue((String) obj);
				}
			}

			// Write data rows
			int rowNum = 1;
			for (Object[] objArr : rows) {
				Row row = sheet.createRow(rowNum++);
				int cellNum = 0;
				for (Object obj : objArr) {
					Cell cell = row.createCell(cellNum++);
					if (obj instanceof Date) {
						cell.setCellValue((Date) obj);
					} else if (obj instanceof Boolean) {
						cell.setCellValue((Boolean) obj);
					} else if (obj instanceof String) {
						cell.setCellValue((String) obj);
					} else if (obj instanceof Number) {
						cell.setCellValue(((Number) obj).doubleValue());
					}
				}
			}

			try (FileOutputStream out = new FileOutputStream(new File(System.getProperty("java.io.tmpdir") + "/studentsfeesreport.xlsx"))) {
				workbook.write(out);
			}
			result.setSuccess(true);

		} catch (Exception e) {
			e.printStackTrace();
			result.setSuccess(false);
		}

		return result;
	}

	public ResultResponse downlaod() {
		ResultResponse result = ResultResponse.builder().build();

		try {

			File downloadFile = new File(System.getProperty("java.io.tmpdir")+"/studentsfeesreport.xlsx");
	        FileInputStream inStream = new FileInputStream(downloadFile);

	        // get MIME type of the file
			String mimeType = "application/vnd.ms-excel";

			// set content attributes for the response
			response.setContentType(mimeType);
			// response.setContentLength((int) bis.length());

			// set headers for the response
			String headerKey = "Content-Disposition";
			String headerValue = String.format("attachment; filename=\"%s\"",
					"studentsfeesreport.xlsx");
			response.setHeader(headerKey, headerValue);

			// get output stream of the response
			OutputStream outStream = response.getOutputStream();

			byte[] buffer = new byte[Constants.BUFFER_SIZE];
			int bytesRead = -1;

			// write bytes read from the input stream into the output stream
			while ((bytesRead = inStream.read(buffer)) != -1) {
				outStream.write(buffer, 0, bytesRead);
			}

			inStream.close();
			outStream.close();
			result.setSuccess(true);
		} catch (Exception e) {
			System.out.println("" + e);
		}
		result.setSuccess(false);
		return result;
	}

	public ResultResponse getFeesStampDueReport(FeesReportDto dto, String branchId, String currentAcademicYear) {
		ResultResponse result = ResultResponse.builder().build();
		
		String academicYear = dto.getAcademicYear();
		//Get Students
		
		List<Parents> searchStudentList = new ArrayList<Parents>();
		
		if(branchId!=null){
		
		String queryMain = "From Parents as parents where";
		String[] addClass = dto.getAddClass();
		StringBuffer conClassStudying = new StringBuffer();

			int i = 0;
			for (String classOne : addClass) {
				
				if(i>0) {
					conClassStudying.append("' OR parents.student.classstudying LIKE '"+classOne+"--"+"%");
				}else {
					conClassStudying.append(classOne+"--"+"%");
				}
				
				i++;
			}
		
		String classStudying = DataUtil.emptyString(conClassStudying.toString());
		String querySub = "";

		if (!classStudying.equalsIgnoreCase("")) {
			querySub = querySub + " (parents.student.classstudying like '"
					+ classStudying + "') AND parents.student.archive=0 and parents.student.passedout=0 AND parents.student.droppedout=0 and parents.student.leftout=0 AND parents.branchid="+Integer.parseInt(branchId)+" order by parents.student.admissionnumber ASC";
		}

		if(!"".equalsIgnoreCase(querySub)) {
			queryMain = queryMain + querySub;
			searchStudentList = studentDetailsDao.getStudentsList(queryMain);
		}
		
	}
		//End Students
		
		
		if(currentAcademicYear!=null){
			
			List<StudentFeesReport> studentFeesReportList = new ArrayList<StudentFeesReport>();
			
			for (Parents parents : searchStudentList) {
				
				StudentFeesReport studentFeesReport = new StudentFeesReport();
				
				Integer id = parents.getStudent().getSid();
				List<Studentfeesstructure> feesstructure = studentDetailsDao.getStudentFeesStructure(id, academicYear);
				
				if (feesstructure.size() == 0) {
					
					studentFeesReport.setParents(parents);
					studentFeesReport.setStudentFeesStructure(feesstructure);
					
					studentFeesReportList.add(studentFeesReport);
					
				}
			}

			result.setResultList(studentFeesReportList);
			result.setSuccess(true);
		}
		return result;
	  }
	
		public StampFeeResponseDto getotherStampFees(StampFeeDto dto, String currentAcademicYear) {
			StampFeeResponseDto result = StampFeeResponseDto.builder().build();
			
			String studentId = dto.getStudentId();
			if (StringUtils.hasLength(currentAcademicYear) && StringUtils.hasLength(studentId)) {
				String academicYear = dto.getAcademicYear();

				Integer id = Integer.parseInt(dto.getStudentId());
				List<Studentotherfeesstructure> feesstructure = studentDetailsDao.getStudentOtherFeesStructure(id, academicYear);
				// List<Feescollection> feesCollection = feesCollectionDAO.getFeesForTheCurrentYear(id, httpSession.getAttribute(CURRENTACADEMICYEAR).toString());
				Map<Studentotherfeesstructure, Long> feesMap = new LinkedHashMap<Studentotherfeesstructure, Long>();

				for (Map.Entry<Studentotherfeesstructure, Long> feescollection2 : feesMap.entrySet()) {
					Studentotherfeesstructure sf = feescollection2.getKey();
					sf.getOtherfeescategory().getFeescategoryname();
				}

				for (Studentotherfeesstructure singleFeesStructure : feesstructure) {
					Long totalAmountPerCategory = 0l;
					/*for (Feescollection singleFeescollection : feesCollection) {
					
						if(singleFeescollection.getSfsid() == singleFeesStructure.getSfsid()){
							totalAmountPerCategory = totalAmountPerCategory + singleFeescollection.getAmountpaid();
						}
					
					}*/
					Long totalDueAmount = singleFeesStructure.getFeesamount() - singleFeesStructure.getFeespaid() - singleFeesStructure.getConcession() - singleFeesStructure.getWaiveoff();

					if (totalDueAmount > 0) {
						feesMap.put(singleFeesStructure, totalDueAmount);
					}

				}

				result.setOtherFeesMap(feesMap);
				result.setStudentNameDetails(dto.getStudentName());
				result.setAdmNoDetails(dto.getAdmissionNo());
				result.setClassAndSecDetails(dto.getClassAndSec());
				result.setStudentIdDetails(dto.getStudentId());
				result.setDateOfFeesDetails(dto.getDateOfFees());
				result.setSuccess(true);
			}
			return result;
		}
	
	public FeesDetailsResponseDto getotherFeesDetails(FeesReportDto dto) {
		FeesDetailsResponseDto result = FeesDetailsResponseDto.builder().build();

		try {
			if (StringUtils.hasLength(dto.getStudentId()) && StringUtils.hasLength(dto.getAcademicYear())) {
				Integer id = Integer.parseInt(dto.getStudentId());
				String academicYear = dto.getAcademicYear();

				// Currentacademicyear currentYear = new YearDAO().showYear();
				// httpSession.setAttribute("currentyearfromservice",currentYear.getCurrentacademicyear());

				List<Receiptinfo> rinfo = feesCollectionDAO.getReceiptDetailsPerStudent(id, academicYear);
				result.setReceiptInfo(rinfo);
				List<Studentotherfeesstructure> feesstructure = studentDetailsDao.getStudentOtherFeesStructure(id,
						academicYear);

				long totalSum = 0l;
				for (Receiptinfo receiptInfoSingle : rinfo) {
					totalSum = totalSum + receiptInfoSingle.getTotalamount();
				}

				long totalFeesAmount = 0l;
				for (Studentotherfeesstructure studentfeesstructureSingle : feesstructure) {
					totalFeesAmount = totalFeesAmount + studentfeesstructureSingle.getFeesamount() - studentfeesstructureSingle.getWaiveoff() - studentfeesstructureSingle.getConcession();
				}

				result.setOtherFeesStructure(feesstructure);
				result.setTotalSum(totalSum);
				result.setDueAmount(totalFeesAmount - totalSum);
				result.setTotalFeesAmount(totalFeesAmount);
				result.setAcademicPerYear(academicYear);
				result.setCurrentAcademicYear(academicYear);
				result.setSuccess(true);
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return result;
	}

	public void otherpreview() {

		 Integer sid=DataUtil.parseInt(request.getParameter("sid"));	
		 Integer id=DataUtil.parseInt(request.getParameter("id"));
		 Integer idFees=DataUtil.parseInt(request.getParameter("id"));
		    List<Otherfeescollection> list = feesCollectionDAO.otherreadListOfObject(id);
				httpSession.setAttribute("feescollection", list);
				Student student = studentDetailsDao.readUniqueObject(sid);
				httpSession.setAttribute("student", student);
				Parents parents = parentsDetailsDao.readUniqueObject(sid);
				httpSession.setAttribute("parents", parents);
				Feesdetails feesdetails = feesDetailsDao.readUniqueObject(idFees);
				NumberToWord toWord = new NumberToWord();
				String grandTotal = "";
				if(feesdetails.getGrandtotal() != null || !feesdetails.getGrandtotal().equalsIgnoreCase("")){
					String gTotal = feesdetails.getGrandtotal();
					gTotal =  gTotal.substring(0, gTotal.indexOf('.'));
					grandTotal = toWord.convert(Integer.parseInt(gTotal));
				}

				StringBuffer res = new StringBuffer();
				String[] strArr = grandTotal.split(" ");

				for(String str : strArr){
					char[] stringArray = str.trim().toCharArray();
					stringArray[0] = Character.toUpperCase(stringArray[0]);
					str = new String(stringArray);
					res.append(str).append(" ");
				}
				grandTotal = res.toString().trim();
				httpSession.setAttribute("grandTotal", grandTotal+" "+"Only");
				httpSession.setAttribute("feesdetails", feesdetails);

	}
	
	public Otherreceiptinfo addother(AddFeesCollectionDto dto, String currentAcademicYear, String branchId, String userId, String userName) {

		List<Otherfeescollection> feescollection = new ArrayList<Otherfeescollection>();
		Otherreceiptinfo receiptInfo =new Otherreceiptinfo();
		boolean createFeesCollection = false;
		if(currentAcademicYear!=null){

		String sid = dto.getStudentId();
		String[] amountPaying = dto.getAmountPaying();
		String[] fine = dto.getFine();
		String[] studentSfsIds = dto.getStudentSfsIds();

		//Get Payment Details
		String paymentMethod = dto.getPaymentMethod();
		String ackNo = dto.getAckNo();
		String ackNoVoucherNarration = "";
		String transferDate = dto.getTransferDate();
		String transferBankname = dto.getTransferBankName();
		String chequeNo = dto.getChequeNo();
		String chequeNoVoucherNarration = "";
		String chequeDate = dto.getChequeDate();
		String chequeBankname = dto.getChequeBankName();
		String paymentType = "Cash";

			if("banktransfer".equalsIgnoreCase(paymentMethod)) {
				ackNoVoucherNarration = " acknowledgement number: "+ackNo+" , Amount transfer date: "+transferDate;
				paymentType = "Bank Transfer";
			}else if("chequetransfer".equalsIgnoreCase(paymentMethod)) {
				chequeNoVoucherNarration = " cheque number: "+chequeNo+" , Amount clearance date: "+chequeDate;
				paymentType = "Cheque";
			}

		//End Payment Details

		if(studentSfsIds!=null){
			Student student = studentDetailsDao.readUniqueObject(DataUtil.parseInt(sid));
			// create receipt information
			receiptInfo.setAcademicyear(dto.getAcademicYear());
			receiptInfo.setDate(DateUtil.indiandateParser(dto.getDateOfFeesDetails()));
			receiptInfo.setStudent(student);
			receiptInfo.setBranchid(Integer.parseInt(branchId));
			receiptInfo.setUserid(Integer.parseInt(userId));
			receiptInfo.setClasssec(dto.getClassAndSecDetails());
			Long grantTotal = 0l;
			for (int i = 0; i < studentSfsIds.length; i++) {
				String[] totalAmount = studentSfsIds[i].split("_");
				grantTotal+=DataUtil.parseLong(amountPaying[Integer.parseInt(totalAmount[1])]);
			}
			receiptInfo.setTotalamount(grantTotal);
			receiptInfo.setPaymenttype(paymentType);
			/* feesCollectionDAO.createReceipt(receiptInfo); */

				for (int i = 0; i < studentSfsIds.length; i++) {
					Otherfeescollection feesCollect = new Otherfeescollection();
					String[] studentSfsIdamount = studentSfsIds[i].split("_");
					feesCollect.setOtherFeesStructure(studentDetailsDao.getStudentOtherFeesStructureDetails(DataUtil.parseInt(studentSfsIdamount[0])));
					feesCollect.setAmountpaid(DataUtil.parseLong(amountPaying[Integer.parseInt(studentSfsIdamount[1])]));
					feesCollect.setStudent(student);
					feesCollect.setFine(DataUtil.parseLong(fine[i]));
					feesCollect.setDate(DateUtil.indiandateParser(dto.getDateOfFeesDetails()));
					feesCollect.setAcademicyear(dto.getAcademicYear());
					//feesCollect.setReceiptnumber(receiptInfo.getReceiptnumber());
					feesCollect.setBranchid(Integer.parseInt(branchId));
					feesCollect.setUserid(Integer.parseInt(userId));
					feescollection.add(feesCollect);
				}
				/* createFeesCollection = feesCollectionDAO.create(feescollection); */

			//Pass Receipt : Credit the student Fees Receivable & debit the cash

			int crFees = getLedgerAccountId("studentfeesreceivable"+Integer.parseInt(branchId));
			int drAccount = 0;

			if("cashpayment".equalsIgnoreCase(paymentMethod)) {
				drAccount = getLedgerAccountId(userName+Integer.parseInt(branchId));
			}else if("banktransfer".equalsIgnoreCase(paymentMethod)) {
				drAccount = getLedgerAccountId(transferBankname+Integer.parseInt(branchId));
			}else if("chequetransfer".equalsIgnoreCase(paymentMethod)) {
				drAccount = getLedgerAccountId(chequeBankname+Integer.parseInt(branchId));
			} 


			VoucherEntrytransactions transactions = new VoucherEntrytransactions();

			transactions.setDraccountid(drAccount);
			transactions.setCraccountid(crFees);
			transactions.setDramount(new BigDecimal(receiptInfo.getTotalamount()));
			transactions.setCramount(new BigDecimal(receiptInfo.getTotalamount()));
			transactions.setVouchertype(1);
			transactions.setTransactiondate(receiptInfo.getDate());
			transactions.setEntrydate(DateUtil.todaysDate());
			transactions.setNarration("Towards Fees Payment:  "+ackNoVoucherNarration+" "+chequeNoVoucherNarration);
			transactions.setCancelvoucher("no");
			transactions.setFinancialyear(accountDao.getCurrentFinancialYear(Integer.parseInt(branchId)).getFinancialid());
			transactions.setBranchid(Integer.parseInt(branchId));
			transactions.setUserid(Integer.parseInt(userId));

			String updateDrAccount="update Accountdetailsbalance set currentbalance=currentbalance+"+receiptInfo.getTotalamount()+" where accountdetailsid="+drAccount;

			String updateCrAccount="update Accountdetailsbalance set currentbalance=currentbalance+"+receiptInfo.getTotalamount()+" where accountdetailsid="+crFees;

			// End Receipt

			//Pass J.V. : Credit the student Fees as Income & debit the unearned revenue

			int crFeesIncome = getLedgerAccountId("studentfeesincome"+Integer.parseInt(branchId));
			int drAccountIncome = getLedgerAccountId("unearnedstudentfeesincome"+Integer.parseInt(branchId));

			VoucherEntrytransactions transactionsIncome = new VoucherEntrytransactions();

			transactionsIncome.setDraccountid(drAccountIncome);
			transactionsIncome.setCraccountid(crFeesIncome);
			transactionsIncome.setDramount(new BigDecimal(receiptInfo.getTotalamount()));
			transactionsIncome.setCramount(new BigDecimal(receiptInfo.getTotalamount()));
			transactionsIncome.setVouchertype(4);
			transactionsIncome.setTransactiondate(receiptInfo.getDate());
			transactionsIncome.setEntrydate(DateUtil.todaysDate());
			transactionsIncome.setNarration("Towards Fees Payment:  "+ackNoVoucherNarration+" "+chequeNoVoucherNarration);
			transactionsIncome.setCancelvoucher("no");
			transactionsIncome.setFinancialyear(accountDao.getCurrentFinancialYear(Integer.parseInt(branchId)).getFinancialid());
			transactionsIncome.setBranchid(Integer.parseInt(branchId));
			transactionsIncome.setUserid(Integer.parseInt(userId));

			String updateDrAccountIncome="update Accountdetailsbalance set currentbalance=currentbalance+"+receiptInfo.getTotalamount()+" where accountdetailsid="+drAccountIncome;

			String updateCrAccountIncome="update Accountdetailsbalance set currentbalance=currentbalance+"+receiptInfo.getTotalamount()+" where accountdetailsid="+crFeesIncome;

			// End J.V

			createFeesCollection = feesCollectionDAO.createother(receiptInfo,feescollection,transactions,updateDrAccount,updateCrAccount, transactionsIncome, updateDrAccountIncome,updateCrAccountIncome);

			if(createFeesCollection) {
				getFeesDetails(sid,dto.getAcademicYear());
				Parents parent = studentDetailsDao.readUniqueObjectParents(Integer.parseInt(sid));
				String studentName = parent.getStudent().getName().substring(0, Math.min(parent.getStudent().getName().length(), 17));
				smsService.sendSMS(parent.getContactnumber(), "of "+studentName+",Rs."+String.valueOf(receiptInfo.getTotalamount()) , "fees");
				//new SmsService(request, response).sendSMS(parent.getContactnumber(), "Total "+String.valueOf(receiptInfo.getTotalamount()) , "fees");
			}

		}
		}
		return receiptInfo;
	}
	
	public DetailsResponseDto otherpreview(Otherreceiptinfo receiptInfo, String currentAcademicYear) {
		DetailsResponseDto result = DetailsResponseDto.builder().build();

		if(currentAcademicYear!=null){

			Otherreceiptinfo rinfo = feesCollectionDAO.getOtherReceiptInfoDetails(receiptInfo.getReceiptnumber());
			Set<Otherfeescollection> setFeesCollection = rinfo.getFeesCollectionRecords();
			Map<String,Long> feeCatMap = new HashMap<String, Long>();

			for (Otherfeescollection feescollectionSingle : setFeesCollection) {
				List<Studentotherfeesstructure> studentfeesstructure = studentDetailsDao.getotherStudentFeesStructureDetails(feescollectionSingle.fetchSfsid());
				feeCatMap.put(studentfeesstructure.get(0).getOtherfeescategory().getFeescategoryname(), feescollectionSingle.getAmountpaid());
			}
			Date receiptDate = receiptInfo.getDate();
			String reDate = new SimpleDateFormat("dd/MM/yyyy").format(receiptDate);
			Student student = studentDetailsDao.readUniqueObject(receiptInfo.fetchSid());
			result.setStudent(student);
			result.setReceiptDate(reDate);
			result.setOtherReceiptInfo(receiptInfo);
			result.setFeeCatMap(feeCatMap);
			result.setSuccess(true);
		}
		return result;
	}
	
	public DetailsResponseDto otherpreviewDetails(String receiptNumber, String duplicate, String currentAcademicYear) {
		DetailsResponseDto result = DetailsResponseDto.builder().build();

		if(currentAcademicYear!=null){
            Otherreceiptinfo rinfo = feesCollectionDAO.getOtherReceiptInfoDetails(Integer.parseInt(receiptNumber));
			Set<Otherfeescollection> setFeesCollection = rinfo.getFeesCollectionRecords();
			Map<String,Long> feeCatMap = new HashMap<String, Long>();

			for (Otherfeescollection feescollectionSingle : setFeesCollection) {
				List<Studentotherfeesstructure> studentfeesstructure = studentDetailsDao.getotherStudentFeesStructureDetails(feescollectionSingle.fetchSfsid());
				feeCatMap.put(studentfeesstructure.get(0).getOtherfeescategory().getFeescategoryname(), feescollectionSingle.getAmountpaid());
			}
			Date receiptDate = rinfo.getDate();
			String reDate = new SimpleDateFormat("dd/MM/yyyy").format(receiptDate);
			Student student = studentDetailsDao.readUniqueObject(rinfo.fetchSid());
			Parents parents = parentsDetailsDao.readUniqueObject(rinfo.fetchSid());
			Login userLogin = userDao.getUniqueObject(rinfo.getUserid());
			result.setParents(parents);
			result.setStudent(student);
			result.setReceiptDate(reDate);
			result.setOtherReceiptInfo(rinfo);
			result.setFeeCatMap(feeCatMap);
			result.setDuplicate(duplicate);
			result.setUserLogin(userLogin);
			NumberToWord toWord = new NumberToWord();
			String grandTotal = toWord.convert(rinfo.getTotalamount().intValue());
			result.setGrandTotal(grandTotal+" "+"Only");
			result.setSuccess(true);

			getOtherFeesDetails(String.valueOf(rinfo.fetchSid()), rinfo.getAcademicyear());
		}
		return result;
	}
	
	public ResultResponse getotherFeesReport(FeesReportDto dto, String branchId, String currentAcademicYear) {
		ResultResponse result = ResultResponse.builder().build();

		String academicYear = dto.getAcademicYear();
		String[] feesCat = dto.getFeesCat();

		//Get Students

		List<Parents> searchStudentList = new ArrayList<Parents>();

		if(branchId!=null){

		String queryMain = "From Parents as parents where";
		String[] addClass = dto.getAddClass();
		StringBuffer conClassStudying = new StringBuffer();

			int i = 0;
			for (String classOne : addClass) {

				if(i>0) {
					conClassStudying.append("' OR parents.student.classstudying LIKE '"+classOne+"--"+"%");
				}else {
					conClassStudying.append(classOne+"--"+"%");
				}

				i++;
			}

		String classStudying = DataUtil.emptyString(conClassStudying.toString());
		String querySub = "";

		if (!classStudying.equalsIgnoreCase("")) {
			querySub = querySub + " (parents.student.classstudying like '"
					+ classStudying + "') AND parents.student.archive=0 and parents.student.passedout=0 AND parents.student.droppedout=0 and parents.student.leftout=0 AND parents.branchid="+Integer.parseInt(branchId)+" order by parents.student.admissionnumber ASC";
		}

		if(!"".equalsIgnoreCase(querySub)) {
			queryMain = queryMain + querySub;
			searchStudentList = studentDetailsDao.getStudentsList(queryMain);
		}

	}
		//End Students


		if(currentAcademicYear!=null){

			List<Studentotherfeesreport> studentOtherFeesReportList = new ArrayList<Studentotherfeesreport>();

			for (Parents parents : searchStudentList) {

				Studentotherfeesreport studentFeesReport = new Studentotherfeesreport();

				long id = parents.getStudent().getSid();

				List<Integer> feesCatList = new ArrayList<>(); 
				for (String feescat : feesCat) {
					feesCatList.add(Integer.parseInt(feescat));
				}
				List<Studentotherfeesstructure> feesstructure = studentDetailsDao.getStudentotherFeesStructurebyFeesCategory(id,feesCatList);

				if (feesstructure.size() > 0) {

					studentFeesReport.setParents(parents);
					studentFeesReport.setStudentFeesStructure(feesstructure);

					studentOtherFeesReportList.add(studentFeesReport);

				}
			}

			result.setResultList(studentOtherFeesReportList);
			result.setSuccess(true);
		}
		return result;
	  }

	public CancelledReceiptsResponseDto searchOtherFeesCollection(CancelledReceiptsDto dto, String strBranchId) {
		CancelledReceiptsResponseDto result = CancelledReceiptsResponseDto.builder().build();

		List<Otherreceiptinfo> feesDetailsList = new ArrayList<Otherreceiptinfo>();
		String branchId = dto.getBranchId();
		int idBranch = 0;
               
		if(strBranchId!=null){
		

	        if(branchId!=null) {
	        	String[] branchIdName = branchId.split(":");
	        	idBranch = Integer.parseInt(branchIdName[0]);
				result.setFeesDetailsBranchName(branchIdName[1]);
				result.setBranchName("Branch Name:");
	        }else {
	        	idBranch = Integer.parseInt(strBranchId);
	        }
	        
		String queryMain ="From Otherreceiptinfo as feesdetails where feesdetails.cancelreceipt=0 and feesdetails.branchid="+idBranch+" AND";
		String toDate= DataUtil.emptyString(dto.getToDate());
		String fromDate = DataUtil.emptyString(dto.getFromDate());
		String oneDay = DataUtil.emptyString(dto.getOneDay());
		String modeOfPayment = DataUtil.emptyString(dto.getModeOfPayment());
		
			String querySub = "";
			
			if(!oneDay.equalsIgnoreCase("")){
				querySub = " feesdetails.date = '"+oneDay+"'" ;
				 result.setDayOneCancel(oneDay);
				 result.setDateFromCancel("");
				 result.setDateToCancel("");
			}
			
			if(!fromDate.equalsIgnoreCase("")  && !toDate.equalsIgnoreCase("")){
				querySub = " feesdetails.date between '"+fromDate+"' AND '"+toDate+"'";
				result.setDateFromCancel(fromDate);
				result.setDateToCancel(toDate);
				result.setDayOneCancel("");
			}
			
			if(!modeOfPayment.equalsIgnoreCase("")){
				querySub = querySub+" and feesdetails.paymenttype = '"+modeOfPayment+"'" ;
			}
			
			queryMain = queryMain+querySub;
			/*queryMain = "FROM Parents as parents where  parents.student.dateofbirth = '2006-04-06'"; */
			System.out.println("SEARCH QUERY ***** "+queryMain);
			feesDetailsList = userDao.getOtherReceiptDetailsList(queryMain);
			
	}
			long sumOfFees = 0l;
			
			Map<Otherreceiptinfo,Parents> feesMap = new HashMap<Otherreceiptinfo,Parents>();

			for (Otherreceiptinfo receiptinfo : feesDetailsList) {
				sumOfFees = sumOfFees + receiptinfo.getTotalamount();
				Parents student = new Parents();
				student = studentDetailsDao.readUniqueObjectParents(receiptinfo.fetchSid());
				feesMap.put(receiptinfo, student);
			}
			result.setFeesMap(feesMap);
			result.setOtherfeesDetailsList(feesDetailsList);
			result.setSumOfFees(sumOfFees);
			result.setSuccess(true);

			return result;
	}
	
	public DetailsResponseDto previewOtherFeesDetails(String sId, String strReceiptNo, String currentAcademicYear) {
		DetailsResponseDto result = DetailsResponseDto.builder().build();
		
		if(currentAcademicYear!=null){
			int sid=DataUtil.parseInt(sId);
			int receiptNo = DataUtil.parseInt(strReceiptNo);
			 
			Otherreceiptinfo rinfo = feesCollectionDAO.getOtherReceiptInfoDetails(receiptNo);
			Set<Otherfeescollection> setFeesCollection = rinfo.getFeesCollectionRecords();
			Map<String,Long> feeCatMap = new HashMap<String, Long>();

			for (Otherfeescollection feescollectionSingle : setFeesCollection) {
				Studentotherfeesstructure studentfeesstructure = studentDetailsDao.getStudentOtherFeesStructureDetails(feescollectionSingle.fetchSfsid());
				if (studentfeesstructure.getOtherfeescategory() != null) {
					feeCatMap.put(
							studentfeesstructure.getOtherfeescategory().getFeescategoryname(),
							feescollectionSingle.getAmountpaid()
						);
				}
			}
			Date receiptDate = rinfo.getDate();
			String reDate = new SimpleDateFormat("yyyy-MM-dd").format(receiptDate);
			Student student = studentDetailsDao.readUniqueObject(sid);
			result.setStudent(student);
			result.setReceiptDate(reDate);
			result.setOtherReceiptInfo(rinfo);
			result.setFeeCatMap(feeCatMap);
			result.setDuplicate("duplicate");
			result.setSuccess(true);

			getOtherFeesDetails(String.valueOf(rinfo.fetchSid()), rinfo.getAcademicyear());
			
		}
		return result;
	}
	
	private void getOtherFeesDetails(String sid, String academicYear) {
		
		try {
			Integer id = Integer.parseInt(sid);
			
			List<Otherreceiptinfo> rinfo = feesCollectionDAO.getOtherReceiptDetailsPerStudent(id,academicYear);
			request.setAttribute("receiptinfo",rinfo);
			List<Studentotherfeesstructure> feesstructure = studentDetailsDao.getStudentOtherFeesStructure(id, academicYear);
			
			long totalSum = 0l;
			for (Otherreceiptinfo receiptInfoSingle : rinfo) {
				totalSum = totalSum + receiptInfoSingle.getTotalamount();
			}
			
			long totalFeesAmount = 0l;
			for (Studentotherfeesstructure studentfeesstructureSingle : feesstructure) {
				totalFeesAmount = totalFeesAmount+studentfeesstructureSingle.getFeesamount()-studentfeesstructureSingle.getWaiveoff()-studentfeesstructureSingle.getConcession();
			}
			
				httpSession.setAttribute("feesstructure", feesstructure);
				httpSession.setAttribute("sumoffees", totalSum);
				httpSession.setAttribute("dueamount", totalFeesAmount-totalSum);
				httpSession.setAttribute("totalfees", totalFeesAmount);
				httpSession.setAttribute("academicPerYear", academicYear);
				httpSession.setAttribute("currentAcademicYear", academicYear);
				
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public ResultResponse cancelOtherFeesReceipt(String receiptId, String journalId, String strFeeReceiptId, String currentAcademicYear) {
		ResultResponse resultResponse = ResultResponse.builder().build();
		
		if(currentAcademicYear!=null){

            int feesReceiptId = DataUtil.parseInt(strFeeReceiptId);
			boolean result=false;
			List<Otherfeescollection> feesCollection = feesCollectionDAO.getOtherFeesCollectionDetails(feesReceiptId);
			Date now = new Date();
	        String pattern = "yyyy-MM-dd";
	        SimpleDateFormat formatter = new SimpleDateFormat(pattern);
			String todaysDate = formatter.format(now);
			
			result = feesDetailsDao.cancelOtherFeesReceipt(feesReceiptId, feesCollection, null, null, null,
					null, null, null);
			
			/*if(rid !=null && jid !=null ) {
				
				int receiptId = DataUtil.parseInt(rid);
				int journalId = DataUtil.parseInt(jid);
			
			// Cancel Voucher

				VoucherEntrytransactions receiptVoucherTransaction = new AccountDAO().getVoucherDetails(String.valueOf(receiptId));
				
			
				String updateReceiptDrAccount="update Accountdetailsbalance set currentbalance=currentbalance-"+receiptVoucherTransaction.getDramount()+" where accountdetailsid="+receiptVoucherTransaction.getDraccountid();
				String updateReceiptCrAccount="update Accountdetailsbalance set currentbalance=currentbalance-"+receiptVoucherTransaction.getCramount()+" where accountdetailsid="+receiptVoucherTransaction.getCraccountid();

				String cancelReceiptVoucher = "update VoucherEntrytransactions set cancelvoucher='yes', vouchercancellationdate='"+todaysDate+"' where transactionsid="+receiptId;
				
			
				VoucherEntrytransactions journalVoucherTransaction = new AccountDAO().getVoucherDetails(String.valueOf(journalId));
				
				// Dr
				Accountdetails accountDetailsDr = new AccountDAO().getAccountDetails(journalVoucherTransaction.getDraccountid());
				String updateJournalDrAccount= null;
				if(accountDetailsDr.getAccountGroupMaster().getAccountgroupid()==1 || accountDetailsDr.getAccountGroupMaster().getAccountgroupid()==5) {
					updateJournalDrAccount="update Accountdetailsbalance set currentbalance=currentbalance-"+journalVoucherTransaction.getDramount()+" where accountdetailsid="+journalVoucherTransaction.getDraccountid();
				}else {
					updateJournalDrAccount="update Accountdetailsbalance set currentbalance=currentbalance+"+journalVoucherTransaction.getDramount()+" where accountdetailsid="+journalVoucherTransaction.getDraccountid();
				}
				
				//Cr
				
				Accountdetails accountDetailsCr = new AccountDAO().getAccountDetails(journalVoucherTransaction.getCraccountid());
				String updateJournalCrAccount= null;
				
				if(accountDetailsCr.getAccountGroupMaster().getAccountgroupid()==2 || accountDetailsCr.getAccountGroupMaster().getAccountgroupid()==3 || accountDetailsCr.getAccountGroupMaster().getAccountgroupid()==4) {
					updateJournalCrAccount="update Accountdetailsbalance set currentbalance=currentbalance-"+journalVoucherTransaction.getCramount()+" where accountdetailsid="+journalVoucherTransaction.getCraccountid();
				}else {
					updateJournalCrAccount="update Accountdetailsbalance set currentbalance=currentbalance+"+journalVoucherTransaction.getCramount()+" where accountdetailsid="+journalVoucherTransaction.getCraccountid();
				}
				
				String cancelJournalVoucher = "update VoucherEntrytransactions set cancelvoucher='yes', vouchercancellationdate='"+todaysDate+"' where transactionsid="+journalId;
				
			
			// End Cancel Voucher
			result = new feesDetailsDAO().cancelOtherFeesReceipt(feesReceiptId, feesCollection, updateReceiptDrAccount, updateReceiptCrAccount, cancelReceiptVoucher,
					updateJournalDrAccount, updateJournalCrAccount, cancelJournalVoucher);
		}else {
			result = new feesDetailsDAO().cancelOtherFeesReceipt(feesReceiptId, feesCollection, null, null, null,
					null, null, null);
		}*/

			resultResponse.setSuccess(result);
			resultResponse.setSuccess(true);
		}
		return resultResponse;
	}

	public ResultResponse exportDataForStudentsOtherFeesReport(StudentFeesDto dto) {

		ResultResponse result = ResultResponse.builder().build();
		
		try {

			List<Studentotherfeesreport> studentOtherFeesReportList = dto.getStudentotherfeesreportList();
			
			// Creating an excel file
			XSSFWorkbook workbook = new XSSFWorkbook();
			XSSFSheet sheet = workbook.createSheet("ListOfStudents");
			Map<String, Object[]> data = new HashMap<String, Object[]>();
			Map<String, Object[]> headerData = new HashMap<String, Object[]>();
			headerData.put("Header",
					new Object[] { "UID", "Admission Number","Student Name", "Class & Sec","Father Name", "Contact Number", "Fees Details", "Total Due Summary", "Total Fees Summary"});
			int i = 1;
			for (Studentotherfeesreport studentFeesReport : studentOtherFeesReportList) {
				
				List<Studentotherfeesstructure> sfs = studentFeesReport.getStudentFeesStructure();
				String feesDetails = "";
				Long dueAmount = 0l;
				Long totalAmount = 0l;
				
				for (Studentotherfeesstructure studentFee : sfs) {
					Long feesDue = studentFee.getFeesamount()-studentFee.getFeespaid() - studentFee.getConcession() - studentFee.getWaiveoff();
					Long feesTotal = studentFee.getFeesamount() - studentFee.getConcession() - studentFee.getWaiveoff();
					dueAmount = dueAmount+studentFee.getFeesamount()-studentFee.getFeespaid()-studentFee.getConcession()-studentFee.getWaiveoff();
					totalAmount = totalAmount+studentFee.getFeesamount()-studentFee.getConcession()-studentFee.getWaiveoff();
					feesDetails=feesDetails+studentFee.getOtherfeescategory().getFeescategoryname()+":"+feesDue+"/"+feesTotal+"\n";
				}
				
				data.put(Integer.toString(i),
						new Object[] { DataUtil.emptyString(studentFeesReport.getParents().getStudent().getStudentexternalid()),  DataUtil.emptyString(studentFeesReport.getParents().getStudent().getAdmissionnumber()),
								 DataUtil.emptyString(studentFeesReport.getParents().getStudent().getName()),
								 DataUtil.emptyString(studentFeesReport.getParents().getStudent().getClassstudying().replace("--", " ")),
								 DataUtil.emptyString(studentFeesReport.getParents().getFathersname()),
								 DataUtil.emptyString(studentFeesReport.getParents().getContactnumber()),
								 DataUtil.emptyString(feesDetails),
								 String.valueOf(dueAmount),
								 String.valueOf(totalAmount) });
				i++;
			}
			
			Row headerRow = sheet.createRow(0);
			Object[] objArrHeader = headerData.get("Header");
			int cellnum1 = 0;
			for (Object obj : objArrHeader) {
				Cell cell = headerRow.createCell(cellnum1++);
				if (obj instanceof String)
					cell.setCellValue((String) obj);
			}
			Set<String> keyset = data.keySet();
			int rownum = 1;
			for (String key : keyset) {
				Row row = sheet.createRow(rownum++);
				Object[] objArr = data.get(key);
				int cellnum = 0;
				for (Object obj : objArr) {
					Cell cell = row.createCell(cellnum++);
					if (obj instanceof Date)
						cell.setCellValue((Date) obj);
					else if (obj instanceof Boolean)
						cell.setCellValue((Boolean) obj);
					else if (obj instanceof String)
						cell.setCellValue((String) obj);
					else if (obj instanceof Double)
						cell.setCellValue((Double) obj);
				}
			}
				
				FileOutputStream out = new FileOutputStream(new File(System.getProperty("java.io.tmpdir")+"/studentsfeesreport.xlsx"));
				workbook.write(out);
				out.close();
				result.setSuccess(true);
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		result.setSuccess(false);
		return result;
		// getFile(name, path);
	}

	public FeesCategoryResponseDto getFeesCollectionCategory(FeesCategoryDto dto, String strBranchId) {
		FeesCategoryResponseDto result = FeesCategoryResponseDto.builder().build();
		 
		List<Receiptinfo> feesDetailsList = new ArrayList<Receiptinfo>();
		List<Otherreceiptinfo> otherFeesDetailsList = new ArrayList<Otherreceiptinfo>();
		String branchId = dto.getBranchId();
		int idBranch = 0;
               
		Map<String, Long> feeCategoryCollectionMapReport = new LinkedHashMap<String, Long>();

		if(strBranchId!=null){
		

	        if(branchId!=null) {
	        	String[] branchIdName = branchId.split(":");
	        	idBranch = Integer.parseInt(branchIdName[0]);
				result.setFeesDetailsBranchName(branchIdName[1]);
				result.setBranchName("Branch Name:");
	        }else {
	        	idBranch = Integer.parseInt(strBranchId);
	        }
	        
		String queryMain ="From Receiptinfo as feesdetails where feesdetails.cancelreceipt=0 and feesdetails.branchid="+idBranch+" AND";
		String toDate= DataUtil.emptyString(dto.getToDate());
		String fromDate = DataUtil.emptyString(dto.getFromDate());
		
		
			String querySub = "";
			
			if(!fromDate.equalsIgnoreCase("")  && !toDate.equalsIgnoreCase("")){
				querySub = " feesdetails.date between '"+fromDate+"' AND '"+toDate+"'";
				result.setDateFrom(fromDate);
				result.setDateTo(toDate);
			}
			
			queryMain = queryMain+querySub;
			/*queryMain = "FROM Parents as parents where  parents.student.dateofbirth = '2006-04-06'"; */
			System.out.println("SEARCH QUERY ***** "+queryMain);
			feesDetailsList = userDao.getReceiptDetailsList(queryMain);
			
//Other Fees Details

			String queryMainOtherFees ="From Otherreceiptinfo as feesdetails where feesdetails.cancelreceipt=0 and feesdetails.branchid="+idBranch+" AND";
			String toDateOtherFees = DataUtil.emptyString(dto.getToDateOtherFees());
			String fromDateOtherFees = DataUtil.emptyString(dto.getFromDateOtherFees());
			String oneDayOtherFees = DataUtil.emptyString(dto.getOneDayOtherFees());


				String querySubOtherFees = "";

				if(!fromDateOtherFees.equalsIgnoreCase("")  && !toDateOtherFees.equalsIgnoreCase("")){
					querySubOtherFees = " feesdetails.date between '"+fromDateOtherFees+"' AND '"+toDateOtherFees+"'";
					result.setDateFrom(fromDateOtherFees);
					result.setDateTo(toDateOtherFees);
				}

				queryMainOtherFees = queryMainOtherFees+querySubOtherFees;
				/*queryMain = "FROM Parents as parents where  parents.student.dateofbirth = '2006-04-06'"; */
				System.out.println("SEARCH QUERY ***** "+queryMainOtherFees);
				otherFeesDetailsList = userDao.getOtherReceiptDetailsList(queryMainOtherFees);

			//End Other Fees Details

	}
			long sumOfFees = 0l;
			long fine = 0l;
			long misc = 0l;
			long feesByCash = 0;
			long feesByBank = 0;
			long feesByCashOtherFees = 0;
			long feesByBankOtherFees = 0;

			for (Receiptinfo receiptinfo : feesDetailsList) {
				sumOfFees = sumOfFees + receiptinfo.getTotalamount();
				fine = fine + receiptinfo.getFine();
				misc = misc + receiptinfo.getMisc();
			}
			
			Map<String, Long> feeCategoryCollectionMap = new LinkedHashMap<String, Long>();
			
			for (Receiptinfo receiptinfo : feesDetailsList) {
				
				Set<Feescollection> setFeesCollection = receiptinfo.getFeesCollectionRecords();
				Map<String,Long> feeCatMap = new HashMap<String, Long>();

				for (Feescollection feescollectionSingle : setFeesCollection) {
					List<Studentfeesstructure> studentfeesstructure = studentDetailsDao.getStudentFeesStructureDetails(feescollectionSingle.fetchSfsid());
					//feeCategoryFeeCollectionMap.get(studentfeesstructure.get(0).getFeescategory().getFeescategoryname());
					//feeCatMap.put(studentfeesstructure.get(0).getFeescategory().getFeescategoryname(), feescollectionSingle.getAmountpaid());
					
					for (Studentfeesstructure studentfeesSingle : studentfeesstructure) {
			            if (feeCategoryCollectionMap.containsKey(studentfeesSingle.getFeescategory().getFeescategoryname())) {
			            	feeCategoryCollectionMap.put(studentfeesSingle.getFeescategory().getFeescategoryname(), feeCategoryCollectionMap.get(studentfeesSingle.getFeescategory().getFeescategoryname()) + feescollectionSingle.getAmountpaid());
			            } else {
			            	feeCategoryCollectionMap.put(studentfeesSingle.getFeescategory().getFeescategoryname(), feescollectionSingle.getAmountpaid());
			            }
			        }
				}

				String cashOrBank = receiptinfo.getPaymenttype();
				if(cashOrBank.contains("Cash")) {
					feesByCash = feesByCash+receiptinfo.getTotalamount();
				}else if(cashOrBank.contains("Bank") || cashOrBank.contains("Cheque")) {
					feesByBank = feesByBank+receiptinfo.getTotalamount();
				}
			}
			
		for (Receiptinfo receiptinfo : feesDetailsList) {
				
			
			if(receiptinfo.getFine()>0) {
				
				if (feeCategoryCollectionMap.containsKey("Fine")) {
	            	feeCategoryCollectionMap.put("Fine", feeCategoryCollectionMap.get("Fine") + receiptinfo.getFine());
	            } else {
	            	feeCategoryCollectionMap.put("Fine", receiptinfo.getFine());
	            }
			}
			if(receiptinfo.getMisc()>0) {
				if (feeCategoryCollectionMap.containsKey("Miscellaneous")) {
	            	feeCategoryCollectionMap.put("Miscellaneous", feeCategoryCollectionMap.get("Miscellaneous") + receiptinfo.getMisc());
	            } else {
	            	feeCategoryCollectionMap.put("Miscellaneous", receiptinfo.getMisc());
	            }
			}
		}

		for (Map.Entry<String, Long> entry : feeCategoryCollectionMap.entrySet()) {

			feeCategoryCollectionMapReport.put(entry.getKey(), entry.getValue());
			/*
			 if(entry.getKey().contains("Fee")) { tutionFees =
			  tutionFees+entry.getValue(); }else {
			  feeCategoryCollectionMapReport.put(entry.getKey(), entry.getValue()); }
			 */
		}

		//feeCategoryCollectionMapReport.put("Tuition Fee", tutionFees);

		//Other Fees

		long sumOfFeesOtherFees = 0l;
		for (Otherreceiptinfo receiptinfo : otherFeesDetailsList) {
			sumOfFeesOtherFees = sumOfFeesOtherFees + receiptinfo.getTotalamount();
		}

		Map<String, Long> otherFeeCategoryCollectionMap = new LinkedHashMap<String, Long>();

		for (Otherreceiptinfo receiptinfo : otherFeesDetailsList) {

			Set<Otherfeescollection> setFeesCollectionOtherFees = receiptinfo.getFeesCollectionRecords();

			for (Otherfeescollection feescollectionSingle : setFeesCollectionOtherFees) {
				Studentotherfeesstructure studentfeesstructure = studentDetailsDao.getStudentOtherFeesStructureDetails(feescollectionSingle.fetchSfsid());
				//feeCategoryFeeCollectionMap.get(studentfeesstructure.get(0).getFeescategory().getFeescategoryname());
				//feeCatMap.put(studentfeesstructure.get(0).getFeescategory().getFeescategoryname(), feescollectionSingle.getAmountpaid());

				if (studentfeesstructure.getOtherfeescategory() != null) {
		            if (otherFeeCategoryCollectionMap.containsKey(studentfeesstructure.getOtherfeescategory().getFeescategoryname())) {
		            	otherFeeCategoryCollectionMap.put(studentfeesstructure.getOtherfeescategory().getFeescategoryname(), otherFeeCategoryCollectionMap.get(studentfeesstructure.getOtherfeescategory().getFeescategoryname()) + feescollectionSingle.getAmountpaid());
		            } else {
		            	otherFeeCategoryCollectionMap.put(studentfeesstructure.getOtherfeescategory().getFeescategoryname(), feescollectionSingle.getAmountpaid());
		            }
		        }
			}

			String cashOrBank = receiptinfo.getPaymenttype();
			if(cashOrBank.contains("Cash")) {
				feesByCashOtherFees = feesByCash+receiptinfo.getTotalamount();
			}else if(cashOrBank.contains("Bank") || cashOrBank.contains("Cheque")) {
				feesByBankOtherFees = feesByBank+receiptinfo.getTotalamount();
			}
		}

		for (Map.Entry<String, Long> entry : otherFeeCategoryCollectionMap.entrySet()) {
			feeCategoryCollectionMapReport.put(entry.getKey(), entry.getValue());
			}
		//feeCategoryCollectionMapReport.put("Other Fee", otherFees);

		//End Other Fees


		result.setFeeCategoryCollectionMapReport(feeCategoryCollectionMapReport);
		result.setFeesByCash(feesByCash);
		result.setFeesByBank(feesByBank);
		result.setFeesByCashOtherFees(feesByCashOtherFees);
		result.setFeesByBankOtherFees(feesByBankOtherFees);
		result.setSuccess(true);

		return result;
	}

	public ResultResponse printFeesDueHeadWiseReport(StudentFeesDto dto) {

		boolean writeSucees = false;
		
			List<StudentFeesReport> studentFeesReportList = dto.getStudentFeesReportList();
			
			// Creating an excel file
			int i = 1;
			for (StudentFeesReport studentFeesReport : studentFeesReportList) {
				
				List<Studentfeesstructure> sfs = studentFeesReport.getStudentFeesStructure();
				String feesDetails = "";
				Long dueAmount = 0l;
				Long totalAmount = 0l;
				
				for (Studentfeesstructure studentFee : sfs) {
					Long feesDue = studentFee.getFeesamount()-studentFee.getFeespaid() - studentFee.getConcession() - studentFee.getWaiveoff();
					Long feesTotal = studentFee.getFeesamount() - studentFee.getConcession() - studentFee.getWaiveoff();
					dueAmount = dueAmount+studentFee.getFeesamount()-studentFee.getFeespaid()-studentFee.getConcession()-studentFee.getWaiveoff();
					totalAmount = totalAmount+studentFee.getFeesamount()-studentFee.getConcession()-studentFee.getWaiveoff();
					feesDetails=feesDetails+studentFee.getFeescategory().getFeescategoryname()+":"+feesDue+"/"+feesTotal+"\n";
				}
				writeSucees = true;
			}
			return ResultResponse.builder().success(writeSucees).build();
	}

	public CancelledReceiptsResponseDto printOtherDataForFees(CancelledReceiptsDto dto) {
		CancelledReceiptsResponseDto result = CancelledReceiptsResponseDto.builder().build();
		
		String[] feesIds = dto.getFeesIds();
		Otherreceiptinfo receiptInfo = new Otherreceiptinfo();
		Parents student = new Parents();
		Map<Otherreceiptinfo,Parents> feesMap = new HashMap<Otherreceiptinfo,Parents>();
		String toDate= DataUtil.dateFromatConversionDashToSlash(dto.getToDate());
		String fromDate = DataUtil.dateFromatConversionDashToSlash(dto.getFromDate());
		String oneDay = DataUtil.dateFromatConversionDashToSlash(dto.getOneDay());
		
		long sumOfFees = 0l;
		
		if (feesIds != null) {
			for (String id : feesIds) {
				if (id != null || id != "") {
					
					receiptInfo = feesDetailsDao.readOtherFeesDetails(Integer.parseInt(id));
					student = studentDetailsDao.readUniqueObjectParents(receiptInfo.fetchSid());
					feesMap.put(receiptInfo, student);
					sumOfFees = sumOfFees + receiptInfo.getTotalamount();
				}

			}
		}
		result.setFeesMap(feesMap);
		result.setSumOfFees(sumOfFees);
		if(oneDay.equalsIgnoreCase("")) {
			result.setDateToCancel("From Date: "+fromDate+"              To Date: "+toDate+"");
		}else {
			result.setDateToCancel("Date: "+oneDay+"");
		}
		result.setSuccess(true);
		return result;
	}
	
	public ResultResponse getDefaultersReport(FeesReportDto dto, String branchId, String currentAcademicYear) {
		ResultResponse result = ResultResponse.builder().build();

		String academicYear = dto.getAcademicYear();
		String[] feesCat = dto.getFeesCat();
		List<Integer> feesCatList = new ArrayList<>(); 
		

		//Get Students

		List<Parents> searchStudentList = new ArrayList<Parents>();

		if(branchId!=null){

		String queryMain = "From Parents as parents where";
		String[] addClass = dto.getAddClass();
		StringBuffer conClassStudying = new StringBuffer();

			int i = 0;
			for (String classOne : addClass) {

				if(i>0) {
					conClassStudying.append("' OR parents.student.classstudying LIKE '"+classOne+"--"+"%");
				}else {
					conClassStudying.append(classOne+"--"+"%");
				}

				i++;
			}

		String classStudying = DataUtil.emptyString(conClassStudying.toString());
		String querySub = "";

		if (!classStudying.equalsIgnoreCase("")) {
			querySub = querySub + " (parents.student.classstudying like '"
					+ classStudying + "') AND parents.student.archive=0 and parents.student.passedout=0 AND parents.student.droppedout=0 and parents.student.leftout=0 AND parents.student.branchid="+Integer.parseInt(branchId)+" order by parents.student.admissionnumber ASC";
		}

		if(!"".equalsIgnoreCase(querySub)) {
			queryMain = queryMain + querySub;
			searchStudentList = studentDetailsDao.getStudentsList(queryMain);
		}

	}
		//End Students

		//Get Fees Categories if fetched empty
		if(dto.getFeesCat()==null) {
			List<Feescategory> feecategoryList= feesCategoryDao.getfeecategoryofstudent(dto.getAddClass()[0],currentAcademicYear,branchId);
			 for (Feescategory CatFeesList : feecategoryList) {
				 feesCatList.add(CatFeesList.getIdfeescategory());
			}
		}else {
			for (String feescat : feesCat) {
				feesCatList.add(Integer.parseInt(feescat));
			}
		}
		
		
		 
		//End Fees Categories

		if(currentAcademicYear!=null){

			List<StudentFeesReport> studentFeesReportList = new ArrayList<StudentFeesReport>();

			for (Parents parents : searchStudentList) {

				Date dateNow = new Date();
				SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
		        String formattedDate = dateFormat.format(dateNow);
		        Date cDate = new Date();
		        try {
					cDate = dateFormat.parse(formattedDate);
				} catch (Exception e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
				Date DNDDate = parents.getStudent().getCrecorddate();

				if (DNDDate == null || cDate.compareTo(DNDDate) > 0) {

				StudentFeesReport studentFeesReport = new StudentFeesReport();

				Integer id = parents.getStudent().getSid();

				List<Studentfeesstructure> feesstructure = studentDetailsDao.getStudentFeesStructurebyFeesCategory(id,feesCatList);
				List<Studentfeesstructure> defaulterFeesstructure = new ArrayList<Studentfeesstructure>();
				Long totalDue = 0l;

				for (Studentfeesstructure studentFeesStructure : feesstructure) {

					String[] feesStartMonth = propertiesUtil.getPropertiesValue("feesstartmonth").split("/");
					 LocalDate currentDate = LocalDate.now();
				     LocalDate startDate = LocalDate.of(Integer.parseInt(feesStartMonth[2]), Integer.parseInt(feesStartMonth[1]), Integer.parseInt(feesStartMonth[0]));
				     LocalDate endDate = LocalDate.of(currentDate.getYear(), currentDate.getMonthValue(), currentDate.getDayOfMonth()); // Change this to your desired end date

				        // Calculate the period between the start date and end date
				        Period period = Period.between(startDate, endDate);

				        // Calculate the total number of months between the dates
				        int totalMonths = period.getYears() * 12 + period.getMonths();

				        // Add one month if the end date has not passed the start date's day
				        if (endDate.getDayOfMonth() < startDate.getDayOfMonth()) {
				            totalMonths--;
				        }

				        int totalFeesInstallments = studentFeesStructure.getTotalinstallment();
				        int value = 12/totalFeesInstallments;
				        int quotient = totalMonths/value;
				        Long feesPerInstallment = studentFeesStructure.getFeesamount()/totalFeesInstallments;
				        int installmentTillDate = quotient+1;
						Long ActualFeesToBePaid = feesPerInstallment*installmentTillDate;
						Long feesPaid = studentFeesStructure.getFeespaid();
						Long committedFees = studentFeesStructure.getFeesamount()/totalFeesInstallments;

						if(feesPaid < ActualFeesToBePaid) {
							totalDue = totalDue + (ActualFeesToBePaid-feesPaid);
							//studentFeesStructure.setFeespaid(ActualFeesToBePaid-feesPaid); //Using Fees paid as fees due amount as it is not being used elsewhere
							defaulterFeesstructure.add(studentFeesStructure);
						}
				}
				if(defaulterFeesstructure.size()>0) {
					studentFeesReport.setParents(parents);
					studentFeesReport.setStudentFeesStructure(defaulterFeesstructure);
					studentFeesReport.setDueAmount(totalDue);
					studentFeesReportList.add(studentFeesReport);
				}
			}

			}
			result.setResultList(studentFeesReportList);
			result.setSuccess(true);
		}
		return result;
	  }

	public CancelledReceiptsResponseDto viewCancelledOtherFeesReceipts(CancelledReceiptsDto dto, String strBranchId) {
		CancelledReceiptsResponseDto result = CancelledReceiptsResponseDto.builder().build();
		 
		List<Otherreceiptinfo> feesDetailsList = new ArrayList<>();
		String branchId = dto.getBranchId();
		int idBranch = 0;
              
		if(strBranchId!=null){
		

	        if(branchId!=null) {
	        	String[] branchIdName = branchId.split(":");
	        	idBranch = Integer.parseInt(branchIdName[0]);
				result.setFeesDetailsBranchName(branchIdName[1]);
				result.setBranchName("Branch Name:");
	        }else {
	        	idBranch = Integer.parseInt(strBranchId);
	        }
	        
		String queryMain ="From Otherreceiptinfo as feesdetails where cancelreceipt=1 and feesdetails.branchid="+idBranch+" AND";
		String toDate= DataUtil.emptyString(dto.getToDate());
		String fromDate = DataUtil.emptyString(dto.getFromDate());
		String oneDay = DataUtil.emptyString(dto.getOneDay());
		
		
			String querySub = "";
			
			if(!oneDay.equalsIgnoreCase("")){
				querySub = " feesdetails.date = '"+oneDay+"'" ;
				 result.setDayOneCancel(oneDay);
				 result.setDateFromCancel("");
				 result.setDateToCancel("");
			}
			
			if(!fromDate.equalsIgnoreCase("")  && !toDate.equalsIgnoreCase("")){
				querySub = " feesdetails.date between '"+fromDate+"' AND '"+toDate+"'";
				result.setDateFromCancel(fromDate);
				result.setDateToCancel(toDate);
				result.setDayOneCancel("");
				
			}
			
			queryMain = queryMain+querySub;
			/*queryMain = "FROM Parents as parents where  parents.student.dateofbirth = '2006-04-06'"; */
			feesDetailsList = userDao.getOtherReceiptDetailsList(queryMain);
			
	}
			long sumOfFees = 0l;
			for (Otherreceiptinfo receiptinfo : feesDetailsList) {
				sumOfFees = sumOfFees + receiptinfo.getTotalamount();
			}
			
			result.setOtherfeesDetailsList(feesDetailsList);
			result.setSumOfFees(sumOfFees);
			result.setSuccess(true);

			return result;
	}

	public ResultResponse getFeesReportDue(FeesReportDto dto, String branchId, String currentAcademicYear) {
		ResultResponse result = ResultResponse.builder().build();
		
		String academicYear = dto.getAcademicYear();
		String[] feesCat = dto.getFeesCat();
		
		//Get Students
		
		List<Parents> searchStudentList = searchFeesReportDueStudents(dto, branchId);
		//End Students
		
		
		if(currentAcademicYear!=null){
			
			List<StudentFeesReport> studentFeesReportList = new ArrayList<StudentFeesReport>();
			
			for (Parents parents : searchStudentList) {
				
				StudentFeesReport studentFeesReport = new StudentFeesReport();
				
				long id = parents.getStudent().getSid();
				
				List<Integer> feesCatList = new ArrayList<>(); 
				for (String feescat : feesCat) {
					feesCatList.add(Integer.parseInt(feescat));
				}
				List<Studentfeesstructure> feesstructureMain = studentDetailsDao.getStudentFeesStructurebyFeesCategory((int)id,feesCatList);
				List<Studentfeesstructure> feesStructure = new ArrayList<Studentfeesstructure>();
				
				for (Studentfeesstructure studentFeesStructure : feesstructureMain) {
					Long dueAmount =0l;
					dueAmount = dueAmount+(studentFeesStructure.getFeesamount()-studentFeesStructure.getFeespaid()-studentFeesStructure.getConcession()-studentFeesStructure.getWaiveoff());
					if(dueAmount>0) {
						feesStructure.add(studentFeesStructure);
					}
				}
				
				if (feesStructure.size() > 0) {
					
					studentFeesReport.setParents(parents);
					studentFeesReport.setStudentFeesStructure(feesStructure);
					
					studentFeesReportList.add(studentFeesReport);
					
				}
			}

			result.setResultList(studentFeesReportList);
			result.setSuccess(true);
		}
		return result;
	  }

	/** Active students of the selected classes, shared by the fees due and consolidated fees due reports. */
	private List<Parents> searchFeesReportDueStudents(FeesReportDto dto, String branchId) {
		List<Parents> searchStudentList = new ArrayList<Parents>();
		
		if(branchId!=null){
		
		String queryMain = "From Parents as parents where";
		// No class selected: no students (avoids a NullPointerException when nothing is ticked)
		String[] addClass = dto.getAddClass() != null ? dto.getAddClass() : new String[0];
		StringBuffer conClassStudying = new StringBuffer();

			int i = 0;
			for (String classOne : addClass) {
				
				if(i>0) {
					conClassStudying.append("' OR parents.student.classstudying LIKE '"+classOne+"--"+"%");
				}else {
					conClassStudying.append(classOne+"--"+"%");
				}
				
				i++;
			}
		
		String classStudying = DataUtil.emptyString(conClassStudying.toString());
		String querySub = "";

		if (!classStudying.equalsIgnoreCase("")) {
			querySub = querySub + " (parents.student.classstudying like '"
					+ classStudying + "') AND parents.student.archive=0 and parents.student.passedout=0 AND parents.student.droppedout=0 and parents.student.leftout=0 AND parents.student.branchid="+Integer.parseInt(branchId)+" ORDER BY "
							+ "CASE "
							+ "    WHEN LOWER(parents.student.classstudying) = 'lkg' THEN 0"
							+ "    WHEN LOWER(parents.student.classstudying) = 'ukg' THEN 1"
							+ "    WHEN UPPER(SUBSTRING_INDEX(parents.student.classstudying, '--', 1)) IN ('1','I') THEN 2"
							+ "    WHEN UPPER(SUBSTRING_INDEX(parents.student.classstudying, '--', 1)) IN ('2','II') THEN 3"
							+ "    WHEN UPPER(SUBSTRING_INDEX(parents.student.classstudying, '--', 1)) IN ('3','III') THEN 4"
							+ "    WHEN UPPER(SUBSTRING_INDEX(parents.student.classstudying, '--', 1)) IN ('4','IV') THEN 5"
							+ "    WHEN UPPER(SUBSTRING_INDEX(parents.student.classstudying, '--', 1)) IN ('5','V') THEN 6"
							+ "    WHEN UPPER(SUBSTRING_INDEX(parents.student.classstudying, '--', 1)) IN ('6','VI') THEN 7"
							+ "    WHEN UPPER(SUBSTRING_INDEX(parents.student.classstudying, '--', 1)) IN ('7','VII') THEN 8"
							+ "    WHEN UPPER(SUBSTRING_INDEX(parents.student.classstudying, '--', 1)) IN ('8','VIII') THEN 9"
							+ "    WHEN UPPER(SUBSTRING_INDEX(parents.student.classstudying, '--', 1)) IN ('9','IX') THEN 10"
							+ "    WHEN UPPER(SUBSTRING_INDEX(parents.student.classstudying, '--', 1)) IN ('10','X') THEN 11"
							+ "    ELSE 999 "
							+ "END,"
							+ "parents.student.classstudying ASC";
		}

		if(!"".equalsIgnoreCase(querySub)) {
			queryMain = queryMain + querySub;
			searchStudentList = studentDetailsDao.getStudentsList(queryMain);
		}
		
	}
		return searchStudentList;
	}


	public ResultResponse readFileForFees(MultipartFile uploadedFiles, String acadmicYear, String branchId, String userId, String userName) throws FileNotFoundException, IOException{
		// Student student = new Student();
		ResultResponse result = ResultResponse.builder().success(false).build();
		DateFormat format = new SimpleDateFormat("MMMM d, yyyy");
		List<Parents> listParents = new ArrayList<Parents>();
		XSSFRow row;
		System.out.println("-------------------------------READING THE SPREADSHEET-------------------------------------");

					XSSFWorkbook workbookRead = new XSSFWorkbook(uploadedFiles.getInputStream());
					XSSFSheet spreadsheetRead = workbookRead.getSheetAt(0);
		
					Iterator<Row> rowIterator = spreadsheetRead.iterator();
					int rowTotal = spreadsheetRead.getLastRowNum();
					
					 Map<String, List<Row>> groupedData = new HashMap<>();

				            // Assuming the first row is the header
				            if (rowIterator.hasNext()) {
				                rowIterator.next();
				            }

				            while (rowIterator.hasNext()) {
				                row = (XSSFRow) rowIterator.next();
				                Cell receiptCell = row.getCell(0); // Assuming receipt number is in the first column
				                if (receiptCell != null) {
				                    String receiptNumber = receiptCell.getStringCellValue();
				                    groupedData.computeIfAbsent(receiptNumber, k -> new ArrayList<>()).add(row);
				                }
				            }
				            
				            // Convert to array (or list of arrays)
					        List<List<Row>> groupedRowsArray = new ArrayList<>(groupedData.values());
					        
					        // Print or use the grouped data as needed
					        int i=1;
					        for (List<Row> group : groupedRowsArray) {
					            System.out.println("Receipt Number: " + group.get(0).getCell(0).getStringCellValue());
					            System.out.println("Number: " + i);
					            String amountPayingClub = null;
					            String sfsId = null;
					            
					            for (Row row1 : group) {
					            	 for (Cell cell : row1) {
					            		  int cellIndex = cell.getColumnIndex();
					     	            switch (cell.getCellType()) {
					     	                case STRING:
					     	                    System.out.print(cell.getStringCellValue() + "\t");
					     	                   if(cellIndex==4 && sfsId==null){
						     	                	 String[] sfsIdName = cell.getStringCellValue().split("_");
						     	                	 sfsId = sfsIdName[0];
						     	                   }else if(cellIndex==4 && sfsId!=null){
						     	                	  String[] sfsIdName = cell.getStringCellValue().split("_");
						     	                	  sfsId = sfsId+"_"+sfsIdName[0];
						     	                   }
					     	                    break;
					     	                case NUMERIC:
					     	                    System.out.print(cell.getNumericCellValue() + "\t");
					     	                    
					     	                   if(cellIndex==3 && amountPayingClub==null){
						     	                	  amountPayingClub = Double.toString(cell.getNumericCellValue());
						     	                   }else if(cellIndex==3 && amountPayingClub!=null){
						     	                	  amountPayingClub = amountPayingClub+"_"+Double.toString(cell.getNumericCellValue());
						     	                   }
					     	                   
					     	                    break;
					     	                case BOOLEAN:
					     	                    System.out.print(cell.getBooleanCellValue() + "\t");
					     	                    break;
					     	                case FORMULA:
					     	                    System.out.print(cell.getCellFormula() + "\t");
					     	                    break;
					     	                default:
					     	                    System.out.print("UNKNOWN\t");
					     	                    break;
					     	            }
					     	        }
					            }
					            AddFeesCollectionDto dto = new AddFeesCollectionDto();
					            dto.setChequeBankName(group.get(0).getCell(0).getStringCellValue());
					            String[] studentDetails = group.get(0).getCell(1).getStringCellValue().split("_");
						        dto.setStudentId(studentDetails[2]);
						        String[] amountPaying = amountPayingClub.split("_");
						        dto.setAmountPaying(amountPaying);
						        dto.setFineAmount("0");
						        dto.setMiscAmount("0");
						        String[] sfsIds = sfsId.split("_");
						        dto.setStudentSfsIds(sfsIds);
						        dto.setDateOfFeesDetails(group.get(0).getCell(2).getStringCellValue());
						        dto.setClassAndSecDetails(studentDetails[1]);
						        dto.setPaymentMethod(group.get(0).getCell(5).getStringCellValue());
						        dto.setAckNo(DataUtil.emptyString(group.get(0).getCell(6).getStringCellValue()));
						        dto.setTransferDate(DataUtil.emptyString(group.get(0).getCell(7).getStringCellValue()));
						        //dto.setTransferBankName(row.getCell(2).getStringCellValue());
						        dto.setChequeNo(DataUtil.emptyString(group.get(0).getCell(8).getStringCellValue()));
						        dto.setChequeDate(DataUtil.emptyString(group.get(0).getCell(9).getStringCellValue()));
						        //dto.setChequeBankName(request.getParameter("chequebankname"));
						        dto.setAcademicYear(group.get(0).getCell(10).getStringCellValue());         
					            
						        Receiptinfo receiptinfo = addImport(dto,Constants.CURRENTACADEMICYEAR,Constants.BRANCHID,Constants.USERID,Constants.USERNAME);
					            i++;
					        }

					log.debug("Values Inserted Successfully");
						result = ResultResponse.builder().success(true).build();
		return result;
	}
	
	
	public Receiptinfo addImport(AddFeesCollectionDto dto, String currentAcademicYear, String branchId, String userId, String userName) {
		
		List<Feescollection> feescollection = new ArrayList<Feescollection>();
		Receiptinfo receiptInfo =new Receiptinfo();
		boolean createFeesCollection = false;
		if(currentAcademicYear!=null){
		
		String sid = dto.getStudentId();
		String[] amountPaying = dto.getAmountPaying();
		Long fineAmount = DataUtil.parseLong(dto.getFineAmount());
		Long miscAmount = DataUtil.parseLong(dto.getMiscAmount());
		String[] studentSfsIds = dto.getStudentSfsIds();
		
		
		//Get Payment Details
		String paymentMethod = dto.getPaymentMethod();
		String ackNo = dto.getAckNo();
		String ackNoVoucherNarration = "";
		String transferDate = dto.getTransferDate();
		String transferBankname = dto.getTransferBankName();
		String chequeNo = dto.getChequeNo();
		String chequeNoVoucherNarration = "";
		String chequeDate = dto.getChequeDate();
		String chequeBankname = dto.getChequeBankName();
		String paymentType = "Cash";
				
			if("banktransfer".equalsIgnoreCase(paymentMethod)) {
				ackNoVoucherNarration = " acknowledgement number: "+ackNo+" , Amount transfer date: "+transferDate;
				paymentType = "Bank Transfer";
			}else if("chequetransfer".equalsIgnoreCase(paymentMethod)) {
				chequeNoVoucherNarration = " cheque number: "+chequeNo+" , Amount clearance date: "+chequeDate;
				paymentType = "Cheque";
			}
				
		//End Payment Details
		
		if(studentSfsIds!=null || miscAmount!=0 || fineAmount!=0){
			Student student = studentDetailsDao.readUniqueObject(DataUtil.parseInt(sid));
			// create receipt information
			receiptInfo.setBranchreceiptnumber(dto.getChequeBankName());
			receiptInfo.setAcademicyear(dto.getAcademicYear());
			receiptInfo.setDate(DateUtil.indiandateParser(dto.getDateOfFeesDetails()));
			receiptInfo.setStudent(student);
			receiptInfo.setBranchid(Integer.parseInt(branchId));
			receiptInfo.setUserid(Integer.parseInt(userId));
			receiptInfo.setClasssec(dto.getClassAndSecDetails().replace("—", "--"));
			Long grantTotal = 0l;
			
			/* feesCollectionDAO.createReceipt(receiptInfo); */
			if(studentSfsIds!=null) {
				for (int i = 0; i < studentSfsIds.length; i++) {
					Feescollection feesCollect = new Feescollection();
					String[] studentSfsIdamount = studentSfsIds[i].split("_");
					Studentfeesstructure studentSFS = feesCollectionDAO.getStudentFeesStructure(sid, studentSfsIds[i],currentAcademicYear);
					feesCollect.setStudentFeeStructure(studentSFS);
					feesCollect.setAmountpaid((long)(DataUtil.parseDouble(amountPaying[i])));
					receiptInfo.setStudent(student);
					feesCollect.setFine(Long.parseLong("0"));
					feesCollect.setDate(DateUtil.indiandateParser(dto.getDateOfFeesDetails()));
					feesCollect.setAcademicyear(dto.getAcademicYear());
					//feesCollect.setReceiptnumber(receiptInfo.getReceiptnumber());
					feesCollect.setBranchid(Integer.parseInt(branchId));
					feesCollect.setUserid(Integer.parseInt(userId));
					feescollection.add(feesCollect);
					
					grantTotal+=(long)(DataUtil.parseDouble(amountPaying[i]));
				}
			}
				receiptInfo.setPaymenttype(paymentType);
				receiptInfo.setFine(fineAmount);
				receiptInfo.setMisc(miscAmount);
				receiptInfo.setTotalamount(grantTotal+fineAmount+miscAmount);
				/* createFeesCollection = feesCollectionDAO.create(feescollection); */
				
			//Pass Receipt : Credit the student Fees Receivable & debit the cash
			
			BigDecimal onlyTotalFee = new BigDecimal(receiptInfo.getTotalamount()-receiptInfo.getFine()-receiptInfo.getMisc());	
				
			int crFees = getLedgerAccountId("studentfeesreceivable"+Integer.parseInt(branchId));
			int drAccount = 0;
			
			if("cashpayment".equalsIgnoreCase(paymentMethod)) {
				drAccount = getLedgerAccountId(userName+Integer.parseInt(branchId));
			}else if("banktransfer".equalsIgnoreCase(paymentMethod)) {
				drAccount = getLedgerAccountId(transferBankname+Integer.parseInt(branchId));
			}else if("chequetransfer".equalsIgnoreCase(paymentMethod)) {
				drAccount = getLedgerAccountId(chequeBankname+Integer.parseInt(branchId));
			} 
			
			
			VoucherEntrytransactions transactions = new VoucherEntrytransactions();
			
			transactions.setDraccountid(drAccount);
			transactions.setCraccountid(crFees);
			transactions.setDramount(onlyTotalFee);
			transactions.setCramount(onlyTotalFee);
			transactions.setVouchertype(1);
			transactions.setTransactiondate(receiptInfo.getDate());
			transactions.setEntrydate(DateUtil.todaysDate());
			transactions.setNarration("Towards Fees Payment:  "+ackNoVoucherNarration+" "+chequeNoVoucherNarration);
			transactions.setCancelvoucher("no");
			transactions.setFinancialyear(accountDao.getCurrentFinancialYear(Integer.parseInt(branchId)).getFinancialid());
			transactions.setBranchid(Integer.parseInt(branchId));
			transactions.setUserid(Integer.parseInt(userId));
			
			String updateDrAccount="update Accountdetailsbalance set currentbalance=currentbalance+"+onlyTotalFee+" where accountdetailsid="+drAccount;

			String updateCrAccount="update Accountdetailsbalance set currentbalance=currentbalance-"+onlyTotalFee+" where accountdetailsid="+crFees;
			
			// End Receipt
			
			//Pass J.V. : Credit the student Fees as Income & debit the unearned revenue
			
			int crFeesIncome = getLedgerAccountId("studentfeesincome"+Integer.parseInt(branchId));
			int drAccountIncome = getLedgerAccountId("unearnedstudentfeesincome"+Integer.parseInt(branchId));
			
			VoucherEntrytransactions transactionsIncome = new VoucherEntrytransactions();
			
			transactionsIncome.setDraccountid(drAccountIncome);
			transactionsIncome.setCraccountid(crFeesIncome);
			transactionsIncome.setDramount(onlyTotalFee);
			transactionsIncome.setCramount(onlyTotalFee);
			transactionsIncome.setVouchertype(4);
			transactionsIncome.setTransactiondate(receiptInfo.getDate());
			transactionsIncome.setEntrydate(DateUtil.todaysDate());
			transactionsIncome.setNarration("Towards Fees Payment:  "+ackNoVoucherNarration+" "+chequeNoVoucherNarration);
			transactionsIncome.setCancelvoucher("no");
			transactionsIncome.setFinancialyear(accountDao.getCurrentFinancialYear(Integer.parseInt(branchId)).getFinancialid());
			transactionsIncome.setBranchid(Integer.parseInt(branchId));
			transactionsIncome.setUserid(Integer.parseInt(userId));
			
			String updateDrAccountIncome="update Accountdetailsbalance set currentbalance=currentbalance-"+onlyTotalFee+" where accountdetailsid="+drAccountIncome;

			String updateCrAccountIncome="update Accountdetailsbalance set currentbalance=currentbalance+"+onlyTotalFee+" where accountdetailsid="+crFeesIncome;
			
			// End J.V
			  
			createFeesCollection = feesCollectionDAO.createReceiptFromImport(receiptInfo,feescollection,transactions,updateDrAccount,updateCrAccount, transactionsIncome, updateDrAccountIncome,updateCrAccountIncome);
			
			if(createFeesCollection) {
				getFeesDetails(sid,dto.getAcademicYear());
				Parents parent = studentDetailsDao.readUniqueObjectParents(Integer.parseInt(sid));
				String studentName = parent.getStudent().getName().substring(0, Math.min(parent.getStudent().getName().length(), 17));
				//new SmsService(request, response).sendSMS(parent.getContactnumber(), "of "+studentName+",Rs."+String.valueOf(receiptInfo.getTotalamount()) , "fees");
				//new SmsService(request, response).sendSMS(parent.getContactnumber(), "Total "+String.valueOf(receiptInfo.getTotalamount()) , "fees");
			}
			
		}
		}
		return receiptInfo;
	}
	
	public boolean readFileForOtherFees(MultipartFile uploadedFiles, String currentAcademicYear, String branchId, String userId, String userName) throws FileNotFoundException, IOException{
		// Student student = new Student();
		DateFormat format = new SimpleDateFormat("MMMM d, yyyy");
		List<Parents> listParents = new ArrayList<Parents>();
		XSSFRow row;
		System.out.println("-------------------------------READING THE SPREADSHEET-------------------------------------");

					XSSFWorkbook workbookRead = new XSSFWorkbook(uploadedFiles.getInputStream());
					XSSFSheet spreadsheetRead = workbookRead.getSheetAt(0);
		
					Iterator<Row> rowIterator = spreadsheetRead.iterator();
					int rowTotal = spreadsheetRead.getLastRowNum();
					
					 Map<String, List<Row>> groupedData = new HashMap<>();

				            // Assuming the first row is the header
				            if (rowIterator.hasNext()) {
				                rowIterator.next();
				            }

				            while (rowIterator.hasNext()) {
				                row = (XSSFRow) rowIterator.next();
				                Cell receiptCell = row.getCell(0); // Assuming receipt number is in the first column
				                if (receiptCell != null) {
				                    String receiptNumber = receiptCell.getStringCellValue();
				                    groupedData.computeIfAbsent(receiptNumber, k -> new ArrayList<>()).add(row);
				                }
				            }
				            
				            // Convert to array (or list of arrays)
					        List<List<Row>> groupedRowsArray = new ArrayList<>(groupedData.values());
					        
					        // Print or use the grouped data as needed
					        int i=1;
					        for (List<Row> group : groupedRowsArray) {
					            System.out.println("Receipt Number: " + group.get(0).getCell(0).getStringCellValue());
					            System.out.println("Number: " + i);
					            String amountPayingClub = null;
					            String sfsId = null;
					            
					            for (Row row1 : group) {
					            	 for (Cell cell : row1) {
					            		  int cellIndex = cell.getColumnIndex();
					     	            switch (cell.getCellType()) {
					     	                case STRING:
					     	                    System.out.print(cell.getStringCellValue() + "\t");
					     	                   if(cellIndex==4 && sfsId==null){
						     	                	 String[] sfsIdName = cell.getStringCellValue().split("_");
						     	                	 sfsId = sfsIdName[0];
						     	                   }else if(cellIndex==4 && sfsId!=null){
						     	                	  String[] sfsIdName = cell.getStringCellValue().split("_");
						     	                	  sfsId = sfsId+"_"+sfsIdName[0];
						     	                   }
					     	                    break;
					     	                case NUMERIC:
					     	                    System.out.print(cell.getNumericCellValue() + "\t");
					     	                    
					     	                   if(cellIndex==3 && amountPayingClub==null){
						     	                	  amountPayingClub = Double.toString(cell.getNumericCellValue());
						     	                   }else if(cellIndex==3 && amountPayingClub!=null){
						     	                	  amountPayingClub = amountPayingClub+"_"+Double.toString(cell.getNumericCellValue());
						     	                   }
					     	                   
					     	                    break;
					     	                case BOOLEAN:
					     	                    System.out.print(cell.getBooleanCellValue() + "\t");
					     	                    break;
					     	                case FORMULA:
					     	                    System.out.print(cell.getCellFormula() + "\t");
					     	                    break;
					     	                default:
					     	                    System.out.print("UNKNOWN\t");
					     	                    break;
					     	            }
					     	        }
					            }
					            AddFeesCollectionDto dto = new AddFeesCollectionDto();
					            dto.setChequeBankName(group.get(0).getCell(0).getStringCellValue());
					            String[] studentDetails = group.get(0).getCell(1).getStringCellValue().split("_");
						        dto.setStudentId(studentDetails[2]);
						        String[] amountPaying = amountPayingClub.split("_");
						        dto.setAmountPaying(amountPaying);
						        dto.setFineAmount("0");
						        dto.setMiscAmount("0");
						        String[] sfsIds = sfsId.split("_");
						        dto.setStudentSfsIds(sfsIds);
						        String abc = group.get(0).getCell(2).getStringCellValue();
						        dto.setDateOfFeesDetails(group.get(0).getCell(2).getStringCellValue());
						        dto.setClassAndSecDetails(studentDetails[1]);
						        dto.setPaymentMethod(group.get(0).getCell(5).getStringCellValue());
						        dto.setAckNo(DataUtil.emptyString(group.get(0).getCell(6).getStringCellValue()));
						        dto.setTransferDate(DataUtil.emptyString(group.get(0).getCell(7).getStringCellValue()));
						        //dto.setTransferBankName(row.getCell(2).getStringCellValue());
						        dto.setChequeNo(DataUtil.emptyString(group.get(0).getCell(8).getStringCellValue()));
						        dto.setChequeDate(DataUtil.emptyString(group.get(0).getCell(9).getStringCellValue()));
						        //dto.setChequeBankName(request.getParameter("chequebankname"));
						        dto.setAcademicYear(group.get(0).getCell(10).getStringCellValue());         
					            
						        Otherreceiptinfo receiptinfo = addImportOtherFees(dto, currentAcademicYear, branchId, userId, userName);
					            i++;
					        }

					System.out.println("Values Inserted Successfully");

		return true;
	}
	
	public Otherreceiptinfo addImportOtherFees(AddFeesCollectionDto dto, String currentAcademicYear, String branchId, String userId, String userName) {
		
		List<Otherfeescollection> feescollection = new ArrayList<Otherfeescollection>();
		Otherreceiptinfo receiptInfo =new Otherreceiptinfo();
		boolean createFeesCollection = false;
		if(currentAcademicYear!=null){
		
		String sid = dto.getStudentId();
		String[] amountPaying = dto.getAmountPaying();
		Long fineAmount = DataUtil.parseLong(dto.getFineAmount());
		Long miscAmount = DataUtil.parseLong(dto.getMiscAmount());
		String[] studentSfsIds = dto.getStudentSfsIds();
		
		
		//Get Payment Details
		String paymentMethod = dto.getPaymentMethod();
		String ackNo = dto.getAckNo();
		String ackNoVoucherNarration = "";
		String transferDate = dto.getTransferDate();
		String transferBankname = dto.getTransferBankName();
		String chequeNo = dto.getChequeNo();
		String chequeNoVoucherNarration = "";
		String chequeDate = dto.getChequeDate();
		String chequeBankname = dto.getChequeBankName();
		String paymentType = "Cash";
				
			if("banktransfer".equalsIgnoreCase(paymentMethod)) {
				ackNoVoucherNarration = " acknowledgement number: "+ackNo+" , Amount transfer date: "+transferDate;
				paymentType = "Bank Transfer";
			}else if("chequetransfer".equalsIgnoreCase(paymentMethod)) {
				chequeNoVoucherNarration = " cheque number: "+chequeNo+" , Amount clearance date: "+chequeDate;
				paymentType = "Cheque";
			}
				
		//End Payment Details
		
		if(studentSfsIds!=null || miscAmount!=0 || fineAmount!=0){
			Student student = studentDetailsDao.readUniqueObject(DataUtil.parseInt(sid));
			// create receipt information
			receiptInfo.setBranchreceiptnumber(dto.getChequeBankName());
			receiptInfo.setAcademicyear(dto.getAcademicYear());
			receiptInfo.setDate(DateUtil.indiandateParser(dto.getDateOfFeesDetails()));
			receiptInfo.setStudent(student);
			receiptInfo.setBranchid(Integer.parseInt(branchId));
			receiptInfo.setUserid(Integer.parseInt(userId));
			receiptInfo.setClasssec(dto.getClassAndSecDetails().replace("—", "--"));
			Long grantTotal = 0l;
			
			/* feesCollectionDAO.createReceipt(receiptInfo); */
			if(studentSfsIds!=null) {
				for (int i = 0; i < studentSfsIds.length; i++) {
					Otherfeescollection feesCollect = new Otherfeescollection();
					String[] studentSfsIdamount = studentSfsIds[i].split("_");
					Studentotherfeesstructure studentSFS = feesCollectionDAO.getStudentOtherFeesStructure(sid, studentSfsIds[i],currentAcademicYear);
					feesCollect.setOtherFeesStructure(studentDetailsDao.getStudentOtherFeesStructureDetails(studentSFS.fetchSfsid()));
					feesCollect.setAmountpaid((long)(DataUtil.parseDouble(amountPaying[i])));
					feesCollect.setStudent(student);
					feesCollect.setFine(Long.parseLong("0"));
					feesCollect.setDate(DateUtil.indiandateParser(dto.getDateOfFeesDetails()));
					feesCollect.setAcademicyear(dto.getAcademicYear());
					//feesCollect.setReceiptnumber(receiptInfo.getReceiptnumber());
					feesCollect.setBranchid(Integer.parseInt(branchId));
					feesCollect.setUserid(Integer.parseInt(userId));
					feescollection.add(feesCollect);
					
					grantTotal+=(long)(DataUtil.parseDouble(amountPaying[i]));
				}
			}
				receiptInfo.setPaymenttype(paymentType);
				receiptInfo.setFine(fineAmount);
				receiptInfo.setMisc(miscAmount);
				receiptInfo.setTotalamount(grantTotal+fineAmount+miscAmount);
				/* createFeesCollection = feesCollectionDAO.create(feescollection); */
				
			
			  
			createFeesCollection = feesCollectionDAO.createOtherReceiptFromImport(receiptInfo,feescollection);
			
			if(createFeesCollection) {
				getFeesDetails(sid,dto.getAcademicYear());
				Parents parent = studentDetailsDao.readUniqueObjectParents(Integer.parseInt(sid));
				String studentName = parent.getStudent().getName().substring(0, Math.min(parent.getStudent().getName().length(), 17));
				//new SmsService(request, response).sendSMS(parent.getContactnumber(), "of "+studentName+",Rs."+String.valueOf(receiptInfo.getTotalamount()) , "fees");
				//new SmsService(request, response).sendSMS(parent.getContactnumber(), "Total "+String.valueOf(receiptInfo.getTotalamount()) , "fees");
			}
			
		}
		}
		return receiptInfo;
	}

	public Receiptinfo feesPaymentTypeModify(AddFeesCollectionDto dto, String currentAcademicYear, String branchId, String userId, String userName) {
		
		Receiptinfo receiptInfo =new Receiptinfo();
		boolean createFeesCollection = false;
		if(currentAcademicYear!=null){
		
		String receiptNumber = dto.getStudentId();
		
		
		//Get Payment Details
		String paymentMethod = dto.getPaymentMethod();
		String ackNo = dto.getAckNo();
		String ackNoVoucherNarration = "";
		String transferDate = dto.getTransferDate();
		String transferBankname = dto.getTransferBankName();
		String chequeNo = dto.getChequeNo();
		String chequeNoVoucherNarration = "";
		String chequeDate = dto.getChequeDate();
		String chequeBankname = dto.getChequeBankName();
		String paymentType = "Cash";
				
			if("banktransfer".equalsIgnoreCase(paymentMethod)) {
				ackNoVoucherNarration = " acknowledgement number: "+ackNo+" , Amount transfer date: "+transferDate;
				paymentType = "Bank Transfer";
			}else if("chequetransfer".equalsIgnoreCase(paymentMethod)) {
				chequeNoVoucherNarration = " cheque number: "+chequeNo+" , Amount clearance date: "+chequeDate;
				paymentType = "Cheque";
			}
				
		//End Payment Details
			
			
			// Get ReceiptInfo
			
			Receiptinfo rinfo = feesCollectionDAO.getReceiptInfoDetails(Integer.parseInt(receiptNumber));
			
			//End ReceiptInfo
			
			//Get Voucher Entry Details
			VoucherEntrytransactions voucherTransaction = accountDao.getVoucherDetails(rinfo.getReceiptvoucher().toString());
			int drAccountOld = voucherTransaction.getDraccountid();
			BigDecimal amount = voucherTransaction.getDramount();
			//End Voucher Entry Details
		
		if(rinfo!=null){
			
			//Pass Receipt : Credit the student Fees Receivable & debit the cash
			
			int drAccount = 1;
			
			if("cashpayment".equalsIgnoreCase(paymentMethod)) {
				drAccount = getLedgerAccountId(userName+Integer.parseInt(branchId));
			}else if("banktransfer".equalsIgnoreCase(paymentMethod)) {
				drAccount = getLedgerAccountId(transferBankname+Integer.parseInt(branchId));
			}else if("chequetransfer".equalsIgnoreCase(paymentMethod)) {
				drAccount = getLedgerAccountId(chequeBankname+Integer.parseInt(branchId));
			} 
			
			
			String updateDrAccountOld="update Accountdetailsbalance set currentbalance=currentbalance-"+amount+" where accountdetailsid="+drAccountOld;
			String updateDrAccountNew="update Accountdetailsbalance set currentbalance=currentbalance+"+amount+" where accountdetailsid="+drAccount;
			String modifiedNarration = ": Modified from "+drAccountOld+" to "+drAccount+"";
			String updateVoucherEntry="update VoucherEntrytransactions set draccountid="+drAccount+",narration=CONCAT(narration, '"+modifiedNarration+"'),userid="+userId+" where draccountid="+drAccountOld+"";
			String receiptinfoPaymentMethod=" to "+paymentMethod+"";
			String updateReceiptinfoPaymentMethod = "update Receiptinfo set paymenttype=CONCAT(paymenttype, '"+receiptinfoPaymentMethod+"') where receiptnumber="+rinfo.getReceiptnumber()+"";
			// End Receipt
			
			createFeesCollection = feesCollectionDAO.modifyFeesPaymentType(updateDrAccountOld,updateDrAccountNew,updateVoucherEntry,updateReceiptinfoPaymentMethod);
			request.setAttribute("updatereceiptpaymentmethod", createFeesCollection);
		}
		}
		return receiptInfo;
	}
	
	public ResultResponse getFeesReportOutsanding(FeesReportDto dto, String branchId, String currentAcademicYear) {
		ResultResponse result = ResultResponse.builder().build();
		
		String[] academicYearArray = dto.getAcademicYearArray();
		
		//Get Students
		
		List<Parents> searchStudentList = new ArrayList<Parents>();
		
		if(branchId!=null){
		
		String queryMain = "From Parents as parents where";
		String[] addClass = dto.getAddClass();
		StringBuffer conClassStudying = new StringBuffer();

			int i = 0;
			for (String classOne : addClass) {
				
				if(i>0) {
					conClassStudying.append("' OR parents.student.classstudying LIKE '"+classOne+"--"+"%");
				}else {
					conClassStudying.append(classOne+"--"+"%");
				}
				
				i++;
			}
		
		String classStudying = DataUtil.emptyString(conClassStudying.toString());
		String querySub = "";

		if (!classStudying.equalsIgnoreCase("")) {
			querySub = querySub + " (parents.student.classstudying like '"
					+ classStudying + "') AND parents.student.archive=0 and parents.student.passedout=0 AND parents.student.droppedout=0 and parents.student.leftout=0 AND parents.student.branchid="+Integer.parseInt(branchId)+" order by parents.student.admissionnumber ASC";
		}

		if(!"".equalsIgnoreCase(querySub)) {
			queryMain = queryMain + querySub;
			searchStudentList = studentDetailsDao.getStudentsList(queryMain);
		}
		
	}
		//End Students
		
		List<StudentFeesReport> studentFeesReportList = new ArrayList<StudentFeesReport>();
		
			for (Parents parents : searchStudentList) {
				
				StudentFeesReport studentFeesReport = new StudentFeesReport();
				
				int id = parents.getStudent().getSid();
				
				List<Studentfeesstructure> feesStructureList = new ArrayList<Studentfeesstructure>();
				
				for (String academicYear : academicYearArray) {
					
					//Get Fees Category
						List<Feescategory> feesCategoryList = feesCategoryDao.readListOfObjects(Integer.parseInt(branchId) , academicYear);
					//End Get Fees Category
					
				
				List<Integer> feesCatList = new ArrayList<>(); 
				for (Feescategory feescat : feesCategoryList) {
					feesCatList.add(feescat.getIdfeescategory());
				}
				List<Studentfeesstructure> feesstructureMain = studentDetailsDao.getStudentFeesStructurebyFeesCategory(id,feesCatList);
				
				
				for (Studentfeesstructure studentFeesStructure : feesstructureMain) {
					Long dueAmount =0l;
					dueAmount = dueAmount+(studentFeesStructure.getFeesamount()-studentFeesStructure.getFeespaid()-studentFeesStructure.getConcession()-studentFeesStructure.getWaiveoff());
					if(dueAmount>0) {
						feesStructureList.add(studentFeesStructure);
					}
				}
				
			}
				
				if (feesStructureList.size() > 0) {
					
					studentFeesReport.setParents(parents);
					studentFeesReport.setStudentFeesStructure(feesStructureList);
					
					studentFeesReportList.add(studentFeesReport);
					
				}

			}	
			result.setResultList(studentFeesReportList);
			result.setSuccess(true);
		
		return result;
	  }
	
	/**
	 * Returns the classes the fees report should cover.
	 * Scope "ALL" means every class in {@code allClasses}; any other scope means only the classes the user ticked.
	 */
	public String[] resolveClassSelection(String[] selectedClasses, String classScope, List<Classsec> allClasses) {
		boolean useAllClasses = SCOPE_ALL.equalsIgnoreCase(classScope) && allClasses != null && !allClasses.isEmpty();
		if (!useAllClasses) {
			return nullToEmpty(selectedClasses);
		}

		// LinkedHashSet: the class list has one row per section, so the same class name can repeat
		Set<String> classNames = new LinkedHashSet<>();
		for (Classsec classsec : allClasses) {
			String className = classsec == null ? null : classsec.getClassdetails();
			if (className != null && !className.trim().isEmpty()) {
				classNames.add(className);
			}
		}
		return classNames.toArray(new String[0]);
	}

	/**
	 * Returns the fee category ids the fees report should cover.
	 * Scope "ALL" means every category in {@code allFeeCategories}; any other scope means only the ticked ids.
	 */
	public String[] resolveFeesCategorySelection(String[] selectedFeeIds, String feeScope, List<Feescategory> allFeeCategories) {
		boolean useAllCategories = SCOPE_ALL.equalsIgnoreCase(feeScope) && allFeeCategories != null && !allFeeCategories.isEmpty();
		if (!useAllCategories) {
			return nullToEmpty(selectedFeeIds);
		}

		Set<String> feeIds = new LinkedHashSet<>();
		for (Feescategory feeCategory : allFeeCategories) {
			if (feeCategory != null && feeCategory.getIdfeescategory() != null) {
				feeIds.add(String.valueOf(feeCategory.getIdfeescategory()));
			}
		}
		return feeIds.toArray(new String[0]);
	}

	private static String[] nullToEmpty(String[] values) {
		return values != null ? values : new String[0];
	}
	
	/**
	 * Fees due report covering both regular fee categories ({@code dto.getFeesCat()})
	 * and other fee categories ({@code otherFeesCat}) for the same set of students.
	 */
	public ResultResponse getConsolidatedFeesReportDue(FeesReportDto dto, String[] otherFeesCat, String branchId, String currentAcademicYear) {
		ResultResponse result = ResultResponse.builder().build();

		List<Parents> searchStudentList = branchId != null ? searchFeesReportDueStudents(dto, branchId) : new ArrayList<Parents>();

		if (currentAcademicYear != null) {

			List<Integer> feesCatList = toFeesCategoryIdList(dto.getFeesCat());
			List<Integer> otherFeesCatList = toFeesCategoryIdList(otherFeesCat);
			List<StudentFeesReport> studentFeesReportList = new ArrayList<StudentFeesReport>();

			for (Parents parents : searchStudentList) {

				long id = parents.getStudent().getSid();

				List<Studentfeesstructure> feesStructure = new ArrayList<Studentfeesstructure>();
				if (!feesCatList.isEmpty()) {
					for (Studentfeesstructure studentFeesStructure : studentDetailsDao.getStudentFeesStructurebyFeesCategory((int)id, feesCatList)) {
						if (getDueAmount(studentFeesStructure.getFeesamount(), studentFeesStructure.getFeespaid(), studentFeesStructure.getConcession(), studentFeesStructure.getWaiveoff()) > 0) {
							feesStructure.add(studentFeesStructure);
						}
					}
				}

				List<Studentotherfeesstructure> otherFeesStructure = new ArrayList<Studentotherfeesstructure>();
				if (!otherFeesCatList.isEmpty()) {
					for (Studentotherfeesstructure studentOtherFeesStructure : studentDetailsDao.getStudentotherFeesStructurebyFeesCategory(id, otherFeesCatList)) {
						if (getDueAmount(studentOtherFeesStructure.getFeesamount(), studentOtherFeesStructure.getFeespaid(), studentOtherFeesStructure.getConcession(), studentOtherFeesStructure.getWaiveoff()) > 0) {
							otherFeesStructure.add(studentOtherFeesStructure);
						}
					}
				}

				if (!feesStructure.isEmpty() || !otherFeesStructure.isEmpty()) {
					StudentFeesReport studentFeesReport = new StudentFeesReport();
					studentFeesReport.setParents(parents);
					studentFeesReport.setStudentFeesStructure(feesStructure);
					studentFeesReport.setStudentOtherFeesStructure(otherFeesStructure);
					studentFeesReportList.add(studentFeesReport);
				}
			}

			result.setResultList(studentFeesReportList);
			result.setSuccess(true);
		}
		return result;
	}

	private static List<Integer> toFeesCategoryIdList(String[] feesCat) {
		// Set removes repeated ids so a fee row is never fetched (and counted) twice
		Set<Integer> feesCatIds = new LinkedHashSet<>();
		if (feesCat != null) {
			for (String feescat : feesCat) {
				feesCatIds.add(Integer.parseInt(feescat));
			}
		}
		return new ArrayList<>(feesCatIds);
	}

	private static long getDueAmount(Number feesAmount, Number feesPaid, Number concession, Number waiveOff) {
		return toLong(feesAmount) - toLong(feesPaid) - toLong(concession) - toLong(waiveOff);
	}

	private static long toLong(Number value) {
		return value != null ? value.longValue() : 0L;
	}
	
	public ResultResponse getFeesReportDueByStudents(FeesReportDto dto, String[] studentIds, String branchId, String currentAcademicYear) {
		ResultResponse result = ResultResponse.builder().build();
		
		String academicYear = dto.getAcademicYear();
		String[] feesCat = dto.getFeesCat();
		
		//Get Students
		List<Integer> parsedIds = new ArrayList<>();

		for (String studentId : studentIds) {
		    if (studentId == null || studentId.trim().isEmpty()) {
		        result.setSuccess(false);
		        result.setMessage("Student ID cannot be null or empty.");
		        return result;
		    }

		    try {
		        parsedIds.add(Integer.parseInt(studentId.trim()));
		    } catch (NumberFormatException e) {
		        result.setSuccess(false);
		        result.setMessage("Invalid student ID format: " + studentId);
		        return result;
		    }
		}
		
		List<Parents> searchStudentList = studentDetailsDao.getReferredList(parsedIds);
		//End Students
		
		
		if(currentAcademicYear!=null){
			
			List<StudentFeesReport> studentFeesReportList = new ArrayList<StudentFeesReport>();
			
			for (Parents parents : searchStudentList) {
				
				StudentFeesReport studentFeesReport = new StudentFeesReport();
				
				long id = parents.getStudent().getSid();
				
				List<Integer> feesCatList = new ArrayList<>(); 
				for (String feescat : feesCat) {
					feesCatList.add(Integer.parseInt(feescat));
				}
				List<Studentfeesstructure> feesstructureMain = studentDetailsDao.getStudentFeesStructurebyFeesCategory((int)id,feesCatList);
				List<Studentfeesstructure> feesStructure = new ArrayList<Studentfeesstructure>();
				
				for (Studentfeesstructure studentFeesStructure : feesstructureMain) {
					Long dueAmount =0l;
					dueAmount = dueAmount+(studentFeesStructure.getFeesamount()-studentFeesStructure.getFeespaid()-studentFeesStructure.getConcession()-studentFeesStructure.getWaiveoff());
					if(dueAmount>0) {
						feesStructure.add(studentFeesStructure);
					}
				}
				
				if (feesStructure.size() > 0) {
					
					studentFeesReport.setParents(parents);
					studentFeesReport.setStudentFeesStructure(feesStructure);
					
					studentFeesReportList.add(studentFeesReport);
					
				}
			}

			result.setResultList(studentFeesReportList);
			result.setSuccess(true);
		}
		return result;
	  }
}
