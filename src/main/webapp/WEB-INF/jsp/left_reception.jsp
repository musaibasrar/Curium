<%-- 
Document   : left
Created on : Jan 4, 2012, 3:41:11 PM
Author     : Musaib
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN"
    "http://www.w3.org/TR/html4/loose.dtd">

<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Left</title>
        <script language="JavaScript" src="/littleflower/js/motionpack.js"></script>
        <link rel="stylesheet" href="/littleflower/css/datePicker/jquery-ui-1.8.18.custom.css">
        <link rel="stylesheet" href="/littleflower/css/datePicker/demos.css">
		
        <script type="text/javascript" src="/littleflower/js/datePicker/jquery-1.7.1.js"></script>
        <script type="text/javascript" src="/littleflower/js/datePicker/ui/jquery.ui.core.js"></script>
        <script src="/littleflower/js/datePicker/ui/jquery.ui.widget.js"></script>
        <script src="/littleflower/js/datePicker/ui/jquery.ui.datepicker.js"></script>
        <script src="/littleflower/js/datePicker/ui/jquery.ui.accordion.js"></script>
        <script src="/littleflower/js/datePicker/ui/sliderAccess.js"></script>
        <script src="/littleflower/js/datePicker/ui/jquery-ui-timepicker-addon.js"></script>
        <link href="/littleflower/css/notification/jquery.jnotify.css" rel="stylesheet" type="text/css" />
        <script src="/littleflower/js/notification/jquery.jnotify.js" type="text/javascript"></script>
		<link rel="stylesheet" href="/littleflower/css/font-awesome.css">
        <script type="text/javascript">
            var get;
            function getdata1() {
                var startHour, startMin;
                var tDate = new Date();
                startHour = tDate.getHours();
                startMin = tDate.getMinutes();

                if (typeof XMLHttpRequest != "undefined") {
                    get = new XMLHttpRequest();
                } else if (window.ActiveXObject) {
                    get = new ActiveXObject("Microsoft.XMLHTTP");
                }


                get.onreadystatechange = processdata;
                get.open("POST", "/VisitProcess/getAJaxNextVisit?startHour=" + startHour + "&startMin=" + startMin, true);
                get.send(null);

            }

            function processdata() {
                var id, hourID, patientID, reminderTime, visitTime, rating, name, complaint, link;
                if (get.readyState == 4)
                {
                    if (get.status == 200) {
                        var visits = get.responseXML.getElementsByTagName("Visits")[0];
                        var visitNodes = visits.getElementsByTagName("Visit");
                        for (var i = 0; i < visitNodes.length; i++) {
                            var visit = visitNodes[i];

                            patientID = visit.getElementsByTagName("PatientID")[0].firstChild.nodeValue;
                            visitTime = visit.getElementsByTagName("VisitTime")[0].firstChild.nodeValue;
                            name = visit.getElementsByTagName("PatientName")[0].firstChild.nodeValue;
                            link = "<a target='mainFrame' href='/PatientProcess/viewDetails?id=" + patientID + "'>" + name + "   " + visitTime + "</a>";

                            $(function() {
                                $('#Notification').jnotifyAddMessage({
                                    text: link,
                                    permanent: false,
                                    disappearTime: 30000
                                });

                            });

                        }


                        setTimeout('getdata1();', 60000);


                    }
                }

            }
            /**
             * Comment
             */
            var getExpiringStockCount;
            function getExpiringStock() {
                if (typeof XMLHttpRequest != "undefined") {
                    getExpiringStockCount = new XMLHttpRequest();
                } else if (window.ActiveXObject) {
                    getExpiringStockCount = new ActiveXObject("Microsoft.XMLHTTP");
                }


                getExpiringStockCount.onreadystatechange = processExpiringStockData;
                getExpiringStockCount.open("POST", "/StockProcess/getExpiringStock", true);
                getExpiringStockCount.send(null);

            }
           
            var getDepletingStockCount;
            function getDepletingStock() {
                if (typeof XMLHttpRequest != "undefined") {
                    getDepletingStockCount = new XMLHttpRequest();
                } else if (window.ActiveXObject) {
                    getDepletingStockCount = new ActiveXObject("Microsoft.XMLHTTP");
                }


                getDepletingStockCount.onreadystatechange = processDepletingStockData;
                getDepletingStockCount.open("POST", "/StockProcess/getDepletingStock", true);
                getDepletingStockCount.send(null);

            }
            function processDepletingStockData() {

                if (getDepletingStockCount.readyState == 4)
                {
                    if (getDepletingStockCount.status == 200) {
                        var count = getDepletingStockCount.responseXML.getElementsByTagName("DepletingStockCount")[0];
                        var depletingStockCount = count.childNodes[0].nodeValue;
                        var depletingStock = document.getElementById("depletingStock");
                        depletingStock.innerHTML = " " + depletingStockCount;
                        setTimeout('getDepletingStock();', 60000);


                    }
                }

            }

        </script>
        <script type="text/javascript">
            var req;


            function count() {

                var idField = document.getElementById("userid");
                var url = "AppointmentController";
                if (typeof XMLHttpRequest != "undefined") {
                    req = new XMLHttpRequest();
                } else if (window.ActiveXObject) {
                    req = new ActiveXObject("Microsoft.XMLHTTP");
                }
                reload(req);
                //req.open("POST", url, true);

                //req.send();
                /*req.onreadystatechange = function()
                 {
                 if (req.readyState==4)
                 {
                 if (req.status==200){
                 
                 var count = req.responseXML.getElementsByTagName("count")[0];
                 var childCount=count.childNodes[0].nodeValue;
                 var mdiv = document.getElementById("n1");
                 mdiv.innerHTML=childCount;
                 mdiv.style.visible='block';
                 
                 }
                 }
                 }*/



            }
            function handleRequest() {
                if (req.readyState == 4)
                {
                    if (req.status == 200) {

                        var count = req.responseXML.getElementsByTagName("count")[0];
                        var childCount = count.childNodes[0].nodeValue;
                        var mdiv = document.getElementById("n1");
                        mdiv.innerHTML = childCount;
                        mdiv.style.visible = 'block';

                    }
                }
                setTimeout(function() {
                    reload(req);
                }, 100);
            }



        </script>
        <style>

            .noti_Container {
                position:relative;
                border:1px solid blue; /* This is just to show you where the container ends */
                width:16px;
                height:16px;
                cursor: pointer;
            }
            .noti_bubble {
                position:absolute;
                font-size: 12px;
                top: 450px;
                left: 0px;
                padding-right:2px;
                background-color:transparent;
                color:black;
                font-weight:bold;

                z-index: 2;
                width: 100%;
                height: 16px;
            }
        </style>
        <style>
            body{
                margin:0;
                padding:0;
                background:#FFFFFF;
                font:80% Tahoma;
                color:#555;
                line-height:150%;
                text-align:left;

            }
            /*body{
                margin:0;
                padding:0;
                background:#E6EEF4;
                font:80% Tahoma;
                color:#555;
                line-height:150%;
                text-align:left;

            }*/
            a{
                text-decoration:none;

                color:#cfe0ea;;
            }
            a:hover{
                text-decoration:underline;
                color:#EB6000;
            }
            h1{
                font-size:140%;
                margin:0 20px;
                line-height:80px;	
            }

            #content{margin:0 0px;}
            p{	
                margin:0 auto;
                width:700px;
                padding:1em 0;
            }


            .noti_Container {
                position:relative;
                border:1px solid blue; /* This is just to show you where the container ends */
                width:16px;
                height:16px;
                cursor: pointer;
            }
            .headerTD{
                border-radius:1px;
                background-color:#4b6a84;
                background-image: url("/images/ui-bg_diagonals-small_50_466580_40x40.png");
                color: #FFFFFF;
                font-family: Tahoma;
                font-size: 13px;
                text-transform: uppercase;
                text-align: center;
                font-weight: bold;
                height: 22px;
            }

.sideaccordian{
		
		font-size: 12px;
		/* border: 0px; */
		border-radius: 5px;
		/* border-bottom:  1px solid #010d1c !important; */
}


.ui-state-default, .ui-widget-content .ui-state-default, .ui-widget-header .ui-state-default { border: 1px solid #cccccc; background: #ffffff url(images/ui-bg_glass_100_f6f6f6_1x400.png) 50% 50% repeat-x; font-weight: bold; color: #1c94c4; }
.ui-widget-content {
    border: 1px solid #b6cfe2;
    background: #ffffff;
    color: #222222;
}


        </style>

        <script>
            function f1()
            {
                document.getElementById("n1").style.visibility = 'hidden';
            }
        </script>
        <script type="text/javascript">
            var req;


            function count() {

                var idField = document.getElementById("userid");
                var url = "AppointmentController";
                if (typeof XMLHttpRequest != "undefined") {
                    req = new XMLHttpRequest();
                } else if (window.ActiveXObject) {
                    req = new ActiveXObject("Microsoft.XMLHTTP");
                }
                var url = "AppointmentController";
                req.open("POST", url, true);



                //req.open("POST", url, true);

                req.send();
                req.onreadystatechange = function()
                {
                    if (req.readyState == 4)
                    {
                        if (req.status == 200) {

                            var count = req.responseXML.getElementsByTagName("count")[0];
                            var childCount = count.childNodes[0].nodeValue;
                            var mdiv = document.getElementById("n1");
                            mdiv.innerHTML = childCount;
                            mdiv.style.visible = 'block';

                        }
                    }
                }



            }


            var timer = null;
            function auto_reload()
            {
                alert();
                window.location = '/notication';
            }

        </script>
        <script language="JavaScript">
            var clockID = 0;
            function UpdateClock() {
                if (clockID) {
                    clearTimeout(clockID);
                    clockID = 0;
                }
                var months = ["Jan", "Feb", "Mar", "Apr", "May", "Jun", "Jul", "Aug", "Sep", "Oct", "Nov", "Dec"];
                var tDate = new Date();
                var clockDiv = document.getElementById('clock');
                var hours, min, sec;
                if (tDate.getHours() < 10) {
                    hours = "0" + tDate.getHours();

                }
                else {
                    hours = tDate.getHours();
                }
                if (tDate.getMinutes() < 10) {
                    min = "0" + tDate.getMinutes();

                }
                else {
                    min = tDate.getMinutes();
                }
                if (tDate.getSeconds() < 10) {
                    sec = "0" + tDate.getSeconds();

                }
                else {
                    sec = tDate.getSeconds();
                }
                clockDiv.innerHTML = " " + months[tDate.getMonth()] + " " + tDate.getDate() + " " + tDate.getFullYear() + " "
                        + hours + ":"
                        + min + ":"
                        + sec;

                clockID = setTimeout("UpdateClock()", 1000);
            }
            function StartClock() {
                clockID = setTimeout("UpdateClock()", 1);
            }
            function KillClock() {
                if (clockID) {
                    clearTimeout(clockID);
                    clockID = 0;
                }

            }
            function change(id, image) {
                var img = document.getElementById(id);
                img.src = "/images/" + image;

            }
            
           
        </script>

        <script>
            $(function() {


                $("#container").accordion({
                    collapsible: true,
                    active: false,
                    autoHeight: false,
                    navigation: true
                });


            });
        </script>
    </head>
      <%
//allow access only if session exists
String user = null;
if(session.getAttribute("userAuth") == null){
	response.sendRedirect("/littleflower/UserProcess/sessionTimeOut");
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
    <body onload="StartClock()" onunload="KillClock()">
       <!--  <form name="theClock">

            <div id="clock" class="headerTD"></div>
        </form> -->
	<div class="headerTD" style="width: 95%" ><label style="font-size:14px;">A.Y:&nbsp;<c:out default="" value="${currentAcademicYear}"/></label>
	<br><c:choose>
					    <c:when test="${branchid == 2}">
						Little Flower Public School
					    </c:when>
					    <c:when test="${branchid == 3}">
						Little Flower Pre Primary School
					    </c:when>
					</c:choose></div>

        <div id="container" style="width: 95%" >
            <h5 class="sideaccordian"><a href="#"><i class="fa fa-users"></i>Students</a></h5>
            <div>
                 <a class="menu-link" target="mainFrame" href="/littleflower/StudentProcess/viewAll">View All</a>
                 <a class="menu-link" target="mainFrame" href="/littleflower/StudentProcess/addNew">Add New</a>
                 <a class="menu-link" target="mainFrame" href="/littleflower/StudentProcess/QuickStudentSave">Quick Student Save</a>
                 <a class="menu-link" target="mainFrame" href="/littleflower/AttendanceProcess/viewAttendance">View Attendance</a>
                 <a class="menu-link" target="mainFrame" href="/littleflower/AttendanceProcess/markAttendance">Mark Attendance</a>
                 <a class="menu-link" target="mainFrame" href="/littleflower/attendancemarkselectdate">Mark Monthly Attendance</a>
            </div>
            
            <h5 class="sideaccordian"><a href="#"><i class="fa fa-money"></i>Fees</a></h5>
            <div>
                 <a class="menu-link" target="mainFrame" href="/littleflower/FeesProcess/feesCollect">Fees Collect</a>
                 <a class="menu-link" target="mainFrame" href="/littleflower/FeesProcess/feesStructure">Fees Structure</a>
                 <a class="menu-link" target="mainFrame" href="/littleflower/FeesProcess/otherfeesCollect">Bus Fees Collect</a>
            </div>
            
            <h5 class="sideaccordian"><a href="#"><i class="fa fa-file-text-o"></i>Documents</a></h5>
            <div>
                 <a class="menu-link" target="mainFrame" href="/littleflower/DocumentsProcess/admissionAbstract">Admission Abstract</a>
                 <a class="menu-link" target="mainFrame" href="/littleflower/DocumentsProcess/studentsDetailsBonafide">Bonafide Certificate</a>
                 <a class="menu-link" target="mainFrame" href="/littleflower/DocumentsProcess/studentsDetailsStudyCertificate">Study Certificate</a>
                 <a class="menu-link" target="mainFrame" href="/littleflower/DocumentsProcess/studentsArticleCertificate">Article 371</a>
                 <a class="menu-link" target="mainFrame" href="/littleflower/DocumentsProcess/characterCertificate">Character Certificate</a>
                 <a class="menu-link" target="mainFrame" href="/littleflower/DocumentsProcess/transferCertificate">Transfer Certificate</a>
                 <a class="menu-link" target="mainFrame" href="/littleflower/ExamDetailsProcess/generateHallTicket">Hall Ticket</a>
                 <a class="menu-link" target="mainFrame" href="/littleflower/PeriodProcess/generateTimeTable">Class Time Table</a>
                 <a class="menu-link" target="mainFrame" href="/littleflower/PeriodProcess/generateTeacherTimeTable">Teacher Time Table</a>
            </div>
            
            <h5 class="sideaccordian"><a href="#"><i class="fa fa-pencil-square-o"></i>Exams</a></h5>
            <div>
                 <a class="menu-link" target="mainFrame" href="/littleflower/MarksDetailsProcess/marksEntry">Enter Marks</a>
                 <a class="menu-link" target="mainFrame" href="/littleflower/MarksDetailsProcess/marksEntrySub">Enter Marks All</a>
                 <a class="menu-link" target="mainFrame" href="/littleflower/MarksDetailsProcess/getSubjectsExams">View Marks</a>
                 <a class="menu-link" target="mainFrame" href="/littleflower/MarksDetailsProcess/getSubjectsExamsSub">View Marks All</a>
            </div>
            
            <h5 class="sideaccordian"><a href="#"><i class="fa fa-search"></i>Advance Search</a></h5>
            <div>
                 <a class="menu-link" target="mainFrame" href="/littleflower/StudentProcess/advanceSearchStudents">Search</a>
            </div>
            
            <!-- 3. Staff (FA 4.0 compatible) -->
            <h5 class="sideaccordian"><a href="#"><i class="fa fa-user"></i>Staff</a></h5>
            <div>
                 <a class="menu-link" target="mainFrame" href="/littleflower/EmployeeProcess/ViewAllEmployee">View All</a>
                 <a class="menu-link" target="mainFrame" href="/littleflower/EmployeeProcess/addEmployeePage">Add Staff</a>
                 <a class="menu-link" target="mainFrame" href="/littleflower/AttendanceProcess/attendanceMarkStaff">Mark Attendance</a>
                 <a class="menu-link" target="mainFrame" href="/littleflower/AttendanceProcess/viewAttendanceStaff">View Attendance</a>
            </div>
            
            
              <!-- 2. Generate Cards (FA 4.0 compatible) -->
            <h5 class="sideaccordian"><a href="#"><i class="fa fa-print"></i>Generate Cards</a></h5>
            <div>
                 <a class="menu-link" target="mainFrame" href="/littleflower/Printids/generateIds">Student IDs</a>
                 <a class="menu-link" target="mainFrame" href="/littleflower/Printids/generateIdsEmployees">Staff IDs</a>
            </div>
            
            <h5 class="sideaccordian"><a href="#"><i class="fa fa-book"></i>Library</a></h5>
            <div>
                 <a class="menu-link" target="mainFrame" href="/littleflower/LibraryProcess/addbooks">Add Books</a>
                 <a class="menu-link" target="mainFrame" href="/littleflower/LibraryProcess/viewbooks">View Books</a>
                 <a class="menu-link" target="mainFrame" href="/littleflower/LibraryProcess/issuebooks">Issue Books</a>
                 <a class="menu-link" target="mainFrame" href="/littleflower/LibraryProcess/returnbooks">Return Books</a>
            </div>
            
            
            <h5 class="sideaccordian"><a href="#"><i class="fa fa-plus-square"></i>Extras</a></h5>
            <div>
                 <a class="menu-link" target="mainFrame" href="/littleflower/changePassword">Change Password</a>
                 <a class="menu-link" target="mainFrame" href="/littleflower/StudentProcess/archiveViewAll">Archive Students</a>
                 <a class="menu-link" target="mainFrame" href="/littleflower/EmployeeProcess/archiveEmployeeViewAll">Archive Employee</a>
            </div>
            
            
            <h5 class="sideaccordian"><a href="#"><i class="fa fa-bell"></i>Send Notifications</a></h5>
            <div>
                 <a class="menu-link" target="mainFrame" href="/littleflower/SMSProcess/sendSMS">SMS</a>
                 <a class="menu-link" target="mainFrame" href="/littleflower/sendemail">Email</a>
            </div>
            
            <h5 class="sideaccordian"><a href="#"><i class="fa fa-level-up"></i>Promotion</a></h5>
            <div>
                 <a class="menu-link" target="mainFrame" href="/littleflower/ClassProcess/promoteClass">Promotions</a>
            </div>
            
            <h5 class="sideaccordian"><a href="#"><i class="fa fa-pencil"></i>Diary</a></h5>
            <div>
                 <a class="menu-link" target="mainFrame" href="/littleflower/DiaryProcess/getdiarystudent">Diary</a>
                 <a class="menu-link" target="mainFrame" href="/littleflower/DiaryProcess/viewdiarystudent">View Diary</a>
            </div>
            
            <!-- 5. Logbook (FA 4.0 compatible) -->
            <h5 class="sideaccordian"><a href="#"><i class="fa fa-clipboard"></i>Logbook</a></h5>
            <div>
                 <a class="menu-link" target="mainFrame" href="/littleflower/StudentDiaryProcess/getdiarystudent">Add Log</a>
                 <a class="menu-link" target="mainFrame" href="/littleflower/StudentDiaryProcess/viewdiarystudent">View Logbook</a>
            </div>
            
            <h5 class="sideaccordian"><a href="#"><i class="fa fa-question-circle"></i>Enquiry</a></h5>
            <div>
                 <a class="menu-link" target="mainFrame" href="/littleflower/EnquiryProcess/enquiry">Enquiry</a>
                 <a class="menu-link" target="mainFrame" href="/littleflower/EnquiryProcess/viewEnquiry">View Enquiry</a>
            </div>
            
            </div>
                   
            
            <!-- END -->
           
       
        <script type="text/javascript">
            $(document).ready(function() {

                $('#Notification')
                        .jnotifyInizialize({
                    oneAtTime: false,
                    appendType: 'append'

                })
                        .css({'position': 'absolute',
                    'marginTop': '200px',
                    'left': '0px',
                    'width': '175px',
                    'height': '40px',
                    'z-index': '9999'
                });
                // --------------------------------------------------------------------------

                // For add a notification on button click
                // Parameter:
                // text: Html do you want to show
                // type: 'message' or 'error'
                // permanent: True if you want to make a message permanent
                // disappearTime: Time spent before closing message




                // -----------------------------------------------------
            });
        </script>


        <div id="n1" class="noti_bubble">
            <table width="100%" border="0">


                <tr>                   


                </tr>

            </table>

        </div>

        <script>
            getdata1();
            
        </script>
    </body>

</html>
