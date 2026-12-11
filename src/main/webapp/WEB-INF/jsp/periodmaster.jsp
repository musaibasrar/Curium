<%--
    Document   : Period Master
    Created on : APR 11, 2018, 3:49:45 PM
    Author     : Musaib
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN"
    "http://www.w3.org/TR/html4/loose.dtd">

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<title>Period Master</title>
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

.extraLabels {
	font-family: Tahoma;
	font-size: 11px;
	font-style: normal;
	text-transform: capitalize;
	color: #325F6D;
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
	font-weight: Bold;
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

.timetable {
    font-family: arial, sans-serif;
    border-collapse: collapse;
    width: 100%;
}

.timetd, .timeth {
    border: 1px solid black;
    text-align: left;
    padding: 8px;
}

.trclass:nth-child(even) {
    background-color: #dddddd;
}

#save:disabled {
    opacity: 0.5 !important;
    cursor: not-allowed !important;
    background-color: #cccccc !important;
}

#save:enabled {
    cursor: pointer !important;
    opacity: 1 !important;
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

		$("#tabs").tabs();
		
		$("#save").button().click(function() {
		    // Check form validity using HTML5 validation API
		    if (document.getElementById("form1").checkValidity()) {
		        savePeriods();
		    } else {
		        // Show validation message
		        alert("Please fill all required fields");
		    }
		    return false;
		});

		// Real-time button state management
		$("#form1").on("change", "select[required], input[required]", function() {
		    var isValid = document.getElementById("form1").checkValidity();
		    $("#save").prop("disabled", !isValid);
		});

		// Initial state
		$(document).ready(function() {
		    $("#save").prop("disabled", !document.getElementById("form1").checkValidity());
		});
		
		$("#createNew").button();
		
		$("#delete").button({
	        icons: {
	            primary: "ui-icon-trash"
	        }
	    }).click(function() {
	    	deleteRecord();
	    	 return false;
		});

		$("#addSchedule").button({
	        icons: {
	            primary: "ui-icon-plus"
	        }
	    }).click(function() {
	    	duplicatePeriods();
	         return false;
		});
		
		 var removeScheduleButtonID="#removeSchedule";
	        $(removeScheduleButtonID)
	        .button({
	            icons: {
	                primary: "ui-icon-minus"
	            }
	        })
	        .click(function() {
	            deleteRow('duplicateTable');
	            return false;
	        }); 
	        
		
		$('#chckHead').click(function () {
            var length = $('.chcktbl:checked').length;
            var trLength=$('.trClass').length;
            if(length>0){
                $('.chcktbl:checked').attr('checked', false);
                this.checked=false;

            }
            else{
                if (this.checked == false) {
                    $('.chcktbl:checked').attr('checked', false);
                }
                else {
                    $('.chcktbl:not(:checked)').attr('checked', true);
                }

            }

        });
        $('.chcktbl').click(function () {
            var length = $('.chcktbl:checked').length;
            var trLength=$('.trClass').length;
            alert(tdLength);
            if (length > trLength) {

                $('.chcktbl:not(:checked)').attr('disabled', true);
            }
            else {
                $('.chcktbl:not(:checked)').attr('disabled', false);
            }
        });

	});
	
	const PlaceHolder = {
		    PERIOD: 'Period',
		    SUBJECT: 'Subject',
		    HOUR: 'Hour',
		    TEACHER: 'Teacher',
		    MINUTES: 'Minutes',
		    AMPM: 'AmPm'
		};

	function createPlaceHolderOption(placeHolder) {
	    let placeHolderOption = document.createElement("option");
	    placeHolderOption.value = '';
	    placeHolderOption.disabled = true;
	    placeHolderOption.selected = true;
	    
	    switch (placeHolder) {
	        case PlaceHolder.PERIOD:
	        	placeHolderOption.textContent = "Select Period";
	            break;
	        case PlaceHolder.SUBJECT:
	        	placeHolderOption.textContent = "Select Subject";
	            break;
	        case PlaceHolder.TEACHER:
	        	placeHolderOption.textContent = "Select Teacher";
	            break;
	        case PlaceHolder.HOUR:
	        	placeHolderOption.textContent = "Hr";
	            break;
	        case PlaceHolder.MINUTES:
	        	placeHolderOption.textContent = "Min";
	            break;
	        case PlaceHolder.AMPM:
	        	placeHolderOption.textContent = "AM/PM";
	            break;
	        default:
	        	placeHolderOption.textContent = "Select";
	            break;
	    }
	    
	    return placeHolderOption;
	}
	 
	 function addColumn(count) {
	        var i;
	        var newCol = "";
	        for(i=0;i<count;i++){
	        	var col1="<th class='timeth'><label><select name='periods' id='periods' style='width: 80px' required><option value='' disabled selected>Select Period</option><option value='period1'>Period-1</option><option value='period2'>Period-2</option><option value='period3'>Period-3</option><option value='period4'>Period-4</option><option value='period5'>Period-5</option><option value='period6'>Period-6</option><option value='period7'>Period-7</option><option value='period8'>Period-8</option><option value='period9'>Period-9</option><option value='period10'>Period-10</option><option value='break1'>Break-1</option><option value='break2'>Break-2</option><option value='leisure'>Leisure</option></select></label><br><br>"
	        	+"<label><select name='subject' id='subject' style='width: 80px' required><option value='' disabled selected>Select Subject</option><c:forEach items='${listSubjectNames}' var='listSubject'><option value='${listSubject.subjectname}'><c:out value='${listSubject.subjectname}' /></option></c:forEach></select></label><br><br>"
	        	+"<label><select name='staff' id='staff' style='width: 80px'><option value='' disabled selected>Select Teacher</option><c:forEach items='${employeeList}' var='employee'><option value='${employee.teachername}'><c:out value='${employee.teachername}' /></option></c:forEach></select></label><br><br>"
	        	+"<label> <select name='periodstarttimehr' id='periodstarttimehr' style='width: 40px' required><option value='' disabled selected>Hr</option><option value='1'>1</option><option value='2'>2</option><option value='3'>3</option><option value='4'>4</option><option value='5'>5</option><option value='6'>6</option><option value='7'>7</option><option value='8'>8</option><option value='9'>9</option><option value='10'>10</option><option value='11'>11</option><option value='12'>12</option></select> <select name='periodstarttimemin' id='periodstarttimemin' style='width: 40px' required><option value='' disabled selected>Min</option><option value='00'>00</option><option value='05'>05</option><option value='10'>10</option><option value='15'>15</option><option value='20'>20</option><option value='25'>25</option><option value='30'>30</option><option value='35'>35</option><option value='40'>40</option><option value='45'>45</option><option value='50'>50</option><option value='55'>55</option></select> <select name='periodstarttimeam' id='periodstarttimeam' style='width: 40px' required><option value='' disabled selected>AM/PM</option><option value='AM'>AM</option><option value='PM'>PM</option></select></label><br>"
	        	+"<label>TO</label><br>"
	        	+"<label> <select name='periodendtimehr' id='periodendtimehr' style='width: 40px' required><option value='' disabled selected>Hr</option><option value='1'>1</option><option value='2'>2</option><option value='3'>3</option><option value='4'>4</option><option value='5'>5</option><option value='6'>6</option><option value='7'>7</option><option value='8'>8</option><option value='9'>9</option><option value='10'>10</option><option value='11'>11</option><option value='12'>12</option></select></label><label> <select name='periodendtimemin' id='periodendtimemin' style='width: 40px' required><option value='' disabled selected>Min</option><option value='00'>00</option><option value='05'>05</option><option value='10'>10</option><option value='15'>15</option><option value='20'>20</option><option value='25'>25</option><option value='30'>30</option><option value='35'>35</option><option value='40'>40</option><option value='45'>45</option><option value='50'>50</option><option value='55'>55</option></select> <select name='periodendtimeam' id='periodendtimeam' style='width: 40px' required><option value='' disabled selected>AM/PM</option><option value='AM'>AM</option><option value='PM'>PM</option></select></label></th>";

		        newCol +=col1;
	        }
	        var colA="<th class='timeth'><label><select name='days' id='days' style='width: 60px' required><option selected value='Monday'>Monday</option><option value='Tuesday'>Tuesday</option><option value='Wednesday'>Wednesday</option><option value='Thursday'>Thursay</option><option value='Friday'>Friday</option><option value='Saturday'>Saturday</option><option value='Sunday'>Sunday</option></select></label></th>";
	        var newRow = $("<tr class='trClass'>"+colA+newCol+"</tr>");
	        $(function() {
	            $("#dataTableNew").find('thead').append(newRow);
	        });

	    } 
 
	

  function duplicatePeriods() {
	    let allDays = ["Monday", "Tuesday", "Wednesday", "Thursday", "Friday", "Saturday", "Sunday"];

	    // Collect only from the first (template) row in #dataTableNew.
	    let templateRow = $("#dataTableNew thead tr:first");
	    if (templateRow.length === 0) {
	        alert("Please select Total Number Of Periods first to generate the period columns.");
	        return;
	    }

	    let periods = [];
	    let subjects = [];
	    let staff = [];
	    let periodstarttimehrs = [];
	    let periodstarttimemins = [];
	    let periodstarttimeams = [];
	    let periodendtimehrs = [];
	    let periodendtimemins = [];
	    let periodendtimeams = [];

	    templateRow.find("select[name='periods']").each(function() { periods.push($(this).val()); });
	    templateRow.find("select[name='subject']").each(function() { subjects.push($(this).val()); });
	    templateRow.find("select[name='staff']").each(function() { staff.push($(this).val()); });
	    templateRow.find("select[name='periodstarttimehr']").each(function() { periodstarttimehrs.push($(this).val()); });
	    templateRow.find("select[name='periodstarttimemin']").each(function() { periodstarttimemins.push($(this).val()); });
	    templateRow.find("select[name='periodstarttimeam']").each(function() { periodstarttimeams.push($(this).val()); });
	    templateRow.find("select[name='periodendtimehr']").each(function() { periodendtimehrs.push($(this).val()); });
	    templateRow.find("select[name='periodendtimemin']").each(function() { periodendtimemins.push($(this).val()); });
	    templateRow.find("select[name='periodendtimeam']").each(function() { periodendtimeams.push($(this).val()); });

	    // Determine the next default day based on how many rows already exist.
	    // Row 0 (initial, in #dataTableNew) = Monday (index 0).
	    // Row 1 (first Add) = Tuesday (index 1), etc.
	    let existingRowCount = $("#dataTableNew thead tr").length + $("#duplicateTable thead tr").length;
	    let defaultDayIndex = existingRowCount % allDays.length;

	    populateTableWithDropdowns(periods, subjects, staff, allDays, defaultDayIndex,
	        periodstarttimehrs, periodstarttimemins, periodstarttimeams,
	        periodendtimehrs, periodendtimemins, periodendtimeams);
	}

	function populateTableWithDropdowns(periods, subjects, staff, days, defaultDayIndex, periodstarttimehrs, periodstarttimemins, periodstarttimeams,
			periodendtimehrs, periodendtimemins, periodendtimeams) {
	    let tableBody = document.getElementById('duplicateTable').getElementsByTagName('thead')[0];

	    // Create one row with a day dropdown and one column per period
	    for (let i = 0; i < 1; i++) {
	        let row = tableBody.insertRow();

	        // Day dropdown in the first cell
	        let dayCell = row.insertCell(0);
	        dayCell.className = "timeth";
	        let daySelect = document.createElement("select");
	        daySelect.name = 'days';
	        daySelect.required = true;
	        days.forEach((day, idx) => {
	            let option = document.createElement("option");
	            option.value = day;
	            option.textContent = day;
	            // Pre-select the next logical day based on how many rows already exist
	            if (idx === defaultDayIndex) {
	                option.selected = true;
	            }
	            daySelect.appendChild(option);
	        });
	        dayCell.appendChild(daySelect);

	        // Add multiple columns for each Period, Subject, and Staff set
	        for (let j = 0; j < periods.length; j++) {
	            let periodSubjectStaffCell = row.insertCell(j + 1); // Adjust for the first day column
	            periodSubjectStaffCell.className = "timeth";

	            // Period dropdown
	            let listOfPeriods = ['Period-1','Period-2','Period-3','Period-4','Period-5','Period-6','Period-7','Period-8','Period-9','Period-10','Break-1','Break-2','Leisure'];
	            let listOfPeriodValues = ['Period-1','Period-2','Period-3','Period-4','Period-5','Period-6','Period-7','Period-8','Period-9','Period-10','Break-1','Break-2','Leisure'];
	            
	            let periodSelect = document.createElement("select");
	            periodSelect.name = 'periods';
	            periodSelect.required = true;
	            periodSelect.appendChild(createPlaceHolderOption(PlaceHolder.PERIOD)); // Create and add the placeholder option
	            let periodCounter = 0;
	            listOfPeriods.forEach(period => {
	                let option = document.createElement("option");
	                option.value = period;
	                option.textContent = period;
	                if (listOfPeriodValues[periodCounter] === periods[j]) {
	                    option.selected = true;
	                }
	                periodCounter++;
	                periodSelect.appendChild(option);
	            });
	            periodSubjectStaffCell.appendChild(periodSelect);
	            periodSubjectStaffCell.appendChild(document.createElement("br"));
	            periodSubjectStaffCell.appendChild(document.createElement("br"));

	            // Subject dropdown
	    		let listOfSubjects = [];
	            <c:forEach var="sName" items="${listSubjectNames}">
	            	listOfSubjects.push('${sName.subjectname}');
	       	 	</c:forEach>

	            let subjectSelect = document.createElement("select");
	            subjectSelect.name = 'subject';
	            subjectSelect.required = true;
	            subjectSelect.appendChild(createPlaceHolderOption(PlaceHolder.SUBJECT)); // Create and add the placeholder option

	            listOfSubjects.forEach(subject => {
	                let option = document.createElement("option");
	                option.value = subject;
	                option.textContent = subject;
	                subjectSelect.appendChild(option);
	            });
	            subjectSelect.value = subjects[j];
	            periodSubjectStaffCell.appendChild(subjectSelect);
	            periodSubjectStaffCell.appendChild(document.createElement("br"));
	            periodSubjectStaffCell.appendChild(document.createElement("br"));

	            // Staff dropdown
	            let listOfStaff = [];
		        <c:forEach var="eName" items="${employeeList}">
		        	listOfStaff.push('${eName.teachername}');
		        </c:forEach>
	            let staffSelect = document.createElement("select");
	            staffSelect.name = 'staff';
	            staffSelect.appendChild(createPlaceHolderOption(PlaceHolder.TEACHER)); // Create and add the placeholder option

	            listOfStaff.forEach(staffMember => {
	                let option = document.createElement("option");
	                option.value = staffMember;
	                option.textContent = staffMember;
	                staffSelect.appendChild(option);
	            });
	            staffSelect.value = staff[j];
	            periodSubjectStaffCell.appendChild(staffSelect);
	            periodSubjectStaffCell.appendChild(document.createElement("br"));
	            periodSubjectStaffCell.appendChild(document.createElement("br"));
	            
	            //hr selection
	            let listOfPeriodStartTimeHrs = ['1','2','3','4','5','6','7','8','9','10','11','12'];
	            let periodstarttimehrSelect = document.createElement("select");
	            periodstarttimehrSelect.name = 'periodstarttimehr';
	            periodstarttimehrSelect.required = true;
	            periodstarttimehrSelect.appendChild(createPlaceHolderOption(PlaceHolder.HOUR));

	            listOfPeriodStartTimeHrs.forEach(periodstarttimehr => {
	                let option = document.createElement("option");
	                option.value = periodstarttimehr;
	                option.textContent = periodstarttimehr;
	                if (periodstarttimehr === periodstarttimehrs[j]) {
	                    option.selected = true;
	                }
	                periodstarttimehrSelect.appendChild(option);
	            });
	            periodSubjectStaffCell.appendChild(periodstarttimehrSelect); 
	            
	            //min selection
	            let listOfPeriodStartTimeMins = ['00','05','10','15','20','25','30','35','40','45','50','55'];
	            let periodstarttimeminSelect = document.createElement("select");
	            periodstarttimeminSelect.name = 'periodstarttimemin';
	            periodstarttimeminSelect.required = true;
	            periodstarttimeminSelect.appendChild(createPlaceHolderOption(PlaceHolder.MINUTES)); // Create and add the placeholder option

	            listOfPeriodStartTimeMins.forEach(periodstarttimemin => {
	                let option = document.createElement("option");
	                option.value = periodstarttimemin;
	                option.textContent = periodstarttimemin;
	                if (periodstarttimemin === periodstarttimemins[j]) {
	                    option.selected = true;
	                }
	                periodstarttimeminSelect.appendChild(option);
	                
	            });
	            periodSubjectStaffCell.appendChild(periodstarttimeminSelect);
	            
	            //am selection
	            let listOfPeriodStartTimeAmSelects = ['AM','PM'];
	            let periodstarttimeamSelect = document.createElement("select");
	            periodstarttimeamSelect.name = 'periodstarttimeam';
	            periodstarttimeamSelect.required = true;
	            periodstarttimeamSelect.appendChild(createPlaceHolderOption(PlaceHolder.AMPM));

	            listOfPeriodStartTimeAmSelects.forEach(periodstarttimeam => {
	                let option = document.createElement("option");
	                option.value = periodstarttimeam;
	                option.textContent = periodstarttimeam;
	                if (periodstarttimeam === periodstarttimeams[j]) {
	                    option.selected = true;
	                }
	                periodstarttimeamSelect.appendChild(option);
	            });
	            periodSubjectStaffCell.appendChild(periodstarttimeamSelect);
	            periodSubjectStaffCell.appendChild(document.createElement("br"));
	            
	            // Adding the "To" text
	            let toTextNode = document.createTextNode(" To ");
	            periodSubjectStaffCell.appendChild(toTextNode);
	            
	            periodSubjectStaffCell.appendChild(document.createElement("br"));
	            
	            //hr selection
	             let listOfPeriodEndTimeHrs = ['1','2','3','4','5','6','7','8','9','10','11','12'];
	            let periodendtimehrSelect = document.createElement("select");
	            periodendtimehrSelect.name = 'periodendtimehr';
	            periodendtimehrSelect.required = true;
	            periodendtimehrSelect.appendChild(createPlaceHolderOption(PlaceHolder.HOUR)); // Create and add the placeholder option

	            listOfPeriodEndTimeHrs.forEach(periodendtimehr => {
	                let option = document.createElement("option");
	                option.value = periodendtimehr;
	                option.textContent = periodendtimehr;
	                if (periodendtimehr === periodendtimehrs[j]) {
	                    option.selected = true;
	                }
	                periodendtimehrSelect.appendChild(option);
	            });
	            periodSubjectStaffCell.appendChild(periodendtimehrSelect);
	            
	            //min selection
	            let listOfPeriodEndTimeMins = ['00','05','10','15','20','25','30','35','40','45','50','55'];
	            let periodendtimeminSelect = document.createElement("select");
	            periodendtimeminSelect.name = 'periodendtimemin';
	            periodendtimeminSelect.required = true;
	            periodendtimeminSelect.appendChild(createPlaceHolderOption(PlaceHolder.MINUTES)); // Create and add the placeholder option

	            listOfPeriodEndTimeMins.forEach(periodendtimemin => {
	                let option = document.createElement("option");
	                option.value = periodendtimemin;
	                option.textContent = periodendtimemin;
	                if (periodendtimemin === periodendtimemins[j]) {
	                    option.selected = true;
	                }
	                periodendtimeminSelect.appendChild(option);
	            });
	            periodSubjectStaffCell.appendChild(periodendtimeminSelect);
	            
	            //am selection
	            let listOfPeriodEndTimeAms = ['AM','PM'];
	            let periodendtimeamSelect = document.createElement("select");
	            periodendtimeamSelect.name = 'periodendtimeam';
	            periodendtimeamSelect.required = true;
	            periodendtimeamSelect.appendChild(createPlaceHolderOption(PlaceHolder.AMPM)); // Create and add the placeholder option

	            listOfPeriodEndTimeAms.forEach(periodendtimeam => {
	                let option = document.createElement("option");
	                option.value = periodendtimeam;
	                option.textContent = periodendtimeam;
	                if (periodendtimeam === periodendtimeams[j]) {
	                    option.selected = true;
	                }
	                periodendtimeamSelect.appendChild(option);
	            });
	            periodSubjectStaffCell.appendChild(periodendtimeamSelect);

	        }
	    }

	}
	 
	
	function savePeriods() {
		
		var form1 = document.getElementById("form1");
		if(form1.checkValidity()) {
			form1.action = "/nationaleducationsociety/PeriodProcess/savePeriods";
			form1.method = "POST";
			form1.submit();
		  }
	}
	
	function getBreaks(){
		
	    var noOfBreaks = document.getElementById("totalbreaks");
        var noOfB = noOfBreaks.options[noOfBreaks.selectedIndex].text;
        
        if(noOfB == 1){
        	document.getElementById("tr1").style.display = '';	
        	document.getElementById("tr2").style.display = "none";
        	document.getElementById("tr3").style.display = "none";
        }else if(noOfB == 2){
        	document.getElementById("tr1").style.display = '';
        	document.getElementById("tr2").style.display = '';
        	document.getElementById("tr3").style.display = "none";
        }else if(noOfB == 3){
        	document.getElementById("tr1").style.display = '';
        	document.getElementById("tr2").style.display = '';
        	document.getElementById("tr3").style.display = '';
        }
	}
	
	function deleteRow(tableID) {
		  try {
           var table = document.getElementById(tableID);
           var rowCount = table.rows.length;
           if(rowCount==0){
               alert('No records to delete');
               return;
           }
           table.deleteRow(rowCount-1);
           
       }catch(e) {
           alert(e);
       }
       }
	
	function getColumns(){
		
		addColumn(document.getElementById("totalperiods").value);	
		/* for(var i=0; i<=6; i++){
			addColumn(document.getElementById("totalperiods").value);	
		} */
		
	}
	
	function deleteRecord(){
		var form1 = document.getElementById("form1");
		form1.action = "/nationaleducationsociety/PeriodProcess/deletePeriods";
		form1.method = "POST";
		form1.submit();
	}
	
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
		
		<div id="effect" class="ui-widget-content ui-corner-all">
			<div id="tabs">
				<ul>
					<li><a href="#tabs-1">Period Master</a></li>
				</ul>
				<div id="tabs-1">
					<table width="100%" border="0" align="center" cellpadding="0"
						cellspacing="0" id="table1" style="display: block">

						</tr>
							<tr>
							<td><br /></td>

						</tr>
						
						<tr>
							<td><br /></td>

						</tr>					
						<tr>
							<td class="alignRightFields">Academic Year&nbsp;</td>
							<td width="70%"><label>    
                              
                             <select name="academicyear" id="academicyear" style="width: 186px;border-radius: 4px;background: white;height: 28px;" required>
										
										<option selected value="${currentYear}">${currentYear}(Current Year)</option>
										<option value="2026/27">2015/16</option>
										<option value="2027/28">2016/17</option>
										<option value="2028/29">2017/18</option>
										<option value="2029/30">2018/19</option>
										<option value="2030/31">2019/20</option>
										
							 </select>

							</label> 
                                    </label>

							</label> 
						</tr>
						
						<tr>
							<td><br /></td>

						</tr>
						<tr>
							<td><br /></td>
						</tr>

						<tr>
							<td class="alignRightFields">Total Number Of Periods(including breaks)&nbsp;</td>
							<td width="70%">
                                        <label> <select name="totalperiods" id="totalperiods" onchange="getColumns()" required
									style="width: 186px;border-radius: 4px;background: white;height: 28px;">
										<option value='' disabled selected >Select</option>
										<option value="1">1</option>
										<option value="2">2</option>
										<option value="3">3</option>
										<option value="4">4</option>
										<option value="5">5</option>
										<option value="6">6</option>
										<option value="7">7</option>
										<option value="8">8</option>
										<option value="9">9</option>
										<option value="10">10</option>
										
								</select>

							</label> 
							
							
							<label class="extraLabels">&nbsp;&nbsp;&nbsp;&nbsp;Duration Of a Period</label>
							<label> <select name="periodduration" id="periodduration" required
									style="width: 80px;border-radius: 4px;background: white;height: 28px;">
										<option value='' disabled selected>Hour</option>
										<option value="0">0</option>
										<option value="1">1</option>
										<option value="2">2</option>
								</select>
							</label>
							<label> <select name="perioddurationmin" id="perioddurationmin" required
									style="width: 80px;border-radius: 4px;background: white;height: 28px;">
										<option value='' disabled selected>Minutes</option>
										<option value="00">00</option>
										<option value="05">05</option>
										<option value="10">10</option>
										<option value="15">15</option>
										<option value="20">20</option>
										<option value="25">25</option>
										<option value="30">30</option>
										<option value="35">35</option>
										<option value="40">40</option>
										<option value="45">45</option>
										<option value="50">50</option>
										<option value="55">55</option>
								</select>
							</label>
							</td>
						</tr>
											
						<tr>
						<td><br></td>
						</tr>
						<tr>
						<td><br></td>
						</tr>
						
						<tr>
    <td class="alignRightFields">Class & Section&nbsp;</td>
    <td width="70%">
       <label> <select name="addclass" required
									id="addclass" style="width: 186px;border-radius: 4px;background: white;height: 28px;" >
										<option value='' disabled selected>Select Class</option>
										<c:forEach items="${classdetailslist}" var="classdetailslist">
											<c:if test="${(classdetailslist.classdetails != '')}">
												<option value="${classdetailslist.classdetails}">
													<c:out value="${classdetailslist.classdetails}" />
												</option>
											</c:if>
										</c:forEach>
								</select>

							</label> <label> <select name="addsec" id="addsec" style="width: 70px;border-radius: 4px;background: white;height: 28px;">
										<option value='' disabled selected>Select Section</option>

										<c:forEach items="${classdetailslist}" var="classdetailslist">
											<c:if test="${(classdetailslist.section != '')}">
												<option value="${classdetailslist.section}">
													<c:out value="${classdetailslist.section}" />
												</option>
											</c:if>
										</c:forEach>
								</select>
							</label>
    </td>

</tr>
						
						<tr>
							<td><br /></td>

						</tr>
						<tr>
							<td><br /></td>

						</tr>

						<tr>
							<td class="alignRightFields">Day Start Time &nbsp;</td>
							<td width="70%">
                                        <label> <select name="daystarttime" id="daystarttime" required
									style="width: 60px;border-radius: 4px;background: white;height: 28px;">
										<option value='' disabled selected >Hour</option>
										<option value="1">1</option>
										<option value="2">2</option>
										<option value="3">3</option>
										<option value="4">4</option>
										<option value="5">5</option>
										<option value="6">6</option>
										<option value="7">7</option>
										<option value="8">8</option>
										<option value="9">9</option>
										<option value="10">10</option>
										<option value="11">11</option>
										<option value="12">12</option>
										
								</select>
								<select name="daystartminutes" id="daystartminutes" required
									style="width: 60px;border-radius: 4px;background: white;height: 28px;">
										<option value='' disabled selected>Minutes</option>
										<option value="00">00</option>
										<option value="05">05</option>
										<option value="10">10</option>
										<option value="15">15</option>
										<option value="20">20</option>
										<option value="25">25</option>
										<option value="30">30</option>
										<option value="35">35</option>
										<option value="40">40</option>
										<option value="45">45</option>
										<option value="50">50</option>
										<option value="55">55</option>
										
								</select>
								<select name="daystartam" id="daystartam" required
									style="width: 60px;border-radius: 4px;background: white;height: 28px;">
										<option value='' disabled selected>AM/PM</option>
										<option value="AM">AM</option>
										<option value="PM">PM</option>
								</select>

							</label> 
							
							
							<label class="extraLabels">&nbsp;&nbsp;&nbsp;&nbsp;Day End Time<label>
							<label> <select name="dayendtime" id="dayendtime" required
									style="width: 60px;border-radius: 4px;background: white;height: 28px;">
										<option value='' disabled selected >Hour</option>
										<option value="1">1</option>
										<option value="2">2</option>
										<option value="3">3</option>
										<option value="4">4</option>
										<option value="5">5</option>
										<option value="6">6</option>
										<option value="7">7</option>
										<option value="8">8</option>
										<option value="9">9</option>
										<option value="10">10</option>
										<option value="11">11</option>
										<option value="12">12</option>
								</select>
							</label>
							<label> <select name="dayendminutes" id="dayendminutes" required
									style="width: 60px;border-radius: 4px;background: white;height: 28px;">
										<option value='' disabled selected>Minutes</option>
										<option value="00">00</option>
										<option value="05">05</option>
										<option value="10">10</option>
										<option value="15">15</option>
										<option value="20">20</option>
										<option value="25">25</option>
										<option value="30">30</option>
										<option value="35">35</option>
										<option value="40">40</option>
										<option value="45">45</option>
										<option value="50">50</option>
										<option value="55">55</option>
								</select>
								
								<select name="dayendam" id="dayendam"
									style="width: 60px">
										<option value='' disabled selected>AM/PM</option>
										<option value="AM">AM</option>
										<option value="PM">PM</option>
								</select>
								
								
							</label>
							</td>
						</tr>
						
						<tr>
							<td><br /></td>

						</tr>
						
						<tr>
							<td><br /></td>

						</tr>
							<tr>

							<td width="12%" align="left" class="alignRightFields" style="font-weight: bold;color:#325F6D">&nbsp;&nbsp;&nbsp;
							<button id="addSchedule">Add</button></td>
							<td><button id="removeSchedule">Remove</button></td>
						</tr>
						<tr>
							<td><br /></td>

						</tr>
						<TABLE id="dataTableNew" class="timetable" width="100%" border="1" >
                 <thead>
                    
                </thead>
                <!-- <tbody>
                </tbody> -->
                            </TABLE>
                            
                           
</TABLE><!-- Duplicate Data Table -->
<TABLE id="duplicateTable" class="timetable" width="100%" border="1">
    <thead></thead>
    <tbody>
                </tbody>
</TABLE>
						
						<tr>
							<td><br /></td>

						</tr>
						<tr>
							<td><br /></td>

						</tr>
						
						<tr>

							<td class="alignRight"></td>

							<!-- <td width="30%" class="alignRight">&nbsp;</td> -->
							<td width="30%" >&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
								<button id="save">Save</button>
							</td>
						</tr>
						<tr>
							<td><br /></td>

						</tr>
						<tr>
							<td><br /></td>

						</tr>						
						
						
												
						<tr>
							<td><br /></td>

						</tr>
						
						<tr>
							<td><br /></td>

						</tr>

						
						<tr>
							<td><br /></td>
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
					<td class="headerTD">Search Result </td>
				</tr>
			</table>
			<table width="100%" border="0" style="border-color: #4b6a84;"
				id="myTable">

				<thead>
					<tr>
						<th class="headerText"><input type="checkbox" id="chckHead" /></th>
						<th title="click to sort" class="headerText">Classes<img
							alt=" " style="position: relative; top: 4px;"
							src="/nationaleducationsociety/css/dataTable/images/sort_both.png" /></th>
						<th title="click to sort" class="headerText">Day Start Time<img
							alt=" " style="position: relative; top: 4px;"
							src="/nationaleducationsociety/css/dataTable/images/sort_both.png" /></th>
							<th title="click to sort" class="headerText">Day End Time<img
							alt=" " style="position: relative; top: 4px;"
							src="/nationaleducationsociety/css/dataTable/images/sort_both.png" /></th>
						<th title="click to sort" class="headerText">Total No Of Periods<img
							alt=" " style="position: relative; top: 4px;"
							src="/nationaleducationsociety/css/dataTable/images/sort_both.png" /></th>
					</tr>
				</thead>

				<tbody>

					<c:forEach items="${periodmasterlist}" var="periodmasterlist">

						<tr style="border-color: #000000" border="1" cellpadding="1"
							cellspacing="1">
							<td class="dataText"><input type="checkbox" id="<c:out value="${periodmasterlist.idperiodmaster}"/>" class="chcktbl" name="idperiodmaster" value="<c:out value="${periodmasterlist.idperiodmaster}"/>" /></td>
							<td class="dataText"><a class="dataTextInActive" href="/nationaleducationsociety/PeriodProcess/viewTimeTable?id=<c:out value="${periodmasterlist.idperiodmaster}" />"><c:out value="${periodmasterlist.classSec}" /></a></td>
							<td class="dataText"><c:out value="${periodmasterlist.daystart}" /></td>
							<td class="dataText"><c:out value="${periodmasterlist.dayend}" /></td>
							<td class="dataText"><c:out value="${periodmasterlist.totalperiods}" /></td>
						</tr>
					</c:forEach>




				</tbody>
				<tfoot><tr>
                            <td  class="footerTD" colspan="2" ><button id="delete">Delete</button> 
                    
                        </tr></tfoot>
			</table>

		</div>

	</form>

</body>
</html>