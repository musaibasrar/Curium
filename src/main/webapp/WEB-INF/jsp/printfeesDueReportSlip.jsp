<%-- 
    Document   : Print Fee Dues Payment Slip
    Created on : Nov 11 2026, 7:10 PM
    Author     : Musaib
--%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="java.util.LinkedHashMap"%>
<%@page import="java.util.Map"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/functions" prefix="fn"%>
<!DOCTYPE html>
<html>
<head>
<title>Print Fee Dues Reminder</title>
<style type="text/css">
    * {
        box-sizing: border-box;
    }

    body {
        font-family: Arial, Helvetica, sans-serif;
        margin: 0;
        padding: 10px;
        background-color: #f4f4f4;
        color: #000000;
    }

    /* Non-printable toolbar for quick editing & printing */
    .no-print-toolbar {
        max-width: 210mm;
        margin: 0 auto 10px auto;
        padding: 8px 12px;
        background: #1a3a54;
        color: #ffffff;
        border-radius: 6px;
        display: flex;
        justify-content: space-between;
        align-items: center;
        font-size: 13px;
    }

    .no-print-toolbar button {
        background: #ffffff;
        color: #1a3a54;
        border: none;
        padding: 6px 14px;
        font-weight: bold;
        border-radius: 4px;
        cursor: pointer;
    }

    /* Full-width A4 single-column stack (6 slips per A4 page) */
    .slips-stack {
        display: flex;
        flex-direction: column;
        gap: 3mm;
        width: 200mm;
        margin: 0 auto;
        background: #ffffff;
    }

    .reminder-slip {
        width: 100%;
        min-height: 44mm;
        border: 1.5px solid #000000;
        padding: 6px 14px;
        display: flex;
        flex-direction: column;
        justify-content: space-between;
        background-color: #ffffff;
        page-break-inside: avoid;
        break-inside: avoid;
    }

    /* Forces a new page after every 6th slip */
    .page-break {
        display: none;
    }

    /* Header Section */
    .slip-header-row {
        display: flex;
        justify-content: space-between;
        align-items: flex-end;
        margin-bottom: 3px;
    }

    .header-spacer {
        width: 25%;
    }

    .slip-header {
        width: 50%;
        text-align: center;
        line-height: 1.2;
    }

    .school-title {
        font-size: 17px;
        font-weight: bold;
        margin: 0;
    }

    .notice-heading {
        font-size: 15px;
        font-weight: bold;
        margin: 1px 0 0 0;
    }

    .date-row {
        width: 25%;
        text-align: right;
        font-size: 13.5px;
        font-weight: bold;
    }

    /* Middle Two-Column Content across full width */
    .slip-body {
        display: flex;
        justify-content: space-between;
        align-items: flex-start;
        gap: 16px;
        margin-top: 3px;
    }

    .student-info {
        width: 62%;
        font-size: 13.5px;
        line-height: 1.4;
        display: flex;
        justify-content: space-between;
        align-items: flex-end;
    }

    .student-details-left {
        width: 72%;
    }

    .student-info .bold-line {
        font-weight: bold;
    }

    .info-field {
        margin-top: 2px;
    }

    .info-label {
        display: inline-block;
        font-weight: bold;
        min-width: 105px;
    }

    .info-val {
        font-weight: bold;
        text-transform: uppercase;
    }

    .class-line {
        width: 28%;
        text-align: right;
        font-weight: bold;
        font-size: 13.5px;
        padding-bottom: 1px;
    }

    /* Right Side Fee Breakdown */
    .fee-details-box {
        width: 34%;
        font-size: 13px;
    }

    .fee-details-title {
        font-weight: bold;
        text-decoration: underline;
        margin-bottom: 2px;
        font-size: 13.5px;
    }

    .fee-table {
        width: 100%;
        border-collapse: collapse;
    }

    .fee-table td {
        padding: 1px 2px;
        vertical-align: top;
    }

    .fee-table td.amt {
        text-align: right;
        white-space: nowrap;
    }

    .total-row td {
        border-top: 1px solid #000000;
        border-bottom: 1px solid #000000;
        font-weight: bold;
        padding: 2px 2px;
        font-size: 13.5px;
    }

    /* Footer Warning (Editable) + H.M Signature */
    .slip-footer {
        display: flex;
        justify-content: space-between;
        align-items: flex-end;
        margin-top: 6px;
        gap: 8px;
        font-size: 13px;
    }

    .editable-notice {
        font-size: 12.5px;
        line-height: 1.3;
        font-weight: 600;
        width: 85%;
        padding: 1px 2px;
        border: 1px dashed transparent;
    }

    .editable-notice:hover,
    .editable-notice:focus {
        border-color: #4a677d;
        background-color: #fffde7;
        outline: none;
    }

    .hm-sign {
        font-size: 14px;
        font-weight: bold;
        text-align: right;
        white-space: nowrap;
        padding-right: 4px;
    }

    @media print {
        body {
            padding: 0;
            margin: 0;
            background: #ffffff;
        }
        .no-print-toolbar {
            display: none !important;
        }
        @page {
            size: A4 portrait;
            margin: 5mm 5mm;
        }
        .slips-stack {
            display: block;
            width: 100%;
        }
        /* 287mm printable height: 6 x 45mm slips + 5 x 2.5mm gaps */
        .reminder-slip {
            height: 45mm;
            min-height: 45mm;
            overflow: hidden;
            margin-bottom: 2.5mm;
        }
        .page-break {
            display: block;
            height: 0;
            page-break-after: always;
            break-after: page;
        }
        .editable-notice {
            border: none !important;
            background: transparent !important;
        }
    }
</style>

<script type="text/javascript">
    // Syncs edits made to the first slip's warning note across all slips on the page
    function syncWarningText(sourceEl) {
        var allNotices = document.querySelectorAll('.editable-notice');
        for (var i = 0; i < allNotices.length; i++) {
            if (allNotices[i] !== sourceEl) {
                allNotices[i].innerHTML = sourceEl.innerHTML;
            }
        }
    }
</script>
</head>

<body>
<fmt:setLocale value="en_IN" scope="session"/>
<jsp:useBean id="now" class="java.util.Date" />
<fmt:formatDate var="currentDateStr" value="${now}" pattern="dd-MM-yyyy" />

<%-- Format deadline date as dd-MM-yyyy to match slip format --%>
<c:catch var="dateFormatError">
    <fmt:formatDate var="formattedDeadline" value="${deadline}" pattern="dd-MM-yyyy" />
</c:catch>
<c:if test="${not empty dateFormatError or empty formattedDeadline}">
    <c:set var="formattedDeadline" value="${deadline}" />
</c:if>

<div class="no-print-toolbar">
    <span>Tip: Click the bottom notice text on any slip to edit before printing.</span>
    <button type="button" onclick="window.print()">Print Slips</button>
</div>

<form method="post">
    <div class="slips-stack">
        <c:forEach items="${studentfeesreportlist}" var="studentReport" varStatus="status">
            
            <%-- Initialize a LinkedHashMap per student to hold grouped category totals --%>
            <%
                Map<String, Double> groupedFees = new LinkedHashMap<String, Double>();
                pageContext.setAttribute("groupedFees", groupedFees);
            %>
            <c:set var="DueAmount" value="0" />

            <c:forEach items="${studentReport.studentFeesStructure}" var="feeItem">
                <c:set var="catDue" value="${feeItem.feesamount - feeItem.feespaid - feeItem.concession - feeItem.waiveoff}" />
                <c:set var="DueAmount" value="${DueAmount + catDue}" />

                <c:if test="${catDue > 0}">
                    <c:set var="rawCatName" value="${feeItem.feescategory.feescategoryname}" />
                    <%
                        String rawName = (String) pageContext.getAttribute("rawCatName");
                        double amount = ((Number) pageContext.getAttribute("catDue")).doubleValue();

                        if (rawName != null) {
                            // Remove full and abbreviated month names (case-insensitive)
                            String cleanedName = rawName.replaceAll(
                                "(?i)\\b(january|february|march|april|may|june|july|august|september|october|november|december|jan|feb|mar|apr|jun|jul|aug|sep|sept|oct|nov|dec)\\b",
                                ""
                            );
                            // Clean up leftover separators (-, /, :, parentheses) and extra spaces
                            cleanedName = cleanedName.replaceAll("\\(\\s*\\)", "")
                                                     .replaceAll("^[\\s\\-/:]+|[\\s\\-/:]+$", "")
                                                     .replaceAll("\\s{2,}", " ")
                                                     .trim();

                            if (cleanedName.isEmpty()) {
                                cleanedName = rawName.trim();
                            }

                            // Match existing category name (case-insensitive) and sum fees
                            String matchedKey = null;
                            for (String existingKey : groupedFees.keySet()) {
                                if (existingKey.equalsIgnoreCase(cleanedName)) {
                                    matchedKey = existingKey;
                                    break;
                                }
                            }

                            if (matchedKey != null) {
                                groupedFees.put(matchedKey, groupedFees.get(matchedKey) + amount);
                            } else {
                                groupedFees.put(cleanedName, amount);
                            }
                        }
                    %>
                </c:if>
            </c:forEach>

            <%-- Only print reminder slips for students with pending dues --%>
            <c:if test="${DueAmount > 0}">
                <div class="reminder-slip">
                    
                    <!-- Top Header -->
                    <div class="slip-header-row">
                        <div class="header-spacer"></div>
                        <div class="slip-header">
                            <div class="school-title"><c:out value="${branchname}" /></div>
                            <div class="notice-heading">Fee Reminder</div>
                        </div>
                        <div class="date-row">Date. <c:out value="${currentDateStr}" /></div>
                    </div>

                    <!-- Middle Body: Student Info (Left) & Fee Breakdown (Right) -->
                    <div class="slip-body">
                        <div class="student-info">
                            <div class="student-details-left">
                                <div class="bold-line">Dear Parents,</div>
                                <div class="bold-line">Pay the Fee Due of your child</div>
                                
                                <div class="info-field">
                                    <span class="info-label">Name:</span>
                                    <span class="info-val"><c:out value="${studentReport.parents.student.name}" /></span>
                                </div>
                                <div class="info-field">
                                    <span class="info-label">Fathers Name:</span>
                                    <span class="info-val"><c:out value="${studentReport.parents.fathersname}" /></span>
                                </div>
                            </div>
                            <div class="class-line">
                                Class:-<c:out value="${fn:replace(studentReport.parents.student.classstudying, '--', '-')}" />
                            </div>
                        </div>

                        <div class="fee-details-box">
                            <div class="fee-details-title">Fee Due Details</div>
                            <table class="fee-table">
                                <c:forEach items="${groupedFees}" var="entry">
                                    <tr>
                                        <td><c:out value="${entry.key}" />:</td>
                                        <td class="amt">
                                            <fmt:formatNumber type="number" groupingUsed="false" maxFractionDigits="0" value="${entry.value}" />
                                        </td>
                                    </tr>
                                </c:forEach>
                                <tr class="total-row">
                                    <td>Total Balance:</td>
                                    <td class="amt">
                                        <fmt:formatNumber type="number" groupingUsed="false" maxFractionDigits="0" value="${DueAmount}" />
                                    </td>
                                </tr>
                            </table>
                        </div>
                    </div>

                    <!-- Bottom Footer: Editable Warning & H.M -->
                    <div class="slip-footer">
                        <div class="editable-notice" contenteditable="true" oninput="syncWarningText(this)">
                            Pay the fee before Date. <c:out value="${formattedDeadline}" /><br/>
                            otherwise he/she will not be allowed to sit in the class
                        </div>
                        <div class="hm-sign">H.M</div>
                    </div>

                </div>
            </c:if>

        </c:forEach>
    </div>
</form>
</body>
</html>