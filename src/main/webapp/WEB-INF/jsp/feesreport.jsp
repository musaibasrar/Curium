<%--
    Document   : Fees Report
    Created on : MAR 24, 2020, 12:58:28 PM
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
<title>Fees Report</title>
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
	text-align: right;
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
	border-radius: 3px;
	width: 10px;
	font-family: Tahoma;
	background-color: #4b6a84;
	color: #FFFFFF;
	font-weight: Bold;
	width: auto;
	height: 24px;
	vertical-align: text-top;
	background-image:
		url("/images/ui-bg_diagonals-small_50_466580_40x40.png");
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
	font-weight: bold;
	width: auto;
	height: 27px;
	/* vertical-align: text-top; */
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
		form1.action = "/nationaleducationsociety/FeesCollection/searchFeesReport";
		form1.method = "POST";
		form1.submit();

	}
	
	
	function printRecords() {
		var form1 = document.getElementById("form1");
		form1.action = "/nationaleducationsociety/FeesDetails/printDataForFeesReport";
		form1.method = "POST";
		form1.submit();
}

	$(function() {

		$("#search").button().click(function() {
			searchForStudents();
		});
		
		
		$("#print").button({
            icons:{
                primary: "ui-icon-print"
            }
        }).click(function(){
            printRecords();
            return false;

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
		$('#chckHead1').click(function() {
			$('.chcktbl1').prop('checked', this.checked);
		});
		
		$('.chcktbl1').click(function() {
			syncSelectAll();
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
function toggleSelectAll(source) {
    const checkboxes = document.querySelectorAll(".chcktbl1");
    checkboxes.forEach(cb => cb.checked = source.checked);
}

function syncSelectAll() {
    const checkboxes = document.querySelectorAll(".chcktbl1");
    const selectAll = document.getElementById("chckHead1");

    selectAll.checked = Array.from(checkboxes)
                             .every(cb => cb.checked);
}
</script>

<script type="text/javascript">
/*
 * Class / fees category selection for the fees report.
 *
 * classScope: SINGLE = user ticks classes,         ALL = every class
 * feeScope:   FEW    = user ticks fee categories,  ALL = every fee category
 *
 * Fee categories are only loaded (via AJAX) when the user picks FEW, because there
 * can be thousands of them. Every action that changes the fee checkboxes ends with
 * refreshFeeCategoryState(), which keeps the "All" checkbox and the counters in sync.
 */
var SCOPE_ALL = 'ALL';
var CLASS_SCOPE_SINGLE = 'SINGLE';
var FEE_SCOPE_FEW = 'FEW';

var FEE_CHECKBOXES = '#feescat .chcktbl';
var FEE_ROWS = '#feescat #myTableFeesCat tbody tr';

function getSelectedScope(radioName) {
	var radio = document.querySelector('input[name="' + radioName + '"]:checked');
	return radio ? radio.value : null;
}

/* ---------- Class selection ---------- */

function updateClassSelectionMode() {
	var useAllClasses = getSelectedScope('classScope') === SCOPE_ALL;
	$('.chcktbl1, #chckHead1').prop('disabled', useAllClasses);
}

/* ---------- Fees category selection ---------- */

function updateFeeSelectionMode() {
	var pickFewCategories = getSelectedScope('feeScope') === FEE_SCOPE_FEW;

	$('.feeCategorySection').toggle(pickFewCategories);
	// Disabled checkboxes are not submitted, so stale ticks are ignored in ALL mode
	$(FEE_CHECKBOXES + ', #chckHead').prop('disabled', !pickFewCategories);

	if (!pickFewCategories) {
		return;
	}
	if ($(FEE_CHECKBOXES).length === 0) {
		getFeesCategory();
	} else {
		filterFeeCategories();
	}
}

// Called on FEW selection and when the academic year changes
function getFeesCategory() {
	if (getSelectedScope('feeScope') !== FEE_SCOPE_FEW) {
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
			$(FEE_CHECKBOXES).prop('disabled', getSelectedScope('feeScope') !== FEE_SCOPE_FEW);
			filterFeeCategories();
		},
		error: function(xhr) {
			$('#feescat').html('<span style="font-weight:bold;color:red;">Could not load fees categories (status ' + xhr.status + '). Please try again.</span>');
			refreshFeeCategoryState();
		}
	});
}

function filterFeeCategories() {
	var searchText = ($('#feesCategorySearch').val() || '').toLowerCase();

	$(FEE_ROWS).each(function() {
		var matchesSearch = $(this).text().toLowerCase().indexOf(searchText) > -1;
		$(this).toggle(matchesSearch);
	});
	refreshFeeCategoryState();
}

function getVisibleFeeRows() {
	return $(FEE_ROWS).filter(':visible');
}

function setVisibleFeeCategoriesChecked(checked) {
	getVisibleFeeRows().find('.chcktbl:enabled').prop('checked', checked);
	refreshFeeCategoryState();
}

function selectVisibleFeesCategories() {
	setVisibleFeeCategoriesChecked(true);
}

function unselectVisibleFeesCategories() {
	setVisibleFeeCategoriesChecked(false);
}

function clearSelectedFeesCategories() {
	$(FEE_CHECKBOXES).prop('checked', false);
	refreshFeeCategoryState();
}

function refreshFeeCategoryState() {
	var allCheckboxes = $(FEE_CHECKBOXES);
	var checkedCount = allCheckboxes.filter(':checked').length;

	$('#chckHead').prop('checked', allCheckboxes.length > 0 && checkedCount === allCheckboxes.length);
	$('#selectedFeesCount').text(checkedCount);
	$('#visibleFeesCount').text(getVisibleFeeRows().length);
}

/* ---------- Validation ---------- */

function validateReportFilters() {
	if (getSelectedScope('classScope') === CLASS_SCOPE_SINGLE && $('.chcktbl1:checked').length === 0) {
		alert('Please select at least one class.');
		return false;
	}
	if (getSelectedScope('feeScope') === FEE_SCOPE_FEW && $(FEE_CHECKBOXES + ':checked').length === 0) {
		alert('Please select at least one fees category.');
		return false;
	}
	return true;
}

/* ---------- Wiring ---------- */

$(function() {
	$('input[name="classScope"]').change(updateClassSelectionMode);
	$('input[name="feeScope"]').change(updateFeeSelectionMode);

	$('#chckHead').click(function() {
		$(FEE_CHECKBOXES + ':enabled').prop('checked', this.checked);
		refreshFeeCategoryState();
	});

	// Delegated: fee checkboxes are replaced every time they are loaded via AJAX
	$(document).on('click', FEE_CHECKBOXES, refreshFeeCategoryState);
	$(document).on('keyup', '#feesCategorySearch', filterFeeCategories);

	updateClassSelectionMode();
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
		<!-- <div style="height: 28px">
			<button id="add">Add Department</button>
			<br />
		</div> -->

		<div id="effect" class="ui-widget-content ui-corner-all">
			<div id="tabs">
				<ul>
					<li><a href="#tabs-1">Fees Report</a></li>

				</ul>
				<div id="tabs-1">
				
					<table>
						<tr>
							<td style="font-weight: bold;color:#325F6D">Class Selection</td>
							<td>
								<label style="font-weight:bold;color:#325F6D;margin-right:15px;">
									<input type="radio" name="classScope" value="SINGLE"
										<c:if test="${empty classScope or classScope eq 'SINGLE'}">checked</c:if>>
									Single Class
								</label>
								<label style="font-weight:bold;color:#325F6D;">
									<input type="radio" name="classScope" value="ALL"
										<c:if test="${classScope eq 'ALL'}">checked</c:if>>
									All Classes
								</label>
							</td>
						</tr>

						<tr>
							<td><br /></td>
						</tr>

						<tr>
							<td style="font-weight: bold;color:#325F6D">Fees Selection</td>
							<td>
								<label style="font-weight:bold;color:#325F6D;margin-right:15px;">
									<input type="radio" name="feeScope" value="FEW"
										<c:if test="${feeScope eq 'FEW'}">checked</c:if>>
									Few Categories
								</label>
								<label style="font-weight:bold;color:#325F6D;">
									<input type="radio" name="feeScope" value="ALL"
										<c:if test="${empty feeScope or feeScope eq 'ALL'}">checked</c:if>>
									All Categories
								</label>
							</td>
						</tr>

						<tr>
							<td><br /></td>
						</tr>

						<tr>
							<td style="font-weight: bold;color:#325F6D">Student Type &nbsp;</td>
							<td><label> 
								<select name="studenttype" id="studenttype"
									style="width: 130px;border-radius: 4px;background: white;height: 28px;">
										<option value="Active" selected>Active</option>
										<option value="InActive">InActive</option>
										<option value="All">All</option>
								</select>

							</label> 
						</tr>

						<tr>
							<td><br /></td>

						</tr>
						<%-- <tr>
						<td style="font-weight: bold;color:#325F6D">Select All</td>
						<td><input type="checkbox" id="chckHead1" /></td>
						</tr>
						<tr>
							<td><br /></td>

						</tr>
						
						<tr>
							<td style="font-weight: bold;color:#325F6D">Class: &nbsp;&nbsp;&nbsp;&nbsp;</td>
							
							<td>
							<c:forEach items="${classdetailslist}" var="classdetailslist">
										<c:if test="${(classdetailslist.classdetails != '')}">
										
										<label class="labelClass" style="font-weight: bold;color:#325F6D"><input type="checkbox" class = "chcktbl1"  name="classsearch" value="${classdetailslist.classdetails}">
										${classdetailslist.classdetails}</label>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
										</c:if>	
							</c:forEach>
								<label style="visibility: hidden;"> <select name="secsearch" id="secsearch">
										<option selected></option>
										<c:forEach items="${classdetailslist}" var="classdetailslist">
										<c:if test="${(classdetailslist.section != '')}">
											<option value="${classdetailslist.section}">
												<c:out value="${classdetailslist.section}" />
											</option>
										</c:if>	
										</c:forEach></td>
						</tr>  --%>
						 <tr>
						<td style="font-weight: bold;color:#325F6D">Select All</td>
						<td><input type="checkbox" id="chckHead1" /></td>
						</tr>

<tr><td colspan="2"><br/></td></tr>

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
                           <c:if test="${isChecked}">checked</c:if>
                           onclick="syncSelectAll()" />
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

	                <c:set var="isChecked" value="false" />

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
											
						<%-- <tr>
							<td class="alignRightFields" style="font-weight: bold;color:#325F6D"></td>
							<td id="feescat">
							<div style="overflow:scroll;width:420px; height: 100px;">
							<c:forEach items="${feescategory}" var="feescategory">
										<label class="labelClass" style="font-weight: bold;color:#325F6D"> <input
									 type="checkbox" name="feescategory" class="chcktbl" value="${feescategory.idfeescategory}"
									size="36"> ${feescategory.feescategoryname} : </label> <label style="font-weight: bold;color:#eb6000">${feescategory.particularname}&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
										</label><br>
							
								</c:forEach>
								</div>
							</td>
							
						</tr> --%>
						 <tr>
							<td><br /></td>

						</tr>
                    
					</table>
					
					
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
						<!-- <th class="headerText"><input type="checkbox" id="chckHead" /></th> -->
						<th class="headerText">Sl No</th>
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
							<%-- <td class="dataText"><input type="checkbox"
								id="<c:out value="${studentfeesreportlist.student.sid}"/>" class="chcktbl"
								name="studentIDs"
								value="<c:out value="${studentfeesreportlist.student.sid}"/>" /></td> --%>
								<td class="dataText" align="center">${status.index + 1}</td>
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
							</td>
							<td class="dataText">
									<table>
										<tr>
											<c:if test="${DueAmount > 0}">
												<td style="width: 160px;" align="right" >
													<label style="color: red;">${DueAmount}/${TotalAmount}</label>&nbsp;&nbsp;&nbsp;
												</td>
											</c:if>
											
											<c:if test="${DueAmount == 0}">
												<td style="width: 160px;" align="right" >
													${DueAmount}/${TotalAmount}&nbsp;&nbsp;&nbsp;
												</td>
											</c:if>
													
											
										</tr>
									</table>
							</td>
						</tr>
					</c:forEach>
				</tbody>
				<tfoot>
					<tr>
					&nbsp;&nbsp;
					<td colspan="3"  class="footerTD" style="textalign:left"> <button value="Export" type="submit" id="export">Export</button>
					&nbsp;&nbsp;<button value="Print" id="print">Print</button>
							</td>
													
						<td class="footerTD" style="text-align: center" colspan="5" >
						 
						 Total Amount: ${TotalSum}
						 &nbsp;&nbsp;&nbsp;
						 Total Paid Amount : ${TotalPaidAmount} (<fmt:formatNumber value="${TotalSumper}" pattern="0" />%) &nbsp;&nbsp;&nbsp; Total Due Amount: ${TotalDueAmount } (<fmt:formatNumber value="${TotalDueper}" pattern="0" />%)
						 
						</td>
							
							

					</tr>
				</tfoot>
			</table>

		</div>


	</form>

</body>
</html>
