<%--
    Document   : clone fees category
    Description: Clone selected fees categories to a target academic year
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/functions" prefix="fn" %>
<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN"
    "http://www.w3.org/TR/html4/loose.dtd">

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<title>Clone Fees Category</title>
<link rel="stylesheet" href="/nationaleducationsociety/css/datePicker/jquery-ui-1.8.18.custom.css">
<link rel="stylesheet" href="/nationaleducationsociety/css/datePicker/demos.css">
<style type="text/css">
.footerTD {
	border-radius: 6px;
	background-color: #4b6a84;
	text-align: left;
}

.textField {
	border: 1px solid #5d7e9b;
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
</script>

<script type="text/javascript">
	$(function() {
		$("#search").button().click(function() {
			var form1 = document.getElementById("form1");
			form1.action = "/nationaleducationsociety/FeesProcess/searchFeesCategoryClone";
			form1.method = "POST";
			form1.submit();
			return false;
		});

		$("#clone").button().click(function() {
			cloneFeesCategory();
			return false;
		});

		// Select All / Deselect All
		$('#chckHead').click(function() {
			$('.chcktbl').attr('checked', this.checked);
		});
		$('.chcktbl').click(function() {
			$('#chckHead').attr('checked', $('.chcktbl:checked').length == $('.chcktbl').length);
		});

		$(".numberonly").keypress(function(e) {
			if (e.which != 8 && e.which != 0 && (e.which < 48 || e.which > 57)) {
				return false;
			}
		});

		<c:if test="${not empty clonemessage}">
		alert("<c:out value='${clonemessage}'/>");
		</c:if>
	});

	function cloneFeesCategory() {
		var selected = $('.chcktbl:checked');
		if (selected.length == 0) {
			alert("Please select at least one fees category to clone");
			return;
		}
		if ($('#clonetoyear').val() == "") {
			alert("Please select the academic year");
			return;
		}
		var valid = true;
		selected.each(function() {
			var id = $(this).val();
			var amt = $('#cloneamount_' + id).val();
			var inst = $('#cloneinstallments_' + id).val();
			if (!/^[1-9][0-9]*$/.test(amt) || !/^[1-9][0-9]*$/.test(inst)) {
				valid = false;
			}
		});
		if (!valid) {
			alert("Amount and Total Installments must be valid numbers greater than 0");
			return;
		}
		if (!confirm("Clone " + selected.length + " fees category(s) to " + $('#clonetoyear').val() + "?")) {
			return;
		}
		var form1 = document.getElementById("form1");
		form1.action = "/nationaleducationsociety/FeesProcess/cloneFeesCategory";
		form1.method = "POST";
		form1.submit();
	}
</script>
<script type="text/javascript">
	$(function() {
		// run the currently selected effect
		function runEffect() {

			var clipEffect = 'blind';
			var options = {};
			$("#effect").toggle(clipEffect, options, 1000);
		}
		;
		// set effect from select menu value
		$("#add").button().click(function() {
			runEffect();
			return false;
		});
		$("#effect").hide();
		$("#tabs").tabs();
	});
</script>
<script type="text/javascript">
	// Class Select All / Deselect All in the filter (same pattern as feesreport.jsp)
	function toggleSelectAll(source) {
		$('.chcktbl1').prop('checked', source.checked);
	}

	function syncSelectAll() {
		var checkboxes = $('.chcktbl1');
		$('#chckHead1').prop('checked',
				checkboxes.length > 0 && checkboxes.filter(':checked').length === checkboxes.length);
	}

	$(function() {
		syncSelectAll();
	});
</script>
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
	<form id="form1" method="POST">

		<div style="height: 28px">
			<button id="add">Filter</button>
			<br />
		</div>

		<div id="effect" class="ui-widget-content ui-corner-all">
			<div id="tabs">
				<ul>
					<li><a href="#tabs-1">Filter</a></li>
				</ul>
				<div id="tabs-1">
					<table width="100%" border="0">
						<tr>
							<td width="10%" class="alignRight">Select All &nbsp;</td>
							<td width="90%"><input type="checkbox" id="chckHead1" onclick="toggleSelectAll(this)" /></td>
						</tr>
						<tr>
							<td><br /></td>
						</tr>
						<tr>
							<td width="10%" class="alignRight">Class &nbsp;</td>
							<td width="90%">
								<c:forEach items="${classdetailslist}" var="item">
									<c:set var="isChecked" value="false" />
									<c:forEach items="${selectedClassList}" var="selected">
										<c:if test="${selected eq item.classdetails}">
											<c:set var="isChecked" value="true" />
										</c:if>
									</c:forEach>
									<c:if test="${not empty item.classdetails}">
										<label class="labelClass"
											style="font-weight: bold; color: #325F6D; display: inline-block; margin-right: 15px;">
											<input type="checkbox" class="chcktbl1" name="classsearch"
												value="<c:out value='${item.classdetails}'/>"
												<c:if test="${isChecked}">checked</c:if>
												onclick="syncSelectAll()" />
											<c:out value="${item.classdetails}" />
										</label>
									</c:if>
								</c:forEach>
							</td>
						</tr>
						<tr>
							<td><br /></td>
						</tr>
						<tr>
							<td width="10%" class="alignRight">Academic Year &nbsp;</td>
							<td width="90%">
								<select name="academicyear" id="academicyear"
									style="width: 210px; border-radius: 4px; background: white; height: 28px;">
									<option value="Current & Next Year">Current & Next Year</option>
									<c:forEach var="year" items="${previousAcademicYears}">
										<option value="${year}" ${year == selectedacademicyear ? 'selected' : ''}>${year}</option>
									</c:forEach>
								</select>
							</td>
						</tr>
					</table>
					<table width="100%" border="0" align="center">
						<tr>
							<td align="center"><button id="search">Search</button></td>
						</tr>
					</table>
				</div>
			</div>
		</div>
		<table width="100%">
			<tr>
				<td class="headerTD">Clone Fees Category</td>
			</tr>
		</table>
		<div style="overflow: scroll; height: 600px">
			<table width="100%" border="0" style="border-color: #4b6a84;" id="myTable">
				<thead>
					<tr>
						<th class="headerText"><input type="checkbox" id="chckHead" title="Select All / Deselect All" /></th>
						<th class="headerText">Sl No</th>
						<th class="headerText">Fees Category</th>
						<th class="headerText">Class</th>
						<th class="headerText">Amount</th>
						<th class="headerText">Total Installments</th>
						<th class="headerText">Year</th>
					</tr>
				</thead>
				<tbody>
					<c:forEach items="${feescategory}" var="fees" varStatus="status">
						<tr>
							<td class="dataText"><input type="checkbox" class="chcktbl"
								name="cloneidfeescategory" value="<c:out value='${fees.idfeescategory}'/>" /></td>
							<td class="dataText">${status.index + 1}</td>
							<td class="dataText"><c:out value="${fees.feescategoryname}" /></td>
							<td class="dataText"><c:out value="${fees.particularname}" /></td>
							<td class="dataText"><input type="text" class="textField numberonly"
								style="width: 90px; border-radius: 4px; height: 24px;"
								id="cloneamount_${fees.idfeescategory}" name="cloneamount_${fees.idfeescategory}"
								value="<c:out value='${fees.amount}'/>" /></td>
							<td class="dataText"><input type="number" min="1" class="textField numberonly"
								style="width: 70px; border-radius: 4px; height: 24px;"
								id="cloneinstallments_${fees.idfeescategory}" name="cloneinstallments_${fees.idfeescategory}"
								value="<c:out value='${fees.totalinstallments}'/>" /></td>
							<td class="dataText"><c:out value="${fees.academicyear}" /></td>
						</tr>
					</c:forEach>
				</tbody>
				<tfoot>
					<tr>
						<td class="footerTD" colspan="7">
							<label style="color: #FFFFFF; font-weight: bold;">&nbsp;Clone To Year&nbsp;</label>
							<select name="clonetoyear" id="clonetoyear"
								style="width: 150px; border-radius: 4px; background: white; height: 28px;">
								<option value="">-- Select --</option>
								<c:forEach var="year" items="${previousAcademicYears}">
									<option value="${year}">${year}</option>
								</c:forEach>
							</select>
							&nbsp;<button id="clone">Clone</button>
						</td>
					</tr>
				</tfoot>
			</table>
		</div>
	</form>
</body>
</html>
