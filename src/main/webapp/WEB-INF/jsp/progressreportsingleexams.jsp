<%--
    Document   : progress report
    Created on : SEP 23, 2018, 5:52:28 PM
    Author     : Musaib
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions"  %>
<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN"
    "http://www.w3.org/TR/html4/loose.dtd">

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<title>Progress Card</title>
<link rel="stylesheet" href="/littleflower/css/datePicker/jquery-ui-1.8.18.custom.css">
<link rel="stylesheet" href="/littleflower/css/datePicker/demos.css">
<style type="text/css">
<!--
.divCSS {
	overflow: scroll;
	height: 100%;
	width: 100%;
}

.fiedlSet {
	border-top-width: 1px;
	border-right-width: 1px;
	border-bottom-width: 1px;
	border-left-width: 1px;
	border-top-style: solid;
	border-right-style: solid;
	border-bottom-style: solid;
	border-left-style: solid;
	border-width: 1;
	width: 100%;
	color: #000000;
	font-size: 16px;
	font-weight: bold;
	font-variant: normal;
	font-stretch: wider;
	background-color: #e2ebf3;
	border-top-color: #5d7e9b;
	border-right-color: #5d7e9b;
	border-bottom-color: #5d7e9b;
	border-left-color: #5d7e9b;
}

.legendCSS {
	color: #666666;
}

.tableCSS {
	width: 100%;
	height: 100%;
	position: absolute;
	left: 0px;
	top: 0px;
}

.textAreaCSS {
	height: auto;
	width: auto;
}

.textField {
	border-top-style: solid;
	border-right-style: solid;
	border-bottom-style: solid;
	border-left-style: solid;
	border-top-color: #5d7e9b;
	border-right-color: #5d7e9b;
	border-bottom-color: #5d7e9b;
	border-left-color: #5d7e9b;
	border-top-width: 1px;
	border-right-width: 1px;
	border-bottom-width: 1px;
	border-left-width: 1px;
	width: auto;
	height: auto;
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

.alignRightFields {
	font-family: Tahoma;
	font-size: 11px;
	font-style: normal;
	text-transform: capitalize;
	color: #325F6D;
	text-align: left;
	vertical-align: middle;
	font-weight: bold;
}

.alignSearch {
	font-family: Tahoma;
	font-size: 11px;
	font-style: normal;
	text-transform: capitalize;
	color: #325F6D;
	text-align: left;
	vertical-align: middle;
	font-weight: bold;
}

.alignRightMultiple {
	font-family: Tahoma;
	font-size: 11px;
	font-weight: bolder;
	text-align: right;
	vertical-align: middle;
	font-style: normal;
	color: #325F6D;
}

.footerTD {
	border-radius: 6px;
	background-color: #4b6a84;
	text-align: left;
}

.alignCentreMultiple {
	font-family: Arial, Helvetica, sans-serif;
	font-size: 12px;
	font-weight: bolder;
	text-align: center;
	vertical-align: middle;
	font-style: normal;
	color: #000000;
}

.autoAdjust {
	height: auto;
	width: auto;
}

.radioSpanCSS {
	font-size: 12px;
	font-family: Arial, Helvetica, sans-serif;
	text-align: left;
	vertical-align: middle;
}

.radioCSS {
	background-position: left center;
}

.spanText {
	font-family: Arial, Helvetica, sans-serif;
	font-size: 12px;
	font-weight: bold;
	color: #000000;
}

.emptyFieldSet {
	border-top-color: #FA7676;
	border-right-color: #FA7676;
	border-bottom-color: #FA7676;
	border-left-color: #FA7676;
	border-top-style: solid;
	border-right-style: solid;
	border-bottom-style: solid;
	border-left-style: solid;
	border-top-width: thin;
	border-right-width: thin;
	border-bottom-width: thin;
	border-left-width: thin;
	background-image: url(images/close.JPG);
	background-repeat: repeat-y;
	background-attachment: scroll;
	background-position: right;
	width: auto;
	height: auto;
	display: inline;
}

.style1 {
	font-family: Tahoma;
	font-size: 14px;
}

.style2 {
	color: #666666;
	font-family: Tahoma;
	font-size: 14px;
}

.style4 {
	font-size: 12px;
	font-family: Tahoma;
	text-align: left;
	vertical-align: middle;
	color: #325f6d;
}

<!--
.header {
	font-family: Arial, Helvetica, sans-serif;
	font-size: 12px;
	background-color: #4b6a84;
}

.table {
	background-color: #3399CC;
	text-align: center;
	width: auto;
}

.headerText {
	border-radius: 3px;
	width: 10px;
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

.dataTextInActive {
	border-radius: 3px;
	font-family: Tahoma;
	color: #4b6a84;
	font-size: 12px;
	font-weight: bold;
	letter-spacing: normal;
	text-align: center;
	background-color: #E3EFFF;
	text-decoration: none;
}

.dataTextActive {
	border-radius: 3px;
	font-family: Tahoma;
	color: #4b6a84;
	font-size: 12px;
	font-weight: bold;
	letter-spacing: normal;
	text-align: center;
	background-color: #E3EFFF;
	text-decoration: underline;
	cursor: pointer;
}

.dataTextHidden {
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
</style>
<style>
#button {
	
}
</style>
<link rel="stylesheet" href="/littleflower/css/validation/jquery.ketchup.css">
<script type="text/javascript" src="/littleflower/js/datePicker/jquery-1.7.1.js"></script>
<script type="text/javascript"
	src="/littleflower/js/datePicker/ui/jquery-ui-1.8.17.custom.js"></script>
<script type="text/javascript" language="javascript"
	src="/littleflower/js/dataTable/jquery.dataTables.js"></script>
<script type="text/javascript" src="/littleflower/js/datePicker/ui/jquery.ui.core.js"></script>
<script type="text/javascript"
	src="/littleflower/js/datePicker/ui/jquery.ui.widget.js"></script>
<script type="text/javascript"
	src="/littleflower/js/datePicker/ui/jquery.ui.datepicker.js"></script>
<script type="text/javascript" src="/littleflower/js/datePicker/ui/jquery.ui.tabs.js"></script>
<script type="text/javascript" src="/littleflower/js/datePicker/ui/sliderAccess.js"></script>

<script type="text/javascript"
	src="/littleflower/js/validation/jquery.ketchup.all.min.js"></script>
<script type="text/javascript"
	src="/littleflower/js/datePicker/ui/jquery.ui.button.js"></script>
<script type="text/javascript"
	src="/littleflower/js/datePicker/ui/jquery.ui.accordion.js"></script>
<script type="text/javascript"
	src="/littleflower/js/datePicker/ui/jquery.effects.core.js"></script>
<script type="text/javascript"
	src="/littleflower/js/datePicker/ui/jquery.ui.accordion.js"></script>
<script type="text/javascript"
	src="/littleflower/js/datePicker/ui/jquery.effects.slide.js"></script>
<script type="text/javascript"
	src="/littleflower/js/datePicker/ui/jquery.effects.bounce.js"></script>
<script type="text/javascript"
	src="/littleflower/js/datePicker/ui/jquery.effects.clip.js"></script>
<script type="text/javascript"
	src="/littleflower/js/datePicker/ui/jquery.effects.transfer.js"></script>
<script type="text/javascript"
	src="/littleflower/js/datePicker/ui/jquery.effects.blind.js"></script>
<script type="text/javascript"
	src="/littleflower/js/datePicker/ui/ScrollableGridPlugin.js"></script>
<script type="text/javascript" charset="utf-8">
	$(document).ready(function() {
		$('#myTable').dataTable({
			"sScrollY" : "380px",
			"bPaginate" : false,
			"bLengthChange" : false,
			"bFilter" : true,
			"bSort" : true,
			"bInfo" : false,
			"bAutoWidth" : false
		});
	});
</script>
<script type="text/javascript">
	function select(id, name) {
		var clipEffect = 'blind';
		var options = {};

		$("#effect").show();
		

	}
	
</script>

<script type="text/javascript" src="/littleflower/js/datetimepicker_css.js"></script>
<script type="text/javascript">
	function searchForReports() {
		
		
		var form1 = document.getElementById("form1");
		form1.action = "/littleflower/MarksDetailsProcess/searchForReportSingleExams";
		form1.method = "POST";
		form1.submit();

	}
	
	function generateReportVertical() {
		
		
		var form1 = document.getElementById("form1");
		form1.action = "/littleflower/MarksDetailsProcess/generateReportSingleExamsVertical";
		form1.method = "POST";
		form1.submit();

	}

	function handleSemesterSelection(selectedId, otherId) {
		var selected = document.getElementById(selectedId);
		var other = document.getElementById(otherId);
		if (selected && selected.checked && other) {
			other.checked = false;
		}
		if (selected && selected.checked) {
			applySemesterExamSelection(selected.value);
		}
	}

	function applySemesterExamSelection(semesterValue) {
		var examCheckboxes = document.querySelectorAll('input[name="examslist"].examSelectionCheckbox');
		if (!examCheckboxes || examCheckboxes.length === 0) {
			return;
		}

		for (var i = 0; i < examCheckboxes.length; i++) {
			examCheckboxes[i].checked = false;
		}

		if (semesterValue === 'semester1') {
			for (var j = 0; j < examCheckboxes.length && j < 3; j++) {
				examCheckboxes[j].checked = true;
			}
		} else if (semesterValue === 'semester2') {
			var startIndex = examCheckboxes.length - 3;
			if (startIndex < 0) {
				startIndex = 0;
			}
			for (var k = startIndex; k < examCheckboxes.length; k++) {
				examCheckboxes[k].checked = true;
			}
		}
	}

	$(function() {

		$("#search").button().click(function() {
			searchForReports();
		});
		

	});

	$(function() {

		$("#tabs").tabs();

	});
	
	$(function() {
		$("#generatereport").button({
			icons : {
				primary : "ui-icon-trash"
			}
		});
		
		$("#generatereportvertical").button({
            icons:{
                primary: "ui-icon-trash"
            }
        }).click(function(){
        	generateReportVertical();	
        });
		
		$("#delete").button({
            icons:{
                primary: "ui-icon-trash"
            }
        }).click(function(){
        	if(confirm('Are you sure,you want to delete?')){
        		deleteRecords();	
        	}
            
            return false;

        });
		
		$('#chckHead').click(function() {
			var length = $('.chcktbl:checked').length;
			var trLength = $('.trClass').length;
			if (length > 0) {
				$('.chcktbl:checked').attr('checked', false);
				this.checked = false;

			} else {
				if (this.checked == false) {
					$('.chcktbl:checked').attr('checked', false);
				} else {
					$('.chcktbl:not(:checked)').attr('checked', true);
				}

			}

		});
		$('.chcktbl').click(function() {
			var length = $('.chcktbl:checked').length;
			var trLength = $('.trClass').length;
			alert(tdLength);
			if (length > trLength) {

				$('.chcktbl:not(:checked)').attr('disabled', true);
			} else {
				$('.chcktbl:not(:checked)').attr('disabled', false);
			}
		});


	});
	
	
	
	
</script>

</head>
  <%
//allow access only if session exists
String user = null;
if(session.getAttribute("userAuth") == null){
	response.sendRedirect("/littleflower/UserProcess/sessionTimeOut");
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
	<form id="form1" action="/littleflower/MarksDetailsProcess/generateReportSingleExams" method="POST">
		<!-- <div style="height: 28px">
			<button id="add">Add Department</button>
			<br />
		</div> -->

		<div id="effect" class="ui-widget-content ui-corner-all">
			<div id="tabs">
				<ul>
					<li><a href="#tabs-1">Progress Report</a></li>

				</ul>
				<div id="tabs-1">
					<table width="100%" border="0" align="center" cellpadding="0"
						cellspacing="0" id="table1" style="display: block">

						<tr>
							<td class="alignRightFields">Name &nbsp;</td>
							<td width="12%" align="left"><label> <input
									name="namesearch" type="text" class="myclass" id="namesearch"
									size="40">
							</label></td>
							
						</tr>

						<tr>
							<td><br /></td>

						</tr>


						<tr>
							<td class="alignRightFields">Class &nbsp;</td>
							<td width="70%"><label> <select name="classsearch"
									id="classsearch" style="width: 128px;">
										<option selected></option>
										<c:forEach items="${classdetailslist}" var="classdetailslist">
											<c:if test="${(classdetailslist.classdetails != '')}">
												<option value="${classdetailslist.classdetails}">
													<c:out value="${classdetailslist.classdetails}" />
												</option>
											</c:if>
										</c:forEach>
								</select>

							</label> <label> <select name="secsearch" id="secsearch"
									style="width: 128px;">
										<option selected></option>

										<c:forEach items="${classdetailslist}" var="classdetailslist">
											<c:if test="${(classdetailslist.section != '')}">
												<option value="${classdetailslist.section}">
													<c:out value="${classdetailslist.section}" />
												</option>
											</c:if>
										</c:forEach>
								</select>
							</label></td>
						</tr>


						<tr>
							<td><br /></td>
						</tr>

							<tr>
							<td><br /></td>
						</tr>
						
						<tr>

							<td  class="alignRight"></td>

							<!-- <td width="30%" class="alignRight">&nbsp;</td> -->
							<td class="alignRight">&nbsp;&nbsp;&nbsp;&nbsp;
								<button id="search">Search</button>
							</td>
						</tr>
						
						
						
						
						<tr>
							<td><br /></td>
						</tr>
						
						<tr>
							<td class="alignRightFields">Month &nbsp;</td>
							<td>
								<%
									java.util.Calendar today = java.util.Calendar.getInstance();
									int currentMonth = today.get(java.util.Calendar.MONTH) + 1;
									int currentYear = today.get(java.util.Calendar.YEAR);
									String[] monthNames = new java.text.DateFormatSymbols(java.util.Locale.ENGLISH).getMonths();
								%>
								<select name="month" id="month" class="textField" style="width: 120px">
									<% for (int month = 1; month <= 12; month++) { %>
										<option value="<%=month%>" <%=month == currentMonth ? "selected=\"selected\"" : ""%>><%=monthNames[month - 1]%></option>
									<% } %>
								</select>
								<select name="year" id="year" class="textField" style="width: 110px">
									<% for (int year = currentYear - 10; year <= currentYear + 2; year++) { %>
										<option value="<%=year%>" <%=year == currentYear ? "selected=\"selected\"" : ""%>><%=year%></option>
									<% } %>
								</select>
							</td>
						</tr>
						<tr>
							<td><br /></td>
						</tr>
						
						
						
						<tr>
							<td class="alignRightFields">Semester &nbsp;</td>
							<td>
								<label style="font-weight: bold; color: #325F6D;">
									<input type="checkbox" id="semester1" name="semesterSelection" value="semester1"
										onclick="handleSemesterSelection('semester1', 'semester2')" />
									Semester-1
								</label>
								&nbsp;&nbsp;
								<label style="font-weight: bold; color: #325F6D;">
									<input type="checkbox" id="semester2" name="semesterSelection" value="semester2"
										onclick="handleSemesterSelection('semester2', 'semester1')" />
									Semester-2
								</label>
							</td>
						</tr>

						<tr>
							<td><br /></td>
						</tr>

						<tr>
							<td class="alignRightFields">Exams &nbsp;</td>
							<td><label><c:forEach items="${listExam}" var="listExamlist">
									<input type="checkbox" class="examSelectionCheckbox" name="examslist" value="${listExamlist.exid}">
										${listExamlist.examname}
										<br/>
							</c:forEach>
							</label>
							</td>
						</tr>
						
						<tr>
							<td><br /></td>
						</tr>
						
						<tr>
							<td class="alignRightFields">Report Mode &nbsp;</td>
							<td>
							
								<label style="font-weight: bold; color: #325F6D;">
									<input type="radio" name="reportMarkMode" value="full" checked="checked"/>
									Full Marks
								</label>
								
								<label style="font-weight: bold; color: #325F6D;">
									<input type="radio" name="reportMarkMode" value="converted" />
									Converted Marks
								</label>
								&nbsp;&nbsp;&nbsp;
								
							</td>
						</tr>
						
						<tr>
							<td><br /></td>
						</tr>
						
						
					</table>
					
					

				</div>
			</div>
		</div>

		<div style="overflow: scroll; height: 600px">
			<table width="100%">
				<tr>
					<td class="headerTD">Search result</td>
				</tr>
			</table>
			<table width="100%" border="0" style="border-color: #4b6a84;"
				id="myTable">

				<thead>
					<tr>
						<th class="headerText"><input type="checkbox" id="chckHead" /></th>
						<th class="headerText">Sl No</th>
						<th title="click to sort" class="headerText">UID</th>
						<th title="click to sort" class="headerText">Name&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;</th>
						<th title="click to sort" class="headerText">Class</th>
						



					</tr>
				</thead>

				<tbody>
					<c:forEach items="${searchStudentList}" var="Parents" varStatus="status">

						<tr class="trClass" style="border-color: #000000" border="1"
							cellpadding="1" cellspacing="1">
							<td class="dataText"><input type="checkbox"
								id="<c:out value="${Parents.student.sid}"/>" class="chcktbl"
								name="studentIDs"
								value="<c:out value="${Parents.student.sid}"/>" /></td>
								<td class="dataText" align="center">${status.index + 1}</td>
								<td class="dataTextInActive"><a class="dataTextInActive"
								><c:out
										value="${Parents.student.studentexternalid}" /></a></td>
							<td class="dataText"><c:out value="${Parents.student.name}" /></td>
							<td class="dataText">
							<input type="hidden" id="examclass" name="examclass"
								value="<c:out value="${Parents.student.classstudying}"/>" />
							 <c:forEach var="splt" items="${fn:split(Parents.student.classstudying,'--')}">
						    ${splt} 
							</c:forEach>
							</td>
						</tr>
					</c:forEach>
				</tbody>
				<tfoot>
					<tr>
					
						<td class="footerTD" colspan="2"><input value="Generate Report"
							type="submit" id="generatereport" />
							<input value="Generate Report Vertical"
							type="submit" id="generatereportvertical" />
							
							<!-- <input value="Delete Stamp Fees"
							type="submit" id="deleteStamp" /> --></td>
							

					</tr>
				</tfoot>
			</table>

		</div>


	</form>

</body>
</html>