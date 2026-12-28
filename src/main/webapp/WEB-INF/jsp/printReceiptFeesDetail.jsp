<%-- 
    Document   : ${name}
    Created on : ${date}, ${time}
    Author     : ${user}
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/functions" prefix="fn"%>
<!DOCTYPE html>
<html>
<head>
<title>Duplicate FEES RECEIPT</title>
<style type="text/css">
* {
    box-sizing: border-box;
}

@page {
    size: A4 portrait;
    margin: 0;
}

body {
    margin: 0;
    padding: 0;
    text-align: center;
    font-family: Tahoma, sans-serif;
}

/* Full A4 container (296mm avoids 1px overflow onto a blank 2nd page) */
.a4-page {
    width: 210mm;
    height: 296mm;
    margin: 0 auto;
    display: flex;
    flex-direction: column;
}

/* Exactly half of A4 */
.receipt-half {
    height: 148mm;
    width: 100%;
    padding: 8mm 10mm;
    display: flex;
    flex-direction: column;
    page-break-inside: avoid;
}

/* Dotted cut line right at the center of the A4 page */
.receipt-half.top-half {
    border-bottom: 1.5px dotted #000;
}

/* Rounded receipt border that fills the fixed half-page */
.receipt-box {
    border: 1px solid #000;
    border-radius: 15px;
    height: 100%;
    display: flex;
    flex-direction: column;
    overflow: hidden;
}

/* Middle section expands/shrinks so footer stays pinned to the bottom */
.particulars-section {
    flex: 1;
    overflow: hidden;
}

.footer-section {
    margin-top: auto;
    padding-bottom: 4px;
}

.dataText {
    font-family: Tahoma, sans-serif;
    color: black;
    font-size: 12px;
    letter-spacing: normal;
    text-align: center;
}

.headerText {
    font-family: Tahoma, sans-serif;
    font-size: 14px;
    color: black;
    font-weight: normal;
    height: 22px;
    vertical-align: middle;
    text-align: center;
}

.dataTextBoldLeft {
    font-weight: normal;
    font-family: Tahoma, sans-serif;
    color: black;
    font-size: 13px;
    letter-spacing: normal;
    text-align: left;
}

.dataTextBoldCenter {
    font-weight: normal;
    font-family: Tahoma, sans-serif;
    color: black;
    font-size: 22px;
    letter-spacing: normal;
    text-align: center;
}

.addressLine {
    font-weight: normal;
    font-family: Arial, sans-serif;
    color: black;
    font-size: 14px;
    letter-spacing: normal;
    text-align: center;
}

hr {
    margin: 2px 0;
    border: 0;
    border-top: 1px solid #000;
}

@media print {
    .header, .hide {
        visibility: hidden;
    }
    body {
        margin: 0;
        padding: 0;
    }
}

* {
    box-sizing: border-box;
}

.copy-label {
    display: block;
    text-align: center;
    font-size: 12px;
    font-weight: bold;
    margin-bottom: 3px;
}

.receipt-box {
    border: 1px solid #000;
    border-radius: 15px;
    flex: 1;
    display: flex;
    flex-direction: column;
    overflow: hidden;
}
</style>
</head>

<body>
<form method="post" style="margin: 0; padding: 0;">
    <div class="a4-page">

        <!-- ================= RECEIPT 1 (TOP HALF) ================= -->
        <div class="receipt-half top-half">
        <label class="copy-label">School Copy</label>
            <div class="receipt-box">
                <!-- Header & Student Info -->
                <div class="top-section">
                    <table style="border-collapse: collapse; margin: 4px auto;">
                        <tr>
                            <td><img src="/nationaleducationsociety/images/nationaleducationsociety${branchid}.jpg" width="65" height="72"/></td>
                            <td>
                                <label class="dataTextBoldCenter" style="text-transform: uppercase;">${branchname}</label><br>
                                <label class="addressLine">${branchaddress}</label><br>
                                <label class="addressLine">Contact: ${branchcontact}</label><br>
                                <label class="addressLine">Duplicate Receipt</label>
                            </td>
                        </tr>
                    </table>

                    <hr>

                    <table width="100%" style="padding: 4px 8px;">
                        <tr>
                            <td class="dataTextBoldLeft" style="width: 45%;">Student Name:&nbsp;<label style="text-transform: capitalize;"><c:out value="${student.name}" /></label></td>
                            <td class="dataTextBoldLeft">UID:&nbsp;<c:out value="${student.studentexternalid}" /></td>
                            <td class="dataTextBoldLeft">Receipt No:&nbsp;<c:out value="${receiptinfo.branchreceiptnumber}" /></td>
                            <td class="dataTextBoldLeft">Year:&nbsp;<c:out value="${receiptinfo.academicyear}" /></td>
                        </tr>
                        <tr>
                            <td class="dataTextBoldLeft" style="width: 45%;">Father's Name:&nbsp;<label style="text-transform: capitalize;"><c:out value="${parents.fathersname}" /></label></td>
                            <td class="dataTextBoldLeft">Class:&nbsp;<c:out value="${receiptinfo.classsec}" /></td>
                            <td class="dataTextBoldLeft" colspan="2">Date:&nbsp;<c:out value="${receiptdate}" /></td>
                        </tr>
                    </table>

                    <hr>
                </div>

                <!-- Particulars (Flexible Height) -->
                <div class="particulars-section">
                    <table width="100%" border="0" style="border-collapse: collapse;">
                        <tr>
                            <td class="headerText" style="width: 65%;">Particulars</td>
                            <td class="headerText" style="width: 35%;">Fees Amount</td>
                        </tr>
                        <tr>
                            <td colspan="2"><hr></td>
                        </tr>
                        <c:forEach items="${feescatmap}" var="feescatmap">
                            <tr>
                                <td class="dataText"><c:out value="${feescatmap.key}" /></td>
                                <td class="dataText">Rs. <c:out value="${feescatmap.value}" /></td>
                            </tr>
                        </c:forEach>
                        <c:if test="${receiptinfo.fine > 0}">
                            <tr>
                                <td class="dataText"><c:out value="Fine" /></td>
                                <td class="dataText">Rs. <c:out value="${receiptinfo.fine}" /></td>
                            </tr>
                        </c:if>
                        <c:if test="${receiptinfo.misc > 0}">
                            <tr>
                                <td class="dataText"><c:out value="Misc" /></td>
                                <td class="dataText">Rs. <c:out value="${receiptinfo.misc}" /></td>
                            </tr>
                        </c:if>
                    </table>
                </div>

                <!-- Totals & Signatures (Pinned to Bottom) -->
                <div class="footer-section">
                    <table width="100%" border="0" style="border-collapse: collapse;">
                        <tr><td colspan="3"><hr></td></tr>
                        <tr>
                            <td class="headerText"></td>
                            <td class="headerText"></td>
                            <td class="headerText" style="text-align: right; padding-right: 30px;">
                                <label style="font-weight: bold;">Total:</label>&nbsp;&nbsp;&nbsp;Rs. <c:out value="${receiptinfo.totalamount}" />
                            </td>
                        </tr>
                        <tr><td colspan="3"><hr></td></tr>
                      <%--  <tr>
                            <td class="headerText">Total Fees: Rs. ${totalfees}</td>
                            <td class="headerText">Total fees paid: Rs. ${sumoffees}</td>
                            <td class="headerText">Total fees Due: Rs. ${dueamount}</td>
                        </tr> --%>
                        <tr><td colspan="3"><hr></td></tr>
                    </table>

                    <table width="100%" border="0">
                        <tr style="font-size: 12px;">
                            <td align="left" style="padding-left: 20px;">In Words: <label style="text-transform: capitalize;">Rupees <c:out value="${grandTotal}" /><c:out value="${duplicate}" /></label></td>
                        </tr>
                        <tr style="font-size: 12px;">
                            <td align="left" style="padding-left: 20px;">Note: Fees once deposited will not be refunded under any Circumstances</td>
                        </tr>
                    </table>

                    <table width="100%" border="0" style="margin-top: 6px;">
                        <tr style="font-size: 12px;">
                            <td align="left" style="padding-left: 20px;">
                                Payment Mode:&nbsp;${receiptinfo.paymenttype}<br><br>
                                Cashier Name: <label style="text-transform: capitalize;">
                                <c:choose>
								    <c:when test="${username == 'imran'}">
								        Mohammed Imran Ahmed
								    </c:when>
								    <c:when test="${username == 'misbah'}">
								        MD Misbahuddin Inamdar
								    </c:when>
								    <c:otherwise>
								        ${username}
								    </c:otherwise>
								</c:choose>&nbsp;&nbsp;&nbsp;</label>
                                Date&nbsp;:&nbsp;${receiptdate} <br>${narrationreceipt}
                            </td>
                            <td>Received with thanks,<br><br>Cashier/Accountant</td>
                        </tr>
                    </table>
                </div>
            </div>
        </div>

        <!-- ================= RECEIPT 2 (BOTTOM HALF) ================= -->
        <div class="receipt-half bottom-half">
        <label class="copy-label">Student Copy</label>
            <div class="receipt-box">
                <!-- Header & Student Info -->
                <div class="top-section">
                    <table style="border-collapse: collapse; margin: 4px auto;">
                        <tr>
                            <td><img src="/nationaleducationsociety/images/nationaleducationsociety${branchid}.jpg" width="65" height="72"/></td>
                            <td>
                                <label class="dataTextBoldCenter" style="text-transform: uppercase;">${branchname}</label><br>
                                <label class="addressLine">${branchaddress}</label><br>
                                <label class="addressLine">Contact: ${branchcontact}</label><br>
                                <label class="addressLine">Duplicate Receipt</label>
                            </td>
                        </tr>
                    </table>

                    <hr>

                    <table width="100%" style="padding: 4px 8px;">
                        <tr>
                            <td class="dataTextBoldLeft" style="width: 45%;">Student Name:&nbsp;<label style="text-transform: capitalize;"><c:out value="${student.name}" /></label></td>
                            <td class="dataTextBoldLeft">UID:&nbsp;<c:out value="${student.studentexternalid}" /></td>
                            <td class="dataTextBoldLeft">Receipt No:&nbsp;<c:out value="${receiptinfo.branchreceiptnumber}" /></td>
                            <td class="dataTextBoldLeft">Year:&nbsp;<c:out value="${receiptinfo.academicyear}" /></td>
                        </tr>
                        <tr>
                            <td class="dataTextBoldLeft" style="width: 45%;">Father's Name:&nbsp;<label style="text-transform: capitalize;"><c:out value="${parents.fathersname}" /></label></td>
                            <td class="dataTextBoldLeft">Class:&nbsp;<c:out value="${receiptinfo.classsec}" /></td>
                            <td class="dataTextBoldLeft" colspan="2">Date:&nbsp;<c:out value="${receiptdate}" /></td>
                        </tr>
                    </table>

                    <hr>
                </div>

                <!-- Particulars (Flexible Height) -->
                <div class="particulars-section">
                    <table width="100%" border="0" style="border-collapse: collapse;">
                        <tr>
                            <td class="headerText" style="width: 65%;">Particulars</td>
                            <td class="headerText" style="width: 35%;">Fees Amount</td>
                        </tr>
                        <tr>
                            <td colspan="2"><hr></td>
                        </tr>
                        <c:forEach items="${feescatmap}" var="feescatmap">
                            <tr>
                                <td class="dataText"><c:out value="${feescatmap.key}" /></td>
                                <td class="dataText">Rs. <c:out value="${feescatmap.value}" /></td>
                            </tr>
                        </c:forEach>
                        <c:if test="${receiptinfo.fine > 0}">
                            <tr>
                                <td class="dataText"><c:out value="Fine" /></td>
                                <td class="dataText">Rs. <c:out value="${receiptinfo.fine}" /></td>
                            </tr>
                        </c:if>
                        <c:if test="${receiptinfo.misc > 0}">
                            <tr>
                                <td class="dataText"><c:out value="Misc" /></td>
                                <td class="dataText">Rs. <c:out value="${receiptinfo.misc}" /></td>
                            </tr>
                        </c:if>
                    </table>
                </div>

                <!-- Totals & Signatures (Pinned to Bottom) -->
                <div class="footer-section">
                    <table width="100%" border="0" style="border-collapse: collapse;">
                        <tr><td colspan="3"><hr></td></tr>
                        <tr>
                            <td class="headerText"></td>
                            <td class="headerText"></td>
                            <td class="headerText" style="text-align: right; padding-right: 30px;">
                                <label style="font-weight: bold;">Total:</label>&nbsp;&nbsp;&nbsp;Rs. <c:out value="${receiptinfo.totalamount}" />
                            </td>
                        </tr>
                        <tr><td colspan="3"><hr></td></tr>
                       <%--  <tr>
                            <td class="headerText">Total Fees: Rs. ${totalfees}</td>
                            <td class="headerText">Total fees paid: Rs. ${sumoffees}</td>
                            <td class="headerText">Total fees Due: Rs. ${dueamount}</td>
                        </tr> --%>
                        <tr><td colspan="3"><hr></td></tr>
                    </table>

                    <table width="100%" border="0">
                        <tr style="font-size: 12px;">
                            <td align="left" style="padding-left: 20px;">In Words: <label style="text-transform: capitalize;">Rupees <c:out value="${grandTotal}" /><c:out value="${duplicate}" /></label></td>
                        </tr>
                        <tr style="font-size: 12px;">
                            <td align="left" style="padding-left: 20px;">Note: Fees once deposited will not be refunded under any Circumstances</td>
                        </tr>
                    </table>

                    <table width="100%" border="0" style="margin-top: 6px;">
                        <tr style="font-size: 12px;">
                            <td align="left" style="padding-left: 20px;">
                                Payment Mode:&nbsp;${receiptinfo.paymenttype}<br><br>
                                Cashier Name: <label style="text-transform: capitalize;">
                                <c:choose>
								    <c:when test="${username == 'imran'}">
								        Mohammed Imran Ahmed
								    </c:when>
								    <c:when test="${username == 'misbah'}">
								        MD Misbahuddin Inamdar
								    </c:when>
								    <c:otherwise>
								        ${username}
								    </c:otherwise>
								</c:choose>&nbsp;&nbsp;&nbsp;</label>
                                Date&nbsp;:&nbsp;${receiptdate}<br>${narrationreceipt}
                            </td>
                            <td>Received with thanks,<br><br>Cashier/Accountant</td>
                        </tr>
                    </table>
                </div>
            </div>
        </div>

    </div>
</form>
</body>
</html>
