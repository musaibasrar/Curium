<%-- 
    Document   : Print General Ledger Report
    Created on : JAN 13 2021, 9:38 PM
    Author     : Musaib
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/functions" prefix="fn"%>
<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN"
    "http://www.w3.org/TR/html4/loose.dtd">

<html >
<head>
<title>Print Fees Due</title>
<style type="text/css">
<!--
.headerText {
	width: 10px;
	font-family: Tahoma;
	font-size: 12px;
	color: #FFFFFF;
	font-weight: normal;
	width: auto;
	height: 22px;
	vertical-align: middle;
	text-align: center;
}

.headerTextLeft {
	width: 10px;
	font-family: Tahoma;
	font-size: 12px;
	color: #FFFFFF;
	font-weight: normal;
	width: auto;
	height: 22px;
	vertical-align: middle;
	text-align: left;
}

.dataTextBold {
	font-weight: bold;
	font-family: Tahoma;
	color: black;
	font-size: 12px;
	letter-spacing: normal;
	text-align: center;
}

.dataTextBoldLeft {
	font-weight: bold;
	font-family: Tahoma;
	color: black;
	font-size: 12px;
	letter-spacing: normal;
	text-align: left;
}

.dataTextBoldCenter {
	font-weight: bold;
	font-family: Tahoma;
	color: black;
	font-size: 18px;
	letter-spacing: normal;
	text-align: center;
}

.addressLine{
	font-weight: bold;
	font-family: ariel;
	color: black;
	font-size: 22px;
	letter-spacing: normal;
	text-align: center;
}

.addressLineTwo{
	font-weight: bold;
	font-family: ariel;
	color: black;
	font-size: 18px;
	letter-spacing: normal;
	text-align: center;
}

.dataText {
	font-family: Tahoma;
	color: black;
	font-size: 12px;
	letter-spacing: normal;
	text-align: center;
}
-->
.datatable {
    font-family: arial, sans-serif;
    border-collapse: collapse;
    width: 100%;
}

.datatd, .datath {
    border: 1px solid #000000;
    text-align: left;
    padding: 8px;
}

.datatdright{
    border: 1px solid #000000;
    text-align: right;
    padding: 8px;
}

.datatdt{
    border: 0px solid #000000;
    text-align: left;
    padding: 8px;
}
.reportheaders{
	font-weight: bold;
	font-size: 12px;

}
.dataTextRight {
	border-radius: 3px;
	font-family: Tahoma;
	color: #4b6a84;
	font-size: 16px;
	letter-spacing: normal;
	text-align: right;
	background-color: #E3EFFF;
}

</style>

<script>
    window.onload = function(){
        window.print();
    }
    
</script>

<!-- <style type="text/css">

        @media print {
            .fontsize { font-size: 15px ;
                        font-weight: bold;
                        font-family: 'Times New Roman';
                        
                        
            }
            .header,.hide { visibility: hidden }
            .bodymargin{
            	margin-top: 0px;
                margin-left: 0px ;
                margin-right: 0px;
            }
            
        }
        
        @page {
              size: auto;   /* auto is the current printer page size */
           	  margin: 0mm;  /* this affects the margin in the printer settings */ 
            
        }

        @media screen {
            .fontsize { font-size: 15px;
                        font-weight: bold;
                        font-family: 'Times New Roman'
            }
            .bodymargin{
                margin-left: 0px ;
                margin-right: 0px;
            }
        }
    </style> -->
    
    <style type="text/css">

	

</head>




        @media print {
            .fontsize { font-size: 15px ;
                        font-weight: bold;
                        font-family: 'Times New Roman';
                        
                        
            }
            .header,.hide { visibility: hidden }
            .bodymargin{
                margin-left: 0px ;
                margin-right: 0px;
            }
            
        }
        
        @page {
              
            margin-left:  1cm;
             margin-right: 1cm;
             margin-bottom: 1cm;
             margin-top: 1cm;
             size: auto;
        }

        @media screen {
            .fontsize { font-size: 12px;
                        font-weight: bold;
                        font-family: 'Times New Roman'
            }
            .bodymargin{
                margin-left: 0px ;
                margin-right: 0px;
            }
        }
    </style>




<body style="text-align: center" class="bodymargin">
<fmt:setLocale value="en_IN" scope="session"/>
	<form method="post" class="bodymargin">
		<table width="100%" style="border-collapse: collapse;">
			<tr>
				<td align="center">
				<img src="/nationaleducationsociety/images/nationaleducationsociety${branchid}.jpg" width="100" height="100"/>
				</td>
				<td class="dataTextBoldCenter" style="width: 100%">
				${branchname}<br><br>
				<label class="addressLine">Fees Due Report</label><br>
				<label class="addressLineTwo">${daterangefeescollection}</label><br>
				</td>
			</tr>
	</table>

<TABLE  width="100%" border="1" style="border-collapse:collapse;">
                <tr>

                    <td colspan="4" ></td>

                </tr>
            </TABLE>
		
            <table class="datatable">
            <thead>
 				 <tr>
 				 		<th class=datath>Sl.No.</th>
 				 		<th class="datath">UID</th>
 				 		<th class=datath>Admission Number</th>
						<th class="datath">Student Name</th>
						<th class="datath">Class</th>
						<th class="datath">Father Name</th>
						<th></th>
				       	<th class="datath">Fees Summary</th>
 				 </tr>
 			 </thead>
			<tbody>
					<c:forEach items="${studentfeesreportlist}" var="studentfeesreportlist" varStatus="status">
					<tr class="trClass" style="border-color: #000000" border="1"
							cellpadding="1" cellspacing="1">
							<td class="datatd"><c:out value="${status.index+1}" />
							</td>
							<td class="datatd"><c:out value="${studentfeesreportlist.parents.student.studentexternalid}" />
							</td>
							<td class="datatd"><c:out value="${studentfeesreportlist.parents.student.admissionnumber}" />
							</td>
							<td class="datatd"><c:out	value="${studentfeesreportlist.parents.student.name}" /></td>
							<td class="datatd"><c:out	value="${studentfeesreportlist.parents.student.classstudying}" /></td>
							<td class="datatd"><c:out	value="${studentfeesreportlist.parents.fathersname}" /></td>
							<td>
									<c:set var="DueAmount" value="0" />
									<c:set var="TotalAmount" value="0" />
								<c:forEach items="${studentfeesreportlist.studentFeesStructure}" var="studentfeescatagorydetails">
									<%-- <table>
										<tr>
											<td style="width: 160px;" align="right">
												${studentfeescatagorydetails.feescategory.feescategoryname}:&nbsp;&nbsp;&nbsp;	
											</td>
											<td align="left">
												${studentfeescatagorydetails.feesamount-studentfeescatagorydetails.feespaid - studentfeescatagorydetails.concession - studentfeescatagorydetails.waiveoff}/${studentfeescatagorydetails.feesamount - studentfeescatagorydetails.concession - studentfeescatagorydetails.waiveoff}
											</td>
										</tr>
									</table> --%>
									<c:set var="DueAmount" value="${DueAmount+studentfeescatagorydetails.feesamount-studentfeescatagorydetails.feespaid - studentfeescatagorydetails.concession - studentfeescatagorydetails.waiveoff}" />
									<c:set var="TotalAmount" value="${TotalAmount+(studentfeescatagorydetails.feesamount - studentfeescatagorydetails.concession - studentfeescatagorydetails.waiveoff)}" />
									
									<c:set var="TotalPaidAmount" value="${TotalPaidAmount+studentfeescatagorydetails.feespaid}" />
									<c:set var="TotalDueAmount" value="${TotalDueAmount+(studentfeescatagorydetails.feesamount-studentfeescatagorydetails.feespaid - studentfeescatagorydetails.concession - studentfeescatagorydetails.waiveoff)}" />
									<c:set var="TotalSum" value="${TotalSum+(studentfeescatagorydetails.feesamount - studentfeescatagorydetails.concession - studentfeescatagorydetails.waiveoff)}" />
								     <c:set var="TotalSumper" value="${(TotalPaidAmount/TotalSum)*100}" />
								     <c:set var="TotalDueper" value="${(TotalDueAmount/TotalSum)*100}" />
								</c:forEach>
								<%-- Other fees: only filled by the consolidated fees due report --%>
								<c:forEach items="${studentfeesreportlist.studentOtherFeesStructure}" var="studentotherfeesdetails">
									<c:set var="otherFeesTotal" value="${studentotherfeesdetails.feesamount - studentotherfeesdetails.concession - studentotherfeesdetails.waiveoff}" />
									<c:set var="otherFeesDue" value="${otherFeesTotal - studentotherfeesdetails.feespaid}" />
									<c:set var="DueAmount" value="${DueAmount + otherFeesDue}" />
									<c:set var="TotalAmount" value="${TotalAmount + otherFeesTotal}" />
									<c:set var="TotalPaidAmount" value="${TotalPaidAmount + studentotherfeesdetails.feespaid}" />
									<c:set var="TotalDueAmount" value="${TotalDueAmount + otherFeesDue}" />
									<c:set var="TotalSum" value="${TotalSum + otherFeesTotal}" />
									<c:set var="TotalSumper" value="${(TotalPaidAmount/TotalSum)*100}" />
									<c:set var="TotalDueper" value="${(TotalDueAmount/TotalSum)*100}" />
								</c:forEach>
							</td>
							<td class="datatd">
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
					<tr>
					<td class="dataText"></td>
					<td class="dataText"></td>
					<td class="dataText"></td>
					<td class="dataText"></td>
					<td class="dataText"></td>
					<td class="dataText"></td>
					<td class="dataText"></td>
							<td class="dataTextRight" >
								<label style="color: #eb6000"><b>
									</b>
							</label> 
							</td>
							
							<td class="dataTextRight">
								<label style="color: #eb6000"><b>
								<fmt:formatNumber type="currency"  value="${sumofdetailsfees}" /> 
							</b>
							</label>
							</td>
					</tr>
			</tbody>
				</table>
			
				<br>
			
			<table class="datatable">
						<tr>
					<td class="dataText"></td>
					<td class="dataText"></td>
					<td class="dataText"></td>
							<td class="dataTextRight" >
								<label style="color: #eb6000"><b>
									 Total Amount:</b><label style="color: #eb6000"><b>
								<fmt:formatNumber type="currency"  value="${TotalSum}" /> 
							</b>
							</label>
							</label> 
							</td>
							<td class="dataTextRight" >
								<label style="color: #eb6000"><b>
									 Total Paid Amount:</b><label style="color: #eb6000"><b>
								<fmt:formatNumber type="currency"  value="${TotalPaidAmount}" />  (<fmt:formatNumber value="${TotalSumper}" pattern="0.00" />%)
							</b>
							</label>
							</label> 
							</td>
							<td class="dataTextRight" >
								<label style="color: #eb6000"><b>
									Total Due Amount:</b><label style="color: #eb6000"><b>
								<fmt:formatNumber type="currency"  value="${TotalDueAmount}" /> (<fmt:formatNumber value="${TotalDueper}" pattern="0.00" />%)
							</b>
							</label>
							</label> 
							</td>
					</tr>
				</table>
				
			<div style="page-break-inside: avoid;" align="center">
				<table>
						<tr>
							<td>
								<p><h4>------------- End of The Report ----------</h4></p>
							</td>
						</tr>				
				</table>
			</div>
	</form>
</body>
</html>
