<%--
    Document   : Fees Concession Report
    Created on : Dec 23, 2011, 5:52:28 PM
    Author     : Musaib
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN"
    "http://www.w3.org/TR/html4/loose.dtd">

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<title>Fees Concession Report</title>
<link rel="stylesheet" href="/nationaleducationsociety/css/datePicker/jquery-ui-1.8.18.custom.css">
<link rel="stylesheet" href="/nationaleducationsociety/css/datePicker/demos.css">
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
	function searchForFeesConcession() {
		var form1 = document.getElementById("form1");
		form1.action = "/nationaleducationsociety/FeesProcess/searchFeesConcessionReport";
		form1.method = "POST";
		form1.submit();

	}

	$(function() {

		$("#search").button().click(function() {
			searchForFeesConcession();
		});
		

	});

	$(function() {

		$("#tabs").tabs();

		
	});
	
	  function selectSearch(id){
	    	
	    	
	    	if(id == 'studentnamesearch'){
	    		
	    		document.getElementById('studentsearchtr').style.display = '';
	    		document.getElementById('classsearchtr').style.display = "none";
	    		document.getElementById('classsearch').selectedIndex = -1;
	    			
	    	}else if(id == 'classsearch'){
	    		
	    		document.getElementById('classsearchtr').style.display = '';
	    		document.getElementById('studentsearchtr').style.display = "none";
	    		document.getElementById('namesearch').value = '';
	    		
	    	}
	    	
	    }
	

</script>

<script type="text/javascript">

	
	function printRecords() {
		var form1 = document.getElementById("form1");
		form1.action = "/nationaleducationsociety/FeesProcess/printFeesConcessionReport";
		form1.method = "POST";
		form1.submit();
	}
	
	 $(function(){
		 
         
         $("#print").button({
             icons:{
                 primary: "ui-icon-print"
             }
         }).click(function(){
             printRecords();
             return false;

         });
         
     });
     
</script>

<script>
$(function() {
	$('#chckHead').click(function() {
		var length = $('.chcktbl:checked').length;
		var trLength = $('.labelClass').length;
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
		var trLength = $('.labelClass').length;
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
	<form id="form1">
		<c:set var="totalfeesconcession" value="${0}" />
		<div id="effect" class="ui-widget-content ui-corner-all">
			<div id="tabs">
				<ul>
					<li><a href="#tabs-1">Fees Concession Report</a></li>

				</ul>
				<div id="tabs-1">
				
				
					<table border="0" cellpadding="0"
						cellspacing="0" id="table1" style="width: auto;height: auto">

						<tr>
							<td class="alignRightFields"><h3 style="color: #eb6000">Search:&nbsp;&nbsp;&nbsp;&nbsp;	</h3></td>
							<td class="alignRightFields">
							<input type="radio" id="studentnamesearch" name="advancesearch" value="studentname" onclick="selectSearch(this.id)">
							<label for="studentname">Student Name</label>
							 &nbsp;</td>
							 <td class="alignRightFields">
							<input type="radio" id="classsearch" name="advancesearch" value="class" onclick="selectSearch(this.id)">
							<label for="class">Class</label>
							 &nbsp;</td>
							 
						</tr>
						
						<tr>
							<td>
								<br>
							</td>
						</tr>
						
						</table>
						
						
					<table border="0" cellpadding="0"
						cellspacing="0" id="table1" style="width: auto;height: auto;">

						<tr style="display: none;" id="studentsearchtr">
							<td class="alignRightFields">Student Name &nbsp;</td>
							<td align="left"><label> <input
									name="namesearch" type="text" class="myclass" id="namesearch"
									size="16">
							</label></td>
							
						</tr>
						<tbody id="classsearchtr" style="display:none;">
                        <tr>
						<td style="font-weight: bold;color:#325F6D">Select All</td>
						<td><input type="checkbox" id="chckHead" /></td>
						</tr>
						<tr>
							<td class="alignRightFields">Class &nbsp;</td>
							<td><label>
							 <c:forEach items="${classdetailslist}" var="classdetailslist">
										<c:if test="${(classdetailslist.classdetails != '')}">

										<label class="labelClass" style="font-weight: bold;color:#325F6D"><input type="checkbox" class = "chcktbl" name="classsearch" value="${classdetailslist.classdetails}">
										${classdetailslist.classdetails}</label>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
										</c:if>	
							</c:forEach>

							</label> <label style="display: none;"> <select name="secsearch" id="secsearch"
									style="width: 100px">
										<option selected></option>
										<c:forEach items="${classdetailslist}" var="classdetailslist">
											<c:if test="${(classdetailslist.section != '')}">
												<option value="${classdetailslist.section}">
													<c:out value="${classdetailslist.section}" />
												</option>
											</c:if>
										</c:forEach>

								</select>
							</label>
						</tr>
                        </tbody>
						<tr>
							<td><br /></td>

						</tr>
						
						<tr>
                    
                        <td class="alignRightFields">Academic Year:&nbsp;&nbsp;&nbsp;&nbsp; </td>
                        	<td>
                        	   <label>
                                        <label> <select name="academicyear" id="academicyear" required
									style="width: 120px">
										<option selected>${currentAcademicYear}</option>
										<c:forEach var="year" items="${previousAcademicYears}">
        										<option value="${year}">${year}</option>
    									</c:forEach>
										
								</select>

							</label> 
                                    </label>
                        
                        </td>
                        
                    </tr>
                    
                    <tr>
							<td><br /></td>

						</tr>

						<tr>

							<td></td>

							<td >&nbsp;&nbsp;&nbsp;&nbsp;
								<button id="search">Search</button>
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
					<td class="headerTD">Fees Concession Report</td>
				</tr>
			</table>
			<table width="100%" border="0" style="border-color: #4b6a84;"
				id="myTable">

				<thead>
					<tr>
						<!-- <th class="headerText"><input type="checkbox" id="chckHead" /></th> -->
						<th class="headerText">Sl No</th>
						<th title="click to sort" class="headerText">UID</th>
						<th title="click to sort" class="headerText">Admission Number</th>
						<th title="click to sort" class="headerText">Name&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;</th>
						<th title="click to sort" class="headerText">Class & Sec&nbsp;</th>
						<th title="click to sort" class="headerText">Fees Details</th>
						<th title="click to sort" class="headerText">Total Concession Amount</th>

					</tr>
				</thead>

				<tbody>
					<c:forEach items="${studentsfeesstructuredetailsconcession}" var="students" varStatus="status">
							<c:set var="studentfeesconcession" value="${0}" />
							<tr class="trClass" style="border-color: #000000" border="1" cellpadding="1" cellspacing="1">
								<%-- <td class="dataText"><input type="checkbox"
									id="<c:out value="${Parents.student.sid}"/>" class="chcktbl"
									name="studentIDs"
									value="<c:out value="${Parents.student.sid}"/>" /></td> --%>
									<td class="dataText" align="center">${status.index + 1}</td>
								<td class="dataTextInActive"><a class="dataTextInActive"
									href="/nationaleducationsociety/StudentProcess/ViewFeesStructure?id=<c:out value='${students.key.student.sid}'/>"><c:out
											value="${students.key.student.studentexternalid}" /></a></td>
								<td class="dataTextInActive"><a class="dataTextInActive"
									href="/nationaleducationsociety/StudentProcess/ViewFeesStructure?id=<c:out value='${students.key.student.sid}'/>"><c:out
											value="${students.key.student.admissionnumber}" /></a></td>
								<td class="dataText"><c:out value="${students.key.student.name}" /></td>
								<td class="dataText"><c:out	value="${students.key.student.classstudying}" /></td>
								<td class="dataText">
									<c:forEach items="${students.value}" var="fees">
								        <c:set var="totalfeesconcession"
								            value="${totalfeesconcession + fees.concession}" />
								        <c:set var="studentfeesconcession"
								            value="${studentfeesconcession + fees.concession}" />
								
								        <div>
								            <strong><c:out value="${fees.feescategory.feescategoryname}" /></strong> :
								            <c:out value="${fees.feesamount}" />
								            (<c:out value="${fees.concession}" />
								            	<c:if test="${not empty fees.concessionnotes}">
													   C.R.: <c:out value="${fees.concessionnotes}" />
												</c:if>
								             )
								        </div>
								    </c:forEach>
								</td>
								<td class="dataText">
									<%-- <c:out value="${fees.feescategory.amount}"/> --%>
									<c:out value="${studentfeesconcession}"/>
								</td>
							</tr>
					</c:forEach>
				</tbody>
				<tfoot>
					<tr>
						<td class="footerTD" colspan="1"><button id="print">Print</button>
							</td>
							
						<td class="footerTD" style="text-align: center" colspan="6" >
						 <label style="font-size: 14px;color: white;font-weight: bold;">Total Concession Amount: Rs. ${totalfeesconcession}</label>
						</td>
					</tr>
				</tfoot>
			</table>

		</div>


	</form>

</body>
</html>

