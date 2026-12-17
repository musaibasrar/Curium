package org.ideoholic.curium.model.attendance.action;

import org.ideoholic.curium.dto.ResultResponse;
import org.ideoholic.curium.model.attendance.dto.*;
import org.ideoholic.curium.model.attendance.service.AttendanceService;
import org.ideoholic.curium.util.DateUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;
import java.util.List;
import java.util.Map;

@Service
public class AttendanceActionAdapter {
    @Autowired
    private HttpServletRequest request;

    @Autowired
    private HttpServletResponse response;

    @Autowired
    private HttpSession httpSession;

    private String BRANCHID = "branchid";
    private String CURRENTACADEMICYEAR = "currentAcademicYear";
    
    @Autowired
    private AttendanceService attendanceService;

    public boolean markStaffAttendance() {
        AttendanceService attendanceService = new AttendanceService(request, response);

        MarkStaffAttendanceDto markStaffAttendanceDto = new MarkStaffAttendanceDto();
        markStaffAttendanceDto.setAttendanceIds(request.getParameterValues("externalIDs"));
        markStaffAttendanceDto.setStaffAttendanceStatus(request.getParameterValues("staffAttendanceStatus"));
        markStaffAttendanceDto.setInTime(request.getParameterValues("intime"));
        markStaffAttendanceDto.setOutTime(request.getParameterValues("outtime"));
        markStaffAttendanceDto.setBranchId(Integer.parseInt(httpSession.getAttribute(BRANCHID).toString()));
        markStaffAttendanceDto.setCurrentAcademicYear(httpSession.getAttribute(CURRENTACADEMICYEAR).toString());

        ResultResponse resultResponse = attendanceService.markStaffAttendance(markStaffAttendanceDto);

        return resultResponse.isSuccess();
    }

    public boolean updateStaffAttendanceDetails() {
        AttendanceService attendanceService = new AttendanceService(request, response);

        UpdateStaffAttendanceDetailsDto updateStaffAttendanceDetailsDto = new UpdateStaffAttendanceDetailsDto();
        updateStaffAttendanceDetailsDto.setAttendanceIds(request.getParameterValues("attandanceIDs"));
        updateStaffAttendanceDetailsDto.setStudentAttendanceStatus(request.getParameterValues("staffAttendanceStatus"));
        updateStaffAttendanceDetailsDto.setCurrentAcademicYear(httpSession.getAttribute(CURRENTACADEMICYEAR).toString());

        ResultResponse resultResponse = attendanceService.updateStaffAttendanceDetails(updateStaffAttendanceDetailsDto);

        return resultResponse.isSuccess();
    }

    public boolean exportMonthlyData() {
        AttendanceService attendanceService = new AttendanceService(request, response);

        ExportMonthlyDataDto exportMonthlyDataDto = new ExportMonthlyDataDto();
        exportMonthlyDataDto.setAddClass(request.getParameter("classsearch"));
        exportMonthlyDataDto.setAddSec(request.getParameter("secsearch"));
        exportMonthlyDataDto.setMonth(request.getParameter("month"));
        exportMonthlyDataDto.setYear(request.getParameter("year"));

        ResultResponse resultResponse = attendanceService.exportMonthlyData(exportMonthlyDataDto, httpSession.getAttribute(BRANCHID).toString(), httpSession.getAttribute(CURRENTACADEMICYEAR).toString());

        return resultResponse.isSuccess();
    }

    public boolean viewStaffAttendanceDetailsMonthly() {
        AttendanceService attendanceService = new AttendanceService(request, response);

        ViewStaffAttendanceDto attendanceDto = new ViewStaffAttendanceDto();
        attendanceDto.setStaffExternalId(request.getParameter("staffexternalid"));
        attendanceDto.setFromDate(request.getParameter("fromdateofattendance"));
        attendanceDto.setToDate(request.getParameter("todateofattendance"));
        attendanceDto.setNameOfStaff(request.getParameter("nameofstaff"));

        ViewStaffAttendanceResponseDto attendanceResponseDto = attendanceService.viewStaffAttendanceDetailsMonthly(attendanceDto, httpSession.getAttribute(BRANCHID).toString(), httpSession.getAttribute(CURRENTACADEMICYEAR).toString());
        request.setAttribute("staffDailyAttendance", attendanceResponseDto.getStaffDailyAttendance());
        request.setAttribute("staffname", attendanceResponseDto.getStaffName());
        request.setAttribute("totalpresent", attendanceResponseDto.getTotalPresent());
        request.setAttribute("totalabsent", attendanceResponseDto.getTotalAbsent());
        request.setAttribute("staffList", attendanceResponseDto.getStaffList());

        return attendanceResponseDto.isSuccess();
    }

    public boolean searchStaffAttendanceDetails() {
        AttendanceService attendanceService = new AttendanceService(request, response);

        StaffAttendanceDetailsDto staffAttendanceDetailsDto = new StaffAttendanceDetailsDto();
        staffAttendanceDetailsDto.setSearchDate(request.getParameter("dateofattendance"));

        StaffAttendanceDetailsResponseDto staffAttendanceDetailsResponseDto = attendanceService.searchStaffAttendanceDetails(staffAttendanceDetailsDto, httpSession.getAttribute(BRANCHID).toString(), httpSession.getAttribute(CURRENTACADEMICYEAR).toString());
        request.setAttribute("StaffListAttendance", staffAttendanceDetailsResponseDto.getStaffListAttendance());
        request.setAttribute("StaffDailyAttendanceDate", staffAttendanceDetailsResponseDto.getStaffDailyAttendanceDate());
        request.setAttribute("searchedDate", staffAttendanceDetailsResponseDto.getSearchedDate());
        request.setAttribute("staffList", staffAttendanceDetailsResponseDto.getStaffList());

        return staffAttendanceDetailsResponseDto.isSuccess();
    }

    public boolean viewStudentAttendanceDetailsMark() {
        AttendanceService attendanceService = new AttendanceService(request, response);

        StudentAttendanceDetailsMarkDto attendanceDetailsMarkDto = new StudentAttendanceDetailsMarkDto();
        attendanceDetailsMarkDto.setStudentName(request.getParameter("namesearch"));
        attendanceDetailsMarkDto.setAddClass(request.getParameter("classsearch"));
        attendanceDetailsMarkDto.setAddSec(request.getParameter("secsearch"));

        StudentAttendanceDetailsMarkResponseDto attendanceDetailsMarkResponseDto = attendanceService.viewStudentAttendanceDetailsMark(attendanceDetailsMarkDto,  httpSession.getAttribute(BRANCHID).toString(), httpSession.getAttribute(CURRENTACADEMICYEAR).toString());
        request.setAttribute("StudentListAttendance", attendanceDetailsMarkResponseDto.getStudentListAttendance());
        request.setAttribute("attendanceclass", attendanceDetailsMarkResponseDto.getAttendanceClass());
        request.setAttribute("attendanceclasssearch", attendanceDetailsMarkResponseDto.getAttendanceClassSearch());
        request.setAttribute("dateofattendanceselected", normalizeAttendanceMonthYear(request.getParameter("dateofattendance")));

        return attendanceDetailsMarkResponseDto.isSuccess();
    }

    public boolean viewStudentAttendanceDetailsMonthlyGraph() {
        AttendanceService attendanceService = new AttendanceService(request, response);

        StudentAttendanceGraphDto monthlyGraphDto = new StudentAttendanceGraphDto();
        monthlyGraphDto.setStudentExternalIdGraph(request.getParameter("studentexternalidgraph"));
        monthlyGraphDto.setFromDate((request.getParameter("frommonthlyattendance")));
        monthlyGraphDto.setToDate((request.getParameter("tomonthlyattendance")));
        monthlyGraphDto.setStudentNameGraph(request.getParameter("studentnamegraph"));
        monthlyGraphDto.setAdmNoGraph(request.getParameter("admnograph"));

        StudentAttendanceGraphResponseDto graphResponseDto = attendanceService.viewStudentAttendanceDetailsMonthlyGraph(monthlyGraphDto,  httpSession.getAttribute(BRANCHID).toString(), httpSession.getAttribute(CURRENTACADEMICYEAR).toString());
        request.setAttribute("xAxis", graphResponseDto.getXAxis());
        request.setAttribute("yAxis", graphResponseDto.getYAxis());
        request.setAttribute("studentnamegraph", graphResponseDto.getStudentNameGraph());
        request.setAttribute("admnograph", graphResponseDto.getAdmNoGraph());
        request.setAttribute("studentList", graphResponseDto.getStudentList());

        return graphResponseDto.isSuccess();
    }

    public boolean viewStudentAttendanceDetailsMonthly() {
        AttendanceService attendanceService = new AttendanceService(request, response);

        StudentAttendanceMonthlyDto attendanceMonthlyDto = new StudentAttendanceMonthlyDto();
        attendanceMonthlyDto.setStudentExternalId(request.getParameter("studentexternalid"));
        attendanceMonthlyDto.setFromDate(request.getParameter("fromdateofattendance"));
        attendanceMonthlyDto.setToDate(request.getParameter("todateofattendance"));
        attendanceMonthlyDto.setStudentName(request.getParameter("studentname"));
        attendanceMonthlyDto.setAdmNo(request.getParameter("admno"));

        StudentAttendanceMonthlyResponseDto attendanceMonthlyResponseDto = attendanceService.viewStudentAttendanceDetailsMonthly(attendanceMonthlyDto, httpSession.getAttribute(BRANCHID).toString(), httpSession.getAttribute(CURRENTACADEMICYEAR).toString());
        request.setAttribute("studentDailyAttendance", attendanceMonthlyResponseDto.getStudentDailyAttendance());
        request.setAttribute("studentname", attendanceMonthlyResponseDto.getStudentName());
        request.setAttribute("admno", attendanceMonthlyResponseDto.getAdmNo());
        request.setAttribute("totalpresent", attendanceMonthlyResponseDto.getTotalPresent());
        request.setAttribute("totalabsent", attendanceMonthlyResponseDto.getTotalAbsent());
        request.setAttribute("studentList", attendanceMonthlyResponseDto.getStudentList());

        return attendanceMonthlyResponseDto.isSuccess();
    }
    


    public boolean searchStudentAttendanceDetails() {
        AttendanceService attendanceService = new AttendanceService(request, response);

        StudentAttendanceDetailsDto attendanceDetailsDto = new StudentAttendanceDetailsDto();
        attendanceDetailsDto.setStudentName(request.getParameter("namesearch"));
        attendanceDetailsDto.setAddClass(request.getParameter("classsearch"));
        attendanceDetailsDto.setAddSec(request.getParameter("secsearch"));
        attendanceDetailsDto.setSearchDate(request.getParameter("dateofattendance"));

        StudentAttendanceDetailsResponseDto attendanceDetailsResponseDto = attendanceService.searchStudentAttendanceDetails(attendanceDetailsDto, httpSession.getAttribute(BRANCHID).toString(), httpSession.getAttribute(CURRENTACADEMICYEAR).toString());
        request.setAttribute("StudentListAttendance", attendanceDetailsResponseDto.getStudentListAttendance());
        request.setAttribute("StudentDailyAttendanceDate", attendanceDetailsResponseDto.getStudentDailyAttendanceDate());
        request.setAttribute("searchedDate", attendanceDetailsResponseDto.getSearchDate());
        request.setAttribute("searchList", attendanceDetailsResponseDto.getStudentList());

        return attendanceDetailsResponseDto.isSuccess();
    }

    public boolean updateStudentAttendanceDetails() {
        AttendanceService attendanceService = new AttendanceService(request, response);

        AttendanceDetailsDto attendanceDetailsDto = new AttendanceDetailsDto();
        attendanceDetailsDto.setAttendanceIds(request.getParameterValues("attandanceIDs"));
        attendanceDetailsDto.setStudentAttendanceStatus(request.getParameterValues("studentAttendanceStatus"));

        ResultResponse resultResponse = attendanceService.updateStudentAttendanceDetails(attendanceDetailsDto, httpSession.getAttribute(CURRENTACADEMICYEAR).toString());

        return resultResponse.isSuccess();
    }

    public boolean markStudentsAttendance(){
        AttendanceService attendanceService = new AttendanceService(request, response);

        StudentsAttendanceDto attendanceDto = new StudentsAttendanceDto();
        attendanceDto.setAttendanceIds(request.getParameterValues("externalIDs"));
        attendanceDto.setStudentAttendanceStatus(request.getParameterValues("studentAttendanceStatus"));
        attendanceDto.setDateofAttendance(DateUtil.simpleDateParser(request.getParameter("dateofattendance")));
        
        ResultResponse resultResponse = attendanceService.markStudentsAttendance(attendanceDto, httpSession.getAttribute(BRANCHID).toString(), httpSession.getAttribute(CURRENTACADEMICYEAR).toString());
        request.setAttribute("attendanceresult", resultResponse.getMessage());

        return resultResponse.isSuccess();
    }

    public boolean addStaffAttendanceMaster() {
        AttendanceService attendanceService = new AttendanceService(request, response);

        StaffAttendanceMasterDto attendanceDto = new StaffAttendanceMasterDto();
        attendanceDto.setStaffId(request.getParameterValues("employeeIDs"));
        attendanceDto.setWeeklyOff(request.getParameterValues("weekoffstaff"));
        attendanceDto.setHolidays(request.getParameterValues("holidaysstaff"));
        attendanceDto.setInTime(request.getParameter("intime"));
        attendanceDto.setOutTime(request.getParameter("outtime"));

        ResultResponse resultResponse = attendanceService.addStaffAttendanceMaster(attendanceDto, httpSession.getAttribute(BRANCHID).toString());

        return resultResponse.isSuccess();
    }

    public boolean uploadAttendanceFile() throws IOException {
        AttendanceService attendanceService = new AttendanceService(request, response);

        ResultResponse resultResponse = attendanceService.uploadAttendanceFile(httpSession.getAttribute(BRANCHID).toString(), httpSession.getAttribute(CURRENTACADEMICYEAR).toString());

        return resultResponse.isSuccess();
    }

    public boolean addStudentAttendanceMaster() {
        AttendanceService attendanceService = new AttendanceService();

        StudentAttendanceMasterDto attendanceDto = new StudentAttendanceMasterDto();
        attendanceDto.setWeeklyOff(request.getParameterValues("weekoff"));
        attendanceDto.setHolidays(request.getParameterValues("holidays"));
        attendanceDto.setInTime(request.getParameter("cutoff"));

        ResultResponse resultResponse = attendanceService.addStudentAttendanceMaster(attendanceDto, httpSession.getAttribute(BRANCHID).toString());

        return resultResponse.isSuccess();
    }

    public void viewAllHolidays() {
        AttendanceService attendanceService = new AttendanceService(request, response);

        ResultResponse resultResponse = attendanceService.viewAllHolidays( httpSession.getAttribute(BRANCHID).toString(),httpSession.getAttribute(CURRENTACADEMICYEAR).toString());
        if(resultResponse != null && resultResponse.getResultList() != null){
            request.setAttribute("holidaysList", resultResponse.getResultList());
        }
    }

    public void viewAllWeekOffs() {
        AttendanceService attendanceService = new AttendanceService(request, response);

        ResultResponse resultResponse = attendanceService.viewAllWeekOffs( httpSession.getAttribute(BRANCHID).toString(),httpSession.getAttribute(CURRENTACADEMICYEAR).toString());
        if(resultResponse != null && resultResponse.getResultList() != null){
            request.setAttribute("weekOffList", resultResponse.getResultList());
        }
    }

    public boolean deleteMultiple() {
        AttendanceService attendanceService = new AttendanceService(request, response);

        HolidayIdsDto holidayIdsDto = new HolidayIdsDto();
        holidayIdsDto.setIds(request.getParameterValues("holidayid"));

        ResultResponse resultResponse = attendanceService.deleteMultiple(holidayIdsDto);

        return resultResponse.isSuccess();
    }

    public boolean deleteWeekOffs() {
        AttendanceService attendanceService = new AttendanceService(request, response);

        HolidayIdsDto weekOffIdsDto = new HolidayIdsDto();
        weekOffIdsDto.setIds(request.getParameterValues("weekoffid"));

        ResultResponse resultResponse = attendanceService.deleteWeekOffs(weekOffIdsDto);

        return resultResponse.isSuccess();
    }

    public boolean addWeekOff() {
        AttendanceService attendanceService = new AttendanceService(request, response);

        WeekOffDto weekOffDto = new WeekOffDto();
        weekOffDto.setWeekOff(request.getParameterValues("weekoff"));

        ResultResponse resultResponse = attendanceService.addWeekOff(weekOffDto, httpSession.getAttribute(BRANCHID).toString(), httpSession.getAttribute(CURRENTACADEMICYEAR).toString());

        return resultResponse.isSuccess();
    }

    public boolean addHolidays() {
        AttendanceService attendanceService = new AttendanceService(request, response);

        HolidaysDto holidaysDto = new HolidaysDto();
        holidaysDto.setFromDate(request.getParameterValues("fromdate"));
        holidaysDto.setToDate(request.getParameterValues("todate"));
        holidaysDto.setHolidayName(request.getParameterValues("holidayname"));

        ResultResponse resultResponse = attendanceService.addHolidays(holidaysDto, httpSession.getAttribute(BRANCHID).toString(), httpSession.getAttribute(CURRENTACADEMICYEAR).toString());

        return resultResponse.isSuccess();
    }

    public boolean exportMonthlyDataStaff() {
        AttendanceService attendanceService = new AttendanceService(request, response);

        MonthlyDataStaffDto monthlyDataStaffDto = new MonthlyDataStaffDto();
        monthlyDataStaffDto.setMonth(request.getParameter("month"));
        monthlyDataStaffDto.setYear(request.getParameter("year"));
        monthlyDataStaffDto.setMonthOf(request.getParameter("monthof"));

        ResultResponse resultResponse = attendanceService.exportMonthlyDataStaff(monthlyDataStaffDto, httpSession.getAttribute(BRANCHID).toString(), httpSession.getAttribute(CURRENTACADEMICYEAR).toString());

    Map resultMap = resultResponse.getResultMap();
    request.setAttribute("branchid", httpSession.getAttribute(BRANCHID));
    request.setAttribute("branchname", httpSession.getAttribute("branchname"));
    request.setAttribute("branchaddress", httpSession.getAttribute("branchaddress"));
    request.setAttribute("currentAcademicYear", httpSession.getAttribute(CURRENTACADEMICYEAR));
    httpSession.setAttribute("staffMonthlyAttendancePreviewRows", null);
    httpSession.setAttribute("staffMonthlyAttendanceDayHeaders", null);
    httpSession.setAttribute("staffMonthlyAttendanceSchoolName", null);
    httpSession.setAttribute("staffMonthlyAttendanceSchoolAddress", null);
    httpSession.setAttribute("staffMonthlyAttendanceAcademicYear", null);
    httpSession.setAttribute("staffMonthlyAttendanceDateRange", null);
    httpSession.setAttribute("staffMonthlyAttendanceReportTitle", null);
    if(resultMap != null) {
      request.setAttribute("previewRows", resultMap.get("previewRows"));
      request.setAttribute("dayHeaders", resultMap.get("dayHeaders"));
      request.setAttribute("schoolName", resultMap.get("schoolName"));
      request.setAttribute("schoolAddress", resultMap.get("schoolAddress"));
      request.setAttribute("academicYear", resultMap.get("academicYear"));
      request.setAttribute("dateRange", resultMap.get("dateRange"));
      request.setAttribute("reportTitle", resultMap.get("reportTitle"));
      httpSession.setAttribute("staffMonthlyAttendancePreviewRows", resultMap.get("previewRows"));
      httpSession.setAttribute("staffMonthlyAttendanceDayHeaders", resultMap.get("dayHeaders"));
      httpSession.setAttribute("staffMonthlyAttendanceSchoolName", resultMap.get("schoolName"));
      httpSession.setAttribute("staffMonthlyAttendanceSchoolAddress", resultMap.get("schoolAddress"));
      httpSession.setAttribute("staffMonthlyAttendanceAcademicYear", resultMap.get("academicYear"));
      httpSession.setAttribute("staffMonthlyAttendanceDateRange", resultMap.get("dateRange"));
      httpSession.setAttribute("staffMonthlyAttendanceReportTitle", resultMap.get("reportTitle"));
    }

        return resultResponse.isSuccess();
    }

    public boolean viewAttendanceStaff() {
        AttendanceService attendanceService = new AttendanceService(request, response);

        ResultResponse resultResponse = attendanceService.viewAttendanceStaff(httpSession.getAttribute(BRANCHID).toString());
        request.setAttribute("staffList", resultResponse.getResultList());

        return resultResponse.isSuccess();
    }

    public boolean viewAttendance() {
        AttendanceService attendanceService = new AttendanceService(request, response);

        ResultResponse resultResponse = attendanceService.viewAttendance(httpSession.getAttribute(BRANCHID).toString());
        request.setAttribute("studentList", resultResponse.getResultList());

        return resultResponse.isSuccess();
    }

    public boolean downloadFileStaff() {
    	ResultResponse resultResponse = attendanceService.downloadFileStaff();

        return resultResponse.isSuccess();
    }

    public boolean downloadFile() {
        AttendanceService attendanceService = new AttendanceService(request, response);

        return attendanceService.downloadFile();
    }

	public boolean attendanceSummaryReport() {
        AttendanceService attendanceService = new AttendanceService(request, response);
        ResultResponse resultResponse = attendanceService.attendanceSummaryReport(httpSession.getAttribute(BRANCHID).toString(),request.getParameter("attendancedate").toString());
        Map<String, String> summaryMap = resultResponse.getResultMap();
        request.setAttribute("studentAttendanceMap", resultResponse.getResultList());
    	request.setAttribute("present", summaryMap.get(summaryMap.keySet().stream().filter(key -> key.equals("present")).findFirst().orElse("present")));
		request.setAttribute("absent", summaryMap.get(summaryMap.keySet().stream().filter(key -> key.equals("absent")).findFirst().orElse("absent")));
		request.setAttribute("totalnoofstudents", summaryMap.get(summaryMap.keySet().stream().filter(key -> key.equals("totalnoofstudents")).findFirst().orElse("totalnoofstudents")));
		request.setAttribute("attendancedate", summaryMap.get(summaryMap.keySet().stream().filter(key -> key.equals("attendancedate")).findFirst().orElse("attendancedate")));

        return resultResponse.isSuccess();
    }

    public void sendSMSAbsentees(List<Studentdailyattendance> studentDailyAttendanceList){

        StudentsAttendanceDto dto = new StudentsAttendanceDto();
        dto.setAttendanceClass(request.getParameter("attendanceclass"));

        attendanceService.sendSMSAbsentees(studentDailyAttendanceList, dto);
    }
    
	public void singleStudentReport() {

		request.setAttribute("userid",request.getParameter("id"));
		
	}

	public boolean searchStudentAttendanceDetailsMarkSelectedDate() {
    request.setAttribute("dateofattendanceselected", normalizeAttendanceMonthYear(request.getParameter("dateofattendancemark")));
        return true;
    }

	public boolean markStudentsAttendanceMonthly() {

        StudentsAttendanceDto attendanceDto = new StudentsAttendanceDto();
        String normalizedDate = normalizeAttendanceToFirstDate(request.getParameter("dateofattendance"));
        if (normalizedDate.isEmpty()) {
            request.setAttribute("attendanceresult", "error-Please select a valid month and year.");
            return true;
        }
        attendanceDto.setDateofAttendance(DateUtil.simpleDateParser(normalizedDate));
        Map<String, String[]> parameterMap = request.getParameterMap();
        
        ResultResponse resultResponse = attendanceService.markStudentsAttendanceMonthly(attendanceDto, parameterMap, httpSession.getAttribute(BRANCHID).toString(), httpSession.getAttribute(CURRENTACADEMICYEAR).toString());
        request.setAttribute("attendanceresult", resultResponse.getMessage());

        return resultResponse.isSuccess();
    }

  private String normalizeAttendanceMonthYear(String attendanceInput) {
    if (attendanceInput == null) {
      return "";
    }

    String trimmedInput = attendanceInput.trim();
    if (trimmedInput.isEmpty()) {
      return "";
    }

    String[] dateParts = trimmedInput.split("/");
    try {
      if (dateParts.length == 2) {
        int month = Integer.parseInt(dateParts[0]);
        int year = Integer.parseInt(dateParts[1]);
        if (month >= 1 && month <= 12) {
          return String.format("%02d/%04d", month, year);
        }
      }
      if (dateParts.length == 3) {
        int month = Integer.parseInt(dateParts[1]);
        int year = Integer.parseInt(dateParts[2]);
        if (month >= 1 && month <= 12) {
          return String.format("%02d/%04d", month, year);
        }
      }
    } catch (NumberFormatException ex) {
      return "";
    }

    return "";
  }

  private String normalizeAttendanceToFirstDate(String attendanceInput) {
    String monthYear = normalizeAttendanceMonthYear(attendanceInput);
    if (monthYear.isEmpty()) {
      return "";
    }
    return "01/" + monthYear;
  }
}
