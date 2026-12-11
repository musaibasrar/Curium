<%--
    Document   : Bulk Concession
    Created on : MAY 21, 2026, 12:58:28 PM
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
<title>Bulk Concession</title>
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
		
		$('#myTableFeesCat').dataTable({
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

$(document).ready(function () {

    // clear old hidden values
    $("#selectedFeesCategoryHidden").html("");

    // copy selected popup checkbox values
    $(".feesCategoryChk:checked").each(function () {

        console.log($(this).val());

        $("#selectedFeesCategoryHidden").append(
            '<input type="hidden" name="feescategory" value="' 
            + $(this).val() + '">'
        );

    });

});

	function searchForStudents() {
		var form1 = document.getElementById("form1");
		form1.action = "/nationaleducationsociety/FeesCollection/searchFeesReportBulkConcession";
		form1.method = "POST";
		form1.submit();

	}
	
	
	function applyConcession() {
		
		var form1 = document.getElementById("form1");
		form1.action = "/nationaleducationsociety/FeesProcess/applyBulkConcession";
		form1.method = "POST";
		form1.submit();
}

	$(function() {

		$("#search").button().click(function() {
			searchForStudents();
		});
		
		
		$("#applyconcession").button({
            icons:{
                primary: "ui-icon-flag"
            }
        }).click(function(){
            applyConcession();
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
		
		$('.chcktbl').click(function() {
			var length = $('.chcktbl:checked').length;
			var trLength = $('.labelClass').length;
			if (length > trLength) {

				$('.chcktbl:not(:checked)').attr('disabled', true);
			} else {
				$('.chcktbl:not(:checked)').attr('disabled', false);
			}
		});

	});
	
	$(function() {
		$('#chckHead1').click(function() {
			var length = $('.chcktbl1:checked').length;
			var trLength = $('.labelClass').length;
			if (length > 0) {
				$('.chcktbl1:checked').attr('checked', false);
				this.checked = false;

			} else {
				if (this.checked == false) {
					$('.chcktbl1:checked').attr('checked', false);
				} else {
					$('.chcktbl1:not(:checked)').attr('checked', true);
				}

			}

		});
		
		$('.chcktbl1').click(function() {
			var length = $('.chcktbl:checked').length;
			var trLength = $('.labelClass').length;
			alert(tdLength);
			if (length > trLength) {

				$('.chcktbl1:not(:checked)').attr('disabled', true);
			} else {
				$('.chcktbl1:not(:checked)').attr('disabled', false);
			}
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
    
    
    var xmlHttp;
    var count;
    function getFeesCategory() {

		var selected=document.getElementById('academicyear').value;
			
			 if (typeof XMLHttpRequest != "undefined") {
				 xmlHttp = new XMLHttpRequest();
	            
	         } else if (window.ActiveXObject) {
	        	 xmlHttp = new ActiveXObject("Microsoft.XMLHTTP");
	             
	         }
			xmlHttp.onreadystatechange = stateChanged;
			xmlHttp.open("GET", "/nationaleducationsociety/StampFeesProcess/showFeesDetailsYearly?year="+selected,true);
			xmlHttp.send(null);
	}
    
	function stateChanged() {

		if (xmlHttp.readyState == 4 || xmlHttp.readyState == "complete") {
			document.getElementById("feescat").innerHTML = xmlHttp.responseText;
		}
	}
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

<script>
function toggleStudentCheckbox(textbox, studentId) {

    var checkbox = document.getElementById(studentId);

    if (!checkbox) {
        return;
    }

    var value = parseFloat(textbox.value) || 0;

    if (value > 0) {
        checkbox.checked = true;
    } else {
        checkbox.checked = false;
    }
}
</script>


<script>

$(function () {

    $("#feesCategoryDialog").dialog({
        autoOpen: false,
        modal: true,
        width: 500,
        height: 400
    });

    $("#openFeesPopup").click(function () {

        $("#feesCategoryDialog").dialog("open");

        $("#feesCategoryHeadChk").prop("checked", true);

        $(".feesCategoryChk").prop("checked", true);
    });

});


/* Select All Fees Category */
$('#feesCategoryHeadChk').click(function () {

    $('.feesCategoryChk').prop('checked', this.checked);

});


$(document).on('click', '#feesCategoryHeadChk', function () {

    $('.feesCategoryChk').prop('checked', this.checked);

});

/* Sync All checkbox */
function syncFeesSelectAll() {

    const checkboxes = document.querySelectorAll(".feesCategoryChk");

    const allChecked = Array.from(checkboxes)
                            .every(cb => cb.checked);

    $("#feesCategoryHeadChk").prop("checked", allChecked);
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
	<form id="form1" action="/nationaleducationsociety/FeesProcess/applyBulkConcession" method="POST">

		<div id="effect" class="ui-widget-content ui-corner-all">
			<div id="tabs">
				<ul>
					<li><a href="#tabs-1">Bulk Concession</a></li>

				</ul>
				<div id="tabs-1">
				
					<table>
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
                    
					<tr>
					    <td style="font-weight: bold;color:#325F6D">
					        Fees Category: &nbsp;&nbsp;&nbsp;&nbsp;
					    </td>
					
					    <td>
					
					        &nbsp;&nbsp;&nbsp;
					
					        <a href="javascript:void(0);" id="openFeesPopup" style="color:#4b6a84;font-weight:bold;text-decoration:none;cursor:pointer;" onmouseover="this.style.textDecoration='underline'" onmouseout="this.style.textDecoration='none'">
    								Select Fees Category
								</a>
							<div id="selectedFeesCategoryHidden"></div>
					    </td>
					</tr>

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
						<th class="headerText"><input type="checkbox" id="studentChckHead" /></th>
						<th class="headerText">Sl No</th>
						<th title="click to sort" class="headerText">UID</th>
						<!-- <th title="click to sort" class="headerText">Admission Number</th> -->
						<th title="click to sort" class="headerText">Name&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;</th>
						<th title="click to sort" class="headerText">Class & Sec&nbsp;</th>
						<th title="click to sort" class="headerText">Father Name&nbsp;</th>
						<!-- <th title="click to sort" class="headerText">Contact No.&nbsp;</th> -->
						<th title="click to sort" class="headerText">Fees Details<br>(Due Amount/Total Amount)</th>
						<th title="click to sort" class="headerText">Fees Summary<br>(Due Amount/Total Amount)</th>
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
								id="<c:out value="${studentfeesreportlist.parents.student.sid}"/>" class="chcktbl"
								name="studentIDs"
								value="<c:out value="${studentfeesreportlist.parents.student.sid}"/>_<c:out value="${studentfeesreportlist.parents.student.sid}"/>" /></td>
								<td class="dataText" align="center">${status.index + 1}</td>
								<td class="dataText"><c:out
										value="${studentfeesreportlist.parents.student.studentexternalid}" /></a></td>
							<%-- <td class="dataText"><c:out
										value="${studentfeesreportlist.parents.student.admissionnumber}" /></a></td> --%>
							<td class="dataText"><c:out value="${studentfeesreportlist.parents.student.name}" /></td>
							<td class="dataText"><c:out
									value="${studentfeesreportlist.parents.student.classstudying}" /></td>
							<td class="dataText"><c:out value="${studentfeesreportlist.parents.fathersname}" /></td>
							<%-- <td class="dataText"><c:out value="${studentfeesreportlist.parents.contactnumber}" /></td> --%>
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
										<tr>
										<td style="width: 160px;" align="right">
												Concession Amt.:&nbsp;&nbsp;&nbsp;	
											</td>
											<td align="left">
												<input type="hidden" name="dueamount_<c:out value="${studentfeesreportlist.parents.student.sid}"/>_${studentfeescatagorydetails.sfsid}" value="${studentfeescatagorydetails.feesamount-studentfeescatagorydetails.feespaid-studentfeescatagorydetails.concession-studentfeescatagorydetails.waiveoff}" readonly>
												<input type="hidden" id="concessionold_<c:out value="${studentfeesreportlist.parents.student.sid}"/>_${studentfeescatagorydetails.sfsid}" name="concessionold_<c:out value="${studentfeesreportlist.parents.student.sid}"/>_${studentfeescatagorydetails.sfsid}" value="${studentfeescatagorydetails.concession}">
												<input type="text" 
                      style="background-color: #E3EFFF;border-style: none;color: #4B6A84;" 
                      name="concession_<c:out value="${studentfeesreportlist.parents.student.sid}"/>_${studentfeescatagorydetails.sfsid}"
                      placeholder="Enter concession"  onkeyup="toggleStudentCheckbox(this, '<c:out value="${studentfeesreportlist.parents.student.sid}"/>')"
                      value="${studentfeescatagorydetails.concession}">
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
					<td colspan="4"  class="footerTD" style="textalign:left"> <button value="applyconcession" type="submit" id="applyconcession">Apply</button>
							</td>
													
						<td class="footerTD" style="text-align: center" colspan="4" >
						 
						 Total Amount: ${TotalSum}
						 &nbsp;&nbsp;&nbsp;
						 Total Paid Amount : ${TotalPaidAmount} (<fmt:formatNumber value="${TotalSumper}" pattern="0" />%) &nbsp;&nbsp;&nbsp; Total Due Amount: ${TotalDueAmount } (<fmt:formatNumber value="${TotalDueper}" pattern="0" />%)
						 
						</td>
							
							

					</tr>
				</tfoot>
			</table>

		</div>
		
		<!-- Fees Category Popup -->
			<div id="feesCategoryDialog" title="Select Fees Category"  style="display:none;">
			
			    <div id="feescat">
			    
			    <label class="labelClass"
					               style="font-weight: bold;color:#325F6D">
					
					            <input type="checkbox"
					                   id="feesCategoryHeadChk"
					                   checked="checked" />All
					
					        </label>
			
					<div style="width:420px;">
			
			            <table id="myTableFeesCat"
			                   width="100%"
			                   border="0"
			                   style="border-color: #4b6a84;">
			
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
			
			                            <td class="dataText"
			                                style="background-color:white;">
			
			                                <input type="checkbox"
			                                       name="feescategorypopup"
			                                       class="feesCategoryChk"
			                                       value="${item.idfeescategory}"
			
			                                       <c:choose>
													    <c:when test="${isChecked}">
													        checked="checked"
													    </c:when>
													    <c:otherwise>
													        checked="checked"
													    </c:otherwise>
													</c:choose>
			
			                                       onclick="syncFeesSelectAll()" />
			
			                            </td>
			
			                            <td class="dataText"
			                                style="font-weight:bold;
			                                       color:#325F6D;
			                                       background-color:white;
			                                       text-align:left">
			
			                                ${item.feescategoryname} :
			                                <span style="color:#eb6000;">
			                                    ${item.particularname}
			                                </span>
			
			                            </td>
			
			                        </tr>
			
			                    </c:forEach>
			
			                </tbody>
			
			            </table>
			    </div>
				</div>
			</div>


	</form>

</body>
</html>

