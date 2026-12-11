<%--
    Document   : Consolidated Fees Due Report
    Created on : NOV 28, 2026, 09:41:28 AM
    Author     : Musaib
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt"%>
<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN"
    "http://www.w3.org/TR/html4/loose.dtd">

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<title>Consolidated Fees Due Report</title>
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

.alignRightMultiple {
	font-family: Tahoma;
	font-size: 11px;
	font-weight: bolder;
	text-align: right;
	vertical-align: middle;
	font-style: normal;
	color: #325F6D;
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
.footerTD{
                border-radius:6px;
                background-color:#4b6a84;


                text-align: left;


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

	function searchForStudents() {
		if (!validateReportFilters()) {
			return;
		}
		var form1 = document.getElementById("form1");
		form1.action = "/nationaleducationsociety/FeesProcess/searchConsolidatedFeesReportDue";
		form1.method = "POST";
		form1.submit();

	}
	
	function sendSMS() {
		var form1 = document.getElementById("form1");
		form1.action = "/nationaleducationsociety/SMSProcess/sendSMSFeesDueReminder";
		form1.method = "POST";
		form1.submit();

	}
	
	function printRecords() {
		var form1 = document.getElementById("form1");
		form1.action = "/nationaleducationsociety/FeesProcess/printConsolidatedFeesReportDue";
		form1.method = "POST";
		form1.submit();
}
	
	function printRecordsDueSlip() {
		var form1 = document.getElementById("form1");
		form1.action = "/nationaleducationsociety/FeesProcess/printConsolidatedFeesReportDueSlip";
		form1.method = "POST";
		form1.submit();
}

	$(function() {

		$("#search").button().click(function() {
			searchForStudents();
		});
		
		/* $("#sendsms").button().click(function() {
			sendSMS();
			return false;

		}); */
	      $("#sendsms").button({
	             icons:{
	                 primary: "ui-icon-mail-closed"
	             }
	         }).click(function(){
	        	 sendSMS();	
	         	});
		
	      $("#sendsmswithfeescat").button({
	             icons:{
	                 primary: "ui-icon-mail-closed"
	             }
	         }).click(function(){
	        	 sendSMSWithFeesCat();	
	         	});
	             

	});
	
	$(function() {

		$("#tabs").tabs();

		$("#save").button().click(function() {
			addDepartment();
		});
		/* $("#effect").hide(); */

	});
	
	$(function() {
		$("#export").button({
			icons : {
				primary : "ui-icon-transferthick-e-w"
			}
		});
	});
	
	$(function() {
		$("#print").button({
			 icons : {
				primary : "ui-icon-print"
			} 
		}).click(function(){
			printRecords();	
     	});
		$("#printdueslip").button({
			 icons : {
				primary : "ui-icon-print"
			} 
		}).click(function(){
			printRecordsDueSlip();	
    	});
	});

	$(function() {
		$('#chckHeadSMS').click(function() {
			$('.chcktblSMS').prop('checked', this.checked);
		});
		
		$('.chcktblSMS').click(function() {
			$('#chckHeadSMS').prop('checked', $('.chcktblSMS:not(:checked)').length === 0);
		});

	});
	
	
	$(function() {
		$('#chckHead1').click(function() {
			$('.chcktbl1').prop('checked', this.checked);
		});
		
		$('.chcktbl1').click(function() {
			$('#chckHead1').prop('checked', $('.chcktbl1:not(:checked)').length === 0);
		});

	});
	

	
</script>


<script type="text/javascript">
        
      
        $(document).ready(function() {
            
            
            $("#dataTable").keyup(function(){
                
                var sum = 0.0;
                var totalSum=0.0;
                var column2 = $('.feesFullAmount')
                jQuery.each(column2,function(){
                    sum += parseFloat($(this).val());
                });
                
                $('#feesTotalAmount').val(sum.toPrecision(6));
                
            });
            $("#dataTable").click(function(){
                
                var sum = 0.0;
                var totalSum=0.0;
                var column2 = $('.feesFullAmount')
                jQuery.each(column2,function(){
                    sum += parseFloat($(this).val());
                });
                
                $('#feesTotalAmount').val(sum.toPrecision(6));
               
            });


        });
    
    function selectAllRow(tableID){
        var table = document.getElementById(tableID);
        var rowCount = table.rows.length;
        if(rowCount==1){
            var row = table.rows[0];
            var chkbox = row.cells[0].childNodes[0];
            chkbox.checked=false;
            alert('No records to select');
        }
        for(var i=1; i<rowCount; i++) {
            var row = table.rows[i];
            var chkbox = row.cells[0].childNodes[0];
            chkbox.checked=true;
        }
    }
    
    
    var count;
	function GetXmlHttpObject() {
		var xmlHttp = null;
		try {
			xmlHttp = new XMLHttpRequest();
		} catch (e) {
			try {
				xmlHttp = new ActiveXObject("Msxml2.XMLHTTP");
			} catch (e) {
				xmlHttp = new ActiveXObject("Microsoft.XMLHTTP");
			}
		}
		return xmlHttp;
	}

    </script>

<script>
$(function() {
	$("#deadline").datepicker({
		changeYear : true,
		changeMonth : true,
		dateFormat: 'dd/mm/yy',
		yearRange: "-1:+2"
	});
	$("#anim").change(function() {
		$("#deadline").datepicker("option", "showAnim", $(this).val());
	});
});
</script>
<script type="text/javascript">
/*
 * Fees category selection for the fees due report (same behaviour as feesreport.jsp).
 *
 * feeScope: FEW = user ticks fee categories, ALL = every fee category
 *
 * Fee categories are only loaded (via AJAX) when the user picks FEW, because there
 * can be thousands of them. Every action that changes the fee checkboxes ends with
 * refreshFeeCategoryState(), which keeps the "All" checkbox and the counters in sync.
 */
var FEE_SCOPE_FEW = 'FEW';

/*
 * Each category list has its own filter controls. REGULAR_FEES is loaded via AJAX,
 * OTHER_FEES is rendered by the server; both use the same filter functions below.
 */
var REGULAR_FEES = {
	checkboxes: '#feescat .chcktbl',
	rows: '#feescat #myTableFeesCat tbody tr',
	search: '#feesCategorySearch',
	allCheckbox: '#chckHead',
	selectedCount: '#selectedFeesCount',
	visibleCount: '#visibleFeesCount'
};

var OTHER_FEES = {
	checkboxes: '#otherfeescat .chcktbl',
	rows: '#otherfeescat #myTableOtherFeesCat tbody tr',
	search: '#otherFeesCategorySearch',
	allCheckbox: '#chckHeadOther',
	selectedCount: '#selectedOtherFeesCount',
	visibleCount: '#visibleOtherFeesCount'
};

var FEE_GROUPS = [REGULAR_FEES, OTHER_FEES];

function getSelectedScope(radioName) {
	var radio = document.querySelector('input[name="' + radioName + '"]:checked');
	return radio ? radio.value : null;
}

function isFewScope() {
	return getSelectedScope('feeScope') === FEE_SCOPE_FEW;
}

function updateFeeSelectionMode() {
	var pickFewCategories = isFewScope();

	$('.feeCategorySection').toggle(pickFewCategories);
	// Disabled checkboxes are not submitted, so stale ticks are ignored in ALL mode
	$.each(FEE_GROUPS, function(i, group) {
		$(group.checkboxes + ', ' + group.allCheckbox).prop('disabled', !pickFewCategories);
	});

	if (!pickFewCategories) {
		return;
	}
	if ($(REGULAR_FEES.checkboxes).length === 0) {
		getFeesCategory();
	} else {
		filterFeeCategories(REGULAR_FEES);
	}
	filterFeeCategories(OTHER_FEES);
}

// Called on FEW selection and when the academic year changes
function getFeesCategory() {
	if (!isFewScope()) {
		return;
	}

	$('#feescat').html('<span style="font-weight:bold;color:#325F6D;">Loading fees categories...</span>');

	// Passing the year as data lets jQuery URL-encode it ("Current & Next Year" contains '&')
	$.ajax({
		url: '/nationaleducationsociety/StampFeesProcess/showFeesDetailsYearly',
		type: 'GET',
		data: { year: $('#academicyear').val() },
		dataType: 'html',
		cache: false,
		success: function(html) {
			$('#feescat').html(html);
			// Respect the current mode in case the user switched back to ALL while loading
			$(REGULAR_FEES.checkboxes).prop('disabled', !isFewScope());
			filterFeeCategories(REGULAR_FEES);
		},
		error: function(xhr) {
			$('#feescat').html('<span style="font-weight:bold;color:red;">Could not load fees categories (status ' + xhr.status + '). Please try again.</span>');
			refreshFeeCategoryState(REGULAR_FEES);
		}
	});
}

function filterFeeCategories(group) {
	var searchText = ($(group.search).val() || '').toLowerCase();

	$(group.rows).each(function() {
		$(this).toggle($(this).text().toLowerCase().indexOf(searchText) > -1);
	});
	refreshFeeCategoryState(group);
}

function getVisibleFeeRows(group) {
	return $(group.rows).filter(':visible');
}

function setVisibleFeeCategoriesChecked(group, checked) {
	getVisibleFeeRows(group).find('.chcktbl:enabled').prop('checked', checked);
	refreshFeeCategoryState(group);
}

function clearFeeCategories(group) {
	$(group.checkboxes).prop('checked', false);
	refreshFeeCategoryState(group);
}

function refreshFeeCategoryState(group) {
	var allCheckboxes = $(group.checkboxes);
	var checkedCount = allCheckboxes.filter(':checked').length;

	$(group.allCheckbox).prop('checked', allCheckboxes.length > 0 && checkedCount === allCheckboxes.length);
	$(group.selectedCount).text(checkedCount);
	$(group.visibleCount).text(getVisibleFeeRows(group).length);
}

// Link handlers for the regular fees category controls
function selectVisibleFeesCategories() { setVisibleFeeCategoriesChecked(REGULAR_FEES, true); }
function unselectVisibleFeesCategories() { setVisibleFeeCategoriesChecked(REGULAR_FEES, false); }
function clearSelectedFeesCategories() { clearFeeCategories(REGULAR_FEES); }

// Link handlers for the other fees category controls
function selectVisibleOtherFeesCategories() { setVisibleFeeCategoriesChecked(OTHER_FEES, true); }
function unselectVisibleOtherFeesCategories() { setVisibleFeeCategoriesChecked(OTHER_FEES, false); }
function clearSelectedOtherFeesCategories() { clearFeeCategories(OTHER_FEES); }

function validateReportFilters() {
	var checkedCount = $(REGULAR_FEES.checkboxes).filter(':checked').length
		+ $(OTHER_FEES.checkboxes).filter(':checked').length;

	if (isFewScope() && checkedCount === 0) {
		alert('Please select at least one fees category or other fees category.');
		return false;
	}
	return true;
}

$(function() {
	$('input[name="feeScope"]').change(updateFeeSelectionMode);

	$.each(FEE_GROUPS, function(i, group) {
		$(group.allCheckbox).click(function() {
			$(group.checkboxes).filter(':enabled').prop('checked', this.checked);
			refreshFeeCategoryState(group);
		});

		// Delegated: regular fee checkboxes are replaced every time they are loaded via AJAX
		$(document).on('click', group.checkboxes, function() {
			refreshFeeCategoryState(group);
		});
		$(document).on('keyup', group.search, function() {
			filterFeeCategories(group);
		});
	});

	updateFeeSelectionMode();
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
	<form id="form1" action="/nationaleducationsociety/FeesCollection/exportDataForStudentsFeesReport" method="POST">
	<%
			java.text.DateFormat df = new java.text.SimpleDateFormat("dd/MM/yyyy");
		%>
		<jsp:useBean id="now" class="java.util.Date" scope="page" />
		<!-- <div style="height: 28px">
			<button id="add">Add Department</button>
			<br />
		</div> -->

		<div id="effect" class="ui-widget-content ui-corner-all">
			<div id="tabs">
				<ul>
					<li><a href="#tabs-1">Consolidated Fees Due Report</a></li>

				</ul>
				<div id="tabs-1">
				
					<table>
					<tr>
						<td style="font-weight: bold;color:#325F6D">Select All</td>
						<td><input type="checkbox" id="chckHead1" /></td>
						</tr>
						<tr>
    <td style="font-weight:bold;color:#325F6D">Class:</td>
    <td>

        <c:forEach items="${classdetailslist}" var="item">

            <!-- build Class--Section -->
            <c:set var="classSec" value="${item.classdetails}" />

            <!-- reset checked flag -->
            <c:set var="isChecked" value="false" />

            <!-- keep checked after search -->
            <c:forEach items="${selectedClassList}" var="selected">
                <c:if test="${selected eq classSec}">
                    <c:set var="isChecked" value="true" />
                </c:if>
            </c:forEach>

            <c:if test="${not empty item.classdetails}">
                <label class="labelClass"
                       style="font-weight:bold;color:#325F6D; display:inline-block; margin-right:15px;">
                    <input type="checkbox"
                           class="chcktbl1"
                           name="classsearch"
                           value="${classSec}"
                           <c:if test="${isChecked}">checked</c:if> />
                    ${classSec}
                </label>
            </c:if>

        </c:forEach>

    </td>
</tr>

						
							<tr>
							<td><br /></td>

						</tr>
					
					
						<tr>
                    
                        <td style="font-weight: bold;color:#325F6D">Academic Year:&nbsp;&nbsp;&nbsp;&nbsp;</td> 
                        
                        	<td>
                        	   <label>
                                         <select name="academicyear" id="academicyear" onchange="getFeesCategory()" required
									style="width: 120px">
										<option selected>Current & Next Year</option>
										<c:forEach var="year" items="${previousAcademicYears}">
        										<option value="${year}">${year}</option>
    									</c:forEach>
										</select>
                              </label>
                        </td>
                        
                    </tr>
                    
                     <tr>
						<td><br></td>
                    </tr>

						<tr>
							<td style="font-weight: bold;color:#325F6D">Fees Categories:</td>
							<td>
								<label style="font-weight: bold;color:#325F6D">
									<input type="radio" name="feeScope" value="FEW"
										<c:if test="${feeScope eq 'FEW'}">checked</c:if>>
									Few Categories
								</label>
								&nbsp;&nbsp;
								<label style="font-weight: bold;color:#325F6D">
									<input type="radio" name="feeScope" value="ALL"
										<c:if test="${empty feeScope or feeScope eq 'ALL'}">checked</c:if>>
									All Categories
								</label>
							</td>
						</tr>

						<tr class="feeCategorySection">
							<td style="font-weight: bold;color:#325F6D">Search Fees Category:</td>
							<td>
								<input type="text" id="feesCategorySearch"
									style="width: 320px;border-radius:4px;height:26px;"
									placeholder="Type to filter loaded fees categories" />
								&nbsp;&nbsp;
								<span style="font-weight:bold;color:#325F6D;">Selected:</span>
								<span id="selectedFeesCount" style="font-weight:bold;color:#eb6000;">0</span>
								&nbsp;&nbsp;
								<span style="font-weight:bold;color:#325F6D;">Visible:</span>
								<span id="visibleFeesCount" style="font-weight:bold;color:#eb6000;">0</span>
								&nbsp;&nbsp;
								<a href="#" onclick="selectVisibleFeesCategories(); return false;" style="font-weight:bold;color:#325F6D;">Select Visible</a>
								&nbsp;&nbsp;
								<a href="#" onclick="unselectVisibleFeesCategories(); return false;" style="font-weight:bold;color:#325F6D;">Unselect Visible</a>
								&nbsp;&nbsp;
								<a href="#" onclick="clearSelectedFeesCategories(); return false;" style="font-weight:bold;color:#325F6D;">Clear Selection</a>
							</td>
						</tr>

                    		<tr class="feeCategorySection">
							<td style="font-weight: bold;color:#325F6D">Fees Category: &nbsp;&nbsp;&nbsp;&nbsp;</td>
							<td>
							<label class="labelClass" style="font-weight: bold;color:#325F6D">  <input  type="checkbox" id = "chckHead" />All
							</label>
							</td>
							
						</tr>
						<tr class="feeCategorySection">
    <td></td>
    <td id="feescat">
    <c:choose>
    	<c:when test="${feeScope eq 'FEW'}">
        <div style="overflow:scroll;width:420px; height:250px;">

    <table id="myTableFeesCat" width="100%" border="0" style="border-color: #4b6a84;">

        <thead>
            <tr>
                <th class="headerText">Select</th>
                <th class="headerText">Fees Details</th>
            </tr>
        </thead>

        <tbody>
            <c:forEach items="${feescategory}" var="item">

                <!-- reset checked flag -->
                <c:set var="isChecked" value="false" />

                <!-- keep checked after search -->
                <c:forEach items="${selectedFeesCategoryList}" var="selected">
                    <c:if test="${selected eq item.idfeescategory}">
                        <c:set var="isChecked" value="true" />
                    </c:if>
                </c:forEach>

                <tr>
                    <td class="dataText" style="background-color:white;">

                        <input type="checkbox"
                               name="feescategory"
                               class="chcktbl"
                               value="${item.idfeescategory}"
                               <c:if test="${isChecked}">checked</c:if> />

                    </td>

                    <td class="dataText"
                        style="font-weight:bold;color:#325F6D;background-color:white;text-align:left">

                        <c:out value="${item.feescategoryname}" /> :
                        <span style="color:#eb6000;">
                            <c:out value="${item.particularname}" />
                        </span>

                    </td>
                </tr>

            </c:forEach>
        </tbody>

    </table>

</div>
	</c:when>
	<c:otherwise>
		<span style="font-weight:bold;color:#325F6D;">All fees categories will be included.</span>
	</c:otherwise>
    </c:choose>

    </td>
</tr>
						<tr>
							<td><br></td>
						</tr>

						<tr class="feeCategorySection">
							<td style="font-weight: bold;color:#325F6D">Search Other Fees Category:</td>
							<td>
								<input type="text" id="otherFeesCategorySearch"
									style="width: 320px;border-radius:4px;height:26px;"
									placeholder="Type to filter other fees categories" />
								&nbsp;&nbsp;
								<span style="font-weight:bold;color:#325F6D;">Selected:</span>
								<span id="selectedOtherFeesCount" style="font-weight:bold;color:#eb6000;">0</span>
								&nbsp;&nbsp;
								<span style="font-weight:bold;color:#325F6D;">Visible:</span>
								<span id="visibleOtherFeesCount" style="font-weight:bold;color:#eb6000;">0</span>
								&nbsp;&nbsp;
								<a href="#" onclick="selectVisibleOtherFeesCategories(); return false;" style="font-weight:bold;color:#325F6D;">Select Visible</a>
								&nbsp;&nbsp;
								<a href="#" onclick="unselectVisibleOtherFeesCategories(); return false;" style="font-weight:bold;color:#325F6D;">Unselect Visible</a>
								&nbsp;&nbsp;
								<a href="#" onclick="clearSelectedOtherFeesCategories(); return false;" style="font-weight:bold;color:#325F6D;">Clear Selection</a>
							</td>
						</tr>

						<tr class="feeCategorySection">
							<td style="font-weight: bold;color:#325F6D">Other Fees Category: &nbsp;&nbsp;&nbsp;&nbsp;</td>
							<td>
							<label class="labelClass" style="font-weight: bold;color:#325F6D"> <input type="checkbox" id="chckHeadOther" />All
							</label>
							</td>
						</tr>
						<tr class="feeCategorySection">
    <td></td>
    <td id="otherfeescat">
        <div style="overflow:scroll;width:420px; height:250px;">
    <table id="myTableOtherFeesCat" width="100%" border="0" style="border-color: #4b6a84;">
        <thead>
            <tr>
                <th class="headerText">Select</th>
                <th class="headerText">Other Fees Details</th>
            </tr>
        </thead>
        <tbody>
            <c:forEach items="${otherfeescategory}" var="item">
                <c:set var="isChecked" value="false" />
                <c:forEach items="${selectedOtherFeesCategoryList}" var="selected">
                    <c:if test="${selected eq item.idfeescategory}">
                        <c:set var="isChecked" value="true" />
                    </c:if>
                </c:forEach>
                <tr>
                    <td class="dataText" style="background-color:white;">
                        <input type="checkbox"
                               name="otherfeescategory"
                               class="chcktbl"
                               value="${item.idfeescategory}"
                               <c:if test="${isChecked}">checked</c:if> />
                    </td>
                    <td class="dataText"
                        style="font-weight:bold;color:#325F6D;background-color:white;text-align:left">
                        <c:out value="${item.feescategoryname}" /> :
                        <span style="color:#eb6000;">
                            <c:out value="${item.particularname}" />
                        </span>
                    </td>
                </tr>
            </c:forEach>
        </tbody>
    </table>
</div>
    </td>
</tr>
					<table>
                    
                    <tr>
						<td><br></td>
                    </tr>
                    
						<tr>

							<td width="30%" class="alignRight"></td>

							<!-- <td width="30%" class="alignRight">&nbsp;</td> -->
							<td width="30%" class="alignRight">&nbsp;&nbsp;&nbsp;&nbsp;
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
					<td class="headerTD">Search result</td>
				</tr>
			</table>
			<table width="100%" border="0" style="border-color: #4b6a84;"
				id="myTable">

				<thead>
					<tr>
						<th class="headerText"><input type="checkbox" id="chckHeadSMS" /></th>
						<th title="click to sort" class="headerText">Sl.No</th>
						<th title="click to sort" class="headerText">UID</th>
						<th title="click to sort" class="headerText">Admission Number</th>
						<th title="click to sort" class="headerText">Name&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;</th>
						<th title="click to sort" class="headerText">Class & Sec&nbsp;</th>
						<th title="click to sort" class="headerText">Father Name&nbsp;</th>
						<th title="click to sort" class="headerText">Contact No.&nbsp;</th>
						<th title="click to sort" class="headerText">Fees Details(Due Amount/Total Amount)</th>
						<th title="click to sort" class="headerText">Fees Summary(Due Amount/Total Amount)</th>
					</tr>
				</thead>

				<tbody>
					<c:set var="TotalPaidAmount" value="0" />
					<c:set var="TotalDueAmount" value="0" />
					<c:set var="TotalSum" value="0" />
					
					<c:forEach items="${studentfeesreportlist}" var="studentfeesreportlist" varStatus="status">

						<tr class="trClass" style="border-color: #000000" border="1"
							cellpadding="1" cellspacing="1">
							<td class="dataText"><input type="checkbox"
								id="<c:out value="${studentfeesreportlist.parents.student.sid}"/>" class="chcktblSMS"
								name="studentIDs"
								value="<c:out value="${studentfeesreportlist.parents.student.sid}"/>" /></td>
								<td class="dataText"><c:out
										value="${status.index+1}" /></td>
										<td class="dataText"><c:out
										value="${studentfeesreportlist.parents.student.studentexternalid}" /></a></td>
							<td class="dataText"><c:out
										value="${studentfeesreportlist.parents.student.admissionnumber}" /></a></td>
							<td class="dataText"><c:out value="${studentfeesreportlist.parents.student.name}" /></td>
							<td class="dataText"><c:out
									value="${studentfeesreportlist.parents.student.classstudying}" /></td>
							<td class="dataText"><c:out value="${studentfeesreportlist.parents.fathersname}" /></td>
							<td class="dataText"><c:out value="${studentfeesreportlist.parents.contactnumber}" /></td>
							<td class="dataText">
									<c:set var="DueAmount" value="0" />
									<c:set var="TotalAmount" value="0" />
								<c:forEach items="${studentfeesreportlist.studentFeesStructure}" var="studentfeescatagorydetails">
									<table>
										<tr>
											<td style="width: 160px;" align="right">
												${studentfeescatagorydetails.feescategory.feescategoryname}:&nbsp;&nbsp;&nbsp;	
											</td>
											<td align="left">
												${studentfeescatagorydetails.feesamount-studentfeescatagorydetails.feespaid - studentfeescatagorydetails.concession - studentfeescatagorydetails.waiveoff}/${studentfeescatagorydetails.feesamount - studentfeescatagorydetails.concession - studentfeescatagorydetails.waiveoff}
											</td>
										</tr>
									</table>
									<c:set var="DueAmount" value="${DueAmount+studentfeescatagorydetails.feesamount-studentfeescatagorydetails.feespaid - studentfeescatagorydetails.concession - studentfeescatagorydetails.waiveoff}" />
									<c:set var="TotalAmount" value="${TotalAmount+(studentfeescatagorydetails.feesamount - studentfeescatagorydetails.concession - studentfeescatagorydetails.waiveoff)}" />
									
									<c:set var="TotalPaidAmount" value="${TotalPaidAmount+studentfeescatagorydetails.feespaid}" />
									<c:set var="TotalDueAmount" value="${TotalDueAmount+(studentfeescatagorydetails.feesamount-studentfeescatagorydetails.feespaid - studentfeescatagorydetails.concession - studentfeescatagorydetails.waiveoff)}" />
									<c:set var="TotalSum" value="${TotalSum+(studentfeescatagorydetails.feesamount - studentfeescatagorydetails.concession - studentfeescatagorydetails.waiveoff)}" />
								    <c:set var="TotalSumper" value="${(TotalPaidAmount/TotalSum)*100}" />
								    <c:set var="TotalDueper" value="${(TotalDueAmount/TotalSum)*100}" />
								</c:forEach>
								<c:forEach items="${studentfeesreportlist.studentOtherFeesStructure}" var="studentotherfeesdetails">
									<c:set var="otherFeesTotal" value="${studentotherfeesdetails.feesamount - studentotherfeesdetails.concession - studentotherfeesdetails.waiveoff}" />
									<c:set var="otherFeesDue" value="${otherFeesTotal - studentotherfeesdetails.feespaid}" />
									<table>
										<tr>
											<td style="width: 160px;" align="right">
												<c:out value="${studentotherfeesdetails.otherfeescategory.feescategoryname}" /> (Other):&nbsp;&nbsp;&nbsp;
											</td>
											<td align="left">
												${otherFeesDue}/${otherFeesTotal}
											</td>
										</tr>
									</table>
									<c:set var="DueAmount" value="${DueAmount + otherFeesDue}" />
									<c:set var="TotalAmount" value="${TotalAmount + otherFeesTotal}" />
									<c:set var="TotalPaidAmount" value="${TotalPaidAmount + studentotherfeesdetails.feespaid}" />
									<c:set var="TotalDueAmount" value="${TotalDueAmount + otherFeesDue}" />
									<c:set var="TotalSum" value="${TotalSum + otherFeesTotal}" />
									<c:set var="TotalSumper" value="${(TotalPaidAmount/TotalSum)*100}" />
									<c:set var="TotalDueper" value="${(TotalDueAmount/TotalSum)*100}" />
								</c:forEach>
							</td>
							<td class="dataText">
									<table>
										<tr>
											<td style="width: 160px;" align="right">
												${DueAmount}<%-- /${TotalAmount} --%>&nbsp;&nbsp;&nbsp;	
											</td>
										</tr>
									</table>
							</td>
						</tr>
					</c:forEach>
				</tbody>
				
				<tfoot>
				
				<tr>
                    
                    <td  class="footerTD" colspan="9" >
                    
                    		<button value="Export" type="submit" id="export">Export</button>&nbsp;&nbsp;<button value="Print" id="print">Print</button>
                    		&nbsp;&nbsp;<button value="PrintDueSlip" id="printdueslip">Print Due Slip</button>
                    		<label style="color:white;font-weight: bold;font-size: 14px;">Due Date:</label>
                    		<input type="text" id="deadline" name="deadline" value="<fmt:formatDate type="date" value="${now}" pattern="dd/MM/yyyy"/>">
                            &nbsp;&nbsp;&nbsp;&nbsp;<button id="sendsms">Send SMS Reminder</button>
                             &nbsp;&nbsp;&nbsp;&nbsp;
                           <label style="color:white;font-weight: bold;font-size: 14px;">Total Due Amount: Rs. ${TotalDueAmount } (<fmt:formatNumber value="${TotalDueper}" pattern="0.00" />%)</label>
                            </td>
                   </tr>
                   
				</tfoot>
			</table>

		</div>


	</form>

</body>
</html>
