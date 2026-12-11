<%--
    Document   : Attendance Export
    Created on : JAN 22, 2018, 4:14:28 PM
    Author     : Musaib
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="java.util.Calendar"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN"
    "http://www.w3.org/TR/html4/loose.dtd">

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<title>Attendance Export</title>
<script src="/nationaleducationsociety/js/Chart.js"></script>
<link rel="stylesheet" href="/nationaleducationsociety/css/datePicker/jquery-ui-1.8.18.custom.css">
<link rel="stylesheet" href="/nationaleducationsociety/css/datePicker/demos.css">
<link rel="stylesheet" href="/nationaleducationsociety/css/graph/jquery.jqplot.css">
<link rel="stylesheet" href="/nationaleducationsociety/css/graph/jquery.jqplot.min.css">


  <script type="text/javascript" src="/nationaleducationsociety/js/datePicker/jquery-1.7.1.js"></script>
        <script type="text/javascript" src="/nationaleducationsociety/js/datePicker/ui/jquery-ui-1.8.17.custom.js"></script>
        <script type="text/javascript" src="/nationaleducationsociety/js/datePicker/ui/jquery.ui.dialog.js"></script>
        <script type="text/javascript" src="/nationaleducationsociety/js/datePicker/ui/jquery.ui.autocomplete.js"></script>
        <script type="text/javascript" src="/nationaleducationsociety/js/datePicker/ui/jquery.ui.core.js"></script>
        <script type="text/javascript" src="/nationaleducationsociety/js/datePicker/ui/jquery.ui.widget.js"></script>
        <script type="text/javascript" src="/nationaleducationsociety/js/datePicker/ui/jquery.ui.datepicker.js"></script>
        <script type="text/javascript" src="/nationaleducationsociety/js/datePicker/ui/jquery.ui.accordion.js"></script>
        <script type="text/javascript" src="/nationaleducationsociety/js/datePicker/ui/sliderAccess.js"></script>
        <script type="text/javascript" src="/nationaleducationsociety/js/datePicker/ui/jquery-ui-timepicker-addon.js"></script>
        
        
         <script  type="text/javascript" src="/nationaleducationsociety/js/datePicker/ui/jquery.ui.position.js"></script>
        <script type="text/javascript" src="/nationaleducationsociety/js/datePicker/ui/jquery.ui.mouse.js"></script>
        <script type="text/javascript" src="/nationaleducationsociety/js/datePicker/ui/jquery.ui.draggable.js"></script>
        <script type="text/javascript" src="/nationaleducationsociety/js/datePicker/ui/jquery.ui.resizable.js"></script>
        <script type="text/javascript" src="/nationaleducationsociety/js/graph/jquery.jqplot.js"></script>        
        <script  type="text/javascript" src="/nationaleducationsociety/js/graph/plugins/jqplot.dateAxisRenderer.min.js"></script>
        <script type="text/javascript" src="/nationaleducationsociety/js/graph/plugins/jqplot.barRenderer.min.js"></script>
        <script type="text/javascript" src="/nationaleducationsociety/js/graph/plugins/jqplot.categoryAxisRenderer.min.js"></script>
        <script type="text/javascript" src="/nationaleducationsociety/js/graph/plugins/jqplot.cursor.min.js"></script>
        <script type="text/javascript" src="/nationaleducationsociety/js/graph/plugins/jqplot.highlighter.min.js"></script>
        <script type="text/javascript" src="/nationaleducationsociety/js/graph/plugins/jqplot.dragable.min.js"></script>
        <script type="text/javascript" src="/nationaleducationsociety/js/graph/plugins/jqplot.trendline.min.js"></script>
        <script src="/nationaleducationsociety/js/jquery.jqplot.min.js" ></script>
        <script src="/nationaleducationsociety/js/graph/plugins/jqplot.pieRenderer.min.js" ></script> 
        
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
	text-align: right;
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
<link rel="stylesheet" href="/nationaleducationsociety/css/validation/jquery.ketchup.css">
<script type="text/javascript" src="/nationaleducationsociety/js/datePicker/jquery-1.7.1.js"></script>
<script type="text/javascript"
	src="/nationaleducationsociety/js/datePicker/ui/jquery-ui-1.8.17.custom.js"></script>
<script type="text/javascript" language="javascript"
	src="/nationaleducationsociety/js/dataTable/jquery.dataTables.js"></script>
<script type="text/javascript" src="/nationaleducationsociety/js/datePicker/ui/jquery.ui.core.js"></script>
<script type="text/javascript"
	src="/nationaleducationsociety/js/datePicker/ui/jquery.ui.widget.js"></script>
<script type="text/javascript"
	src="/nationaleducationsociety/js/datePicker/ui/jquery.ui.datepicker.js"></script>
<script type="text/javascript" src="/nationaleducationsociety/js/datePicker/ui/jquery.ui.tabs.js"></script>
<script type="text/javascript" src="/nationaleducationsociety/js/datePicker/ui/sliderAccess.js"></script>

<script type="text/javascript"
	src="/nationaleducationsociety/js/validation/jquery.ketchup.all.min.js"></script>
<script type="text/javascript"
	src="/nationaleducationsociety/js/datePicker/ui/jquery.ui.button.js"></script>
<script type="text/javascript"
	src="/nationaleducationsociety/js/datePicker/ui/jquery.ui.accordion.js"></script>
<script type="text/javascript"
	src="/nationaleducationsociety/js/datePicker/ui/jquery.effects.core.js"></script>
<script type="text/javascript"
	src="/nationaleducationsociety/js/datePicker/ui/jquery.ui.accordion.js"></script>
<script type="text/javascript"
	src="/nationaleducationsociety/js/datePicker/ui/jquery.effects.slide.js"></script>
<script type="text/javascript"
	src="/nationaleducationsociety/js/datePicker/ui/jquery.effects.bounce.js"></script>
<script type="text/javascript"
	src="/nationaleducationsociety/js/datePicker/ui/jquery.effects.clip.js"></script>
<script type="text/javascript"
	src="/nationaleducationsociety/js/datePicker/ui/jquery.effects.transfer.js"></script>
<script type="text/javascript"
	src="/nationaleducationsociety/js/datePicker/ui/jquery.effects.blind.js"></script>
<script type="text/javascript"
	src="/nationaleducationsociety/js/datePicker/ui/ScrollableGridPlugin.js"></script>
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

<script type="text/javascript" src="/nationaleducationsociety/js/datetimepicker_css.js"></script>
<script type="text/javascript">

	$(function() {

		$("#search").button().click(function() {
			exportMonthlyData();
		});
	});
	
	function exportMonthlyData() {
		var form1 = document.getElementById("form1");
		form1.action = "/nationaleducationsociety/AttendanceProcess/exportMonthlyData";
		form1.method = "POST";
		form1.submit();

	}
	
	
	
	$(function() {

		$("#tabs").tabs();

		$("#save").button().click(function() {
			addDepartment();
		});

	});
	
	
	/*    function checkDate(){
			  var ofDate = document.getElementById('monthof').value;
			  var currentDate = new Date();
			  var sDate = new Date(ofDate);
			  
			if(ofDate!= '' && sDate > currentDate)
			  {
			    alert("Please ensure that the Date is lesser than or equals to current Date.");
			    document.getElementById('todateofattendance').value = '';
			    return false;
			  }
	   } */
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
<jsp:useBean id="now" class="java.util.Date" scope="page" />
	<%
		Calendar currentCalendar = Calendar.getInstance();
		int currentMonth = currentCalendar.get(Calendar.MONTH) + 1;
		int currentYear = currentCalendar.get(Calendar.YEAR);
	%>
	<form id="form1" action="/nationaleducationsociety/StampFeesProcess/applyFees" method="POST">
		<!-- <div style="height: 28px">
			<button id="add">Add Department</button>
			<br />
		</div> -->

		<div id="effect" class="ui-widget-content ui-corner-all">
			<div id="tabs">
				<ul>
					<li><a href="#tabs-1">Export Monthly Attendance</a></li>
				</ul>
				<div id="tabs-1">
					<table width="100%" border="0" align="center" cellpadding="0" cellspacing="0"
       id="table1" style="display: block;">

					    <!-- Month + Year -->
					    <tr>
					        <td width="30%" class="alignRightFields">
					            Month&nbsp;&nbsp;&nbsp;&nbsp;
					        </td>
					
					        <td width="20%">
					            <select name="month" id="month" class="textField"
					                    style="width: 120px"
					                    data-validate="validate(required)">
					                <option value="1" <%= currentMonth == 1 ? "selected=\"selected\"" : "" %>>January</option>
					                <option value="2" <%= currentMonth == 2 ? "selected=\"selected\"" : "" %>>February</option>
					                <option value="3" <%= currentMonth == 3 ? "selected=\"selected\"" : "" %>>March</option>
					                <option value="4" <%= currentMonth == 4 ? "selected=\"selected\"" : "" %>>April</option>
					                <option value="5" <%= currentMonth == 5 ? "selected=\"selected\"" : "" %>>May</option>
					                <option value="6" <%= currentMonth == 6 ? "selected=\"selected\"" : "" %>>June</option>
					                <option value="7" <%= currentMonth == 7 ? "selected=\"selected\"" : "" %>>July</option>
					                <option value="8" <%= currentMonth == 8 ? "selected=\"selected\"" : "" %>>August</option>
					                <option value="9" <%= currentMonth == 9 ? "selected=\"selected\"" : "" %>>September</option>
					                <option value="10" <%= currentMonth == 10 ? "selected=\"selected\"" : "" %>>October</option>
					                <option value="11" <%= currentMonth == 11 ? "selected=\"selected\"" : "" %>>November</option>
					                <option value="12" <%= currentMonth == 12 ? "selected=\"selected\"" : "" %>>December</option>
					            </select>
					        </td>
					
					        <td width="10%" class="alignRightFields">
					            Year&nbsp;&nbsp;&nbsp;&nbsp;
					        </td>
					
					        <td width="40%">
					            <select name="year" id="year" class="textField"
					                    style="width: 110px"
					                    data-validate="validate(required)">
					                <%
					                    for (int year = currentYear - 10; year <= currentYear + 2; year++) {
					                %>
					                    <option value="<%=year%>"
					                        <%= year == currentYear ? "selected=\"selected\"" : "" %>>
					                        <%=year%>
					                    </option>
					                <%
					                    }
					                %>
					            </select>
					        </td>
					    </tr>
					
					    <tr>
					        <td><br /></td>
					    </tr>
					
					    <!-- Class + Section -->
					    <tr>
					        <td width="30%" class="alignRightFields">
					            Class&nbsp;&nbsp;&nbsp;&nbsp;
					        </td>
					
					        <td colspan="3">
					            <select onfocus="checkDate();"
					                    name="classsearch"
					                    id="classsearch"
					                    style="width: 90px">
					
					                <option selected></option>
					
					                <c:forEach items="${classdetailslist}" var="classdetailslist">
					                    <c:if test="${classdetailslist.classdetails != ''}">
					                        <option value="${classdetailslist.classdetails}">
					                            <c:out value="${classdetailslist.classdetails}" />
					                        </option>
					                    </c:if>
					                </c:forEach>
					            </select>
					
					            &nbsp;&nbsp;
					
					            <select name="secsearch"
					                    id="secsearch"
					                    style="width: 50px">
					
					                <option selected></option>
					
					                <c:forEach items="${classdetailslist}" var="classdetailslist">
					                    <c:if test="${classdetailslist.section != ''}">
					                        <option value="${classdetailslist.section}">
					                            <c:out value="${classdetailslist.section}" />
					                        </option>
					                    </c:if>
					                </c:forEach>
					            </select>
					        </td>
					    </tr>
					
					    <tr>
					        <td><br /></td>
					    </tr>
					
					    <!-- Export -->
					    <tr>
					        <td></td>
					        <td colspan="3">
					            <button id="search">Export</button>
					        </td>
					    </tr>
					
					    <tr>
					        <td><br /></td>
					    </tr>
					
					</table>
				</div>
			</div>
		</div>
	</form>
</body>
</html>
