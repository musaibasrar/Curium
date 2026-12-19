package org.ideoholic.curium.model.hr.service;

import java.io.IOException;
import java.io.PrintWriter;
import java.math.BigDecimal;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletResponse;

import org.ideoholic.curium.dto.ResultResponse;
import org.ideoholic.curium.model.academicyear.dao.YearDAO;
import org.ideoholic.curium.model.academicyear.dto.Currentacademicyear;
import org.ideoholic.curium.model.attendance.dao.AttendanceDAO;
import org.ideoholic.curium.model.attendance.dto.Attendancemaster;
import org.ideoholic.curium.model.attendance.dto.Holidaysmaster;
import org.ideoholic.curium.model.attendance.dto.Weeklyoff;
import org.ideoholic.curium.model.employee.dao.EmployeeDAO;
import org.ideoholic.curium.model.employee.dto.Teacher;
import org.ideoholic.curium.model.employee.service.EmployeeService;
import org.ideoholic.curium.model.hr.dao.HrDAO;
import org.ideoholic.curium.model.hr.dto.AdvanceSalaryApprovalDto;
import org.ideoholic.curium.model.hr.dto.ApplyLeaveDto;
import org.ideoholic.curium.model.hr.dto.BasicPayDto;
import org.ideoholic.curium.model.hr.dto.DeleteAdvaceSalaryApprovalDto;
import org.ideoholic.curium.model.hr.dto.LeaveApprovalsResponseDto;
import org.ideoholic.curium.model.hr.dto.LeaveDetailsDto;
import org.ideoholic.curium.model.hr.dto.LeaveIdsDto;
import org.ideoholic.curium.model.hr.dto.LeaveTypeDto;
import org.ideoholic.curium.model.hr.dto.LeaveTypeResponseDto;
import org.ideoholic.curium.model.hr.dto.Leaveapplication;
import org.ideoholic.curium.model.hr.dto.Leavedetails;
import org.ideoholic.curium.model.hr.dto.LeavesDetailsResponseDto;
import org.ideoholic.curium.model.hr.dto.Leavetypemaster;
import org.ideoholic.curium.model.hr.dto.PayHeadDto;
import org.ideoholic.curium.model.hr.dto.PayHeadResponseDto;
import org.ideoholic.curium.model.hr.dto.PayHeadStaffDetailsDto;
import org.ideoholic.curium.model.hr.dto.Payadvancesalary;
import org.ideoholic.curium.model.hr.dto.Paybasic;
import org.ideoholic.curium.model.hr.dto.Payhead;
import org.ideoholic.curium.model.hr.dto.Payheadstaffdetails;
import org.ideoholic.curium.model.hr.dto.Pf;
import org.ideoholic.curium.model.hr.dto.PfDto;
import org.ideoholic.curium.model.hr.dto.PfSettingsResponseDto;
import org.ideoholic.curium.model.hr.dto.Processsalarydetails;
import org.ideoholic.curium.model.hr.dto.Processsalarydetailsheads;
import org.ideoholic.curium.model.hr.dto.SalaryDto;
import org.ideoholic.curium.model.hr.dto.SalaryResponseDto;
import org.ideoholic.curium.model.hr.dto.SalarySlipResponseDto;
import org.ideoholic.curium.model.hr.dto.SaveAdvanceSalaryDto;
import org.ideoholic.curium.model.hr.dto.StaffDetailsDto;
import org.ideoholic.curium.model.hr.dto.StaffDetailsResponseDto;
import org.ideoholic.curium.util.DataUtil;
import org.ideoholic.curium.util.DateUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
@RequiredArgsConstructor
public class HrService {
	private final HttpServletResponse response;
	private final EmployeeService employeeService;
	private final YearDAO yearDao;
	private final AttendanceDAO attendanceDao;
	private final HrDAO hrDao;
	private final EmployeeDAO employeeDao;
	
	public LeaveTypeResponseDto leaveType(String branchId) {
        LeaveTypeResponseDto leaveTypeResponseDto = new LeaveTypeResponseDto();

		List<Leavetypemaster> list = new ArrayList<>();
		
		if(branchId!=null){
			list = hrDao.readListOfLeaveTypes(Integer.parseInt(branchId));
		}
        leaveTypeResponseDto.setLeavetypemaster(list);
		leaveTypeResponseDto.setSuccess(true);

        return leaveTypeResponseDto;
	}

	public ResultResponse saveLeaveType(LeaveTypeDto dto, String branchId, String userId) {
		
		Leavetypemaster leaveMaster = new Leavetypemaster();
		leaveMaster.setLeavetypename(DataUtil.emptyString(dto.getLeaveTypeName()));
		leaveMaster.setBranchid(Integer.parseInt(branchId));
		leaveMaster.setUserid(Integer.parseInt(userId));

		return ResultResponse.builder().success(hrDao.saveLeaveType(leaveMaster)).build();

	}

	public ResultResponse deleteLeaveType(LeaveTypeDto dto) {
		Leavetypemaster leaveType = new Leavetypemaster();
		leaveType.setIdleavetypemaster(Integer.parseInt(DataUtil.emptyString(dto.getIdLeave())));

		return ResultResponse.builder().success(hrDao.deleteLeaveType(leaveType)).build();

	}

	public ResultResponse addLeaves(LeaveTypeDto dto, String currentAcademicYear, String branchId, String userId) {
		String[] leaveTypeName = dto.getLeaveTypeNames();
		String[] totalLeaves = dto.getTotalLeaves();
		String[] staff = dto.getStaff();
		List<Leavedetails> leaveDetailsList = new ArrayList<>();

		if(currentAcademicYear!=null){
		for (String staffId : staff) {
			int teacherId = Integer.parseInt(staffId);
			Map<Integer, Leavedetails> existingByType = new HashMap<>();
			for (Leavedetails existing : new HrDAO().getLeaveAssignments(teacherId, currentAcademicYear, Integer.parseInt(branchId))) {
				int typeId = existing.getLeaveTypeMaster().getIdleavetypemaster();
				existingByType.putIfAbsent(typeId, existing);
			}
			Map<Integer, Leavedetails> assignments = new LinkedHashMap<>();
			for (int i=0; i<leaveTypeName.length; i++) {
				int typeId = Integer.parseInt(leaveTypeName[i]);
				Leavedetails leaveDetails = existingByType.get(typeId);
				if (leaveDetails == null) {
					leaveDetails = new Leavedetails();
					Teacher teacher = new Teacher();
					Leavetypemaster leave = new Leavetypemaster();
					teacher.setTid(teacherId);
					leave.setIdleavetypemaster(typeId);
					leaveDetails.setLeaveTypeMaster(leave);
					leaveDetails.setTeacher(teacher);
					existingByType.put(typeId, leaveDetails);
				}
				leaveDetails.setNumberofleaves(Integer.parseInt(totalLeaves[i]));
				leaveDetails.setAcademicyear(currentAcademicYear);
				leaveDetails.setBranchid(Integer.parseInt(branchId));
				leaveDetails.setUserid(Integer.parseInt(userId));
				assignments.put(typeId, leaveDetails);
			}
			leaveDetailsList.addAll(assignments.values());
		}
		return ResultResponse.builder().success(hrDao.addLeaves(leaveDetailsList)).build();

	}
		return ResultResponse.builder().build();
	}

	public ResultResponse deleteAssignedLeaves(LeaveDetailsDto dto) {

		String[] idLeaveDetails = dto.getIdLeaveDetails();

		if (idLeaveDetails != null) {
			List<Integer> ids = new ArrayList<>();
			for (String id : idLeaveDetails) {
				ids.add(Integer.valueOf(id));
			}
			return ResultResponse.builder().success(new HrDAO().deleteAssignedLeaves(ids)).build();
		}
		return ResultResponse.builder().build();
	}

	public LeavesDetailsResponseDto viewLeavesDetails(String id, int branchId) {
		LeavesDetailsResponseDto result = new LeavesDetailsResponseDto();
		try {
			Currentacademicyear currentYear = yearDao.showYear(branchId);

			result.setCurrentAcademicYear(currentYear);

			List<Leavedetails> leaveDetailsList = hrDao.getLeaveDetails(DataUtil.emptyString(id), currentYear.getCurrentacademicyear());
			setLeaveBalance(leaveDetailsList, id, currentYear.getCurrentacademicyear());
			result.setLeaveDetailsList(leaveDetailsList);

			if (!leaveDetailsList.isEmpty()) {
				result.setTeacherName(leaveDetailsList.get(0).getTeacher().getTeachername());
				result.setLeaveDetailsTeachersId(leaveDetailsList.get(0).getTeacher().getTid().toString());
			}

			result.setAcademicPerYear(currentYear.getCurrentacademicyear());
			result.setSuccess(true);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return result;
	}

	public LeavesDetailsResponseDto leaveDetailsPerYear(LeaveDetailsDto dto) {
		LeavesDetailsResponseDto result = new LeavesDetailsResponseDto();

		List<Leavedetails> leaveDetailsList = hrDao.getLeaveDetails(DataUtil.emptyString(dto.getLeaveDetailsTeachersId()),DataUtil.emptyString(dto.getAcademicYear()));
		setLeaveBalance(leaveDetailsList, dto.getLeaveDetailsTeachersId(), DataUtil.emptyString(dto.getAcademicYear()));
		result.setLeaveDetailsList(leaveDetailsList);

		
		result.setAcademicPerYear(dto.getAcademicYear());
		result.setSuccess(true);
		
		return result;
	}

	public PayHeadResponseDto payHead(String currentAcademicYear, String branchId) {
        PayHeadResponseDto result = new PayHeadResponseDto();

		if(currentAcademicYear!=null){
		List<Payhead> payHeadList = hrDao.getPayHeadList(currentAcademicYear, Integer.parseInt(branchId));
		result.setPayHeadList(payHeadList);
		result.setSuccess(true);
		}
		return result;
	}

	public ResultResponse savePayHead(PayHeadDto dto, String currentAcademicYear, String branchId, String userId) {

		Payhead payHead = new Payhead();
		if(currentAcademicYear!=null){
		payHead.setPayheadname(DataUtil.emptyString(dto.getPayHeadName()));
		payHead.setPayheadtype(DataUtil.emptyString(dto.getType()));
		payHead.setValidatory(DataUtil.emptyString(dto.getValidatory()));
		payHead.setDescription(DataUtil.emptyString(dto.getDescription()));
		payHead.setAcademicyear(currentAcademicYear);
		payHead.setBranchid(Integer.parseInt(branchId));
		payHead.setUserid(Integer.parseInt(userId));

		return ResultResponse.builder().success(hrDao.savePayHead(payHead)).build();
		}
		return ResultResponse.builder().build();
	}

	public ResultResponse addPayHeadStaffDetails(PayHeadStaffDetailsDto dto, String currentAcademicYear, String branchId, String userId) {
		
		if(currentAcademicYear!=null){
			String[] staffIds = dto.getStaffIds();
			String[] values = dto.getValues();
			String payHeadId = DataUtil.emptyString(dto.getPayHeadId());
			String amountPerc = DataUtil.emptyString(dto.getAmountPer());
			
			List<Payheadstaffdetails> payHeadStaffDetailsList = new ArrayList<>();
			
			for(int i=0; i<staffIds.length; i++){
				Payheadstaffdetails payHeadStaffDetails = new Payheadstaffdetails();
				Teacher teacher = new Teacher();
				Payhead payHead = new Payhead();
				payHeadStaffDetails.setAcademicyear(currentAcademicYear);
				payHeadStaffDetails.setAmountperc(amountPerc);
				teacher.setTid(Integer.parseInt(staffIds[i]));
				payHeadStaffDetails.setTeacher(teacher);
				payHead.setIdpayhead(Integer.parseInt(payHeadId));
				payHeadStaffDetails.setPayhead(payHead);
				payHeadStaffDetails.setValue(new BigDecimal(values[i]));
				payHeadStaffDetails.setBranchid(Integer.parseInt(branchId));
				payHeadStaffDetails.setUserid(Integer.parseInt(userId));
				payHeadStaffDetailsList.add(payHeadStaffDetails);
			}
			
			
			return ResultResponse.builder().success(hrDao.addPayHeadStaffDetails(payHeadStaffDetailsList)).build();
		}
		return ResultResponse.builder().build();
	}

	public ResultResponse addBasicPay(BasicPayDto dto, String currentAcademicYear, String branchId, String userId) {
		
		if(currentAcademicYear!=null){
		String[] staffIds = dto.getStaffIds();
		String[] basicPay = dto.getBasicPay();
		String[] paymentType = dto.getPaymentType();
		String[] accountNo = dto.getAccountNo();
		String[] overTime = dto.getOverTime();
		List<Integer> overTimeList = new ArrayList<>();
		
		if(overTime != null){
			for (String string : overTime) {
				String[] ot = string.split("_");
				overTimeList.add(Integer.parseInt(ot[1]));
			}
		}
		
		List<Paybasic> payBasicList = new ArrayList<>();
		
		for(int i=0; i<staffIds.length; i++){
			Paybasic payBasic = new Paybasic();
			Teacher teacher = new Teacher();
			payBasic.setAcademicyear(currentAcademicYear);
			payBasic.setAccountno(accountNo[i]);
			payBasic.setBasicpay(new BigDecimal(basicPay[i]));
			teacher.setTid(Integer.parseInt(staffIds[i]));
			payBasic.setTeacher(teacher);
			if(overTimeList.contains(Integer.parseInt(staffIds[i]))){
				payBasic.setOvertime("yes");
			}else{
				payBasic.setOvertime("no");
			}
			payBasic.setPaymenttype(paymentType[i]);
			payBasic.setBranchid(Integer.parseInt(branchId));
			payBasic.setUserid(Integer.parseInt(userId));
			payBasicList.add(payBasic);
		}
		return ResultResponse.builder().success(hrDao.savePayBasic(payBasicList)).build();
		
		}
		return ResultResponse.builder().build();
	}

	public ResultResponse addPf(PfDto dto, String branchId, String userId) {
		try {
			String paidByManagement = DataUtil.emptyString(dto.getPaidByManagement());
			String paidByStaff = DataUtil.emptyString(dto.getPaidByStaff());
			String date = DataUtil.emptyString(dto.getDate());

			Pf pf = new Pf();
			pf.setDate(DateUtil.dateParserUpdateStd(DataUtil.emptyString(dto.getDate())));
			pf.setPaidbyemployee(Integer.parseInt(paidByStaff));
			pf.setPaidbymanagement(Integer.parseInt(paidByManagement));
			pf.setBranchid(Integer.parseInt(branchId));
			pf.setUserid(Integer.parseInt(userId));
			hrDao.addPf(pf);
		} catch (Exception e) {
			return  ResultResponse.builder().build();
		}
        return  ResultResponse.builder().success(true).build();
	}

	public PfSettingsResponseDto pfSettings(String branchId) {
		PfSettingsResponseDto result = new PfSettingsResponseDto();

		List<Pf> pf = new ArrayList<>();
		
		if(branchId!=null){
			pf = hrDao.pfSettings(Integer.parseInt(branchId));
		}

		result.setPf(pf);

		return  result;

		
	}

	public ResultResponse deletePf(PfDto dto) {

		String[] pfids = dto.getPfids();

		try {
			if (pfids != null) {
				List<Integer> ids = new ArrayList<>();
				for (String id : pfids) {
					ids.add(Integer.valueOf(id));
				}
				hrDao.deletePf(ids);
			}
		} catch (Exception e) {
			return ResultResponse.builder().build();
		}
	return ResultResponse.builder().success(true).build();
	}

	public ResultResponse saveAdvanceSalary(SaveAdvanceSalaryDto dto, String branchId, String userId) {
		
		Payadvancesalary payAdvanceSalary = new Payadvancesalary();
		Teacher teacher = new Teacher();
		if(branchId!=null){
			payAdvanceSalary.setAmount(new BigDecimal(DataUtil.emptyString(dto.getAmount())));
			payAdvanceSalary.setDeductionpermonth(new BigDecimal(DataUtil.emptyString(dto.getDeductionPerMonth())));
			payAdvanceSalary.setDeductionstartmonth(DataUtil.emptyString(dto.getDeductionMonth()));
			payAdvanceSalary.setDeductionstartyear(DataUtil.emptyString(dto.getDeductionYear()));
			teacher.setTid(Integer.parseInt(DataUtil.emptyString(dto.getStaffId())));
			payAdvanceSalary.setTeacher(teacher);
			payAdvanceSalary.setYear(DataUtil.emptyString(dto.getYear()));
			payAdvanceSalary.setMonth(DataUtil.emptyString(dto.getMonth()));
			payAdvanceSalary.setSalaryfordays(Integer.parseInt(DataUtil.emptyString(dto.getSalaryForDay())));
			payAdvanceSalary.setStatus("apply");
			payAdvanceSalary.setDate(DateUtil.dateParserUpdateStd(DataUtil.emptyString(dto.getDateAdvance())));
			payAdvanceSalary.setBranchid(Integer.parseInt(branchId));
			payAdvanceSalary.setUserid(Integer.parseInt(userId));
			return ResultResponse.builder().success( hrDao.saveAdvanceSalary(payAdvanceSalary)).build();
		}
		return ResultResponse.builder().build();
	}

	public SalaryResponseDto salaryApprovalDispaly(String branchId) {
		SalaryResponseDto result = new SalaryResponseDto();

		List<Payadvancesalary> payAdvanceSalary = new ArrayList<>();

		if (branchId != null) {
			payAdvanceSalary = hrDao.salaryApprovalDispaly(Integer.parseInt(branchId));
		}

		result.setPayAdvanceSalary(payAdvanceSalary);

		return result;
	}

	public ResultResponse saveAdvanceSalaryApproval(AdvanceSalaryApprovalDto dto ,String branchId) {
		
		String paymentAdvance = dto.getPaymentAdvance();
		String reason = dto.getReason();
		String status = dto.getStatus();
		if(branchId!=null && paymentAdvance!=null){
		Payadvancesalary payAdvance = new Payadvancesalary();
		payAdvance.setIdpayadvancesalary(Integer.parseInt(paymentAdvance));
		payAdvance.setReason(DataUtil.emptyString(reason));
		payAdvance.setStatus(DataUtil.emptyString(status));
		payAdvance.setBranchid(Integer.parseInt(branchId));
		
		return ResultResponse.builder().success(hrDao.saveAdvanceSalaryApproval(payAdvance)).build();
		}
		return ResultResponse.builder().build();
	}

	public ResultResponse deleteAdvaceSalaryApproval(DeleteAdvaceSalaryApprovalDto dto) {
		String idPayAdvanceSalary = DataUtil.emptyString(dto.getIdPayAdvanceSalary());
		if(!idPayAdvanceSalary.equalsIgnoreCase("")){
		Payadvancesalary payAdvance = new Payadvancesalary();
		payAdvance.setIdpayadvancesalary(Integer.parseInt(idPayAdvanceSalary));
		return ResultResponse.builder().success(hrDao.deleteAdvaceSalaryApproval(payAdvance)).build();
		}
		return ResultResponse.builder().success(false).build();
	}

	public SalaryResponseDto salaryIssue(String branchId) {
		SalaryResponseDto result = new SalaryResponseDto();

		List<Payadvancesalary> payAdvanceSalary = new ArrayList<>();
		
		if(branchId!=null){
			payAdvanceSalary = hrDao.salaryIssue(Integer.parseInt(branchId));
		}
		result.setPayAdvanceSalary(payAdvanceSalary);
		result.setSuccess(true);

		return result;
	}

	public ResultResponse applyLeave(ApplyLeaveDto dto,String currentAcademicYear, String userAuth, String username, String branchId, String userId) {
		Leaveapplication leaveApplication = new Leaveapplication();
		
		if(currentAcademicYear!=null && userAuth!=null){
			
			leaveApplication.setAcademicyear(currentAcademicYear);
			
			leaveApplication.setLeavetype(DataUtil.emptyString(dto.getLeaveTypeName()));
			leaveApplication.setReason(DataUtil.emptyString(dto.getReason()));
			leaveApplication.setStatus("pending");
			leaveApplication.setFromdate(DateUtil.dateParserUpdateStd(dto.getFromDate()));
			leaveApplication.setTodate(DateUtil.dateParserUpdateStd(dto.getToDate()));
			String userName = username;

				Teacher teacher = employeeDao.getEmployeeDetails(userName);
				if(teacher == null || teacher.getTid() == null){
					return ResultResponse.builder().success(false).message("Leave details not found for the logged in user").build();
				}
				Teacher addTeacher = new Teacher();
				addTeacher.setTid(teacher.getTid());
				leaveApplication.setTeacher(addTeacher);
				
				String leaveType = DataUtil.emptyString(dto.getLeaveTypeName());
				if(leaveType.equalsIgnoreCase("")){
					return ResultResponse.builder().success(false).message("Please select the leave type").build();
				}
				int leaveTypeId;
				try {
					leaveTypeId = Integer.parseInt(leaveType);
				} catch (NumberFormatException e) {
					return ResultResponse.builder().success(false).message("Invalid leave type").build();
				}
				
				Leavedetails assignedLeave = null;
				for (Leavedetails leaveDetails : new HrDAO().getLeaveAssignments(teacher.getTid(), currentAcademicYear, Integer.parseInt(branchId))) {
					if(leaveDetails.getLeaveTypeMaster() != null && Integer.valueOf(leaveTypeId).equals(leaveDetails.getLeaveTypeMaster().getIdleavetypemaster())){
						assignedLeave = leaveDetails;
						break;
					}
				}
				if(assignedLeave == null || assignedLeave.getNumberofleaves() == null){
					return ResultResponse.builder().success(false).message("Selected leave type is not assigned to you").build();
				}
				
				int totalLeaves = calculateLeaves(DateUtil.dateParserUpdateStd(dto.getFromDate()),DateUtil.dateParserUpdateStd(dto.getToDate()),teacher.getTid(), Integer.parseInt(branchId));
				if(totalLeaves==0){
					return ResultResponse.builder().success(false).message("No working days found for the selected dates or weekly off is not configured").build();
				}
				
				leaveApplication.setTotalleaves(totalLeaves);
				leaveApplication.setDateofapply(new Date());
				leaveApplication.setBranchid(Integer.parseInt(branchId));
				leaveApplication.setUserid(Integer.parseInt(userId));

				List<Leaveapplication> leaveApplications = hrDao.getLeaveApplications(teacher.getTid(), currentAcademicYear);
				int remainingLeaves = assignedLeave.getNumberofleaves() - getUtilizedLeaves(leaveApplications, leaveTypeId, "approved");
				if(remainingLeaves <= 0){
					return ResultResponse.builder().success(false).message("No remaining leaves for the selected leave type").build();
				}
				int pendingLeaves = getUtilizedLeaves(leaveApplications, leaveTypeId, "pending");
				if(totalLeaves > remainingLeaves - pendingLeaves){
					return ResultResponse.builder().success(false).message("Not eligible. Applied leaves: "+totalLeaves+", Remaining leaves: "+remainingLeaves+", Pending approval: "+pendingLeaves).build();
				}
				return ResultResponse.builder().success( hrDao.applyLeave(leaveApplication)).build();
		}
		
		
		return ResultResponse.builder().build();
	}

	private Integer calculateLeaves(Date fromDate,
			Date toDate, int teacherid, int branchId) {

	     int totalLeaves = 0;
		Calendar start = Calendar.getInstance();
		start.setTime(fromDate);
		Calendar end = Calendar.getInstance();
		end.setTime(toDate);
		end.add(Calendar.DATE, 1);
		
	       for (Date date = start.getTime(); start.before(end); start.add(Calendar.DAY_OF_MONTH, +1), date = start.getTime()) {
				try {
					SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
					date = sdf.parse(sdf.format(date)) ;
				} catch (ParseException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
				
				Currentacademicyear currentAcademicYear = yearDao.showYear(branchId);
				
					List<Attendancemaster> staffAttendanceMaster = attendanceDao.getAttendanceMasterDetails(Integer.toString((teacherid)));
					if(staffAttendanceMaster != null && !staffAttendanceMaster.isEmpty() && staffAttendanceMaster.get(0).getWeeklyoff() == null){
						return 0;
					}
					String[] weeklyOffString = staffAttendanceMaster.get(0).getWeeklyoff().split(",");
					List<Integer> staffWeeklyOffList = new ArrayList<>();
					boolean staffWeeklyOff = false;
					boolean staffHoliday = false;
					for (String weekOffS : weeklyOffString) {
						staffWeeklyOffList.add(Integer.parseInt(weekOffS));
					}
					List<Weeklyoff> staffWeekOff = attendanceDao.readListOfWeeklyOff(staffWeeklyOffList, currentAcademicYear.getCurrentacademicyear());
					for (Weeklyoff weeklyoff : staffWeekOff) {
						if(weeklyoff.getWeeklyoffday().equalsIgnoreCase(new SimpleDateFormat("EEEE").format(date))){
							staffWeeklyOff = true;
						}
					}
					
					if(!staffWeeklyOff){
						String[] holidayString = staffAttendanceMaster.get(0).getHolidayname().split(",");
						List<Integer> staffHolidayList = new ArrayList<>();
						for (String singleHoliday : holidayString) {
							staffHolidayList.add(Integer.parseInt(singleHoliday));
						}
						List<Holidaysmaster> staffHolidays = attendanceDao.readListOfholidays(staffHolidayList, currentAcademicYear.getCurrentacademicyear());
						for (Holidaysmaster holidaysmaster : staffHolidays) {
							Date fromDateHm = holidaysmaster.getFromdate();
							Date toDateHm = holidaysmaster.getTodate();
							if(fromDateHm.compareTo(date) * date.compareTo(toDateHm) >= 0){
								staffHoliday = true;
							}
						}
						}
					if(!staffWeeklyOff && !staffHoliday){
						totalLeaves++;
				}
			}
		return totalLeaves;
	}

	private int getUtilizedLeaves(List<Leaveapplication> leaveApplications, int leaveTypeId, String status) {
		int utilizedLeaves = 0;
		for (Leaveapplication leaveApplication : leaveApplications) {
			if(status.equalsIgnoreCase(leaveApplication.getStatus())
					&& Integer.toString(leaveTypeId).equals(leaveApplication.getLeavetype())
					&& leaveApplication.getTotalleaves() != null){
				utilizedLeaves = utilizedLeaves + leaveApplication.getTotalleaves();
			}
		}
		return utilizedLeaves;
	}

	public LeavesDetailsResponseDto teacherLeaveDetails(String username, String currentAcademicYear, String branchId) {
		LeavesDetailsResponseDto result = new LeavesDetailsResponseDto();
		List<Leavedetails> leaveDetailsList = new ArrayList<>();

		if(currentAcademicYear!=null && branchId!=null){
			Teacher teacher = employeeDao.getEmployeeDetails(username);
			if(teacher != null && teacher.getTid() != null){
				leaveDetailsList = new HrDAO().getLeaveAssignments(teacher.getTid(), currentAcademicYear, Integer.parseInt(branchId));
				setLeaveBalance(leaveDetailsList, teacher.getTid().toString(), currentAcademicYear);
			}
		}
		result.setLeaveDetailsList(leaveDetailsList);
		result.setSuccess(true);
		return result;
	}

	private void setLeaveBalance(List<Leavedetails> leaveDetailsList, String teacherId, String academicYear) {
		if(leaveDetailsList.isEmpty() || DataUtil.emptyString(teacherId).equalsIgnoreCase("")){
			return;
		}
		List<Leaveapplication> leaveApplications = new HrDAO().getLeaveApplications(Integer.parseInt(teacherId), academicYear);
		for (Leavedetails leaveDetails : leaveDetailsList) {
			if(leaveDetails.getLeaveTypeMaster() == null || leaveDetails.getNumberofleaves() == null){
				continue;
			}
			int utilizedLeaves = getUtilizedLeaves(leaveApplications, leaveDetails.getLeaveTypeMaster().getIdleavetypemaster(), "approved");
			leaveDetails.setUtilizedleaves(utilizedLeaves);
			leaveDetails.setRemainingleaves(Math.max(leaveDetails.getNumberofleaves() - utilizedLeaves, 0));
		}
	}

	public LeaveApprovalsResponseDto leaveApprovals(String academicYear, String fromDate, String toDate, String branchId) {
		LeaveApprovalsResponseDto result = new LeaveApprovalsResponseDto();
		List<Leaveapplication> listLeaveApplication = new ArrayList<>();

		Date fromDateFilter = DateUtil.indiandateParser(DataUtil.emptyString(fromDate));
		Date toDateFilter = DateUtil.indiandateParser(DataUtil.emptyString(toDate));

		if((!DataUtil.emptyString(fromDate).equalsIgnoreCase("") && fromDateFilter == null)
				|| (!DataUtil.emptyString(toDate).equalsIgnoreCase("") && toDateFilter == null)){
			result.setMessage("Invalid date. Please enter the date in dd/mm/yyyy format");
		}else if(fromDateFilter != null && toDateFilter != null && toDateFilter.before(fromDateFilter)){
			result.setMessage("End Date should not be earlier than Start Date");
		}else{
			String yearFilter = DataUtil.emptyString(academicYear).equalsIgnoreCase("") ? null : academicYear;
			listLeaveApplication = new HrDAO().leaveApprovals(yearFilter, fromDateFilter, toDateFilter, Integer.parseInt(branchId));
		}
		result.setListLeaveApplication(listLeaveApplication);
		result.setSuccess(true);
		return result;
	}

	public LeaveApprovalsResponseDto leaveApprovals(String currentAcademicYear,String branchId) {
		LeaveApprovalsResponseDto result = new LeaveApprovalsResponseDto();

		if(currentAcademicYear!=null){
			List<Leaveapplication> listLeaveApplication = hrDao.leaveApprovals(currentAcademicYear, Integer.parseInt(branchId));
			result.setListLeaveApplication(listLeaveApplication);
			result.setSuccess(true);
		}
		return result;
	}

	public ResultResponse rejectLeave(LeaveIdsDto dto) {
		
		String[] idleaveapplication = dto.getIdLeaveApplication();
		
		if (idleaveapplication != null) {
			List<Integer> ids = new ArrayList<>();
			for (String id : idleaveapplication) {
				ids.add(Integer.valueOf(id));
			}
			return ResultResponse.builder().success( hrDao.rejectLeave(ids)).build();
		}
		
		return ResultResponse.builder().build();
	}

	public ResultResponse approveLeave(LeaveIdsDto dto) {
		
		String[] idleaveapplication = dto.getIdLeaveApplication();
		
		if (idleaveapplication != null) {
			List<Integer> ids = new ArrayList<>();
			for (String id : idleaveapplication) {
				ids.add(Integer.valueOf(id));
			}
			return  ResultResponse.builder().success(hrDao.approveLeave(ids)).build();
		}
		
		return ResultResponse.builder().build();
	}

	public ResultResponse processStaffSalary(SalaryDto dto, String currentAcademicYear, String branchId, String userId) {
		
		String[] staffids = dto.getStaffids();
		Map<String, BigDecimal> earningMaps = new HashMap<>();
		Map<String, BigDecimal> deductionMaps = new HashMap<>();
		List<Processsalarydetailsheads> processSalarydetailsheadList = new ArrayList<>();
		List<Processsalarydetails> processsalarydetailsList = new ArrayList<>();
		
		if(currentAcademicYear!=null){
			
		for (String staffid : staffids) {
				
			
			if(!checkprocessedStaffSalary(Integer.parseInt(staffid),DataUtil.emptyString(dto.getMonth()),
					  DataUtil.emptyString(dto.getYear()))){
			
			BigDecimal totalEarnings = BigDecimal.ZERO;
			BigDecimal totalDeduction = BigDecimal.ZERO;
			
			//get all the earnings
				
				//get the basic pay
			
				Paybasic basicPay = hrDao.getBasicPay(Integer.parseInt(staffid),currentAcademicYear);
				BigDecimal basicPayStaff = basicPay == null? BigDecimal.ZERO : basicPay.getBasicpay();

				
				Processsalarydetailsheads processHeadsBasic = new Processsalarydetailsheads();
				processHeadsBasic.setPayheadname("Basic Pay");
				processHeadsBasic.setPayheadtype("Earning");
				processHeadsBasic.setAmount(basicPayStaff);
				processHeadsBasic.setBranchid(Integer.parseInt(branchId));
				processSalarydetailsheadList.add(processHeadsBasic);   
	               
				// earning/deduction calculations
				List<Payheadstaffdetails> payheadstaffdetailsList = hrDao.getPayHeadStaff(Integer.parseInt(staffid),currentAcademicYear);
					
				if(!payheadstaffdetailsList.isEmpty()){
					for (Payheadstaffdetails payheadstaffdetails : payheadstaffdetailsList) {
						
						Processsalarydetailsheads processHeads = new Processsalarydetailsheads();
			               processHeads.setPayheadname(payheadstaffdetails.getPayhead().getPayheadname());
			               processHeads.setPayheadtype(payheadstaffdetails.getPayhead().getPayheadtype());
						
						if("Earning".equalsIgnoreCase(payheadstaffdetails.getPayhead().getPayheadtype())){
							
							String headName = payheadstaffdetails.getPayhead().getPayheadname();
							String amountPer = payheadstaffdetails.getAmountperc();
							
							if("percentage".equalsIgnoreCase(amountPer)){
								BigDecimal totalAmount = basicPayStaff.multiply( payheadstaffdetails.getValue()).divide(new BigDecimal(100));
								 processHeads.setAmount(totalAmount);
								 earningMaps.put(headName, totalAmount);
								 totalEarnings = totalEarnings.add(totalAmount);
							}else{
								processHeads.setAmount(payheadstaffdetails.getValue());
								earningMaps.put(headName, payheadstaffdetails.getValue());
								totalEarnings = totalEarnings.add(payheadstaffdetails.getValue());
							}
						}else{
							String headName = payheadstaffdetails.getPayhead().getPayheadname();
							String amountPer = payheadstaffdetails.getAmountperc();
							
							if("percentage".equalsIgnoreCase(amountPer)){
								BigDecimal totalAmount = basicPayStaff.multiply( payheadstaffdetails.getValue()).divide(new BigDecimal(100));
								processHeads.setAmount(totalAmount);
								deductionMaps.put(headName, totalAmount);
								totalDeduction = totalDeduction.add(totalAmount);
							}else{
								processHeads.setAmount(payheadstaffdetails.getValue());
								deductionMaps.put(headName, payheadstaffdetails.getValue());
								totalDeduction = totalDeduction.add(payheadstaffdetails.getValue());
							}
						}
						processHeads.setBranchid(Integer.parseInt(branchId));
						processHeads.setUserid(Integer.parseInt(userId));
						processSalarydetailsheadList.add(processHeads);
					}
				}else{
					return ResultResponse.builder().success(false).build();
				}
				
				 
				// Process Salary
				   Processsalarydetails processSalary = new Processsalarydetails();
			       Teacher teacher = new Teacher();
			       teacher.setTid(Integer.parseInt(staffid));
			       processSalary.setTeacher(teacher);
			       processSalary.setMonth(DataUtil.emptyString(dto.getMonth()));
			       processSalary.setYear(Integer.parseInt(DataUtil.emptyString(dto.getYear())));
			       processSalary.setStatus("PROCESSED");
			       processSalary.setAcademicyear(currentAcademicYear);
			       processSalary.setProcesseddate(DateUtil.dateParserUpdateStd(dto.getDateProcess()));
			       processSalary.setPaymenttype(basicPay.getPaymenttype());
			       BigDecimal netPayment = basicPayStaff.add(totalEarnings);
			       netPayment = netPayment.subtract(totalDeduction);
			       processSalary.setNetpayment(netPayment);	
			       processSalary.setBranchid(Integer.parseInt(branchId));
			       processSalary.setUserid(Integer.parseInt(userId));
			       processsalarydetailsList.add(processSalary);
			       
			}
		}
		
		if(!processsalarydetailsList.isEmpty()){
            return ResultResponse.builder().success(hrDao.processStaffSalary(processsalarydetailsList,processSalarydetailsheadList)).build();
		}
		
		}
		return ResultResponse.builder().success(false).build();
	}

	public PayHeadResponseDto getPayHead(String payHeadType,String currentAcademicYear, String branchId) throws IOException {
        PayHeadResponseDto result = new PayHeadResponseDto();

		if(currentAcademicYear!=null){
		List<Payhead> payHeadList = hrDao.getPayHeadListDynamic(payHeadType,currentAcademicYear, Integer.parseInt(branchId));
		result.setPayHeadList(payHeadList);
		result.setSuccess(true);

		
		
		PrintWriter out = response.getWriter(); 
		response.setContentType("text/xml");
	        response.setHeader("Cache-Control", "no-cache");
	        try {
	        	
	        	
	        	if(!payHeadList.isEmpty()){
	        		String buffer = "<select name='payhead' style='width: 240px' id='payhead' >";
		        	for(int i =0; i<payHeadList.size();i++){
		        		buffer = buffer +  "<option value="+payHeadList.get(i).getIdpayhead()+">"+payHeadList.get(i).getPayheadname()+"</option>";
		        	}
		        	response.getWriter().println(buffer);
	        	}else{
	        		String buffer = "<select name='payhead' style='width: 240px' id='payhead'>";
	        		buffer = buffer+"<option></option>";
		        	buffer = buffer+"</select>";
		        	response.getWriter().println(buffer);
	        	}
	        	
	        } catch (Exception e) {
	            out.write("<subgroup>0</subgroup>");
	        } finally {
	            out.flush();
	            out.close();
	        }
	        
		}
	return result;
	}

	public SalaryResponseDto issueStaffSalary(String currentAcademicYear, String branchId) {
        SalaryResponseDto result = new SalaryResponseDto();

		if(currentAcademicYear!=null){
			
			List<Processsalarydetails> processSalaryDetailsList = hrDao.issueStaffSalary(currentAcademicYear, Integer.parseInt(branchId));
			result.setProcessSalaryDetailsList(processSalaryDetailsList);
			
			if(processSalaryDetailsList.isEmpty()){
				result.setSuccess(false);
				return result;
			}
			result.setSuccess(true);
			return result;
		}
		result.setSuccess(false);
		return result;
	}

	public SalarySlipResponseDto printSalarySlip(String processSalaryId ) {
		SalarySlipResponseDto result = new SalarySlipResponseDto();
		
		if(processSalaryId!=null){
			
			Map<String, BigDecimal> earningsMap = new LinkedHashMap<>();
			Map<String, BigDecimal> deductionsMap = new LinkedHashMap<>();
			BigDecimal totalEarnings = BigDecimal.ZERO;
			BigDecimal totalDeductions = BigDecimal.ZERO;
			
			Processsalarydetails processSalaryDetails = hrDao.getProcessSalaryDetails(Integer.parseInt(processSalaryId));
			result.setProcessSalaryDetails(processSalaryDetails);
			
			List<Processsalarydetailsheads> processSalaryHeads = hrDao.getProcessSalaryHeads(Integer.parseInt(processSalaryId));
			
			for (Processsalarydetailsheads processsalarydetailsheads : processSalaryHeads) {
				
				if("Earning".equalsIgnoreCase(processsalarydetailsheads.getPayheadtype())){
					
					totalEarnings = totalEarnings.add(processsalarydetailsheads.getAmount());
					earningsMap.put(processsalarydetailsheads.getPayheadname(), processsalarydetailsheads.getAmount());

				}else if("Deduction".equalsIgnoreCase(processsalarydetailsheads.getPayheadtype())){
					
					totalDeductions = totalDeductions.add(processsalarydetailsheads.getAmount());
					deductionsMap.put(processsalarydetailsheads.getPayheadname(), processsalarydetailsheads.getAmount());
				}
				
			}

			result.setEarningsMap(earningsMap);
			result.setDeductionsMap(deductionsMap);
			result.setTotalEarnings(totalEarnings);
			result.setTotalDeductions(totalDeductions);
			result.setNetPay(processSalaryDetails != null ? String.valueOf(processSalaryDetails.getNetpayment()) : "ZERO");
			result.setSuccess(true);
		}
		return result;
	}

	public StaffDetailsResponseDto getStaffDetails(StaffDetailsDto dto, String currentAcademicYear) {
		StaffDetailsResponseDto result = new StaffDetailsResponseDto();

		if(currentAcademicYear!=null){
			String staffId = dto.getStaffId();

			List<Payheadstaffdetails> payHeadDetailsList = hrDao.getStaffDetails(Integer.parseInt(staffId), currentAcademicYear);
			result.setPayHeadDetailsList(payHeadDetailsList);
			result.setSuccess(true);
		}
		return result;
	}

	public StaffDetailsResponseDto deletePayHeadStaff(SalaryDto dto, String currentAcademicYear ) {
		StaffDetailsResponseDto result = new StaffDetailsResponseDto();

		String[] StaffId = dto.getStaffids();
		String[] idpayheadstaffdetails = dto.getIdPayHeadStaffDetails();
		
		List<Integer> ids = new ArrayList<>();
		
		if (idpayheadstaffdetails != null) {
			for (String id : idpayheadstaffdetails) {
				ids.add(Integer.valueOf(id));
			}
		}
		
		List<Processsalarydetails> processSalaryDetails = hrDao.getStaffinfo(Integer.parseInt(StaffId[0]));
		
		if(processSalaryDetails.isEmpty()){
				if(hrDao.deletePayHeadStaff(ids))
				{
					List<Payheadstaffdetails> payHeadDetailsList = hrDao.getStaffDetails(Integer.parseInt(StaffId[0]), currentAcademicYear);

					result.setPayHeadDetailsList(payHeadDetailsList);
					result.setSuccess(true);
					return result;
					
				}
		}
		result.setSuccess(false);
		return result;
	}

	public boolean checkprocessedStaffSalary(int staffId, String month, String year) {
			
		Processsalarydetails processSalaryDetails = hrDao.checkprocessedStaffSalary(staffId,month,Integer.parseInt(year));
		
			if(processSalaryDetails!=null){
				return true;
			}
			
		return false;
	}

	public ResultResponse issueProcessedSalary(SalaryDto dto, String currentAcademicYear, String branchId) {

		String[] idProcessSalaryDetails = dto.getIdProcessSalaryDetails();
		ResultResponse result = ResultResponse.builder().build();

		if (idProcessSalaryDetails != null) {
			List<Integer> ids = new ArrayList<>();
			for (String id : idProcessSalaryDetails) {
				ids.add(Integer.valueOf(id));

			}
			 result.setSuccess(hrDao.issueProcessedSalary(ids));		}

		issueStaffSalary(currentAcademicYear,branchId);
		return result;
	}

	public ResultResponse cancelProcessedSalary(SalaryDto dto, String currentAcademicYear, String branchId) {
		
		String[] idProcessSalaryDetails = dto.getIdProcessSalaryDetails();
		ResultResponse result = ResultResponse.builder().build();
		
		if (idProcessSalaryDetails != null) {
			List<Integer> ids = new ArrayList<>();
			for (String id : idProcessSalaryDetails) {
				ids.add(Integer.valueOf(id));
			}
			result.setSuccess(hrDao.cancelProcessedSalary(ids));
		}
		issueStaffSalary(currentAcademicYear,branchId);
		return result;
	}
	
public ResultResponse updateBasicPayEmployees(BasicPayDto dto, String branchId) {
        ResultResponse result = ResultResponse.builder().success(true).build();

		if(branchId!=null){
		String[] staffIds = dto.getStaffIds();
		String[] basicPay = dto.getBasicPay();
		String[] paymentType = dto.getPaymentType();
		String[] accountNo = dto.getAccountNo();
		String[] overTime = dto.getOverTime();
		String[] academicYear = dto.getAcademicYear();
		
		List<Integer> overTimeList = new ArrayList<>();
		
		if(overTime != null){
			for (String string : overTime) {
				String[] ot = string.split("_");
				overTimeList.add(Integer.parseInt(ot[1]));
			}
		}
		
		
		List<Paybasic> payBasicList = new ArrayList<>();
		
		for(int i=0; i<staffIds.length; i++){
			String[] splitId = staffIds[i].split(":");
			Paybasic payBasic = new Paybasic();
			Teacher teacher = new Teacher();
			payBasic.setIdpaybasic(Integer.parseInt(splitId[2]));
			payBasic.setAcademicyear(academicYear[Integer.parseInt(splitId[1])]);
			payBasic.setAccountno(accountNo[Integer.parseInt(splitId[1])]);
			payBasic.setBasicpay(new BigDecimal(basicPay[Integer.parseInt(splitId[1])]));
			teacher.setTid(Integer.parseInt(splitId[0]));
			payBasic.setTeacher(teacher);
			if(overTimeList.contains(Integer.parseInt(splitId[0]))){
				payBasic.setOvertime("yes");
			}else{
				payBasic.setOvertime("no");
			}
			payBasic.setPaymenttype(paymentType[Integer.parseInt(splitId[1])]);
			payBasic.setBranchid(Integer.parseInt(branchId));
			
			payBasicList.add(payBasic);
		}

		    ResultResponse.builder().success(hrDao.updatePayBasic(payBasicList)).build();

		}
		employeeService.basicpayEmployees(branchId);
	    return result;
	}

}
