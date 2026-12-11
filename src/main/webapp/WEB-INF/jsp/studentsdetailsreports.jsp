<%--
    Document   : index
    Created on : Dec 23, 2011, 5:52:28 PM
    Author     : Musaib
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/functions" prefix="fn"%>
<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN"
    "http://www.w3.org/TR/html4/loose.dtd">

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<title>Students Details Reports</title>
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
	font-size: 12px;
	font-style: normal;
	text-transform: capitalize;
	color: #325F6D;
	text-align: right;
	vertical-align: middle;
	font-weight: bold;
}

.vl {
  border-left: 1px solid green;
  height: 2px;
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
.checkbox-container {
       // display: flex;
        flex-wrap: wrap;
        gap: 0px;
        max-width: 300px; /* adjust as needed */
    }
     .checkbox-item {
        width: 30%;
        min-width: 75px;
        box-sizing: border-box;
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
			"bInfo" : true,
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
function printStudentDetail() {
	var form1 = document.getElementById("form1");
	form1.action = "/nationaleducationsociety/StudentProcess/printStudentDetail";
	form1.method = "POST";
	form1.submit();

}

$(function() {

	$("#print").button().click(function() {
		printStudentDetail();
	});
	

});
</script>
<script type="text/javascript">
	function searchForStudents() {
		var form1 = document.getElementById("form1");
		form1.action = "/nationaleducationsociety/StudentProcess/multiClassSearch";
		form1.method = "POST";
		form1.submit();

	}

	$(function() {

		$("#search").button().click(function() {
			searchForStudents();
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
				primary : "ui-icon-trash"
			}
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

		$("#go").button()

	});
	
	
</script>
<script>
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
	<form id="form1" action="/nationaleducationsociety/StudentProcess/exportDataForStudents" method="POST">
		<!-- <div style="height: 28px">
			<button id="add">Add Department</button>
			<br />
		</div> -->

		<div id="effect" class="ui-widget-content ui-corner-all">
			<div id="tabs">
				<ul>
					<li><a href="#tabs-1">Students Details Report</a></li>

				</ul>
				<div id="tabs-1">
					<table>

						<tr>
							<td class="alignRight">Name &nbsp;</td>
							<td><label> <input
									name="namesearch" type="text" class="myclass" id="namesearch"
									size="36">
							</label></td>
							
						</tr>

						<tr>
							<td><br /></td>

						</tr>


						<tr>
							<!-- <td class="alignRight">Class &nbsp;</td> -->
							<%-- <td>
							<c:forEach items="${classdetailslist}" var="classdetailslist">
										<c:if test="${(classdetailslist.classdetails != '')}">
										<input type="checkbox"  name="classsearch" value="${classdetailslist.classdetails}">
										${classdetailslist.classdetails}&nbsp;&nbsp;
										</c:if>	
										
							</c:forEach> --%>
							<%-- <label> <select name="classsearch"
									id="classsearch" style="width: 150px">
										<option selected></option>
										<c:forEach items="${classdetailslist}" var="classdetailslist">
										<c:if test="${(classdetailslist.classdetails != '')}">
											<option value="${classdetailslist.classdetails}" >
												<c:out value="${classdetailslist.classdetails}" />
											</option>
										</c:if>	
										</c:forEach>
								</select>

							<%-- </label>  --%><%--<label style="visibility: hidden;"> <select name="secsearch" id="secsearch"
									style="width: 120px">
										<option selected></option>
										<c:forEach items="${classdetailslist}" var="classdetailslist">
										<c:if test="${(classdetailslist.section != '')}">
											<option value="${classdetailslist.section}">
												<c:out value="${classdetailslist.section}" />
											</option>
										</c:if>	
										</c:forEach>

								</select>
							</label> --%>
							
						</tr>
						 <tr>
						<td style="font-weight: bold;color:#325F6D">Select All</td>
						<td><input type="checkbox" id="chckHead1" /></td>
						</tr>
						<tr>
						<td class="alignRight">Class &nbsp;</td>
						<td >
							
									<div class="checkbox-container">
										<!-- initialize -->
										<c:set var="classList" value="" />
										<c:set var="sectionList" value="" />
										
										<!-- collect classes and sections -->
										<c:forEach items="${classdetailslist}" var="item">
										    <c:if test="${not empty item.classdetails}">
										                <c:set var="classList" value="${classList},${item.classdetails}" />
										    </c:if>
										    <c:if test="${not empty item.section}">
										                <c:set var="sectionList" value="${sectionList},${item.section}" />
										    </c:if>
										</c:forEach>
										
										<!-- safely strip first comma if present -->
										<c:set var="cleanClassList" value="${classList}" />
										<c:set var="cleanSectionList" value="${sectionList}" />
										
										
										<c:if test="${fn:startsWith(cleanClassList, ',')}">
										    <c:set var="cleanClassList" value="${fn:substring(cleanClassList, 1, fn:length(cleanClassList))}" />
										</c:if>
										
										<c:if test="${fn:startsWith(cleanSectionList, ',')}">
										    <c:set var="cleanSectionList" value="${fn:substring(cleanSectionList, 1, fn:length(cleanSectionList))}" />
										</c:if>
										
										<!-- convert to arrays -->
										<c:set var="classes" value="${fn:split(cleanClassList, ',')}" />
										<c:set var="sections" value="${fn:split(cleanSectionList, ',')}" />
										
										<!-- cross product -->
										<c:forEach items="${classes}" var="classItem">

    <!-- Class without section -->
    <div class="checkbox-item">
        <label class="labelClass" style="font-weight: bold; color: #325F6D;">
            <input type="checkbox" class="chcktbl1" name="classsearch"
                   value="${classItem}--">
            ${classItem}
        </label>
    </div>

    <!-- Class with sections -->
   <%--  <c:forEach items="${sections}" var="sectionItem">
        <div class="checkbox-item">
            <label class="labelClass" style="font-weight: bold; color: #325F6D;">
                <input type="checkbox" class="chcktbl1" name="classsearch"
                       value="${sectionItem}">
                ${sectionItem}
            </label>
        </div>
    </c:forEach> --%>

</c:forEach>

										


									</div>


							</td>
							<td>
							<c:forEach items="${sections}" var="sectionItem">
        <div class="checkbox-item">
            <label class="labelClass" style="font-weight: bold; color: #325F6D;">
                <input type="checkbox" class="chcktbl1" name="secsearch"
                       value="${sectionItem}">
                ${sectionItem}
            </label>
        </div>
    </c:forEach>
							</td>
							
						</tr>

						<tr>
							<td><br /></td>

						</tr>
						
						<tr>
							<td class="alignRight">Academic Year &nbsp;</td>
							<td>
								<label> <select name="academicyear" id="academicyear" required
									style="width: 258px;border-radius: 4px;background: white;height: 28px;">
										<option selected>${currentAcademicYear}</option>
										<c:forEach var="year" items="${previousAcademicYears}">
        										<option value="${year}">${year}</option>
    									</c:forEach>
										<!-- <option>2025/26</option>
										<option>2024/25</option>
										<option>2023/24</option>
										<option>2022/23</option>
										<option>2021/22</option>
										<option>2020/21</option>
										<option>2019/20</option>
										<option>2018/19</option>
										<option>2017/18</option>
										<option>2016/17</option>
										<option>2015/16</option>
										<option>2014/15</option>
										<option>2013/14</option>
										<option>2012/13</option>
										<option>2011/12</option>
										<option>2010/11</option>
										<option>2009/10</option>
										<option>2008/09</option>
										<option>2007/08</option>
										<option>2006/07</option>
										<option>2005/06</option>
										<option>2004/05</option>
										<option>2003/04</option>
										<option>2002/03</option>
										<option>2001/02</option>
										<option>2000/01</option> -->										
								</select>

							</label> 	
							</td>
						</tr>

						<tr>
							<td><br /></td>

						</tr>
						

						<tr>

							<td></td>

							<!-- <td width="30%" class="alignRight">&nbsp;</td> -->
							<td align="center">&nbsp;&nbsp;&nbsp;&nbsp;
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
						<th class="headerText"><input type="checkbox" id="chckHead" /></th>
						<th class="headerText">Sl.No</th>
						<th title="click to sort" class="headerText">UID</th>
						<th title="click to sort" class="headerText">Admission Number</th>
						<th title="click to sort" class="headerText">Name&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;</th>
						<th title="click to sort" class="headerText">Father Name</th>
						<th title="click to sort" class="headerText">Contact Number</th>
						<th title="click to sort" class="headerText">Class &
							Sec&nbsp;</th>
							<th title="click to sort" class="headerText">Promoted Year</th>
							<th title="click to sort" class="headerText">Admission Year</th>
						<th title="click to sort" class="headerText">Admission Date</th>
						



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
								<td class="dataText">${status.index+1}</td>
								<td class="dataTextInActive"><a class="dataTextInActive"
								href="/nationaleducationsociety/StudentProcess/ViewDetails?id=<c:out value='${Parents.student.sid}'/>&urlbranchid=<c:out value='${Parents.student.branchid}'/>"><c:out
										value="${Parents.student.studentexternalid}" /></a></td>
							<td class="dataTextInActive"><a class="dataTextInActive"
								href="/nationaleducationsociety/StudentProcess/ViewDetails?id=<c:out value='${Parents.student.sid}'/>&urlbranchid=<c:out value='${Parents.student.branchid}'/>"><c:out
										value="${Parents.student.admissionnumber}" /></a></td>
							<td class="dataText"><c:out value="${Parents.student.name}" /></td>
							<td class="dataText"><c:out value="${Parents.fathersname}" /></td>
							<td class="dataText"><c:out value="${Parents.contactnumber}" /></td>
							<td class="dataText"><c:out
									value="${Parents.student.classstudying}" /></td>
									<td class="dataText"><c:out
									value="${Parents.student.promotedyear}" /></td>
									<td class="dataText"><c:out
									value="${Parents.student.yearofadmission}" /></td>
							<td class="dataText"><c:out
									value="${Parents.student.admissiondate}" /></td>


						</tr>
					</c:forEach>
				</tbody>
				<tfoot>
					<tr>
													
						<td class="footerTD" colspan="2"> &nbsp;
						
						<input value="Export"
							type="submit" id="export"/>
							<input value="Print"
							type="submit" id="print"/></td>
							
							

					</tr>
				</tfoot>
			</table>

		</div>


	</form>

</body>
</html>
