<%--
    Document   : View Attendance Parent
    Description: Parent portal - student attendance between dates.
                 GET  /AttendanceProcess/viewAttendanceParent?id={studentexternalid}  -> sets request attr "userid"
                 POST /AttendanceProcess/searchSingleStudentAttendanceDetailsMonthly    -> sets studentDailyAttendance,
                      studentname, admno, totalpresent, totalabsent, studentList
--%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/functions" prefix="fn"%>
<!DOCTYPE html>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1.0">
<title>Attendance</title>
<link rel="stylesheet" href="/nationaleducationsociety/css/bootstrap3.min.css">
<script src="/nationaleducationsociety/js/jquery.min.js"></script>
<script src="/nationaleducationsociety/js/bootstrap.min.js"></script>
<script src="/nationaleducationsociety/js/popper.min.js"></script>
<style>
  body {
    font-family: 'Roboto', sans-serif;
    font-size: 14px;
    background-color: #ffffff;
  }
  .container {
    margin: 0;
    padding: 1rem;
    width: 100%;
    max-width: 960px;
  }
  .company__info {
    background-color: #cb6be6;
    border-radius: 20px 20px 0 0;
    color: #fff;
    padding: 1em;
    text-align: center;
  }
  .company__info h2 {
    font-size: 2em;
    margin: 0;
  }
  .panel-body-custom {
    border: 1px solid #e3e3e3;
    border-top: 0;
    border-radius: 0 0 10px 10px;
    padding: 15px;
    margin-bottom: 15px;
    box-shadow: 0 4px 8px 0 rgba(0, 0, 0, 0.08);
  }
  .student-info {
    font-size: 14px;
    margin-bottom: 10px;
    word-wrap: break-word;
  }
  .student-info .info-label {
    color: #EB6000;
    font-weight: bold;
  }
  .student-info .info-value {
    color: #243664;
    font-weight: bold;
    text-transform: uppercase;
  }
  .form-group label {
    font-weight: bold;
    color: #325F6D;
  }
  .quick-range {
    margin-bottom: 10px;
  }
  .quick-range .btn {
    margin: 0 4px 6px 0;
  }
  .btn-primary {
    background-color: #cb6be6;
    border-color: #cb6be6;
  }
  .btn-primary:hover, .btn-primary:focus, .btn-primary:active {
    background-color: #b14fcd;
    border-color: #b14fcd;
  }
  .btn-search-wrap {
    padding-top: 25px;
  }
  .summary-card {
    border-radius: 12px;
    color: #fff;
    padding: 12px 8px;
    text-align: center;
    margin-bottom: 12px;
    box-shadow: 0 4px 8px 0 rgba(0, 0, 0, 0.15);
  }
  .summary-card .count {
    font-size: 24px;
    font-weight: bold;
    display: block;
    line-height: 1.2;
  }
  .summary-card .title {
    font-size: 12px;
    text-transform: uppercase;
    letter-spacing: 0.5px;
  }
  .card-total   { background-color: #243664; }
  .card-present { background-color: #01739d; }
  .card-absent  { background-color: #be2900; }
  .card-percent { background-color: #FF914D; }
  .table th, .table td {
    text-align: center;
    vertical-align: middle !important;
    word-wrap: break-word;
    font-size: 13px;
  }
  .table-hover tbody tr:hover {
    background-color: #f1f1f1;
  }
  .status-badge {
    display: inline-block;
    min-width: 80px;
    padding: 3px 10px;
    border-radius: 12px;
    color: #fff;
    font-weight: bold;
    font-size: 12px;
  }
  .status-P     { background-color: #01739d; }
  .status-A     { background-color: #be2900; }
  .status-H     { background-color: #7a7a7a; }
  .status-other { background-color: #FF914D; }
  .row-absent   { background-color: #fdecea !important; }
  .empty-msg {
    text-align: center;
    padding: 20px 10px;
    color: #666666;
  }
  .note-text {
    font-size: 12px;
    color: #666666;
    margin-bottom: 10px;
  }
  @media (max-width: 767px) {
    .container { padding: 0.5rem; }
    .company__info h2 { font-size: 1.5em; }
    .btn-search-wrap { padding-top: 0; }
    .btn-search-wrap .btn { width: 100%; }
    .summary-card .count { font-size: 20px; }
    .table th, .table td { font-size: 12px; padding: 6px 4px !important; }
    .status-badge { min-width: 0; padding: 3px 8px; }
  }
</style>
</head>
<%
//allow access only if session exists
String user = null;
if(session.getAttribute("userAuth") == null){
	response.sendRedirect("/nationaleducationsociety/UserProcess/sessionTimeOut");
}else user = (String) session.getAttribute("userAuth");
String userName = null;
String sessionID = null;
Cookie[] cookies = request.getCookies();
if(cookies !=null){
for(Cookie cookie : cookies){
	if(cookie.getName().equals("user")) userName = cookie.getValue();
	if(cookie.getName().equals("JSESSIONID")) sessionID = cookie.getValue();
}
}
%>
<body>
<%-- Resolve the student external id:
     GET flow sets request attribute "userid" (from ?id=), POST flow echoes the form field,
     fallback to the parent login username (which is the student external id). --%>
<c:choose>
	<c:when test="${not empty requestScope.userid}">
		<c:set var="studentExternalId" value="${requestScope.userid}" />
	</c:when>
	<c:when test="${not empty param.studentexternalid}">
		<c:set var="studentExternalId" value="${param.studentexternalid}" />
	</c:when>
	<c:otherwise>
		<c:set var="studentExternalId" value="${sessionScope.username}" />
	</c:otherwise>
</c:choose>

<%-- Student details: use echoed values, else look them up from studentList (set on search) --%>
<c:set var="displayStudentName" value="${studentname}" />
<c:set var="displayAdmNo" value="${admno}" />
<c:set var="displayClass" value="" />
<c:forEach items="${studentList}" var="stud">
	<c:if test="${stud.studentexternalid eq studentExternalId}">
		<c:if test="${empty displayStudentName}"><c:set var="displayStudentName" value="${stud.name}" /></c:if>
		<c:if test="${empty displayAdmNo}"><c:set var="displayAdmNo" value="${stud.admissionnumber}" /></c:if>
		<c:set var="displayClass" value="${stud.classstudying}" />
	</c:if>
</c:forEach>

<c:set var="searched" value="${requestScope.studentDailyAttendance ne null}" />
<c:set var="recordCount" value="${searched ? fn:length(studentDailyAttendance) : 0}" />
<c:set var="holidayCount" value="0" />
<c:forEach items="${studentDailyAttendance}" var="att">
	<c:if test="${fn:toUpperCase(att.attendancestatus) eq 'H'}">
		<c:set var="holidayCount" value="${holidayCount + 1}" />
	</c:if>
</c:forEach>

<form id="form1" method="post" action="/nationaleducationsociety/AttendanceProcess/searchSingleStudentAttendanceDetailsMonthly" onsubmit="return prepareSearch();">
<div class="container">
	<div class="company__info">
		<h2>Attendance</h2>
	</div>

	<div class="panel-body-custom">
		<c:if test="${not empty displayStudentName or not empty displayAdmNo}">
			<div class="row student-info">
				<c:if test="${not empty displayStudentName}">
					<div class="col-xs-12 col-sm-5"><span class="info-label">Student Name: </span><span class="info-value"><c:out value="${displayStudentName}" /></span></div>
				</c:if>
				<c:if test="${not empty displayAdmNo}">
					<div class="col-xs-12 col-sm-4"><span class="info-label">Admission No: </span><span class="info-value"><c:out value="${displayAdmNo}" /></span></div>
				</c:if>
				<c:if test="${not empty displayClass}">
					<div class="col-xs-12 col-sm-3"><span class="info-label">Class: </span><span class="info-value"><c:out value="${fn:replace(displayClass, '--', ' ')}" /></span></div>
				</c:if>
			</div>
		</c:if>

		<c:if test="${empty studentExternalId}">
			<div class="alert alert-danger">Student details could not be identified. Please log in again.</div>
		</c:if>

		<%-- Parameters expected by AttendanceActionAdapter.viewStudentAttendanceDetailsMonthly() --%>
		<input type="hidden" name="studentexternalid" id="studentexternalid" value="<c:out value='${studentExternalId}'/>" />
		<input type="hidden" name="fromdateofattendance" id="fromdateofattendance" value="<c:out value='${param.fromdateofattendance}'/>" />
		<input type="hidden" name="todateofattendance" id="todateofattendance" value="<c:out value='${param.todateofattendance}'/>" />
		<input type="hidden" name="studentname" id="studentname" value="<c:out value='${displayStudentName}'/>" />
		<input type="hidden" name="admno" id="admno" value="<c:out value='${displayAdmNo}'/>" />

		<div class="quick-range">
			<button type="button" class="btn btn-default btn-sm" onclick="setRange('thisMonth')">This Month</button>
			<button type="button" class="btn btn-default btn-sm" onclick="setRange('lastMonth')">Last Month</button>
			<button type="button" class="btn btn-default btn-sm" onclick="setRange('last7')">Last 7 Days</button>
			<button type="button" class="btn btn-default btn-sm" onclick="setRange('last30')">Last 30 Days</button>
		</div>

		<div class="row">
			<div class="col-xs-6 col-sm-5">
				<div class="form-group">
					<label for="fromDatePicker">From Date</label>
					<input type="date" class="form-control" id="fromDatePicker" />
				</div>
			</div>
			<div class="col-xs-6 col-sm-5">
				<div class="form-group">
					<label for="toDatePicker">To Date</label>
					<input type="date" class="form-control" id="toDatePicker" />
				</div>
			</div>
			<div class="col-xs-12 col-sm-2 btn-search-wrap">
				<button type="submit" id="searchAttendance" class="btn btn-primary" <c:if test="${empty studentExternalId}">disabled</c:if>>Search</button>
			</div>
		</div>
		<div id="dateError" class="alert alert-warning" style="display: none; margin-bottom: 0;"></div>
	</div>

	<c:choose>
		<c:when test="${not searched}">
			<div class="empty-msg">Select a date range and click <strong>Search</strong> to view attendance.</div>
		</c:when>
		<c:otherwise>
			<c:if test="${not empty param.fromdateofattendance}">
				<p class="note-text text-center">
					Showing attendance from <strong><c:out value="${param.fromdateofattendance}" /></strong>
					to <strong><c:out value="${param.todateofattendance}" /></strong>
				</p>
			</c:if>

			<div class="row">
				<div class="col-xs-6 col-sm-3">
					<div class="summary-card card-total"><span class="count">${recordCount}</span><span class="title">Days Recorded</span></div>
				</div>
				<div class="col-xs-6 col-sm-3">
					<div class="summary-card card-present"><span class="count"><c:out value="${totalpresent}" default="0" /></span><span class="title">Present</span></div>
				</div>
				<div class="col-xs-6 col-sm-3">
					<div class="summary-card card-absent"><span class="count"><c:out value="${totalabsent}" default="0" /></span><span class="title">Absent</span></div>
				</div>
				<div class="col-xs-6 col-sm-3">
					<div class="summary-card card-percent">
						<span class="count">
							<c:choose>
								<c:when test="${recordCount gt 0}"><fmt:formatNumber value="${(totalpresent * 100.0) / recordCount}" maxFractionDigits="1" />%</c:when>
								<c:otherwise>-</c:otherwise>
							</c:choose>
						</span>
						<span class="title">Attendance</span>
					</div>
				</div>
			</div>

			<c:if test="${holidayCount gt 0}">
				<p class="note-text">* Present count includes <c:out value="${holidayCount}" /> holiday / week-off day(s).</p>
			</c:if>

			<c:choose>
				<c:when test="${recordCount eq 0}">
					<div class="alert alert-info text-center">No attendance records found for the selected period.</div>
				</c:when>
				<c:otherwise>
					<table class="table table-striped table-bordered table-hover" id="attendanceTable">
						<thead>
							<tr>
								<th class="hidden-xs">#</th>
								<th>Date</th>
								<th>Day</th>
								<th>Status</th>
							</tr>
						</thead>
						<tbody>
							<c:forEach items="${studentDailyAttendance}" var="dailyattendance">
								<c:set var="statusCode" value="${fn:toUpperCase(fn:trim(dailyattendance.attendancestatus))}" />
								<tr class="attRow <c:if test="${statusCode eq 'A'}">row-absent</c:if>"
									data-sort="<c:if test="${dailyattendance.date ne null}"><fmt:formatDate value="${dailyattendance.date}" pattern="yyyyMMdd" /></c:if>">
									<td class="hidden-xs rowIndex"></td>
									<td>
										<c:choose>
											<c:when test="${dailyattendance.date ne null}"><fmt:formatDate value="${dailyattendance.date}" pattern="dd/MM/yyyy" /></c:when>
											<c:otherwise>-</c:otherwise>
										</c:choose>
									</td>
									<td>
										<c:if test="${dailyattendance.date ne null}"><fmt:formatDate value="${dailyattendance.date}" pattern="EEE" /></c:if>
									</td>
									<td>
										<c:choose>
											<c:when test="${statusCode eq 'P'}"><span class="status-badge status-P">Present</span></c:when>
											<c:when test="${statusCode eq 'A'}"><span class="status-badge status-A">Absent</span></c:when>
											<c:when test="${statusCode eq 'H'}"><span class="status-badge status-H">Holiday</span></c:when>
											<c:when test="${empty statusCode}"><span class="status-badge status-other">Not Marked</span></c:when>
											<c:otherwise><span class="status-badge status-other"><c:out value="${statusCode}" /></span></c:otherwise>
										</c:choose>
									</td>
								</tr>
							</c:forEach>
						</tbody>
					</table>
				</c:otherwise>
			</c:choose>
		</c:otherwise>
	</c:choose>
</div>
</form>

<script>
	function pad(n) {
		return (n < 10 ? '0' : '') + n;
	}
	// yyyy-MM-dd (input[type=date]) from a Date object
	function toIso(d) {
		return d.getFullYear() + '-' + pad(d.getMonth() + 1) + '-' + pad(d.getDate());
	}
	// dd/MM/yyyy (format expected by DateUtil.indiandateParser) -> yyyy-MM-dd
	function indianToIso(value) {
		if (!value) return '';
		var parts = value.split('/');
		if (parts.length !== 3) return '';
		return parts[2] + '-' + parts[1] + '-' + parts[0];
	}
	// yyyy-MM-dd -> dd/MM/yyyy
	function isoToIndian(value) {
		if (!value) return '';
		var parts = value.split('-');
		if (parts.length !== 3) return '';
		return parts[2] + '/' + parts[1] + '/' + parts[0];
	}

	function setRange(type) {
		var today = new Date();
		var from = new Date(today.getFullYear(), today.getMonth(), today.getDate());
		var to = new Date(today.getFullYear(), today.getMonth(), today.getDate());
		if (type === 'thisMonth') {
			from = new Date(today.getFullYear(), today.getMonth(), 1);
		} else if (type === 'lastMonth') {
			from = new Date(today.getFullYear(), today.getMonth() - 1, 1);
			to = new Date(today.getFullYear(), today.getMonth(), 0);
		} else if (type === 'last7') {
			from.setDate(from.getDate() - 6);
		} else if (type === 'last30') {
			from.setDate(from.getDate() - 29);
		}
		document.getElementById('fromDatePicker').value = toIso(from);
		document.getElementById('toDatePicker').value = toIso(to);
	}

	function showDateError(msg) {
		var box = document.getElementById('dateError');
		box.innerHTML = msg;
		box.style.display = msg ? 'block' : 'none';
	}

	function prepareSearch() {
		var studentId = document.getElementById('studentexternalid').value;
		var fromIso = document.getElementById('fromDatePicker').value;
		var toIso = document.getElementById('toDatePicker').value;
		var todayIso = (function() { var t = new Date(); return t.getFullYear() + '-' + pad(t.getMonth() + 1) + '-' + pad(t.getDate()); })();

		if (!studentId) {
			showDateError('Student details could not be identified. Please log in again.');
			return false;
		}
		if (!fromIso || !toIso) {
			showDateError('Please select both From Date and To Date.');
			return false;
		}
		if (fromIso > toIso) {
			showDateError('From Date must be earlier than or equal to To Date.');
			return false;
		}
		if (toIso > todayIso) {
			showDateError('To Date cannot be later than today.');
			return false;
		}
		showDateError('');
		document.getElementById('fromdateofattendance').value = isoToIndian(fromIso);
		document.getElementById('todateofattendance').value = isoToIndian(toIso);
		document.getElementById('searchAttendance').disabled = true;
		return true;
	}

	document.addEventListener('DOMContentLoaded', function() {
		var todayIso = toIso(new Date());
		document.getElementById('fromDatePicker').setAttribute('max', todayIso);
		document.getElementById('toDatePicker').setAttribute('max', todayIso);

		// Restore previously searched range, otherwise default to the current month
		var prevFrom = indianToIso(document.getElementById('fromdateofattendance').value);
		var prevTo = indianToIso(document.getElementById('todateofattendance').value);
		if (prevFrom && prevTo) {
			document.getElementById('fromDatePicker').value = prevFrom;
			document.getElementById('toDatePicker').value = prevTo;
		} else {
			setRange('thisMonth');
		}

		// Sort rows by date (query has no ORDER BY) and number them
		var tbody = document.querySelector('#attendanceTable tbody');
		if (tbody) {
			var rows = Array.prototype.slice.call(tbody.querySelectorAll('tr.attRow'));
			rows.sort(function(a, b) {
				var da = a.getAttribute('data-sort') || '';
				var db = b.getAttribute('data-sort') || '';
				return da < db ? -1 : (da > db ? 1 : 0);
			});
			rows.forEach(function(row, idx) {
				var cell = row.querySelector('.rowIndex');
				if (cell) cell.textContent = idx + 1;
				tbody.appendChild(row);
			});
		}
	});
</script>
</body>
</html>
