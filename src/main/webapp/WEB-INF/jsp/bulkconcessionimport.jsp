<%--
    Document   : bulk concession import
    Description: Import student fee concessions from an Excel file
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN"
    "http://www.w3.org/TR/html4/loose.dtd">

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<title>Bulk Concession Import</title>
<link rel="stylesheet" href="/nationaleducationsociety/css/datePicker/jquery-ui-1.8.18.custom.css">
<link rel="stylesheet" href="/nationaleducationsociety/css/datePicker/demos.css">
<style type="text/css">
.footerTD {
	border-radius: 6px;
	background-color: #4b6a84;
	text-align: left;
}

.alignRight {
	font-family: Tahoma;
	font-size: 11px;
	font-style: normal;
	text-transform: capitalize;
	color: #325F6D;
	text-align: right;
	vertical-align: middle;
	font-weight: bold;
}

.headerText {
	border-radius: 3px;
	font-family: Tahoma;
	font-size: 12px;
	background-color: #4b6a84;
	color: #FFFFFF;
	font-weight: normal;
	width: auto;
	height: 27px;
	vertical-align: text-top;
	text-align: center;
	background-image:
		url("/images/ui-bg_diagonals-small_50_466580_40x40.png");
}

.dataText {
	border-radius: 3px;
	font-family: Tahoma;
	color: #4b6a84;
	font-size: 13px;
	letter-spacing: normal;
	text-align: center;
	background-color: #E3EFFF;
}

.headerTD {
	border-radius: 6px;
	background-color: #4b6a84;
	background-image:
		url("/images/ui-bg_diagonals-small_50_466580_40x40.png");
	color: #FFFFFF;
	font-family: Tahoma;
	font-size: 13px;
	text-transform: uppercase;
	text-align: center;
	font-weight: bold;
	height: 22px;
}

.successText {
	color: #2e7d32;
	font-weight: bold;
}

.errorText {
	color: #c62828;
	font-weight: bold;
}
</style>

<script type="text/javascript" src="/nationaleducationsociety/js/datePicker/jquery-1.7.1.js"></script>
<script type="text/javascript" src="/nationaleducationsociety/js/datePicker/ui/jquery-ui-1.8.17.custom.js"></script>
<script type="text/javascript" language="javascript" src="/nationaleducationsociety/js/dataTable/jquery.dataTables.js"></script>
<script type="text/javascript" src="/nationaleducationsociety/js/datePicker/ui/jquery.ui.core.js"></script>
<script type="text/javascript" src="/nationaleducationsociety/js/datePicker/ui/jquery.ui.widget.js"></script>
<script type="text/javascript" src="/nationaleducationsociety/js/datePicker/ui/jquery.ui.button.js"></script>

<script type="text/javascript" charset="utf-8">
	$(document).ready(function() {
		$('#myTable').dataTable({
			"bPaginate" : false,
			"bLengthChange" : false,
			"bFilter" : true,
			"bSort" : true,
			"bInfo" : false,
			"bAutoWidth" : false
		});
	});

	$(function() {
		$("#downloadtemplate").button().click(function() {
			window.location.href = "/nationaleducationsociety/FeesProcess/downloadConcessionImportTemplate?academicyear="
					+ encodeURIComponent($('#academicyear').val());
			return false;
		});

		$("#downloaderrors").button().click(function() {
			window.location.href = "/nationaleducationsociety/FeesProcess/downloadConcessionImportErrors";
			return false;
		});

		$("#import").button().click(function() {
			var file = $('#fileToImport').val();
			if (file == "") {
				alert("Please select the Excel file to import");
				return false;
			}
			if (!/\.xlsx$/i.test(file)) {
				alert("Please upload an Excel (.xlsx) file");
				return false;
			}
			if (!confirm("Apply concessions from the selected file for academic year " + $('#academicyear').val() + "?")) {
				return false;
			}
			$("#import").button("disable");
			$("#importprogress").show();
			document.getElementById("form1").submit();
			return false;
		});
	});
</script>
</head>
<%
//allow access only if session exists
String user = null;
if(session.getAttribute("userAuth") == null){
	response.sendRedirect("/nationaleducationsociety/UserProcess/sessionTimeOut");
}else user = (String) session.getAttribute("userAuth");
%>
<body>
	<form id="form1" action="/nationaleducationsociety/FeesProcess/importBulkConcession" method="post" enctype="multipart/form-data">

		<table width="100%">
			<tr>
				<td class="headerTD">Bulk Concession Import</td>
			</tr>
		</table>

		<c:set var="selectedYear" value="${not empty concessionimportresult.academicYear ? concessionimportresult.academicYear : sessionScope.currentAcademicYear}" />

		<table width="100%" border="0">
			<tr><td><br /></td></tr>
			<tr>
				<td width="20%" class="alignRight">Academic Year &nbsp;</td>
				<td width="80%">
					<select name="academicyear" id="academicyear"
						style="width: 210px; border-radius: 4px; background: white; height: 28px;">
						<c:forEach var="year" items="${previousAcademicYears}">
							<option value="${year}" ${year == selectedYear ? 'selected' : ''}>${year}</option>
						</c:forEach>
					</select>
				</td>
			</tr>
			<tr><td><br /></td></tr>
			<tr>
				<td width="20%" class="alignRight">Excel File &nbsp;</td>
				<td width="80%">
					<input type="file" name="fileToImport" id="fileToImport" accept=".xlsx" />
				</td>
			</tr>
			<tr><td><br /></td></tr>
			<tr>
				<td></td>
				<td>
					<button id="import">Import Concessions</button>
					&nbsp;<button id="downloadtemplate">Download Template</button>
					<span id="importprogress" style="display: none; color: #325F6D; font-weight: bold;">&nbsp;Importing, please wait...</span>
				</td>
			</tr>
			<tr><td><br /></td></tr>
			<tr>
				<td></td>
				<td class="alignRight" style="text-align: left; font-weight: normal;">
					Columns: SID*, Student Name, Fee Category*, Fee Particular, Concession Type* (Fixed Amount / Percentage), Concession Value*, Remarks.
					<br />The template lists the students and fee categories of the selected academic year; select the SID and Fee Category from the dropdowns.
					<br />Fee Particular is the class shown against the fee category; it is required when the category is stamped more than once for a student.
					<br />Records which already have a concession are reported as duplicates; modify them from the student fee page.
				</td>
			</tr>
		</table>

		<c:if test="${not empty concessionimportresult}">
			<br />
			<table width="100%">
				<tr>
					<td class="headerTD">Import Summary - <c:out value="${concessionimportresult.academicYear}" /></td>
				</tr>
			</table>
			<table width="60%" border="0" align="center">
				<c:if test="${not empty concessionimportresult.message}">
					<tr><td class="dataText" colspan="2"><c:out value="${concessionimportresult.message}" /></td></tr>
				</c:if>
				<tr><td class="alignRight">Total Records in Excel &nbsp;</td><td class="dataText">${concessionimportresult.totalRecords}</td></tr>
				<tr><td class="alignRight">Successfully Imported &nbsp;</td><td class="dataText successText">${concessionimportresult.successCount}</td></tr>
				<tr><td class="alignRight">Failed Records &nbsp;</td><td class="dataText errorText">${concessionimportresult.failedCount}</td></tr>
				<tr><td class="alignRight">Duplicate Records &nbsp;</td><td class="dataText">${concessionimportresult.duplicateCount}</td></tr>
				<tr><td class="alignRight">Validation Errors &nbsp;</td><td class="dataText">${concessionimportresult.validationErrorCount}</td></tr>
				<tr><td class="alignRight">Empty Rows Ignored &nbsp;</td><td class="dataText">${concessionimportresult.emptyRowCount}</td></tr>
				<c:if test="${concessionimportresult.hasErrors}">
					<tr><td></td><td><button id="downloaderrors">Download Failed Records</button></td></tr>
				</c:if>
			</table>

			<c:if test="${not empty concessionimportresult.rows}">
				<br />
				<div style="overflow: scroll; height: 450px">
					<table width="100%" border="0" style="border-color: #4b6a84;" id="myTable">
						<thead>
							<tr>
								<th class="headerText">Excel Row</th>
								<th class="headerText">SID</th>
								<th class="headerText">Student Name</th>
								<th class="headerText">Fee Category</th>
								<th class="headerText">Fee Particular</th>
								<th class="headerText">Concession Type</th>
								<th class="headerText">Concession Value</th>
								<th class="headerText">Concession Amount</th>
								<th class="headerText">Status</th>
								<th class="headerText">Message</th>
							</tr>
						</thead>
						<tbody>
							<c:forEach items="${concessionimportresult.rows}" var="row">
								<tr>
									<td class="dataText">${row.rowNumber}</td>
									<td class="dataText"><c:out value="${row.sid}" /></td>
									<td class="dataText"><c:out value="${row.studentName}" /></td>
									<td class="dataText"><c:out value="${row.feeCategory}" /></td>
									<td class="dataText"><c:out value="${row.feeParticular}" /></td>
									<td class="dataText"><c:out value="${row.concessionType}" /></td>
									<td class="dataText"><c:out value="${row.concessionValue}" /></td>
									<td class="dataText"><c:out value="${row.concessionAmount}" /></td>
									<td class="dataText ${row.status == 'Success' ? 'successText' : 'errorText'}"><c:out value="${row.status}" /></td>
									<td class="dataText"><c:out value="${row.message}" /></td>
								</tr>
							</c:forEach>
						</tbody>
					</table>
				</div>
			</c:if>
		</c:if>
	</form>
</body>
</html>
