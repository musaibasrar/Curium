package org.ideoholic.curium.model.attendance.service;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.sql.Timestamp;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Properties;
import java.util.Set;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.commons.fileupload.FileItem;
import org.apache.commons.fileupload.FileUploadException;
import org.apache.commons.fileupload.disk.DiskFileItemFactory;
import org.apache.commons.fileupload.servlet.ServletFileUpload;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.ideoholic.curium.dto.ResultResponse;
import org.ideoholic.curium.model.academicyear.dao.YearDAO;
import org.ideoholic.curium.model.academicyear.dto.Currentacademicyear;
import org.ideoholic.curium.model.attendance.dao.AttendanceDAO;
import org.ideoholic.curium.model.attendance.dto.AttendanceDetailsDto;
import org.ideoholic.curium.model.attendance.dto.Attendancemaster;
import org.ideoholic.curium.model.attendance.dto.ExportMonthlyDataDto;
import org.ideoholic.curium.model.attendance.dto.HolidayIdsDto;
import org.ideoholic.curium.model.attendance.dto.HolidaysDto;
import org.ideoholic.curium.model.attendance.dto.Holidaysmaster;
import org.ideoholic.curium.model.attendance.dto.MarkStaffAttendanceDto;
import org.ideoholic.curium.model.attendance.dto.MonthlyDataStaffDto;
import org.ideoholic.curium.model.attendance.dto.StaffAttendanceDetailsDto;
import org.ideoholic.curium.model.attendance.dto.StaffAttendanceDetailsResponseDto;
import org.ideoholic.curium.model.attendance.dto.StaffAttendanceMasterDto;
import org.ideoholic.curium.model.attendance.dto.Staffdailyattendance;
import org.ideoholic.curium.model.attendance.dto.StudentAttendanceDetailsDto;
import org.ideoholic.curium.model.attendance.dto.StudentAttendanceDetailsMarkDto;
import org.ideoholic.curium.model.attendance.dto.StudentAttendanceDetailsMarkResponseDto;
import org.ideoholic.curium.model.attendance.dto.StudentAttendanceDetailsResponseDto;
import org.ideoholic.curium.model.attendance.dto.StudentAttendanceGraphDto;
import org.ideoholic.curium.model.attendance.dto.StudentAttendanceGraphResponseDto;
import org.ideoholic.curium.model.attendance.dto.StudentAttendanceMasterDto;
import org.ideoholic.curium.model.attendance.dto.StudentAttendanceMonthlyDto;
import org.ideoholic.curium.model.attendance.dto.StudentAttendanceMonthlyResponseDto;
import org.ideoholic.curium.model.attendance.dto.Studentdailyattendance;
import org.ideoholic.curium.model.attendance.dto.StudentsAttendanceDto;
import org.ideoholic.curium.model.attendance.dto.UpdateStaffAttendanceDetailsDto;
import org.ideoholic.curium.model.attendance.dto.ViewStaffAttendanceDto;
import org.ideoholic.curium.model.attendance.dto.ViewStaffAttendanceResponseDto;
import org.ideoholic.curium.model.attendance.dto.WeekOffDto;
import org.ideoholic.curium.model.attendance.dto.Weeklyoff;
import org.ideoholic.curium.model.employee.dao.EmployeeDAO;
import org.ideoholic.curium.model.employee.dto.Teacher;
import org.ideoholic.curium.model.hr.dao.HrDAO;
import org.ideoholic.curium.model.hr.dto.Leaveapplication;
import org.ideoholic.curium.model.parents.dto.Parents;
import org.ideoholic.curium.model.sendsms.service.SmsService;
import org.ideoholic.curium.model.std.dao.StandardDetailsDAO;
import org.ideoholic.curium.model.std.dto.Classsec;
import org.ideoholic.curium.model.student.dao.studentDetailsDAO;
import org.ideoholic.curium.model.student.dto.Student;
import org.ideoholic.curium.util.DataUtil;
import org.ideoholic.curium.util.DateUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
public class AttendanceService {
	
	 	@Autowired
	 	private HttpServletRequest request;
	    @Autowired
	    private HttpServletResponse response;
	    @Autowired
	    private HttpSession httpSession;
	    private static final int BUFFER_SIZE = 4096;
	    private String CURRENTACADEMICYEAR = "currentAcademicYear";
	    private String BRANCHID = "branchid";
	    private static final String HOLIDAY_DISPLAY_VALUE = "Holiday";
	    private static final String WEEK_OFF_DISPLAY_VALUE = "Week-Off";
	    private static final String STUDENT_WEEK_OFF_DISPLAY_VALUE = "Weekly Off";
	    private static final String SUNDAY_DAY_NAME = "Sunday";
	    
	    private static final Logger logger = LogManager.getLogger(AttendanceService.class);
	    
	    public AttendanceService(){
	    }
	    
	public AttendanceService(HttpServletRequest request, HttpServletResponse response) {
		this.request = request;
        this.response = response;
        this.httpSession = request.getSession();
	}

	public ResultResponse viewAllHolidays(String branchId, String currentAcademicYear) {
		//remove it after testing
		//httpSession.setAttribute("currentAcademicYear", "2017/18");
		ResultResponse result = ResultResponse.builder().build();
		if(currentAcademicYear!=null){
		List<Holidaysmaster> list = new AttendanceDAO().readListOfHolidays(currentAcademicYear, Integer.parseInt(branchId));
			result.setResultList(list);
			result.setSuccess(true);
		}
		return result;
	}

	public ResultResponse addHolidays(HolidaysDto holidaysDto, String branchId, String currentAcademicYear) {
		ResultResponse result = ResultResponse.builder().build();

		Holidaysmaster holidayMaster = new Holidaysmaster();
		String[] fromDate = holidaysDto.getFromDate();
		String[] toDate = holidaysDto.getToDate();
		String[] holidayName = holidaysDto.getHolidayName();

		if(fromDate!=null && toDate!=null && holidayName!=null && currentAcademicYear!=null){
			try{
		for (int i = 0; i < fromDate.length; i++) {
			
			holidayMaster.setFromdate(DateUtil.datePars(fromDate[i]));
			holidayMaster.setTodate(DateUtil.datePars(toDate[i]));
			holidayMaster.setHolidayname(holidayName[i]);
			holidayMaster.setAcademicyear(currentAcademicYear);
			holidayMaster.setBranchid(Integer.parseInt(branchId));
			result.setSuccess(new AttendanceDAO().saveHolidays(holidayMaster));
		}
			}catch(Exception e){
			e.printStackTrace();	
			}
		}
		return result;
	}

	public ResultResponse addWeekOff(WeekOffDto weekOffDto, String branchId, String currentAcademicYear) {
		boolean success = true;
		Weeklyoff weeklyOff = new Weeklyoff();
		String[] weekOff = weekOffDto.getWeekOff();
		if(weekOff!=null){
		for(int i=0; i<weekOff.length;i++){
			weeklyOff.setWeeklyoffday(weekOff[i]);
			weeklyOff.setAcademicyear(currentAcademicYear);
			weeklyOff.setBranchid(Integer.parseInt(branchId));
			success &= new AttendanceDAO().saveWeeklyOff(weeklyOff);
		}
		}
		return ResultResponse
				.builder()
				.success(success)
				.build();
	}

	public ResultResponse deleteMultiple(HolidayIdsDto holidayIdsDto) {
		String[] ids = holidayIdsDto.getIds();
		if(ids!=null){
		List<Integer> holidayIds = new ArrayList<Integer>();
		for (String id : ids) {
			holidayIds.add(Integer.valueOf(id));
		}
		return ResultResponse
				.builder()
				.success(new AttendanceDAO().deleteMultiple(holidayIds))
				.build() ;
		}
		return ResultResponse
				.builder()
				.success(false)
				.build();
	}

	public ResultResponse deleteWeekOffs(HolidayIdsDto weekOffIdsDto) {
		String[] ids = weekOffIdsDto.getIds();
		if(ids!=null){
		List<Integer> weekOffIds = new ArrayList<Integer>();
		for (String id : ids) {
			weekOffIds.add(Integer.valueOf(id));
		}
		return ResultResponse
				.builder()
				.success(new AttendanceDAO().deleteWeekOffs(weekOffIds))
				.build() ;
		}
		return ResultResponse
				.builder()
				.success(false)
				.build();
	}

	public ResultResponse viewAllWeekOffs(String branchId, String currentAcademicYear) {
		ResultResponse result = ResultResponse.builder().build();
		if(currentAcademicYear!=null){
			List<Weeklyoff> weekOffList = new AttendanceDAO().readListOfWeekOff(currentAcademicYear, Integer.parseInt(branchId));
				result.setResultList(weekOffList);
				result.setSuccess(true);
			}
		return result;
	}

	@SuppressWarnings("null")
	public ResultResponse addStudentAttendanceMaster(StudentAttendanceMasterDto attendanceDto, String branchId) {

		Attendancemaster attendanceMaster = new Attendancemaster();
		
		String[] weeklyOff = attendanceDto.getWeeklyOff();
		String[] holidays = attendanceDto.getHolidays();
		StringBuilder sbWeek = new StringBuilder();
		StringBuilder sbHoliday = new StringBuilder();
		for (String weekoff : weeklyOff) {
			if (sbWeek.length() > 0) 
			sbWeek.append(",");
			
			sbWeek.append(weekoff);
			
		}
		for (String holidaysString : holidays) {
			
			if (sbHoliday.length() > 0) 
				sbHoliday.append(",");
			
			sbHoliday.append(holidaysString);
		}
	
		attendanceMaster.setAttendeeid("00011");
		attendanceMaster.setIntime(attendanceDto.getInTime());
		attendanceMaster.setWeeklyoff(sbWeek.toString());
		attendanceMaster.setHolidayname(sbHoliday.toString());
		attendanceMaster.setBranchid(Integer.parseInt(branchId));
		return ResultResponse
				.builder()
				.success(new AttendanceDAO().addAttendanceMaster(attendanceMaster))
				.build();
		
		/*List<Integer> weeklyOffList = new ArrayList<Integer>();
		for (String weekoff : weeklyOff) {
			weeklyOffList.add(Integer.parseInt(weekoff));
		}
		List<Weeklyoff> weekOffList = new AttendanceDAO().readListOfWeeklyOff(weeklyOffList,httpSession.getAttribute("currentAcademicYear").toString());
		List<Integer> holidaysIntList = new ArrayList<Integer>();
		for (String holidaysString : holidays) {
			holidaysIntList.add(Integer.parseInt(holidaysString));
		}
		List<Holidaysmaster> holidaysList = new AttendanceDAO().readListOfholidays(holidaysIntList,httpSession.getAttribute("currentAcademicYear").toString());
		 */
	
	}

	public ResultResponse addStaffAttendanceMaster(StaffAttendanceMasterDto attendanceDto, String branchId) {
		
		String[] staffId = attendanceDto.getStaffId();
		String[] weeklyOff = attendanceDto.getWeeklyOff();
		String[] holidays = attendanceDto.getHolidays();
		StringBuilder sbWeek = new StringBuilder();
		StringBuilder sbHoliday = new StringBuilder();
		for (String weekoff : weeklyOff) {
			if (sbWeek.length() > 0) 
				sbWeek.append(",");

				sbWeek.append(weekoff);
		}
		for (String holidaysString : holidays) {
			
			if (sbHoliday.length() > 0) 
				sbHoliday.append(",");
			
			sbHoliday.append(holidaysString);
		}
		
		List<Attendancemaster> attendanceMasterList = new ArrayList<Attendancemaster>();
		for (String idStaff : staffId) {
			Attendancemaster attendanceMaster = new Attendancemaster();
			attendanceMaster.setAttendeeid(idStaff);
			attendanceMaster.setIntime(attendanceDto.getInTime());
			attendanceMaster.setOuttime(attendanceDto.getOutTime());
			attendanceMaster.setWeeklyoff(sbWeek.toString());
			attendanceMaster.setHolidayname(sbHoliday.toString());
			attendanceMaster.setBranchid(Integer.parseInt(branchId));
			attendanceMasterList.add(attendanceMaster);
		}
		return ResultResponse
				.builder()
				.success(new AttendanceDAO().addAttendanceMaster(attendanceMasterList))
				.build();
	}

	public ResultResponse uploadAttendanceFile(String branchId, String currentAcademicYear) throws IOException {

		ResultResponse result = ResultResponse.builder().build();

		if(currentAcademicYear!=null){
		
		Date todaysDate = new Date();
		List<String> staffExternalId = new EmployeeDAO().getEmployeeExternalId();
		List<Attendancemaster> studentAttendanceMaster = new AttendanceDAO().getAttendanceMasterDetails("00011", Integer.parseInt(branchId));
		String[] weeklyOffString = studentAttendanceMaster.get(0).getWeeklyoff().split(",");
		List<Integer> studentWeeklyOffList = new ArrayList<Integer>();
		boolean studentWeeklyOff = false;
		boolean studentHoliday = false;
		for (String weekOffS : weeklyOffString) {
			studentWeeklyOffList.add(Integer.parseInt(weekOffS));
		}
		List<Weeklyoff> studentWeekOff = new AttendanceDAO().readListOfWeeklyOff(studentWeeklyOffList, currentAcademicYear, Integer.parseInt(branchId));
		
		String today = new SimpleDateFormat("EEEE").format(todaysDate);
		for (Weeklyoff weeklyoff : studentWeekOff) {
			if(weeklyoff.getWeeklyoffday().equalsIgnoreCase(new SimpleDateFormat("EEEE").format(todaysDate))){
				studentWeeklyOff = true;
			}
		}
		if(!studentWeeklyOff){
		String[] holidayString = studentAttendanceMaster.get(0).getHolidayname().split(",");
		List<Integer> studentHolidayList = new ArrayList<Integer>();
		for (String singleHoliday : holidayString) {
			studentHolidayList.add(Integer.parseInt(singleHoliday));
		}
		List<Holidaysmaster> studentHolidays = new AttendanceDAO().readListOfholidays(studentHolidayList, currentAcademicYear, Integer.parseInt(branchId));
		for (Holidaysmaster holidaysmaster : studentHolidays) {
			Date fromDate = holidaysmaster.getFromdate();
			Date toDate = holidaysmaster.getTodate();
			if(fromDate.compareTo(todaysDate) * todaysDate.compareTo(toDate) >= 0){
				studentHoliday = true;
			}
			
		}
		}
		
		List<Teacher> staff = new ArrayList<Teacher>();
		List<Studentdailyattendance> listStudentAttendance = new ArrayList<Studentdailyattendance>();
		List<Staffdailyattendance> listStaffAttendance = new ArrayList<Staffdailyattendance>();
		boolean employeeFlag = false;
		try {
			List<FileItem> items = new ServletFileUpload(new DiskFileItemFactory()).parseRequest(request);
		
			 for (FileItem item : items) {
		                // Process form file field (input type="file").
		                String fieldName = item.getFieldName();

		                if (fieldName.equalsIgnoreCase("file")) {
		                   

		       		            // Using XSSF for xlsx format, for xls use HSSF
		       		            Workbook workbook = new XSSFWorkbook(item.getInputStream());

		       		            int numberOfSheets = workbook.getNumberOfSheets();

		       		            //looping over each workbook sheet
		       		            for (int i = 0; i < numberOfSheets; i++) {
		       		                Sheet sheet = workbook.getSheetAt(i);
		       		                Iterator rowIterator = sheet.iterator();

		       		                //iterating over each row
		       		                while (rowIterator.hasNext()) {
		       		                 Row row = (Row) rowIterator.next();
		       		                 
		       		              if (row.getRowNum() == 0) {
		       		                continue;// skip first row, as it contains column names
		       		            }
		       		           DataFormatter formatter = new DataFormatter();
		       		           
		       		            //start time and end time
		       		      		boolean cutOffFlag = checkTimings(formatter.formatCellValue(row.getCell(1)),studentAttendanceMaster.get(0).getIntime());
		       		      		
		       		                if(!staffExternalId.contains(formatter.formatCellValue(row.getCell(0)))){
		       		                
		       		                	Studentdailyattendance studentAttendance = new Studentdailyattendance();
			       		                 studentAttendance.setAttendeeid(formatter.formatCellValue(row.getCell(0)));
			       		              	 studentAttendance.setIntime(formatter.formatCellValue(row.getCell(1)));
			       		              	 studentAttendance.setOuttime(formatter.formatCellValue(row.getCell(2)));
			       		              	 if(formatter.formatCellValue(row.getCell(1))!="" && !cutOffFlag){
			       		              		 studentAttendance.setAttendancestatus("P");
			       		              	 }else{
			       		              		 studentAttendance.setAttendancestatus("A");	 
			       		              	 }

			       		              	 if(studentWeeklyOff || studentHoliday){
			       		              		 studentAttendance.setAttendancestatus("H");
			       		              	 }
			       		              	 studentAttendance.setAcademicyear(currentAcademicYear);
			       		              	 studentAttendance.setDate(new Date());
			       		              	 studentAttendance.setBranchid(Integer.parseInt(branchId));
			       		              	 listStudentAttendance.add(studentAttendance);
			       		              	 
		       		                }else if(staffExternalId.contains(formatter.formatCellValue(row.getCell(0)))){
		       		                	
		       		                	Staffdailyattendance staffAttendance = new Staffdailyattendance();
		       		                	staffAttendance.setAttendeeid(formatter.formatCellValue(row.getCell(0)));
		       		                	staffAttendance.setIntime(formatter.formatCellValue(row.getCell(1)));
		       		                	staffAttendance.setOuttime(formatter.formatCellValue(row.getCell(2)));
			       		              	 
		       		                	if(formatter.formatCellValue(row.getCell(1))!=""){
			       		              		 staffAttendance.setAttendancestatus("P");
			       		              	 }else{
			       		              		 staffAttendance.setAttendancestatus("A");	 
			       		              	 }

			       		              	 if(studentWeeklyOff || studentHoliday){
			       		              		staffAttendance.setAttendancestatus("H");
			       		              	 }
			       		              	 	staffAttendance.setAcademicyear(currentAcademicYear);
			       		              		staffAttendance.setDate(new Date());
			       		              		staffAttendance.setBranchid(Integer.parseInt(branchId));
			       		           			listStaffAttendance.add(staffAttendance);
		       		                }
		       		                	
		       		                    }
		       		                }
		       		            }
		                }
		        } catch (FileUploadException e) {
		        	log.error("file upload error"+ e);
		        }
		
			if(!listStudentAttendance.isEmpty()){
				result.setSuccess(new AttendanceDAO().saveStudentAttendance(listStudentAttendance));
			}
			
			if(!listStaffAttendance.isEmpty()){
				result.setSuccess(new AttendanceDAO().saveStaffAttendance(listStaffAttendance));
			}
		}
		return result;
	}

	private boolean checkTimings(String intime, String cutOffTime) {
					try {

				        SimpleDateFormat sdf = new SimpleDateFormat("hh:mm aa");
				        Date inTime = sdf.parse(intime);
				        Date cutOff = sdf.parse(cutOffTime);
				        
				        if(inTime.after(cutOff)){
				        	return true;
				        }
					} catch (Exception e) {
						log.info("checktimings "+e);
					}
					
		return false;
	}

	public StudentAttendanceDetailsResponseDto searchStudentAttendanceDetails(StudentAttendanceDetailsDto attendanceDetailsDto, String branchId, String currentAcademicYear) {
		StudentAttendanceDetailsResponseDto result = StudentAttendanceDetailsResponseDto.builder().build();
		if(currentAcademicYear!=null){

			String queryMain = "From Parents as parent where";
			String studentname = DataUtil.emptyString(attendanceDetailsDto.getStudentName());

			String addClass = attendanceDetailsDto.getAddClass();
			String addSec = attendanceDetailsDto.getAddSec();
			String conClassStudying = "";

			if (!addClass.equalsIgnoreCase("")) {

				conClassStudying = addClass+"--" +"%";

			}
			if (!addSec.equalsIgnoreCase("")) {
				conClassStudying = addClass;
				conClassStudying = conClassStudying+"--"+addSec+"%";
			}

			String classStudying = DataUtil.emptyString(conClassStudying);
			String querySub = "";

			if (!studentname.equalsIgnoreCase("")) {
				querySub = " parent.Student.name like '%" + studentname + "%'";
			}

			if (!classStudying.equalsIgnoreCase("")) {
				querySub = " parent.Student.classstudying like '" + classStudying
						+ "'  AND parent.Student.archive=0 and parent.Student.passedout=0 AND parent.Student.droppedout=0 and parent.Student.leftout=0  AND parent.Student.branchid="+Integer.parseInt(branchId);
			} else if (classStudying.equalsIgnoreCase("") && !querySub.equalsIgnoreCase("")) {
				querySub = querySub + " AND parent.Student.archive=0 and parent.Student.passedout=0 AND parent.Student.droppedout=0 and parent.Student.leftout=0 AND parent.Student.branchid="+Integer.parseInt(branchId);
			}

			queryMain = queryMain + querySub;
			List<Parents> searchStudentList = new studentDetailsDAO().getStudentsList(queryMain);

			List<Parents> newStudentList = new ArrayList<Parents>();
			List<Studentdailyattendance> newStudentDailyAttendance = new ArrayList<Studentdailyattendance>();

			String searchdate = DateUtil.dateFromatConversionSlash(attendanceDetailsDto.getSearchDate());
			for (Parents student : searchStudentList) {

				List<Studentdailyattendance> studentsAttendance = new AttendanceDAO().readListOfStudentAttendance(currentAcademicYear, searchdate,student.getStudent().getStudentexternalid(), Integer.parseInt(branchId));
				for (Studentdailyattendance studentDailyAttendance : studentsAttendance) {
					newStudentList.add(student);
					newStudentDailyAttendance.add(studentDailyAttendance);

				}
			}

			result.setStudentListAttendance(newStudentList);
			result.setStudentDailyAttendanceDate(newStudentDailyAttendance);
			result.setSearchDate(attendanceDetailsDto.getSearchDate());
			result.setSuccess(true);

		}
		List<Student> studentList = new studentDetailsDAO().readListOfObjectsForIcon(Integer.parseInt(branchId));

		result.setStudentList(studentList);

		return result;
	}

	public ResultResponse viewAttendance(String branchId) {
			ResultResponse result = ResultResponse.builder().build();
		List<Student> studentList = new studentDetailsDAO().readListOfObjectsForIcon(Integer.parseInt(branchId));
		result.setResultList(studentList);
			if(!studentList.isEmpty()){
				result.setSuccess(true);
				return result;
			}
			return result;
	}

	public StudentAttendanceMonthlyResponseDto viewStudentAttendanceDetailsMonthly(StudentAttendanceMonthlyDto attendanceDetailsMonthlyDto, String branchId, String currentAcademicYear) {
		StudentAttendanceMonthlyResponseDto result = StudentAttendanceMonthlyResponseDto.builder().build();
		if(currentAcademicYear!=null){

			String studentExternalId = DataUtil.emptyString(attendanceDetailsMonthlyDto.getStudentExternalId());
			Date fromDateAtt = DateUtil.indiandateParser(attendanceDetailsMonthlyDto.getFromDate());
			Date toDateAtt = DateUtil.indiandateParser(attendanceDetailsMonthlyDto.getToDate());
			Timestamp fromTimestamp = new Timestamp(fromDateAtt.getTime());
			Timestamp toTimestamp = new Timestamp(toDateAtt.getTime());
			
			String fromDate = DateUtil.dateFromatConversionSlash(attendanceDetailsMonthlyDto.getFromDate());
			String toDate = DateUtil.dateFromatConversionSlash(attendanceDetailsMonthlyDto.getToDate());

			List<Studentdailyattendance> studentDailyAttendance = new ArrayList<Studentdailyattendance>();
			studentDailyAttendance = new AttendanceDAO().getStudentDailyAttendance(studentExternalId, fromDate, toDate, currentAcademicYear, Integer.parseInt(branchId));

			result.setStudentDailyAttendance(studentDailyAttendance);
			result.setStudentName(attendanceDetailsMonthlyDto.getStudentName());
			result.setAdmNo(attendanceDetailsMonthlyDto.getAdmNo());

			Calendar start = Calendar.getInstance();
			start.setTime(fromDateAtt);
			Calendar end = Calendar.getInstance();
			end.setTime(toDateAtt);
			end.add(Calendar.DATE, 1);

			int absentDays = 0;
			int totalDays = 0;
			int totalPresent = 0;

			for (Studentdailyattendance dailyattendance : studentDailyAttendance) {

				totalDays++;
				if(("A").equalsIgnoreCase(dailyattendance.getAttendancestatus())){
					absentDays++;
				}

			}

			if(!studentDailyAttendance.isEmpty()){
				totalPresent = totalDays - absentDays;
			}

			result.setTotalPresent(totalPresent);
			result.setTotalAbsent(absentDays);
			result.setSuccess(true);
		}
		List<Student> studentList = new studentDetailsDAO().readListOfObjectsForIcon(Integer.parseInt(branchId));
		result.setStudentList(studentList);

		return result;
	}

	public ResultResponse updateStudentAttendanceDetails(AttendanceDetailsDto attendanceDetailsDto, String currentAcademicYear) {

		if(currentAcademicYear!=null){
			String[] attendanceIds = attendanceDetailsDto.getAttendanceIds();
			String[] studentAttendanceStatus = attendanceDetailsDto.getStudentAttendanceStatus();
			List<Integer> attendanceIdsList = new ArrayList<Integer>();
			List<String> studentAttendanceStatusList = new ArrayList<String>();
			for (String attid : attendanceIds) {
				String[] attidString = attid.split(",");
				if(attidString[0]!=null && attidString[1]!=null){
					attendanceIdsList.add(Integer.parseInt(attidString[0]));
					studentAttendanceStatusList.add(studentAttendanceStatus[Integer.parseInt(attidString[1])]);
				}

			}
			return ResultResponse
					.builder()
					.success(new AttendanceDAO().updateStudentAttendanceDetails(attendanceIdsList,studentAttendanceStatusList,currentAcademicYear))
					.build();
		}
		return ResultResponse
				.builder()
				.success(false)
				.build();
	}

	
public StudentAttendanceGraphResponseDto viewStudentAttendanceDetailsMonthlyGraph(StudentAttendanceGraphDto attendanceGraphDto, String branchId, String currentAcademicYear) {
				
		StudentAttendanceGraphResponseDto result = StudentAttendanceGraphResponseDto.builder().build();
				
		if(currentAcademicYear!=null){
			
			List<String> xAxis = new ArrayList<String>();
			List<Integer> yAxis = new ArrayList<Integer>();
			String studentExternalIdGraph = DataUtil.emptyString(attendanceGraphDto.getStudentExternalIdGraph());
			Date fromDate = DateUtil.indiandateParser(attendanceGraphDto.getFromDate());
			Date toDate = DateUtil.indiandateParser(attendanceGraphDto.getToDate());
			 
			Calendar start = Calendar.getInstance();
			start.setTime(fromDate);
			
			Calendar end = Calendar.getInstance();
			end.setTime(toDate);
			end.add(Calendar.DATE, 1);
			
			int totalMonths =0;
			for (Date date = start.getTime(); start.before(end); start.add(Calendar.MONTH, +1), date = start.getTime()) {
			    //System.out.println(new SimpleDateFormat("dd-MM-YYYY").format(date) );
			    totalMonths++;
			}
			
			start.setTime(fromDate);
			Date dateTemp = start.getTime();
			
			for(int i=0; i<totalMonths; i++){

				Timestamp timestampFrom = new Timestamp(dateTemp.getTime());
				start.set(Calendar.DAY_OF_MONTH, start.getActualMaximum(Calendar.DAY_OF_MONTH));
				
				int daysInMonth = start.getActualMaximum(Calendar.DAY_OF_MONTH);
				String monthName = new SimpleDateFormat("MMM").format(start.getTime());
				
				Date lastDayOfMonth = start.getTime();
				Timestamp timestampTo = new Timestamp(lastDayOfMonth.getTime());
				
				String fromDateAtt = DateUtil.dateFromatConversionSlash(attendanceGraphDto.getFromDate());
				String toDateAtt = DateUtil.dateFromatConversionSlash(attendanceGraphDto.getToDate());
				
				List<Studentdailyattendance> studentDailyAttendance = new ArrayList<Studentdailyattendance>();
				studentDailyAttendance = new AttendanceDAO().getStudentDailyAttendanceGraph(studentExternalIdGraph, fromDateAtt, toDateAtt, currentAcademicYear, Integer.parseInt(branchId));
				
				int absentDays = 0;
				
				for (Studentdailyattendance dailyattendance : studentDailyAttendance) {
					
					if(("A").equalsIgnoreCase(dailyattendance.getAttendancestatus())){
						absentDays++;
					}
					
				}
				
				if(!studentDailyAttendance.isEmpty()){
					int totalPresent = daysInMonth - absentDays;
					xAxis.add( monthName+" "+totalPresent+"/"+daysInMonth);
					yAxis.add(totalPresent);
				}
				
				start.add(Calendar.MONTH, +1);
				start.set(Calendar.DAY_OF_MONTH, start.getActualMinimum(Calendar.DAY_OF_MONTH));
				dateTemp = start.getTime();
			}

			result.setXAxis(xAxis);
			result.setYAxis(yAxis);
			result.setStudentNameGraph(attendanceGraphDto.getStudentNameGraph());
			result.setAdmNoGraph(attendanceGraphDto.getAdmNoGraph());
			result.setSuccess(true);
						
		}
		List<Student> studentList = new studentDetailsDAO().readListOfObjectsForIcon(Integer.parseInt(branchId));

		result.setStudentList(studentList);

		return result;
	}

	/*public boolean viewStudentAttendanceDetailsMonthlyGraphOLD() {
		
		if(httpSession.getAttribute(CURRENTACADEMICYEAR).toString()!=null){
			
			String studentExternalIdGraph = DataUtil.emptyString(request.getParameter("studentexternalidGraph"));
			Date fromDate = DateUtil.dateParserUpdateStd(request.getParameter("frommonthlyattendance"));
			Date toDate = DateUtil.dateParserUpdateStd(request.getParameter("tomonthlyattendance"));
			 
			Calendar cStart = Calendar.getInstance();
			cStart.setTime(fromDate);
			cStart.set(Calendar.DAY_OF_MONTH, 1);
			Date dateTemp = cStart.getTime();
			//Timestamp fromTimestamp = new Timestamp(dateTemp.getTime());

			Calendar cEnd = Calendar.getInstance();
			cEnd.setTime(toDate);
			cEnd.set(Calendar.DAY_OF_MONTH, cEnd.getActualMaximum(Calendar.DAY_OF_MONTH));
			*//*dateTemp = cEnd.getTime();
			Timestamp toTimestamp = new Timestamp(dateTemp.getTime());*//*
			int diffYear = Math.abs(cStart.get(Calendar.YEAR) - cEnd.get(Calendar.YEAR));
			int diffMonth = diffYear * 12 + Math.abs(cStart.get(Calendar.MONTH) - cEnd.get(Calendar.MONTH));
			int monthsDiff = cStart.get(Calendar.MONTH) - cEnd.get(Calendar.MONTH);
			
			Map<Integer,List<Studentdailyattendance>> mapStudentDailyAttendance = new HashMap<Integer,List<Studentdailyattendance>>();
			for(int i=0; i<monthsDiff; i++){

				Timestamp TimestampFrom = new Timestamp(dateTemp.getTime());
				cStart.add(Calendar.MONTH, 1);
				cStart.set(Calendar.DAY_OF_MONTH, 1);
				cStart.add(Calendar.DATE, -1);
				
				Date lastDayOfMonth = cStart.getTime();
				Timestamp Timestampto = new Timestamp(lastDayOfMonth.getTime());
				
				String fromDateAtt = DateUtil.dateFromatConversionSlash(request.getParameter("frommonthlyattendance"));
				String toDateAtt = DateUtil.dateFromatConversionSlash(request.getParameter("tomonthlyattendance"));
				
				List<Studentdailyattendance> studentDailyAttendance = new ArrayList<Studentdailyattendance>();
				studentDailyAttendance = new AttendanceDAO().getStudentDailyAttendance(studentExternalIdGraph, fromDateAtt, toDateAtt, httpSession.getAttribute(CURRENTACADEMICYEAR).toString(), Integer.parseInt(httpSession.getAttribute(BRANCHID).toString()));
				mapStudentDailyAttendance.put(i, studentDailyAttendance);
				
				cStart.add(Calendar.MONTH, +1);
				cStart.set(Calendar.DAY_OF_MONTH, cStart.getActualMinimum(Calendar.DAY_OF_MONTH));
				dateTemp = cStart.getTime();
			}
			
			request.setAttribute("studentDailyAttendanceGraph", "");
			request.setAttribute("studentname", request.getParameter("studentname"));
			request.setAttribute("admno", request.getParameter("admno"));
			Calendar start = Calendar.getInstance();
			start.setTime(fromDate);
			Calendar end = Calendar.getInstance();
			end.setTime(toDate);
			end.add(Calendar.DATE, 1);
			
			for (Date date = start.getTime(); start.before(end); start.add(Calendar.MONTH, +1), date = start.getTime()) {
			    // Do your job here with `date`.
			    System.out.println(new SimpleDateFormat("dd-MM-YYYY").format(date) );
			}
			for (Date date = start.getTime(); start.before(end); start.add(Calendar.DATE, 1), date = start.getTime()) {
			    // Do your job here with `date`.
			    System.out.println(new SimpleDateFormat("dd-MM-YYYY").format(date) );
			}
			
		}
		List<Student> studentList = new studentDetailsDAO().readListOfObjectsForIcon(Integer.parseInt(httpSession.getAttribute(BRANCHID).toString()));
		request.setAttribute("studentList", studentList);
		
		return true;
	}*/

	public StudentAttendanceDetailsMarkResponseDto viewStudentAttendanceDetailsMark(StudentAttendanceDetailsMarkDto attendanceDetailsMarkDto, String branchId, String currentAcademicYear) {
		
		StudentAttendanceDetailsMarkResponseDto result = StudentAttendanceDetailsMarkResponseDto.builder().build();
		if(currentAcademicYear!=null){
			
			String queryMain = "From Parents as parent where";
			String studentname = DataUtil.emptyString(attendanceDetailsMarkDto.getStudentName());

			String addClass = attendanceDetailsMarkDto.getAddClass();
			String addSec = attendanceDetailsMarkDto.getAddSec();
			String conClassStudying = "";

			if (!addClass.equalsIgnoreCase("")) {

				conClassStudying = addClass+"--" +"%";

			}
			if (!addSec.equalsIgnoreCase("")) {
				conClassStudying = addClass;
				conClassStudying = conClassStudying+"--"+addSec+"%";
			}

			String classStudying = DataUtil.emptyString(conClassStudying);
			String querySub = "";

			if (!studentname.equalsIgnoreCase("")) {
				querySub = " parent.Student.name like '%" + studentname + "%'";
			}

			if (!classStudying.equalsIgnoreCase("")) {
				querySub = " parent.Student.classstudying like '" + classStudying
						+ "'  AND parent.Student.archive=0 and parent.Student.passedout=0 AND parent.Student.droppedout=0 and parent.Student.leftout=0 AND parent.Student.branchid="+Integer.parseInt(branchId);
			} else if (classStudying.equalsIgnoreCase("") && !querySub.equalsIgnoreCase("")) {
				querySub = querySub + " AND parent.Student.archive=0 and parent.Student.passedout=0 AND parent.Student.droppedout=0 and parent.Student.leftout=0 AND parent.Student.branchid="+Integer.parseInt(branchId);
			}

			queryMain = queryMain + querySub;
			List<Parents> searchStudentList = new studentDetailsDAO().getStudentsList(queryMain);

			result.setStudentListAttendance(searchStudentList);
			result.setAttendanceClass(conClassStudying.replace("--"," ").replace("%", ""));
			result.setAttendanceClassSearch(attendanceDetailsMarkDto.getAddClass());
			result.setSuccess(true);
			}
		return result;
	}

	public ResultResponse markStudentsAttendance(StudentsAttendanceDto attendanceDto, String branchId, String currentAcademicYear) {
		ResultResponse result = ResultResponse.builder().build();

		if(currentAcademicYear!=null){
			
			String[] attendanceIds = attendanceDto.getAttendanceIds();
			String[] studentAttendanceStatus = attendanceDto.getStudentAttendanceStatus();
			Date dateofAttendance = attendanceDto.getDateofAttendance();			
			if(attendanceIds!=null) {
			
			List<Studentdailyattendance> studentDailyAttendanceList = new ArrayList<Studentdailyattendance>();
			
			for(int i=0;i<attendanceIds.length;i++) {
				Studentdailyattendance studentDailyAttendance = new Studentdailyattendance();
				
				String[] attidString = attendanceIds[i].split(",");
				studentDailyAttendance.setAttendeeid(attidString[0]);
				studentDailyAttendance.setAttendancestatus(studentAttendanceStatus[i]);
				studentDailyAttendance.setIntime("00:00");
				studentDailyAttendance.setDate(dateofAttendance);
				studentDailyAttendance.setAcademicyear(currentAcademicYear);
				studentDailyAttendance.setBranchid(Integer.parseInt(branchId));
				studentDailyAttendanceList.add(studentDailyAttendance);
			}
					
			String res = new AttendanceDAO().checkAndMarkStudentAttendance(studentDailyAttendanceList,dateofAttendance);
			result.setMessage(res);
			
				if(res!=null) {
					result.setSuccess(true);
				}
					if(res!=null && res.contains("success")) {
						sendSMSAbsentees(studentDailyAttendanceList, attendanceDto);
					}
			}
		}
		return result;
	}
	
	public void sendSMSAbsentees(List<Studentdailyattendance> studentDailyAttendanceList, StudentsAttendanceDto dto) {
		
		Properties properties = new Properties();
        InputStream inputStream = this.getClass().getClassLoader().getResourceAsStream("Util.properties");
        
			        try {
						properties.load(inputStream);
					} catch (IOException e) {
						log.info("send SMS "+e);
					}
        
        	String attendanceClass = dto.getAttendanceClass();
        	String absentMessage = null;
        	StringBuilder sbN = new StringBuilder();
        	String numbers = null;
        	
        	
        	for (Studentdailyattendance studentDailyAttendance : studentDailyAttendanceList) {
				  
        		if("A".equalsIgnoreCase(studentDailyAttendance.getAttendancestatus())) {
        				List<Parents> parentDetails = new studentDetailsDAO().getStudentsList("from Parents as parents where parents.Student.studentexternalid='"+studentDailyAttendance.getAttendeeid()+"'");
        				
        				//String todaysDate = new DateUtil().dateParserddMMYYYY(new Date());
        				String todaysDate = new DateUtil().dateParserddMMYYYY(dto.getDateofAttendance());
            			new SmsService().sendSMS(parentDetails.get(0).getContactnumber(),parentDetails.get(0).getStudent().getName()+":"+todaysDate,"absent");
						/*
						 * if(parentDetails.size()>0) {
						 * sbN.append(parentDetails.get(0).getContactnumber()); sbN.append(","); }
						 */
				  }
			}
        	
			/*
			 * if(sbN.length()>1) { numbers = sbN.toString(); numbers = numbers.substring(0,
			 * numbers.length()-1); String todaysDate = new
			 * DateUtil().dateParserddMMYYYY(new Date());
			 * logger.info("Absentees Numbers "+numbers+" Absentees Message "+absentMessage.
			 * replace("%todaysdate%", todaysDate)); new SmsService(request,
			 * response).sendSMS(numbers, absentMessage.replace("%todaysdate%",
			 * todaysDate)); }
			 */
        
		
	}

	public void markDailyAttendanceJob(){
		
			Date todaysDate = new Date();
			try {
				SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
				todaysDate = sdf.parse(sdf.format(todaysDate)) ;
			} catch (ParseException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			List<Student> studentList = new studentDetailsDAO().getListStudents("from Student where archive=0 and passedout=0 AND droppedout=0 and leftout=0");
			Currentacademicyear currentAcademicYear = new YearDAO().showYear(0);
			List<Attendancemaster> studentAttendanceMaster = new AttendanceDAO().getAttendanceMasterDetails("00011");
			String[] weeklyOffString = studentAttendanceMaster.get(0).getWeeklyoff().split(",");
			List<Integer> studentWeeklyOffList = new ArrayList<Integer>();
			boolean studentWeeklyOff = false;
			boolean studentHoliday = false;
			for (String weekOffS : weeklyOffString) {
				studentWeeklyOffList.add(Integer.parseInt(weekOffS));
			}
			List<Weeklyoff> studentWeekOff = new AttendanceDAO().readListOfWeeklyOff(studentWeeklyOffList, currentAcademicYear.getCurrentacademicyear());
			
			String today = new SimpleDateFormat("EEEE").format(todaysDate);
			for (Weeklyoff weeklyoff : studentWeekOff) {
				if(weeklyoff.getWeeklyoffday().equalsIgnoreCase(new SimpleDateFormat("EEEE").format(todaysDate))){
					studentWeeklyOff = true;
				}
			}
			if(!studentWeeklyOff){
			String[] holidayString = studentAttendanceMaster.get(0).getHolidayname().split(",");
			List<Integer> studentHolidayList = new ArrayList<Integer>();
			for (String singleHoliday : holidayString) {
				studentHolidayList.add(Integer.parseInt(singleHoliday));
			}
			List<Holidaysmaster> studentHolidays = new AttendanceDAO().readListOfholidays(studentHolidayList, currentAcademicYear.getCurrentacademicyear());
			for (Holidaysmaster holidaysmaster : studentHolidays) {
				Date fromDate = holidaysmaster.getFromdate();
				Date toDate = holidaysmaster.getTodate();
				if(fromDate.compareTo(todaysDate) * todaysDate.compareTo(toDate) >= 0){
					studentHoliday = true;
				}
				
			}
			}
			
			List<Studentdailyattendance> listStudentAttendance = new ArrayList<Studentdailyattendance>();
			
			for (Student studentAttendance : studentList) {
				
				if(studentWeeklyOff || studentHoliday){
						Studentdailyattendance studentDailyAttendance = new Studentdailyattendance();
						studentDailyAttendance.setAttendeeid(studentAttendance.getStudentexternalid());
						studentDailyAttendance.setDate(new Date());
						studentDailyAttendance.setAttendancestatus("H");
						studentDailyAttendance.setAcademicyear(currentAcademicYear.getCurrentacademicyear());
						listStudentAttendance.add(studentDailyAttendance);
				}
			}
			new AttendanceDAO().markDailyAttendanceJob(listStudentAttendance);
	}

	public ResultResponse exportMonthlyData(ExportMonthlyDataDto exportMonthlyDataDto, String branchId, String currentAcademicYear) {
		boolean result = false;

		if(currentAcademicYear!=null) {

		String queryMain = "From Student as student where";

		String addClass = exportMonthlyDataDto.getAddClass();
		String addSec = exportMonthlyDataDto.getAddSec();
		String conClassStudying = "";
		String conClassStudyingEquals = "";

		if (!addClass.equalsIgnoreCase("")) {

			conClassStudying = addClass + "--" + "%";

		}
		if (!addSec.equalsIgnoreCase("")) {
			conClassStudying = addClass;
			conClassStudying = conClassStudying + "--" + addSec + "%";
		}

		String classStudying = DataUtil.emptyString(conClassStudying);
		String querySub = "";

		if (!classStudying.equalsIgnoreCase("")) {
		    querySub = " (student.classstudying LIKE '" + classStudying
		            + "' OR student.classstudying = '" + conClassStudyingEquals + "')"
		            + " AND student.archive = 0 AND student.passedout = 0"
		            + " AND student.droppedout = 0 AND student.leftout = 0"
		            + " AND student.branchid = " + Integer.parseInt(branchId);
		} else {
		    querySub = querySub + " AND student.archive = 0 AND student.passedout = 0"
		            + " AND student.droppedout = 0 AND student.leftout = 0"
		            + " AND student.branchid = " + Integer.parseInt(branchId);
		}
		queryMain = queryMain + querySub;
		List<Student> searchStudentList = new studentDetailsDAO().getListStudents(queryMain);

		// Parse month and year to construct date range
		Date monthOf;
		if(exportMonthlyDataDto.getMonth() != null && exportMonthlyDataDto.getYear() != null
				&& !exportMonthlyDataDto.getMonth().trim().isEmpty() && !exportMonthlyDataDto.getYear().trim().isEmpty()) {
			try {
				int selectedMonth = Integer.parseInt(exportMonthlyDataDto.getMonth());
				int selectedYear = Integer.parseInt(exportMonthlyDataDto.getYear());
				Calendar cStart = Calendar.getInstance();
				cStart.set(Calendar.YEAR, selectedYear);
				cStart.set(Calendar.MONTH, selectedMonth - 1);  // Calendar.MONTH is 0-indexed
				cStart.set(Calendar.DAY_OF_MONTH, 1);
				monthOf = cStart.getTime();
			} catch (NumberFormatException ex) {
				// Fallback to old method if parsing fails
				logger.warn("Failed to parse month/year, falling back to monthOf: " + ex.getMessage());
				monthOf = DateUtil.dateParserddmmyyyy(exportMonthlyDataDto.getMonthOf());
			}
		} else {
			// Fallback to old method if month/year not provided
			monthOf = DateUtil.dateParserddmmyyyy(exportMonthlyDataDto.getMonthOf());
		}

		Calendar cStart = Calendar.getInstance();
		cStart.setTime(monthOf);
		cStart.set(Calendar.DAY_OF_MONTH, cStart.getActualMinimum(Calendar.DAY_OF_MONTH));
		monthOf = cStart.getTime();
		Timestamp TimestampFrom = new Timestamp(monthOf.getTime());

		cStart.set(Calendar.DAY_OF_MONTH, cStart.getActualMaximum(Calendar.DAY_OF_MONTH));
		Date lastDayOfMonth = cStart.getTime();
		Timestamp Timestampto = new Timestamp(lastDayOfMonth.getTime());

        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");

        String startDateAtt = sdf.format(TimestampFrom);
        String endDateAtt = sdf.format(Timestampto);
        
		Map<String,List<Studentdailyattendance>> studentsAttendance = new AttendanceDAO().readListOfStudentAttendanceExport(currentAcademicYear, startDateAtt, endDateAtt, searchStudentList, Integer.parseInt(branchId));
		
		// Fetch holidays and weekly offs for the selected month/branch/academic year.
		List<Holidaysmaster> holidaysForMonth = new AttendanceDAO().readListOfHolidaysForMonth(monthOf, lastDayOfMonth, currentAcademicYear, Integer.parseInt(branchId));
		List<Weeklyoff> weekOffsForAcademicYear = new AttendanceDAO().readListOfWeekOff(currentAcademicYear, Integer.parseInt(branchId));

		try {
			result = exportDataToExcel(studentsAttendance, monthOf, holidaysForMonth, weekOffsForAcademicYear);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		}
		return ResultResponse
				.builder()
				.success(result)
				.build();
	}
	
	
	public boolean exportDataToExcel(Map<String, List<Studentdailyattendance>> studentDailyAttendance,Date monthOf)
			throws Exception {

		boolean writeSucees = false;
		Calendar cStart = Calendar.getInstance();
		cStart.setTime(monthOf);
		int numberOfDays = cStart.getActualMaximum(Calendar.DAY_OF_MONTH);
		String monthName = new SimpleDateFormat("MMMM").format(monthOf);

		try {

			// Creating an excel file
			XSSFWorkbook workbook = new XSSFWorkbook();
			XSSFSheet sheet = workbook.createSheet(monthName);
			Map<String, Object[]> data = new HashMap<String, Object[]>();

			Row headerRow = sheet.createRow(0);
			headerRow.createCell(0).setCellValue("Student Name");
			sheet.autoSizeColumn(0);
			for(int j=1;j<=numberOfDays;j++){
				headerRow.createCell(j).setCellValue(j);
			}

			headerRow.createCell(numberOfDays+2).setCellValue("Total Days Present");
			sheet.autoSizeColumn(numberOfDays+2);
			headerRow.createCell(numberOfDays+3).setCellValue("Total Days Absent");
			sheet.autoSizeColumn(numberOfDays+3);
			int rownum = 1;

		for (Entry<String, List<Studentdailyattendance>> entry : studentDailyAttendance.entrySet())
		{
			Row row = sheet.createRow(rownum++);
			row.createCell(0).setCellValue(entry.getKey());
				int totalDaysPresent = 0;
				int totalDaysAbsent = 0;

				// Create a map to track attendance by day of month
				Map<Integer, String> attendanceByDay = new HashMap<Integer, String>();
				for (Studentdailyattendance studentdailyattendance : entry.getValue()) {
					if(studentdailyattendance.getDate() != null) {
						Calendar dateCal = Calendar.getInstance();
						dateCal.setTime(studentdailyattendance.getDate());
						int dayOfMonth = dateCal.get(Calendar.DAY_OF_MONTH);
						String status = studentdailyattendance.getAttendancestatus();
						attendanceByDay.put(dayOfMonth, status);

						// Count present and absent
						if("P".equalsIgnoreCase(status) || "H".equalsIgnoreCase(status)){
							totalDaysPresent++;
							//System.out.println("present "+entry.getKey());
						}
						if("A".equalsIgnoreCase(status)){
							totalDaysAbsent++;
							//System.out.println("absent "+entry.getKey());
						}
					}
				}

				// Fill cells for each day of the month
				for(int day = 1; day <= numberOfDays; day++) {
					String cellValue = attendanceByDay.containsKey(day) ? attendanceByDay.get(day) : "NA";
					row.createCell(day).setCellValue(cellValue);
					sheet.autoSizeColumn(day);
				}

			row.createCell(numberOfDays+2).setCellValue(totalDaysPresent);
			row.createCell(numberOfDays+3).setCellValue(totalDaysAbsent);
		}

				FileOutputStream out = new FileOutputStream(new File(System.getProperty("java.io.tmpdir")+"/studentsmonthlyattendance.xlsx"));
				workbook.write(out);
				out.close();
				writeSucees = true;

		} catch (Exception e) {
			e.printStackTrace();
		}
		return writeSucees;
		// getFile(name, path);
	}

	public boolean exportDataToExcel(Map<String, List<Studentdailyattendance>> studentDailyAttendance, Date monthOf, List<Holidaysmaster> holidaysForMonth, List<Weeklyoff> weeklyOffs)
			throws Exception {

		boolean writeSucees = false;
		Calendar cStart = Calendar.getInstance();
		cStart.setTime(monthOf);
		int numberOfDays = cStart.getActualMaximum(Calendar.DAY_OF_MONTH);
		String monthName = new SimpleDateFormat("MMMM").format(monthOf);
		Map<Integer, String> holidayDisplayByDay = resolveHolidayDisplayByDay(monthOf, numberOfDays, holidaysForMonth);
		Set<String> weeklyOffDayNames = resolveWeeklyOffDayNames(weeklyOffs);
		Set<Integer> nonWorkingDays = resolveStudentNonWorkingDays(monthOf, numberOfDays, holidayDisplayByDay, weeklyOffDayNames);
		int totalWorkingDaysForMonth = numberOfDays - nonWorkingDays.size();

		try {

			// Creating an excel file
			XSSFWorkbook workbook = new XSSFWorkbook();
			XSSFSheet sheet = workbook.createSheet(monthName);
			Map<String, Object[]> data = new HashMap<String, Object[]>();

			Row headerRow = sheet.createRow(0);
			headerRow.createCell(0).setCellValue("Student Name");
			sheet.autoSizeColumn(0);
			for(int j=1;j<=numberOfDays;j++){
				headerRow.createCell(j).setCellValue(j);
			}

			headerRow.createCell(numberOfDays+2).setCellValue("Total Working Days");
			sheet.autoSizeColumn(numberOfDays+2);
			headerRow.createCell(numberOfDays+3).setCellValue("Total Days Present");
			sheet.autoSizeColumn(numberOfDays+3);
			headerRow.createCell(numberOfDays+4).setCellValue("Total Days Absent");
			sheet.autoSizeColumn(numberOfDays+4);
			int rownum = 1;

		for (Entry<String, List<Studentdailyattendance>> entry : studentDailyAttendance.entrySet())
		{
			Row row = sheet.createRow(rownum++);
			row.createCell(0).setCellValue(entry.getKey());
				int totalDaysPresent = 0;
				int totalDaysAbsent = 0;

				// Create a map to track attendance by day of month
				Map<Integer, String> attendanceByDay = new HashMap<Integer, String>();
				for (Studentdailyattendance studentdailyattendance : entry.getValue()) {
					if(studentdailyattendance.getDate() != null) {
						Calendar dateCal = Calendar.getInstance();
						dateCal.setTime(studentdailyattendance.getDate());
						int dayOfMonth = dateCal.get(Calendar.DAY_OF_MONTH);
						String status = studentdailyattendance.getAttendancestatus();
						attendanceByDay.put(dayOfMonth, status);

					}
				}

				// Fill cells for each day of the month
				for(int day = 1; day <= numberOfDays; day++) {
					String cellValue = resolveStudentExportDayValue(monthOf, day, attendanceByDay, holidayDisplayByDay, weeklyOffDayNames);
					if("P".equalsIgnoreCase(cellValue) || "H".equalsIgnoreCase(cellValue)) {
						totalDaysPresent++;
					} else if("A".equalsIgnoreCase(cellValue)) {
						totalDaysAbsent++;
					}
					row.createCell(day).setCellValue(cellValue);
				}

			row.createCell(numberOfDays+2).setCellValue(totalWorkingDaysForMonth);
			row.createCell(numberOfDays+3).setCellValue(totalDaysPresent);
			row.createCell(numberOfDays+4).setCellValue(totalDaysAbsent);
		}

			sheet.autoSizeColumn(0);
			for(int j=1;j<=numberOfDays+4;j++){
				sheet.autoSizeColumn(j);
			}

				FileOutputStream out = new FileOutputStream(new File(System.getProperty("java.io.tmpdir")+"/studentsmonthlyattendance.xlsx"));
				workbook.write(out);
				out.close();
				writeSucees = true;

		} catch (Exception e) {
			e.printStackTrace();
		}
		return writeSucees;
	}

	/**
	 * Month label -> {total working days, present days}, for every month from startMonth to endMonth,
	 * using the same holiday, weekly off and present day rules as the monthly export.
	 */
	public Map<String, int[]> getMonthWiseAttendance(List<Studentdailyattendance> studentDailyAttendance, Date startMonth,
			Date endMonth, List<Holidaysmaster> holidays, List<Weeklyoff> weeklyOffs) {
		Map<String, int[]> monthWiseAttendance = new LinkedHashMap<String, int[]>();
		Set<String> weeklyOffDayNames = resolveWeeklyOffDayNames(weeklyOffs);
		SimpleDateFormat monthKey = new SimpleDateFormat("yyyyMM");

		Calendar month = Calendar.getInstance();
		month.setTime(stripTime(startMonth));
		month.set(Calendar.DAY_OF_MONTH, 1);

		while (!month.getTime().after(endMonth)) {
			Date monthOf = month.getTime();
			int numberOfDays = month.getActualMaximum(Calendar.DAY_OF_MONTH);
			Map<Integer, String> holidayDisplayByDay = resolveHolidayDisplayByDay(monthOf, numberOfDays, holidays);
			Set<Integer> nonWorkingDays = resolveStudentNonWorkingDays(monthOf, numberOfDays, holidayDisplayByDay, weeklyOffDayNames);

			Map<Integer, String> attendanceByDay = new HashMap<Integer, String>();
			for (Studentdailyattendance attendance : studentDailyAttendance) {
				if (attendance.getDate() != null && monthKey.format(attendance.getDate()).equals(monthKey.format(monthOf))) {
					Calendar date = Calendar.getInstance();
					date.setTime(attendance.getDate());
					attendanceByDay.put(date.get(Calendar.DAY_OF_MONTH), attendance.getAttendancestatus());
				}
			}

			int presentDays = 0;
			for (int day = 1; day <= numberOfDays; day++) {
				if (nonWorkingDays.contains(day)) {
					continue;
				}
				String value = resolveStudentExportDayValue(monthOf, day, attendanceByDay, holidayDisplayByDay, weeklyOffDayNames);
				if ("P".equalsIgnoreCase(value) || "H".equalsIgnoreCase(value)) {
					presentDays++;
				}
			}

			String label = new SimpleDateFormat("MMMM yyyy", Locale.ENGLISH).format(monthOf);
			monthWiseAttendance.put(label, new int[] { numberOfDays - nonWorkingDays.size(), presentDays });
			month.add(Calendar.MONTH, 1);
		}
		return monthWiseAttendance;
	}

	private String resolveStudentExportDayValue(Date monthOf, int dayOfMonth, Map<Integer, String> attendanceByDay,
			Map<Integer, String> holidayDisplayByDay, Set<String> weeklyOffDayNames) {
		if(holidayDisplayByDay.containsKey(dayOfMonth)) {
			return holidayDisplayByDay.get(dayOfMonth);
		}
		Calendar dayCalendar = Calendar.getInstance();
		dayCalendar.setTime(monthOf);
		dayCalendar.set(Calendar.DAY_OF_MONTH, dayOfMonth);
		String dayName = new SimpleDateFormat("EEEE").format(dayCalendar.getTime());
		if(weeklyOffDayNames.contains(dayName)) {
			return STUDENT_WEEK_OFF_DISPLAY_VALUE;
		}
		if(attendanceByDay.containsKey(dayOfMonth)) {
			return attendanceByDay.get(dayOfMonth);
		}
		return "NA";
	}

	private Map<Integer, String> resolveHolidayDisplayByDay(Date monthOf, int numberOfDays, List<Holidaysmaster> holidaysForMonth) {
		Map<Integer, String> holidayDisplayByDay = new HashMap<Integer, String>();
		if(holidaysForMonth == null || holidaysForMonth.isEmpty()) {
			return holidayDisplayByDay;
		}
		for (Holidaysmaster holiday : holidaysForMonth) {
			if(holiday == null || holiday.getFromdate() == null || holiday.getTodate() == null) {
				continue;
			}
			for (int day = 1; day <= numberOfDays; day++) {
				Calendar dayCalendar = Calendar.getInstance();
				dayCalendar.setTime(monthOf);
				dayCalendar.set(Calendar.DAY_OF_MONTH, day);
				if(isDateWithinRange(dayCalendar.getTime(), holiday.getFromdate(), holiday.getTodate())) {
					String holidayName = holiday.getHolidayname();
					if(holidayName != null && !holidayName.trim().isEmpty()) {
						holidayDisplayByDay.put(day, HOLIDAY_DISPLAY_VALUE+" - "+holidayName.trim());
					} else {
						holidayDisplayByDay.put(day, HOLIDAY_DISPLAY_VALUE);
					}
				}
			}
		}
		return holidayDisplayByDay;
	}

	private Set<String> resolveWeeklyOffDayNames(List<Weeklyoff> weeklyOffs) {
		Set<String> weeklyOffDayNames = new LinkedHashSet<String>();
		if(weeklyOffs == null || weeklyOffs.isEmpty()) {
			weeklyOffDayNames.add(SUNDAY_DAY_NAME);
			return weeklyOffDayNames;
		}
		for (Weeklyoff weeklyoff : weeklyOffs) {
			if(weeklyoff != null && weeklyoff.getWeeklyoffday() != null && !weeklyoff.getWeeklyoffday().trim().isEmpty()) {
				weeklyOffDayNames.add(weeklyoff.getWeeklyoffday().trim());
			}
		}
		if(weeklyOffDayNames.isEmpty()) {
			weeklyOffDayNames.add(SUNDAY_DAY_NAME);
		}
		return weeklyOffDayNames;
	}

	private Set<Integer> resolveStudentNonWorkingDays(Date monthOf, int numberOfDays, Map<Integer, String> holidayDisplayByDay, Set<String> weeklyOffDayNames) {
		Set<Integer> nonWorkingDays = new LinkedHashSet<Integer>();
		for (int day = 1; day <= numberOfDays; day++) {
			if(holidayDisplayByDay.containsKey(day)) {
				nonWorkingDays.add(day);
				continue;
			}
			Calendar dayCalendar = Calendar.getInstance();
			dayCalendar.setTime(monthOf);
			dayCalendar.set(Calendar.DAY_OF_MONTH, day);
			String dayName = new SimpleDateFormat("EEEE").format(dayCalendar.getTime());
			if(weeklyOffDayNames.contains(dayName)) {
				nonWorkingDays.add(day);
			}
		}
		return nonWorkingDays;
	}

	private boolean isDateWithinRange(Date targetDate, Date startDate, Date endDate) {
		Date target = stripTime(targetDate);
		Date start = stripTime(startDate);
		Date end = stripTime(endDate);
		return !target.before(start) && !target.after(end);
	}

	private Date stripTime(Date date) {
		Calendar calendar = Calendar.getInstance();
		calendar.setTime(date);
		calendar.set(Calendar.HOUR_OF_DAY, 0);
		calendar.set(Calendar.MINUTE, 0);
		calendar.set(Calendar.SECOND, 0);
		calendar.set(Calendar.MILLISECOND, 0);
		return calendar.getTime();
	}

	public ResultResponse downloadFile() {
		
		ResultResponse result = ResultResponse.builder().build();
		try {

			File downloadFile = new File(System.getProperty("java.io.tmpdir")+"/studentsmonthlyattendance.xlsx");
	        FileInputStream inStream = new FileInputStream(downloadFile);

	        // get MIME type of the file
			String mimeType = "application/vnd.ms-excel";

			// set content attributes for the response
			response.setContentType(mimeType);
			// response.setContentLength((int) bis.length());

			// set headers for the response
			String headerKey = "Content-Disposition";
			String headerValue = String.format("attachment; filename=\"%s\"",
					"studentsmonthlyattendance.xlsx");
			response.setHeader(headerKey, headerValue);

			// get output stream of the response
			OutputStream outStream = response.getOutputStream();

			byte[] buffer = new byte[BUFFER_SIZE];
			int bytesRead = -1;

			// write bytes read from the input stream into the output stream
			while ((bytesRead = inStream.read(buffer)) != -1) {
				outStream.write(buffer, 0, bytesRead);
			}

			inStream.close();
			outStream.close();
			result.setSuccess(true);
		} catch (Exception e) {
			log.error("" + e);
			result.setSuccess(false);
		}
		return result;
		}

	public ResultResponse viewAttendanceStaff(String branchId) {
		ResultResponse result = ResultResponse.builder().build();
		if(branchId!=null){
			List<Teacher> staffList = new EmployeeDAO().readListOfObjects(Integer.parseInt(branchId));
			result.setResultList(staffList);
				if(!staffList.isEmpty()){
					result.setSuccess(true);
					return result;
				}
		}

			return result;
	}

	public StaffAttendanceDetailsResponseDto searchStaffAttendanceDetails(StaffAttendanceDetailsDto attendanceDetailsDto, String branchId, String currentAcademicYear) {

		StaffAttendanceDetailsResponseDto result = StaffAttendanceDetailsResponseDto.builder().build();
		
		if(currentAcademicYear!=null){
		List<Teacher> searchStaffList = new EmployeeDAO().readListOfObjects(Integer.parseInt(branchId));
		
		List<Teacher> newStaffList = new ArrayList<Teacher>();
		List<Staffdailyattendance> newStaffDailyAttendance = new ArrayList<Staffdailyattendance>();
		
		Date searchdate = DateUtil.indiandateParser(attendanceDetailsDto.getSearchDate());
		Timestamp timestamp = new Timestamp(searchdate.getTime());
		for (Teacher teacher : searchStaffList) {

			List<Staffdailyattendance> staffAttendance = new AttendanceDAO().readListOfStaffAttendance(currentAcademicYear, timestamp,teacher.getTeacherexternalid(), Integer.parseInt(branchId));
			for (Staffdailyattendance staffDailyAttendance : staffAttendance) {
					newStaffList.add(teacher);
					newStaffDailyAttendance.add(staffDailyAttendance);
				
			}
		}

		result.setStaffListAttendance(newStaffList);
		result.setStaffDailyAttendanceDate(newStaffDailyAttendance);
		result.setSearchedDate(attendanceDetailsDto.getSearchDate());
		
			List<Teacher> staffDetailsList = new EmployeeDAO().readListOfObjects(Integer.parseInt(branchId));

			result.setStaffList(staffDetailsList);
			result.setSuccess(true);
		}
		
		return result;
	}

	public ResultResponse updateStaffAttendanceDetails(UpdateStaffAttendanceDetailsDto updateStaffAttendanceDetailsDto, String currentAcademicYear) {
		
		if(currentAcademicYear!=null){
			String[] attendanceIds = updateStaffAttendanceDetailsDto.getAttendanceIds();
			String[] studentAttendanceStatus = updateStaffAttendanceDetailsDto.getStudentAttendanceStatus();
			List<Integer> attendanceIdsList = new ArrayList<Integer>();
			List<String> staffAttendanceStatusList = new ArrayList<String>();
			for (String attid : attendanceIds) {
				String[] attidString = attid.split(",");
				if(attidString[0]!=null && attidString[1]!=null){
					attendanceIdsList.add(Integer.parseInt(attidString[0]));
					staffAttendanceStatusList.add(studentAttendanceStatus[Integer.parseInt(attidString[1])]);	
				}
				
			}
			return ResultResponse
					.builder()
					.success(new AttendanceDAO().updateStaffAttendanceDetails(attendanceIdsList,staffAttendanceStatusList))
					.build();
		}
		return ResultResponse
				.builder()
				.success(false)
				.build();
	}

	public ViewStaffAttendanceResponseDto viewStaffAttendanceDetailsMonthly(ViewStaffAttendanceDto attendanceDto, String branchId, String currentAcademicYear) {
		ViewStaffAttendanceResponseDto result = ViewStaffAttendanceResponseDto.builder().build();
		if(currentAcademicYear!=null){
			
			String staffExternalId = DataUtil.emptyString(attendanceDto.getStaffExternalId());
			Date fromDate = DateUtil.indiandateParser(attendanceDto.getFromDate());
			Date toDate = DateUtil.indiandateParser(attendanceDto.getToDate());
			Timestamp fromTimestamp = new Timestamp(fromDate.getTime());
			Timestamp toTimestamp = new Timestamp(toDate.getTime());
			
			List<Staffdailyattendance> staffDailyAttendance = new ArrayList<Staffdailyattendance>();
			staffDailyAttendance = new AttendanceDAO().getStaffDailyAttendance(staffExternalId, fromTimestamp, toTimestamp, currentAcademicYear, Integer.parseInt(branchId));

			result.setStaffDailyAttendance(staffDailyAttendance);
			result.setStaffName(attendanceDto.getNameOfStaff());

			Calendar start = Calendar.getInstance();
			start.setTime(fromDate);
			Calendar end = Calendar.getInstance();
			end.setTime(toDate);
			end.add(Calendar.DATE, 1);
			
			int absentDays = 0;
			int totalDays = 0;
			int totalPresent = 0;
			
			for (Staffdailyattendance dailyattendance : staffDailyAttendance) {
				
				totalDays++;
				if(("A").equalsIgnoreCase(dailyattendance.getAttendancestatus())){
					absentDays++;
				}
				
			}
			
			if(!staffDailyAttendance.isEmpty()){
				totalPresent = totalDays - absentDays;
			}

			result.setTotalPresent(totalPresent);
			result.setTotalAbsent(absentDays);
			result.setSuccess(true);
		}
		
		List<Teacher> staffList = new EmployeeDAO().readListOfObjects(Integer.parseInt(branchId));

		result.setStaffList(staffList);
		return result;
	}

	public ResultResponse markStaffAttendance(MarkStaffAttendanceDto markStaffAttendanceDto, String branchId, String currentAcademicYear) {
		ResultResponse result = null;
		if(currentAcademicYear!=null){
			String[] attendanceIds = markStaffAttendanceDto.getAttendanceIds();
			String[] staffAttendanceStatus = markStaffAttendanceDto.getStaffAttendanceStatus();
			String[] inTime = markStaffAttendanceDto.getInTime();
			String[] outTime = markStaffAttendanceDto.getOutTime();
			List<String> attendanceIdsList = new ArrayList<String>();
			List<String> staffAttendanceStatusList = new ArrayList<String>();
			List<String> inTimeList = new ArrayList<String>();
			List<String> outTimeList = new ArrayList<String>();
			for (String attid : attendanceIds) {
				String[] attidString = attid.split(",");
				if(attidString[0]!=null && attidString[1]!=null){
					attendanceIdsList.add(attidString[0]);
					staffAttendanceStatusList.add(staffAttendanceStatus[Integer.parseInt(attidString[1])]);	
					inTimeList.add(inTime[Integer.parseInt(attidString[1])]);
					outTimeList.add(outTime[Integer.parseInt(attidString[1])]);
				}
				
			}
			List<Staffdailyattendance> staffdailyattendanceList = new ArrayList<Staffdailyattendance>();
			for (int i=0; i<attendanceIdsList.size();i++) {
				Staffdailyattendance staffDailyAttendance = new Staffdailyattendance();
				staffDailyAttendance.setAttendeeid(attendanceIdsList.get(i));
				staffDailyAttendance.setAttendancestatus(staffAttendanceStatusList.get(i));
				staffDailyAttendance.setIntime(inTimeList.get(i));
				staffDailyAttendance.setOuttime(outTimeList.get(i));
				staffDailyAttendance.setDate(new Date());
				staffDailyAttendance.setAcademicyear(currentAcademicYear);
				staffDailyAttendance.setBranchid(Integer.parseInt(branchId));
				staffdailyattendanceList.add(staffDailyAttendance);
			}
			result = ResultResponse
					.builder()
					.success((new AttendanceDAO().checkStaffAttendance(staffdailyattendanceList)))
					.build();
		}
		return result;
	}

	public ResultResponse exportMonthlyDataStaff(MonthlyDataStaffDto monthlyDataStaffDto, String branchId, String currentAcademicYear) {
		boolean result = false;
		Map<String, Object> resultMap = new LinkedHashMap<String, Object>();
		if(currentAcademicYear!=null){
		Date monthOf;
		Calendar cStart = Calendar.getInstance();
		if(monthlyDataStaffDto.getMonth() != null && monthlyDataStaffDto.getYear() != null
				&& !monthlyDataStaffDto.getMonth().trim().isEmpty() && !monthlyDataStaffDto.getYear().trim().isEmpty()) {
			try {
				int selectedMonth = Integer.parseInt(monthlyDataStaffDto.getMonth());
				int selectedYear = Integer.parseInt(monthlyDataStaffDto.getYear());
				cStart.clear();
				cStart.set(Calendar.YEAR, selectedYear);
				cStart.set(Calendar.MONTH, selectedMonth - 1);
				cStart.set(Calendar.DAY_OF_MONTH, 1);
				monthOf = cStart.getTime();
			} catch (NumberFormatException ex) {
				monthOf = DateUtil.dateParserUpdateStd(monthlyDataStaffDto.getMonthOf());
				cStart.setTime(monthOf);
				cStart.set(Calendar.DAY_OF_MONTH, cStart.getActualMinimum(Calendar.DAY_OF_MONTH));
				monthOf = cStart.getTime();
			}
		} else {
			monthOf = DateUtil.dateParserUpdateStd(monthlyDataStaffDto.getMonthOf());
			cStart.setTime(monthOf);
			cStart.set(Calendar.DAY_OF_MONTH, cStart.getActualMinimum(Calendar.DAY_OF_MONTH));
			monthOf = cStart.getTime();
		}
		Timestamp TimestampFrom = new Timestamp(monthOf.getTime());
		
		cStart.setTime(monthOf);
		cStart.set(Calendar.DAY_OF_MONTH, cStart.getActualMaximum(Calendar.DAY_OF_MONTH));
		Date lastDayOfMonth = cStart.getTime();
		Timestamp Timestampto = new Timestamp(lastDayOfMonth.getTime());
		
		List<Teacher> staffList = new EmployeeDAO().readListOfObjects(Integer.parseInt(branchId));
		
		Map<String,List<Staffdailyattendance>> staffsAttendance = new AttendanceDAO().readListOfStaffAttendanceExport(currentAcademicYear, TimestampFrom, Timestampto,staffList, Integer.parseInt(branchId));
		
		try {
			ResultResponse exportResult = exportDataToExcelStaff(staffsAttendance, monthOf, staffList, Integer.parseInt(branchId), currentAcademicYear);
			if(exportResult != null) {
				result = exportResult.isSuccess();
				if(exportResult.getResultMap() != null) {
					resultMap = exportResult.getResultMap();
				}
			}
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		}
		return ResultResponse
				.builder()
				.success(result)
				.resultMap(resultMap)
				.build();
	}

	private ResultResponse exportDataToExcelStaff(Map<String, List<Staffdailyattendance>> staffsAttendance,Date monthOf, List<Teacher> staffList, int branchId, String currentAcademicYear) {

		boolean writeSucees = false;
		Calendar cStart = Calendar.getInstance();
		cStart.setTime(monthOf);
		int numberOfDays = cStart.getActualMaximum(Calendar.DAY_OF_MONTH);
		String monthName = new SimpleDateFormat("MMMM").format(monthOf);
		SimpleDateFormat reportDateFormat = new SimpleDateFormat("dd/MM/yyyy");
		Calendar monthStart = Calendar.getInstance();
		monthStart.setTime(monthOf);
		monthStart.set(Calendar.DAY_OF_MONTH, monthStart.getActualMinimum(Calendar.DAY_OF_MONTH));
		Calendar monthEnd = Calendar.getInstance();
		monthEnd.setTime(monthOf);
		monthEnd.set(Calendar.DAY_OF_MONTH, monthEnd.getActualMaximum(Calendar.DAY_OF_MONTH));
		Date monthStartDate = monthStart.getTime();
		Date monthEndDate = monthEnd.getTime();
		String schoolName = httpSession.getAttribute("branchname") != null ? httpSession.getAttribute("branchname").toString() : "";
		String schoolAddress = httpSession.getAttribute("branchaddress") != null ? httpSession.getAttribute("branchaddress").toString() : "";
		String dateRange = reportDateFormat.format(monthStartDate)+" - "+reportDateFormat.format(monthEndDate);
		List<Integer> dayHeaders = new ArrayList<Integer>();
		for (int day = 1; day <= numberOfDays; day++) {
			dayHeaders.add(day);
		}
		List<Map<String, Object>> previewRows = new ArrayList<Map<String, Object>>();

		try {

			// Creating an excel file
			XSSFWorkbook workbook = new XSSFWorkbook();
			XSSFSheet sheet = workbook.createSheet(monthName);
			Map<String, Teacher> staffByExternalId = new LinkedHashMap<String, Teacher>();
			Map<String, String> attendanceMasterIdToExternalId = new HashMap<String, String>();
			List<String> attendanceMasterIds = new ArrayList<String>();
			List<String> staffExternalIds = new ArrayList<String>();
			for (Teacher teacher : staffList) {
				staffByExternalId.put(teacher.getTeacherexternalid(), teacher);
				staffExternalIds.add(teacher.getTeacherexternalid());
				if(teacher.getTid() != null) {
					String attendanceMasterId = teacher.getTid().toString();
					attendanceMasterIds.add(attendanceMasterId);
					attendanceMasterIdToExternalId.put(attendanceMasterId, teacher.getTeacherexternalid());
				}
			}
			Map<String, Attendancemaster> attendanceMasterByStaff = new HashMap<String, Attendancemaster>();
			Map<Integer, Weeklyoff> weeklyOffById = new HashMap<Integer, Weeklyoff>();
			Map<Integer, Holidaysmaster> holidayById = new HashMap<Integer, Holidaysmaster>();
			Map<String, Set<Integer>> leaveDaysByStaff = new HashMap<String, Set<Integer>>();
			if(!staffExternalIds.isEmpty()) {
				List<Attendancemaster> attendanceMasterList = new ArrayList<Attendancemaster>();
				if(!attendanceMasterIds.isEmpty()) {
					attendanceMasterList = new AttendanceDAO().getAttendanceMasterDetails(attendanceMasterIds, branchId);
				}
				Set<Integer> weeklyOffIds = new LinkedHashSet<Integer>();
				for (Attendancemaster attendanceMaster : attendanceMasterList) {
					String mappedExternalId = attendanceMasterIdToExternalId.get(attendanceMaster.getAttendeeid());
					if(mappedExternalId != null) {
						attendanceMasterByStaff.put(mappedExternalId, attendanceMaster);
					} else {
						attendanceMasterByStaff.put(attendanceMaster.getAttendeeid(), attendanceMaster);
					}
					weeklyOffIds.addAll(parseIds(attendanceMaster.getWeeklyoff()));
				}
				if(!weeklyOffIds.isEmpty()) {
					for (Weeklyoff weeklyoff : new AttendanceDAO().readListOfWeeklyOff(new ArrayList<Integer>(weeklyOffIds), currentAcademicYear, branchId)) {
						weeklyOffById.put(weeklyoff.getWid(), weeklyoff);
					}
				}
				for (Holidaysmaster holiday : new AttendanceDAO().readListOfHolidaysForMonth(monthStartDate, monthEndDate, currentAcademicYear, branchId)) {
					if(holiday.getShid() != null) {
						holidayById.put(holiday.getShid(), holiday);
					}
				}
				List<Leaveapplication> leaveApplications = new HrDAO().leaveApprovals(currentAcademicYear, branchId);
				for (Leaveapplication leaveApplication : leaveApplications) {
					if(leaveApplication == null || leaveApplication.getTeacher() == null || leaveApplication.getTeacher().getTeacherexternalid() == null) {
						continue;
					}
					if(leaveApplication.getStatus() == null || !"approved".equalsIgnoreCase(leaveApplication.getStatus())) {
						continue;
					}
					String staffExternalId = leaveApplication.getTeacher().getTeacherexternalid();
					if(!staffByExternalId.containsKey(staffExternalId)) {
						continue;
					}
					Calendar leaveStart = Calendar.getInstance();
					leaveStart.setTime(leaveApplication.getFromdate());
					Calendar leaveEnd = Calendar.getInstance();
					leaveEnd.setTime(leaveApplication.getTodate());
					if(leaveEnd.getTime().before(monthStartDate) || leaveStart.getTime().after(monthEndDate)) {
						continue;
					}
					Set<Integer> leaveDays = leaveDaysByStaff.get(staffExternalId);
					if(leaveDays == null) {
						leaveDays = new LinkedHashSet<Integer>();
						leaveDaysByStaff.put(staffExternalId, leaveDays);
					}
					Calendar leaveCursor = Calendar.getInstance();
					leaveCursor.setTime(leaveStart.getTime().before(monthStart.getTime()) ? monthStart.getTime() : leaveStart.getTime());
					Calendar leaveLimit = Calendar.getInstance();
					leaveLimit.setTime(leaveEnd.getTime().after(monthEnd.getTime()) ? monthEnd.getTime() : leaveEnd.getTime());
					while(!leaveCursor.getTime().after(leaveLimit.getTime())) {
						leaveDays.add(leaveCursor.get(Calendar.DAY_OF_MONTH));
						leaveCursor.add(Calendar.DAY_OF_MONTH, 1);
					}
				}
			}

			Row headerRow = sheet.createRow(0);
			headerRow.createCell(0).setCellValue("Staff Name");
			sheet.autoSizeColumn(0);
			for(int j=1;j<=numberOfDays;j++){
				headerRow.createCell(j).setCellValue(j);
			}

			headerRow.createCell(numberOfDays+2).setCellValue("Total Working Days");
			sheet.autoSizeColumn(numberOfDays+2);
			headerRow.createCell(numberOfDays+3).setCellValue("Total Days Present");
			sheet.autoSizeColumn(numberOfDays+3);
			headerRow.createCell(numberOfDays+4).setCellValue("Total Days Leave");
			sheet.autoSizeColumn(numberOfDays+4);
			headerRow.createCell(numberOfDays+5).setCellValue("Total Days Absent");
			sheet.autoSizeColumn(numberOfDays+5);
			int rownum = 1;

			for (Teacher teacher : staffList) {
				String staffExternalId = teacher.getTeacherexternalid();
				Attendancemaster attendanceMaster = attendanceMasterByStaff.get(staffExternalId);
				Set<String> weeklyOffDayNames = resolveWeeklyOffDays(attendanceMaster, weeklyOffById);
				Set<Integer> holidayDays = resolveHolidayDays(attendanceMaster, holidayById, monthOf, numberOfDays);
				Set<Integer> approvedLeaveDays = leaveDaysByStaff.get(staffExternalId);
				if(approvedLeaveDays == null) {
					approvedLeaveDays = new LinkedHashSet<Integer>();
				}
				Map<Integer, Staffdailyattendance> attendanceByDay = new HashMap<Integer, Staffdailyattendance>();
				List<Staffdailyattendance> staffAttendanceRows = staffsAttendance.get(staffExternalId);
				if(staffAttendanceRows != null) {
					for (Staffdailyattendance staffdailyattendance : staffAttendanceRows) {
						if(staffdailyattendance.getDate() != null) {
							Calendar attendanceDate = Calendar.getInstance();
							attendanceDate.setTime(staffdailyattendance.getDate());
							attendanceByDay.put(attendanceDate.get(Calendar.DAY_OF_MONTH), staffdailyattendance);
						}
					}
				}
				Row row = sheet.createRow(rownum++);
				row.createCell(0).setCellValue(teacher.getTeachername());
				int totalWorkingDays = numberOfDays - holidayDays.size();
				int totalDaysPresent = 0;
				int totalDaysAbsent = 0;
				int totalLeaves = 0;
				List<String> statusDayValues = new ArrayList<String>();
				List<String> timeDayValues = new ArrayList<String>();
				for (int day = 1; day <= numberOfDays; day++) {
					Calendar dayCalendar = Calendar.getInstance();
					dayCalendar.setTime(monthOf);
					dayCalendar.set(Calendar.DAY_OF_MONTH, day);
					String dayName = new SimpleDateFormat("EEEE").format(dayCalendar.getTime());
					Staffdailyattendance attendance = attendanceByDay.get(day);
					String displayValue = resolveStaffExportDayValue(holidayDays, approvedLeaveDays, weeklyOffDayNames, dayName, attendance, day);
					row.createCell(day).setCellValue(displayValue);
					statusDayValues.add(displayValue);
					if("P".equalsIgnoreCase(displayValue) || "H".equalsIgnoreCase(displayValue) || HOLIDAY_DISPLAY_VALUE.equalsIgnoreCase(displayValue) || WEEK_OFF_DISPLAY_VALUE.equalsIgnoreCase(displayValue)) {
						totalDaysPresent++;
					}else if("L".equalsIgnoreCase(displayValue)) {
						totalLeaves++;
					}else if("A".equalsIgnoreCase(displayValue)) {
						totalDaysAbsent++;
					}
					sheet.autoSizeColumn(day);
				}
				row.createCell(numberOfDays+2).setCellValue(totalWorkingDays);
				row.createCell(numberOfDays+3).setCellValue(totalDaysPresent);
				row.createCell(numberOfDays+4).setCellValue(totalLeaves);
				row.createCell(numberOfDays+5).setCellValue(totalDaysAbsent);

				Map<String, Object> statusPreviewRow = new LinkedHashMap<String, Object>();
				statusPreviewRow.put("rowKind", "STATUS");
				statusPreviewRow.put("staffName", teacher.getTeachername());
				statusPreviewRow.put("dayValues", statusDayValues);
				statusPreviewRow.put("timeValues", timeDayValues);
				statusPreviewRow.put("totalWorkingDays", totalWorkingDays);
				statusPreviewRow.put("totalDaysPresent", totalDaysPresent);
				statusPreviewRow.put("totalDaysLeave", totalLeaves);
				statusPreviewRow.put("totalDaysAbsent", totalDaysAbsent);

				Row timeRow = sheet.createRow(rownum++);
				timeRow.createCell(0).setCellValue("");
				for (int day = 1; day <= numberOfDays; day++) {
					Staffdailyattendance attendance = attendanceByDay.get(day);
					String timeValue = "";
					if(attendance != null) {
						timeValue = attendance.getIntime()+"/"+attendance.getOuttime();
					}
					timeRow.createCell(day).setCellValue(timeValue);
					timeDayValues.add(timeValue);
					sheet.autoSizeColumn(day);
				}
				Map<String, Object> timePreviewRow = new LinkedHashMap<String, Object>();
				timePreviewRow.put("rowKind", "TIME");
				timePreviewRow.put("staffName", "");
				timePreviewRow.put("dayValues", timeDayValues);
				timePreviewRow.put("timeValues", timeDayValues);
				timePreviewRow.put("totalWorkingDays", "");
				timePreviewRow.put("totalDaysPresent", "");
				timePreviewRow.put("totalDaysLeave", "");
				timePreviewRow.put("totalDaysAbsent", "");
				statusPreviewRow.put("dayValues", new ArrayList<String>(statusDayValues));
				previewRows.add(statusPreviewRow);
				previewRows.add(timePreviewRow);
			}

				FileOutputStream out = new FileOutputStream(new File(System.getProperty("java.io.tmpdir")+"/staffsmonthlyattendance.xlsx"));
				workbook.write(out);
				out.close();
				writeSucees = true;

		} catch (Exception e) {
			e.printStackTrace();
		}
			Map<String, Object> reportData = new LinkedHashMap<String, Object>();
			reportData.put("previewRows", previewRows);
			reportData.put("dayHeaders", dayHeaders);
			reportData.put("schoolName", schoolName);
			reportData.put("schoolAddress", schoolAddress);
			reportData.put("branchId", Integer.toString(branchId));
			reportData.put("academicYear", currentAcademicYear);
			reportData.put("dateRange", dateRange);
			reportData.put("reportTitle", "Staff Attendance Report");
			return ResultResponse.builder().success(writeSucees).resultMap(reportData).build();
		// getFile(name, path);
	}

	public ResultResponse downloadFileStaff() {
		ResultResponse result = ResultResponse.builder().build();
		try {
			File downloadFile = new File(System.getProperty("java.io.tmpdir")+"/staffsmonthlyattendance.xlsx");
			FileInputStream inStream = new FileInputStream(downloadFile);

			String mimeType = "application/vnd.ms-excel";
			response.setContentType(mimeType);

			String headerKey = "Content-Disposition";
			String headerValue = String.format("attachment; filename=\"%s\"", "staffsmonthlyattendance.xlsx");
			response.setHeader(headerKey, headerValue);

			OutputStream outStream = response.getOutputStream();
			byte[] buffer = new byte[BUFFER_SIZE];
			int bytesRead = -1;
			while ((bytesRead = inStream.read(buffer)) != -1) {
				outStream.write(buffer, 0, bytesRead);
			}

			inStream.close();
			outStream.close();
			result.setSuccess(true);
		} catch (Exception e) {
			logger.error(e);
		}
		return result;
	}

public void markDailyAttendanceJobStaff() {
		
		Date todaysDate = new Date();
		try {
			SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
			todaysDate = sdf.parse(sdf.format(todaysDate)) ;
		} catch (ParseException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		List<Teacher> staffList = new EmployeeDAO().readListOfObjects();
		Currentacademicyear currentAcademicYear = new YearDAO().showYear(0);
		List<Staffdailyattendance> listStaffAttendance = new ArrayList<Staffdailyattendance>();
		
		for (Teacher teacher : staffList) {
			List<Attendancemaster> staffAttendanceMaster = new AttendanceDAO().getAttendanceMasterDetails(Integer.toString((teacher.getTid())));
			String[] weeklyOffString = staffAttendanceMaster.get(0).getWeeklyoff().split(",");
			List<Integer> staffWeeklyOffList = new ArrayList<Integer>();
			boolean staffWeeklyOff = false;
			boolean staffHoliday = false;
			for (String weekOffS : weeklyOffString) {
				staffWeeklyOffList.add(Integer.parseInt(weekOffS));
			}
			List<Weeklyoff> staffWeekOff = new AttendanceDAO().readListOfWeeklyOff(staffWeeklyOffList, currentAcademicYear.getCurrentacademicyear());
			String today = new SimpleDateFormat("EEEE").format(todaysDate);
			for (Weeklyoff weeklyoff : staffWeekOff) {
				if(weeklyoff.getWeeklyoffday().equalsIgnoreCase(new SimpleDateFormat("EEEE").format(todaysDate))){
					staffWeeklyOff = true;
				}
			}
			
			if(!staffWeeklyOff){
				String[] holidayString = staffAttendanceMaster.get(0).getHolidayname().split(",");
				List<Integer> staffHolidayList = new ArrayList<Integer>();
				for (String singleHoliday : holidayString) {
					staffHolidayList.add(Integer.parseInt(singleHoliday));
				}
				List<Holidaysmaster> staffHolidays = new AttendanceDAO().readListOfholidays(staffHolidayList, currentAcademicYear.getCurrentacademicyear());
				for (Holidaysmaster holidaysmaster : staffHolidays) {
					Date fromDate = holidaysmaster.getFromdate();
					Date toDate = holidaysmaster.getTodate();
					if(fromDate.compareTo(todaysDate) * todaysDate.compareTo(toDate) >= 0){
						staffHoliday = true;
					}
					
				}
				}
			
			if(staffWeeklyOff || staffHoliday){
				Staffdailyattendance staffDailyAttendance = new Staffdailyattendance();
				staffDailyAttendance.setAttendeeid(teacher.getTeacherexternalid());
				staffDailyAttendance.setDate(new Date());
				staffDailyAttendance.setAttendancestatus("H");
				staffDailyAttendance.setAcademicyear(currentAcademicYear.getCurrentacademicyear());
				listStaffAttendance.add(staffDailyAttendance);
		}
		
		}
		if(!listStaffAttendance.isEmpty()){
			new AttendanceDAO().markDailyAttendanceJobStaff(listStaffAttendance);
		}
		
}

	public ResultResponse attendanceSummaryReport(String branchId, String attendanceDate) {
		
		ResultResponse result = ResultResponse.builder().build();
		String date = DateUtil.dateFromatConversionSlash(attendanceDate);
		Map<String, String> resultMap = new LinkedHashMap<String, String>();
		int present = 0;
		int absent = 0;
		int totalNoofStudents = 0;
		
		List<Student> studentsList = new studentDetailsDAO().readListOfStudents(Integer.parseInt(branchId));
		totalNoofStudents = studentsList.size();
		List<Studentdailyattendance> listStudentAttendance = new AttendanceDAO().getStudentAttendance(date);
		for (Studentdailyattendance listStudent : listStudentAttendance) {
			String attendancestatus = listStudent.getAttendancestatus();
			if (attendancestatus.equals("P")) {
				present = present + 1;
			} else {
				absent = absent + 1;
			}
		}
		resultMap.put("present", Integer.toString(present));
		resultMap.put("absent", Integer.toString(absent));
		resultMap.put("totalnoofstudents", Integer.toString(totalNoofStudents));
		resultMap.put("attendancedate", attendanceDate);
		List<Classsec> classsecList = new StandardDetailsDAO().viewClasses(Integer.parseInt(branchId));
	    List<Classsec> secList = new ArrayList<Classsec>();
	    //Map<String,String> studentAttendanceMap = new HashMap<String, String>();
		
	    for(Classsec classdetail : classsecList) {
	    	String classDetails =classdetail.getClassdetails(); 
	    	String section = classdetail.getSection();
	    	if(classDetails.equalsIgnoreCase("") && !section.equalsIgnoreCase("")) {
	    		secList.add(classdetail);
	    	}
	    }
	    
	    int sizeOfArray;
	    if (secList.isEmpty()) {
	       sizeOfArray = classsecList.size();  
	    } else {
	       sizeOfArray = classsecList.size() * secList.size();
	    }
	    String[] classSecAttendance = new String[sizeOfArray];
	    int attendanceValue= 0 ;
	    	for (Classsec classsec : classsecList) {
	    		int presentClass = 0;
				int absentClass = 0;
				int totalNoofStudentsClass = 0;
				boolean classAttendancePushed = false;
				if(!classsec.getClassdetails().equalsIgnoreCase("")) {
					
				String classStudying = classsec.getClassdetails()+"--";
				
	    		for (Classsec section : secList) {
					List<Student> studentList = new studentDetailsDAO().getListStudents("From Student where classstudying = '"+classStudying+""+section.getSection()+"'");
					List<String> studentExternalIdList = new ArrayList<String>();
					for (Student students : studentList) {
						studentExternalIdList.add(students.getStudentexternalid());
					}
					List<Studentdailyattendance> listStudentClassAttendance = new AttendanceDAO().getStudentClassAttendance(date,studentExternalIdList);
					for (Studentdailyattendance listStudent : listStudentClassAttendance) {
						String attendancestatus = listStudent.getAttendancestatus();
						if (attendancestatus.equals("P")) {
							presentClass = presentClass + 1;
						} else {
							absentClass = absentClass + 1;
						}
					}
					totalNoofStudentsClass = studentList.size();
					if(presentClass!=0 || absentClass!=0) {
						//studentAttendanceMap.put(classStudying, attendanceStatus);
						classSecAttendance[attendanceValue] = ""+classsec.getClassdetails()+" "+section.getSection()+"/"+totalNoofStudentsClass+"/"+presentClass+"/"+absentClass+"";
						String printClass=classsec.getClassdetails();
						String printSection=section.getSection();
						System.out.println("class = "+printClass+" Section ="+printSection+" present Student = "+presentClass+"Absent = "+absentClass);
						attendanceValue++;
						presentClass=0;
						absentClass=0;
						classAttendancePushed= true;
					}
					
					
				}
	    		
	    		if(!classAttendancePushed) {
					List<Student> studentList = new studentDetailsDAO().getListStudents("From Student where classstudying like '"+classStudying+"%'");
					List<String> studentExternalIdList = new ArrayList<String>();
					for (Student students : studentList) {
						studentExternalIdList.add(students.getStudentexternalid());
					}
					List<Studentdailyattendance> listStudentClassAttendance = new AttendanceDAO().getStudentClassAttendance(date,studentExternalIdList);
					for (Studentdailyattendance listStudent : listStudentClassAttendance) {
						String attendancestatus = listStudent.getAttendancestatus();
						if (attendancestatus.equals("P")) {
							presentClass = presentClass + 1;
						} else {
							absentClass = absentClass + 1;
						}
					}
					totalNoofStudentsClass = studentList.size();
					  if(presentClass!=0 || absentClass!=0) { 
						  classSecAttendance[attendanceValue] = ""+classsec.getClassdetails()+"/"+totalNoofStudentsClass+"/"+presentClass+"/ "+absentClass+"";
					  	attendanceValue++;
					  	presentClass=0;
						absentClass=0;
					     		}
				
	    			}
	    	}
	}
	    	
	    	List<String> classSecAttendanceList = Arrays.asList(classSecAttendance);
	    	result.setResultMap(resultMap);
	    	result.setResultList(classSecAttendanceList);
			if(!classSecAttendanceList.isEmpty()){
				result.setSuccess(true);
				return result;
			}
			return result;
	}

	/**
	 * Helper method to parse comma-separated ID strings into integers
	 */
	private Set<Integer> parseIds(String idsString) {
		Set<Integer> idSet = new LinkedHashSet<Integer>();
		if(idsString != null && !idsString.isEmpty()) {
			String[] idArray = idsString.split(",");
			for (String id : idArray) {
				try {
					idSet.add(Integer.parseInt(id.trim()));
				} catch (NumberFormatException e) {
					logger.warn("Failed to parse ID: " + id, e);
				}
			}
		}
		return idSet;
	}

	/**
	 * Helper method to resolve weekly off days from attendance master
	 */
	private Set<String> resolveWeeklyOffDays(Attendancemaster attendanceMaster, Map<Integer, Weeklyoff> weeklyOffById) {
		Set<String> weeklyOffDays = new LinkedHashSet<String>();
		if(attendanceMaster == null || attendanceMaster.getWeeklyoff() == null || attendanceMaster.getWeeklyoff().isEmpty()) {
			return weeklyOffDays;
		}
		Set<Integer> weeklyOffIds = parseIds(attendanceMaster.getWeeklyoff());
		for (Integer weeklyOffId : weeklyOffIds) {
			Weeklyoff weeklyOff = weeklyOffById.get(weeklyOffId);
			if(weeklyOff != null && weeklyOff.getWeeklyoffday() != null) {
				weeklyOffDays.add(weeklyOff.getWeeklyoffday());
			}
		}
		return weeklyOffDays;
	}

	/**
	 * Helper method to resolve holiday days from attendance master
	 */
	private Set<Integer> resolveHolidayDays(Attendancemaster attendanceMaster, Map<Integer, Holidaysmaster> holidayById, Date monthOf, int numberOfDays) {
		Set<Integer> holidayDays = new LinkedHashSet<Integer>();
		if(attendanceMaster == null || attendanceMaster.getHolidayname() == null || attendanceMaster.getHolidayname().isEmpty()) {
			return holidayDays;
		}
		Set<Integer> holidayIds = parseIds(attendanceMaster.getHolidayname());
		Calendar monthStart = Calendar.getInstance();
		monthStart.setTime(monthOf);
		monthStart.set(Calendar.DAY_OF_MONTH, 1);
		
		for (Integer holidayId : holidayIds) {
			Holidaysmaster holiday = holidayById.get(holidayId);
			if(holiday != null && holiday.getFromdate() != null && holiday.getTodate() != null) {
				Date fromDate = holiday.getFromdate();
				Date toDate = holiday.getTodate();
				// Find all days in this month that fall within the holiday range
				Calendar dayCheck = Calendar.getInstance();
				dayCheck.setTime(monthStart.getTime());
				for (int day = 1; day <= numberOfDays; day++) {
					dayCheck.set(Calendar.DAY_OF_MONTH, day);
					Date dateToCheck = dayCheck.getTime();
					if(!dateToCheck.before(fromDate) && !dateToCheck.after(toDate)) {
						holidayDays.add(day);
					}
				}
			}
		}
		return holidayDays;
	}

	/**
	 * Helper method to resolve the display value for staff attendance on a given day
	 */
	private String resolveStaffExportDayValue(Set<Integer> holidayDays, Set<Integer> approvedLeaveDays, Set<String> weeklyOffDayNames, String dayName, Staffdailyattendance attendance, int dayOfMonth) {
		if(holidayDays.contains(dayOfMonth)) {
			return HOLIDAY_DISPLAY_VALUE;
		}
		if(weeklyOffDayNames.contains(dayName)) {
			return WEEK_OFF_DISPLAY_VALUE;
		}
		if(approvedLeaveDays.contains(dayOfMonth)) {
			return "L";
		}
		if(attendance == null) {
			return "NA";
		}
		String status = attendance.getAttendancestatus();
		if("P".equalsIgnoreCase(status)) {
			return "P";
		} else if("A".equalsIgnoreCase(status)) {
			return "A";
		} else if("H".equalsIgnoreCase(status)) {
			return "H";
		}
		return "NA";
	}

	public ResultResponse markStudentsAttendanceMonthly(StudentsAttendanceDto attendanceDto, Map<String, String[]> parameterMap, String branchId, String currentAcademicYear) {
		ResultResponse result = ResultResponse.builder().build();

		if(currentAcademicYear!=null && parameterMap!=null){
			
			List<Studentdailyattendance> studentDailyAttendanceList = new ArrayList<Studentdailyattendance>();
			String dateOfAttendance = DateUtil.dateParserddMMYYYY(attendanceDto.getDateofAttendance()) ;
			Date dateofAttendance = attendanceDto.getDateofAttendance();

			    for (String key : parameterMap.keySet()) {
			        if (key.startsWith("attendance[")) {
			            // Extract admission number and day
			            String admissionNumber = key.substring(key.indexOf("[") + 1, key.indexOf("]"));
			            String day = key.substring(key.lastIndexOf("[") + 1, key.lastIndexOf("]"));
			            String[] values = parameterMap.get(key);
			            String value = values != null && values.length > 0 ? values[0] : null;
			            
								    String formattedNumber = String.format("%02d", Integer.parseInt(day));
			            
			            // Ensure the formatted number has the correct length
			            if (formattedNumber.length() > 2) {
			                formattedNumber = formattedNumber.substring(formattedNumber.length() - 2);
			            }

			            String dateOfAttendanceNewDate = formattedNumber + dateOfAttendance.substring(2);
			            Studentdailyattendance studentDailyAttendance = new Studentdailyattendance();
			            studentDailyAttendance.setAttendeeid(admissionNumber);
			            studentDailyAttendance.setAttendancestatus(value);
			            studentDailyAttendance.setIntime("00:00");
			            studentDailyAttendance.setDate(DateUtil.simpleDateParser(dateOfAttendanceNewDate));
			            studentDailyAttendance.setAcademicyear(currentAcademicYear);
			            studentDailyAttendance.setBranchid(Integer.parseInt(branchId));
			            studentDailyAttendanceList.add(studentDailyAttendance);
			        }
			    }
					
			String res = new AttendanceDAO().checkAndMarkStudentMonthlyAttendance(studentDailyAttendanceList,dateofAttendance);
			result.setMessage(res);
			
				if(res!=null) {
					result.setSuccess(true);
				}
			}
		
		return result;
	}
}
