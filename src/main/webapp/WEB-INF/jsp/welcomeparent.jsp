<%-- 
  Document   : Dash Board
  Created on : Jan 13, 2012, 12:21:03 PM
  Author     : Musaib
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
		<meta name="viewport" content="width=device-width, initial-scale=1.0">
        <title>Dash Board</title>
        <script src="/nationaleducationsociety/js/Chart.min.js"></script>
         <link rel="stylesheet" href="/nationaleducationsociety/css/bootstrap.min.css">
        <script src="/nationaleducationsociety/js/jquery.min.js"></script>
        <script src="/nationaleducationsociety/js/bootstrap.min.js"></script>
        <script src="/nationaleducationsociety/js/popper.min.js"></script>
    </head>
    
	<style type="text/css">

		@font-face {
		  font-family: "IBMPlexSans";
  		  src: url("/nationaleducationsociety/fonts/IBMPlexSans-Regular.ttf");
		}

		#rcorners1 {
		  border-radius: 25px;
		  border: 0px solid;
		  padding: 10px; 
		  width: 340px;
		  height: 80px; 
		  box-shadow: 0 4px 8px 0 rgba(0, 0, 0, 0.2), 0 6px 20px 0 rgba(0, 0, 0, 0.19);
		}
		
		
		#labelname {
		 	font-family: IBMPlexSans;
		 	font-size: 14px;
		}
		
		#labelnumber {
		 	font-family: IBMPlexSans;
		 	font-size: 14px;
		}
		
			a:link {
                color: black;
                text-decoration: none;
                font-family: arial;
                font-size: 14px;
            }
            a:active {
                color: #ef5b00;
                text-decoration: underline;
            }
            
			a:hover {
				text-decoration: underline;
			}
		
	</style>    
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
    	

	<!-- <div style="padding-left: 20px;height: 10px;">
		<table style="align-self: left;">
			<tr>
				<td height="50px;"></td>
			</tr>

		</table>
	</div> -->
	
	<div class="row" style="padding-left: 150px;">
						<h2><img border="0" style="vertical-align: text-bottom;height: 80px;width: 80px;" alt="ideoholic" src="/nationaleducationsociety/images/nationaleducationsociety${branchid}.png"></h2>
	</div>
	
	<div class="row" style="padding-left: 35px;">
        	<div class="col" style="padding-bottom: 20px;">
        			<div style="background-color:#ffffff">
        			
        			<table>
        				<tr>
        					<td style="padding-left:10px;padding-top:1px;">
        					
        					 <c:choose>
                                <c:when test="${todaysAttendance eq 'P'}">
                                    <a target="mainFrame" style="color:#01739d;font-size:24px;"> <img
									src="/nationaleducationsociety/images/studentattendance.svg" width="40" height="40"
									alt="Student Profile" style="vertical-align: bottom;" />Today's Attendance:${todaysAttendance}
									</a>
                                </c:when>
                                <c:otherwise>
                                    <a target="mainFrame" style="color:#be2900;font-size:24px;"> <img
									src="/nationaleducationsociety/images/studentabsent.svg" width="40" height="40"
									alt="Student Profile" style="vertical-align: bottom;" />Today's Attendance:${todaysAttendance}
									</a>
                                </c:otherwise>
                            </c:choose>
        					</td>
        				</tr>
        			</table>
        			</div>
        	</div>
     </div>
     
	<div class="row" style="padding-left: 20px;">
        	<div class="col" style="padding-bottom: 40px;">
        			<div id="rcorners1" style="background-color:#243664">
        			
        			<table>
        				<tr>
        					<td style="padding-left:10px;padding-top:1px;">
        					<a target="mainFrame" style="color:#ffffff;font-size:34px;"
								href="/nationaleducationsociety/StudentProcess/ViewDetailsbyexternalid?id=${username}&urlbranchid=${branchid}"> <img
									src="/nationaleducationsociety/images/studentprofile.svg" width="50" height="50"
									alt="Student Profile" style="vertical-align: bottom;" />Student Profile
							</a>
        					</td>
        				</tr>
        			</table>
        			</div>
        	</div>
     </div>
     
     <div class="row" style="padding-left: 20px;">
        	
        	<div class="col" style="padding-bottom: 40px;">
        			<div id="rcorners1" style="background-color:#FF914D">
        			
        			<table>
        				<tr>
        					<td style="padding-left:10px;padding-top:1px;">
        					<a target="mainFrame" style="color:#ffffff;font-size: 34px;"
								href="/nationaleducationsociety/DiaryProcess/viewDiaryStudentParent?id=${username}&urlbranchid=${branchid}"> <img
									src="/nationaleducationsociety/images/diary.svg" width="50" height="50"
									alt="Student Profile" style="vertical-align: bottom;" />Class Diary
							</a>
        					</td>
        				</tr>
        			</table>
        			</div>
        	</div>
        	</div>
        	
        	<div class="row" style="padding-left: 20px;">
        	<div class="col" style="padding-bottom: 40px;">
        			<div id="rcorners1" style="background-color:#FFCC00">
        			
        			<table>
        				<tr>
        					<td style="padding-left:10px;padding-top:1px;">
        					<a target="mainFrame" style="color:#ffffff;font-size:34px;"
								href="/nationaleducationsociety/StudentProcess/ViewFeesDetailsbyexternalid?id=${username}&urlbranchid=${branchid}"> <img
									src="/nationaleducationsociety/images/fees.svg" width="50" height="50"
									alt="Student Profile" style="vertical-align: bottom;" />Fees
							</a>
        					</td>
        				</tr>
        			</table>
        			</div>
        	</div>
        	</div>
        	
        	<div class="row" style="padding-left: 20px;">
        	<div class="col" style="padding-bottom: 40px;">
        			<div id="rcorners1" style="background-color:#90CCB8">
        			
        			<table>
        				<tr>
        					<td style="padding-left:10px;padding-top:1px;">
        					<a target="mainFrame" style="color:#ffffff;font-size:34px;"
								href="/nationaleducationsociety/MarksDetailsProcess/generateReportParent?id=${username}"> <img
									src="/nationaleducationsociety/images/progressreport.svg" width="50" height="50"
									alt="Student Profile" style="vertical-align: bottom;" />Progress Report
							</a>
        					</td>
        				</tr>
        			</table>
        			</div>
        	</div>
        	</div>
        	<div class="row" style="padding-left: 20px;">
        	<div class="col" style="padding-bottom: 40px;">
        			<div id="rcorners1" style="background-color:#9D0176">
        			
        			<table>
        				<tr>
        					<td style="padding-left:10px;padding-top:1px;">
        					<a target="mainFrame" style="color:#ffffff;font-size:34px;"
								href="/nationaleducationsociety/StudentDiaryProcess/viewDiaryStudentParent?id=${username}&urlbranchid=${branchid}"> <img
									src="/nationaleducationsociety/images/logbook.svg" width="50" height="50"
									alt="Logbook" style="vertical-align: bottom;" />Logbook
							</a>
        					</td>
        				</tr>
        			</table>
        			</div>
        	</div>
        	</div>
        	 <div class="row" style="padding-left: 20px;">
		       	<div class="col" style="padding-bottom: 40px;">
        			<div id="rcorners1" style="background-color:#14a2c6">
        			
        			<table>
        				<tr>
        					<td style="padding-left:10px;padding-top:1px;">
        					<a target="mainFrame" style="color:#ffffff;font-size:34px;"
								href="/nationaleducationsociety/EventProcess/viewCalendar"> <img
									src="/nationaleducationsociety/images/viewcalendar.png" width="50" height="50"
									alt="calendar" style="vertical-align: bottom;" />Calendar
							</a>
        					</td>
        				</tr>
        			</table>
        			</div>
        	</div>
        	</div>
        	<div class="row" style="padding-left: 20px;">
        	
        	<div class="col" style="padding-bottom: 40px;">
        			<div id="rcorners1" style="background-color:#be2900">
        			
        			<table>
        				<tr>
        					<td style="padding-left:10px;padding-top:1px;">
        					<a target="mainFrame" style="color:#ffffff;font-size: 34px;"
								href="/nationaleducationsociety/changePassword?id=${username}&urlbranchid=${branchid}">  <img
									src="/nationaleducationsociety/images/changepasswordlogo.png" width="50" height="50"
									alt="Change Password" style="vertical-align: bottom;" />Change Pwd
							</a>
        					</td>
        				</tr>
        			</table>
        			</div>
        	</div>
        	</div>
        	
        	<div class="row" style="padding-left: 20px;">
        	
        	<div class="col" style="padding-bottom: 40px;">
        			<div id="rcorners1" style="background-color:#cb6be6">
        			
        			<table>
        				<tr>
        					<td style="padding-left:10px;padding-top:1px;">
        					<a target="mainFrame" style="color:#ffffff;font-size: 34px;"
								href="/nationaleducationsociety/AttendanceProcess/viewAttendanceParent?id=${username}&urlbranchid=${branchid}"> <img
									src="/nationaleducationsociety/images/attendance.png" width="50" height="50"
									alt="Student Profile" style="vertical-align: bottom;" /> Attendance
							</a>
        					</td>
        				</tr>
        			</table>
        			</div>
        	</div>
        	</div>
        	 
        </div>
</body>    
</html>