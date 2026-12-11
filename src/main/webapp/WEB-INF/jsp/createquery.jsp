<%-- 
    Document   : viewAll
    Created on : Dec 29, 2012, 1:57:17 PM
    Author     : Musaib
--%>

<%@page contentType="text/html" pageEncoding="UTF-8" %>

<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/functions" prefix="fn" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN"
    "http://www.w3.org/TR/html4/loose.dtd">

<html >
    <head >
        <%
            response.setHeader("Cache-Control", "no-cache"); //Forces caches to obtain a new copy of the page from the origin server
            response.setHeader("Cache-Control", "no-store"); //Directs caches not to store the page under any circumstance
            response.setDateHeader("Expires", 0); //Causes the proxy cache to see the page as "stale"
            response.setHeader("Pragma", "no-cache"); //HTTP 1.0 backward compatibility
        %>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <meta name="viewport" content="width=device-width, initial-scale=1.0">
        <title>Create Query</title>
        <style type="text/css" title="currentStyle">
            @import "css/dataTable/css/demo_page.css";
            @import "css/dataTable/css/jquery.dataTables.css";
        </style>
        <link rel="stylesheet" href="/nationaleducationsociety/css/datePicker/jquery-ui-1.8.17.custom.css">
        <link rel="stylesheet" href="/nationaleducationsociety/css/datePicker/demos.css">
        <!--<script type="text/javascript" language="javascript" src="/nationaleducationsociety/js/dataTable/jquery.js"></script>-->
        <script type="text/javascript" src="/nationaleducationsociety/js/datePicker/jquery-1.7.1.js"></script>
        <script type="text/javascript" language="javascript" src="/nationaleducationsociety/js/dataTable/jquery.dataTables.js"></script>
        <script type="text/javascript" src="/nationaleducationsociety/js/datePicker/ui/jquery-ui-1.8.17.custom.js"></script>
        <script type="text/javascript" src="/nationaleducationsociety/js/datePicker/ui/jquery.ui.core.js"></script>
        <script type="text/javascript" src="/nationaleducationsociety/js/datePicker/ui/jquery.ui.widget.js"></script>
        <script type="text/javascript" src="/nationaleducationsociety/js/datePicker/ui/jquery.ui.button.js"></script>
        <script type="text/javascript" src="/nationaleducationsociety/js/chosen.jquery.min.js"></script>
		<link rel="stylesheet" href="/nationaleducationsociety/css/chosen.min.css">
        <style type="text/css" >
        	.myclass {
				font-size: 1.3em;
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
				width: 220px;
				height: 28px;
				color: black;
				text-transform: capitalize;
				border-radius: 4px;
			}
			.chosen-select{
				ont-size: 1.3em;
				border-top-style: solid;
				border-right-style: solid;
				border-bottom-style: solid;
				border-left-style: solid;
				border-top-color: #5d7e9b;
				border-right-color: #5d7e9b;
				border-bottom-color: #5d7e9b;
				border-left-color: #5d7e9b;
				color: black;
				text-transform: capitalize;
				border-radius: 4px;
				width: 100%;
				max-width: 300px;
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
                border-radius:3px;
                width: 10px;
                font-family: Tahoma;
                font-size: 12px;
                background-color: #4b6a84;
                color: #FFFFFF;
                font-weight: normal;
                width: auto ;
                height: 22px;
                vertical-align: middle;
                text-align: center;

            }
            .dataText {
                border-radius:3px;
                font-family: Tahoma;
                color: #4b6a84;
                font-size: 13px;
                letter-spacing: normal;
                text-align: center;
                background-color: #E3EFFF;

            }
            .dataTextInActive {
                border-radius:3px;
                font-family: Tahoma;
                color: #4b6a84;
                font-size: 12px;
                font-weight: bold;
                letter-spacing: normal;
                text-align: center;
                background-color: #E3EFFF;
                text-decoration:none;
            }
            .dataTextActive {
                border-radius:3px;
                font-family: Tahoma;
                color: #4b6a84;
                font-size: 12px;
                font-weight: bold;
                letter-spacing: normal;
                text-align: center;
                background-color: #E3EFFF;
                text-decoration: underline;
            }
            .dataTextHidden {
                font-family: Tahoma;
                color: #4b6a84;
                font-size: 13px;
                letter-spacing: normal;
                text-align: center;
                background-color: #E3EFFF;

            }
            .headerTD{
                border-radius:6px;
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
            .footerTD{
                border-radius:6px;
                background-color:#4b6a84;


                text-align: left;


            }
            .alignLeft {
				font-family: Tahoma;
				font-size: 14px;
				font-style: normal;
				text-transform: capitalize;
				color: #325F6D;
				text-align: left;
				vertical-align: middle;
				font-weight: bold;
			}
			
			/* Responsive Design */
			* {
				box-sizing: border-box;
			}
			
			body {
				margin: 0;
				padding: 5px;
				background-color: #f5f5f5;
			}
			
			.ui-tabs {
				width: 100%;
				margin: 0 auto;
			}
			
			.form-table-wrapper {
				width: 100%;
				overflow-x: auto;
			}
			
			.form-table {
				width: 100%;
				margin: 0 auto;
				border-collapse: collapse;
			}
			
			.form-table tr {
				display: table-row;
			}
			
			.form-table td {
				padding: 8px 10px;
				vertical-align: middle;
			}
			
			.form-table input[type="text"],
			.form-table textarea,
			.form-table select {
				width: 100%;
				max-width: 300px;
				padding: 6px 8px;
				font-family: Tahoma, Arial;
				border: 1px solid #5d7e9b;
				border-radius: 4px;
			}
			
			.myclass {
				width: 100%;
				max-width: 300px !important;
				height: auto !important;
				min-height: 28px;
				padding: 6px 8px !important;
				font-size: 1em !important;
			}
			
			.form-table textarea {
				min-height: 120px;
				max-width: 100%;
				resize: vertical;
			}
			
			table#dataTableTasks {
				width: 100%;
				border-collapse: collapse;
				margin-bottom: 15px;
			}
			
			table#dataTableTasks th,
			table#dataTableTasks td {
				padding: 8px;
				border: 1px solid #ddd;
			}
			
			table#dataTableTasks th {
				background-color: #4b6a84;
				color: white;
				text-align: center;
			}
			
			table#dataTableTasks tr:nth-child(even) {
				background-color: #E3EFFF;
			}
			
			.textfieldvaluesshorts {
				width: 100%;
				padding: 6px 8px;
				font-size: 14px;
				font-family: Tahoma, Arial;
				border: 1px solid #5d7e9b;
				border-radius: 4px;
			}
			
			.textfield {
				width: 100%;
				padding: 6px 8px;
				font-size: 14px;
				font-family: Tahoma, Arial;
				border: 1px solid #5d7e9b;
				border-radius: 4px;
			}
			
			.button-wrapper {
				text-align: center;
				margin: 15px 0;
			}
			
			.button-wrapper button {
				margin: 0 4px;
				padding: 4px 10px;
				background-color: #4b6a84;
				color: white;
				border: 1px solid #5d7e9b;
				border-top-width: 0;
				border-bottom-width: 0;
				border-radius: 4px;
				cursor: pointer;
				font-size: 12px;
				transition: background-color 0.2s;
			}
			
			.button-wrapper button:hover {
				background-color: #3a5368;
			}
			
			/* Responsive: Tablet (768px and below) */
			@media (max-width: 768px) {
				body {
					padding: 3px;
				}
				
				.form-table td:first-child {
					min-width: 120px;
				}
				
				.form-table input[type="text"],
				.form-table textarea,
				.form-table select,
				.myclass {
					max-width: 100%;
				}
				
				.myclass {
					width: 100% !important;
				}
				
				table#dataTableTasks {
					font-size: 12px;
				}
				
				table#dataTableTasks th,
				table#dataTableTasks td {
					padding: 6px;
				}
				
				.button-wrapper {
					margin: 10px 0;
				}
				
				.button-wrapper button {
					display: inline-block;
					margin: 5px 3px;
					padding: 6px 12px;
					font-size: 12px;
				}
			}
			
			/* Responsive: Mobile (480px and below) */
			@media (max-width: 480px) {
				body {
					padding: 2px;
				}
				
				.form-table tr {
					display: block;
					margin-bottom: 10px;
					border: 1px solid #ddd;
					padding: 5px;
					background-color: white;
				}
				
				.form-table td {
					display: block;
					width: 100%;
					padding: 8px 0;
					text-align: left;
				}
				
				.form-table td:first-child {
					font-weight: bold;
					color: #325F6D;
					padding-bottom: 5px;
					border-bottom: 1px solid #ddd;
				}
				
				.form-table input[type="text"],
				.form-table textarea,
				.form-table select,
				.myclass {
					width: 100%;
					max-width: 100%;
					font-size: 16px;
				}
				
				table#dataTableTasks {
					font-size: 11px;
				}
				
				table#dataTableTasks th {
					font-size: 11px;
					padding: 4px 2px;
				}
				
				table#dataTableTasks td {
					padding: 4px 2px;
					word-break: break-word;
				}
				
				table#dataTableTasks tr {
					margin-bottom: 10px;
					display: block;
					border: 1px solid #999;
				}
				
				table#dataTableTasks th {
					display: block;
					text-align: center;
					border-bottom: 2px solid #333;
				}
				
				table#dataTableTasks td {
					display: block;
					text-align: left;
					border: none;
				}
				
				.button-wrapper {
					margin: 10px 0;
				}
				
				.button-wrapper button {
					display: block;
					width: 100%;
					margin: 5px 0;
					padding: 10px;
					font-size: 14px;
				}
			}
        </style>
        <script type="text/javascript" charset="utf-8">
            $(document).ready(function() {
                $('#myTable').dataTable( {
                    "sScrollY": "380px",
                    "bPaginate": true,
                    "bLengthChange": false,
                    "bFilter": true,
                    "bSort": true,
                    "bInfo": true,
                    "bStateSave": false,
                    "bProcessing": false,
                    "bServerSide": false,
                    "bAutoWidth": false,
                    "iDisplayLength": 2000,
                    "aoColumnDefs":[
                        { 'bSortable': false, 'aTargets': [ 0 ] }
                    ]
                    
                } );
            } );
        </script>
        <script type="text/javascript">
            function deleteRecords(){
                var form1=document.getElementById("form1");
                form1.action="/nationaleducationsociety/StudentProcess/archiveMultiple";
               form1.submit();
           }
            function filter2 (phrase, _id)
            {
                var words = phrase.value.toLowerCase().split(" ");
                var table = document.getElementById(_id);
                var ele;
                var dd=table.rows.length;
                //var aa=dd/2;
                var aa=dd-1;
                var display=true;

                for (var r = 1; r < table.rows.length; r++)
                {

                    ele = table.rows[r].innerHTML.replace(/<[^>]+>/g,"");
                    var displayStyle = 'none';
                    for (var i = 0; i < words.length; i++)
                    {
                        if (ele.toLowerCase().indexOf(words[i])>=0)
                        {
                            displayStyle = '';
                        }
                        else
                        {
                            displayStyle = 'none';
                            dd=dd-1;
                            display=false;
                            break;
                        }
                    }
                    table.rows[r].style.display = displayStyle;
                }

                var label = document.getElementById("labelDisplay");
                if(display==true)
                {
                    label.innerHTML = "Matching Results: "+aa;
                    label.style.display='none';
                }
                else
                {
                    label.innerHTML ="Matching Results: "+dd;
                    label.style.display='block';
                }
            }

        </script>
        
        <script type="text/javascript">
            $(function(){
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
                
                $( "#go" )
                .button()
                

            });
            
            function saveQuery(){
                var form1=document.getElementById("form1");
               form1.action="/nationaleducationsociety/JobProcess/addQuery";
               form1.submit();
            }
            
        </script>
        
        
        <script type="text/javascript">
            $(function(){
                $("#delete").button({
                    icons:{
                        primary: "ui-icon-trash"
                    }
                }).click(function(){
                	if(confirm('Are you sure,you want to archive?')){
                		deleteRecords();	
                	}
                    return false;

                });
                
                $(".querybutton").button({
                    icons:{
                        primary: "ui-icon-pencil"
                    }
                })
                
                
                $("#createquery").button({
             		icons:{
                 		primary: "ui-icon-check"
             		}
         				}).click(function(){
             					saveQuery();
             					return false;
		         });
                
                $(function() {
                    $( "#dialogquery" ).dialog({
                        autoOpen: false,
                        height: 580,
                        width: 650,
                        modal: true,
                        buttons: {
                            OK: function() {                              	
                            	writeQuery(document.getElementById("assignto"),document.getElementById("filetype"),
                            			document.getElementById("typeofwork"),document.getElementById("typeofworkcourt"),document.getElementById("typeofworknoncourt"),
                            			document.getElementById("typeofworkcourtcases"),document.getElementById("typeofworkcourtdocs"),document.getElementById("typeofworknoncourtabt"),
                            			document.getElementById("typeofworknoncourtcd"),document.getElementById("typeofworknoncourtsr"),document.getElementById("typeofworknoncourtdr"),
                            			document.getElementById("typeofworknoncourtcs"),document.getElementById("typeofworknoncourturd"),document.getElementById("typeofworknoncourtrlo"),
                            			document.getElementById("typeofworknoncourtmw"),document.getElementById("typeofworknoncourtno"),document.getElementById("jobquery"),document.getElementById("expecteddeliverydate"));
                                		$( this ).dialog( "close" );
                         		   }
                        }
                    });
                });
                
                
                $(".appointmentbutton").button({
                    icons:{
                        primary: " ui-icon-calendar"
                    }
                }).click(function(){
                	$( "#dialogappointment" ).dialog( "open" );
                    return false;
                	});
                
                  $(function() {
                      $( "#dialogappointment" ).dialog({
                          autoOpen: false,
                          height: 230,
                          width: 550,
                          modal: true,
                          buttons: {
                              OK: function() {                              	
                            	  fixAppointment(document.getElementById("appointmentdate"),document.getElementById("appointmenttime"));
                                  		$( this ).dialog( "close" );
                           		   }
                          }
                      });
                  });
                
                
                  $('#chckHeadReceived').click(function () {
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
                
                $( "#go" )
                .button()
                
                
            	var addItemsButtonID="#addnewitem";
                var removeItemsButtonID="#removenewitem";
                
                $( addItemsButtonID )
                .button({
                    icons: {
                        primary: "ui-icon-plus"
                    }
                })
                .click(function() {
                    addRow();
                    return false;
                });
                
               $(removeItemsButtonID)
                .button({
                    icons: {
                        primary: "ui-icon-minus"
                    }
                })
                .click(function() {
                    deleteRow('dataTableTasks');
                    return false;
                }); 
                

            });
            
            function deleteRow(tableID) {
                try {
                    var table = document.getElementById(tableID);
                    var rowCount = table.rows.length;
                    if(rowCount==1){
                        alert('No records to delete');
                    }
                    for(var i=1; i<rowCount; i++) {
                        var row = table.rows[i];
                        var chkbox = row.cells[0].childNodes[0];
                        if(null != chkbox && true == chkbox.checked) {
                            table.deleteRow(i);
                            rowCount--;
                            i--;
                        }
                    }
                }catch(e) {
                    alert(e);
                }
            }
            
				function fixAppointment(appointmentdate,appointmenttime){
		            	  
						var appointmentDate = appointmentdate.value;
						var appointmentTime = appointmenttime.value;
		            	var form1 = document.getElementById("form1");
		        		form1.action = "/nationaleducationsociety/AppointmentProcess/addAppointment?appointmentdate="+appointmentDate+"&appointmenttime="+appointmentTime+"";
		        		form1.method = "POST";
		        		form1.submit();
		            }
		
				function writeQuery(assignto,filetype,typeofwork,typeofworkcourt,typeofworknoncourt,typeofworkcourtcases,typeofworkcourtdocs,typeofworknoncourtabt,typeofworknoncourtcd,typeofworknoncourtsr,typeofworknoncourtdr,typeofworknoncourtcs,typeofworknoncourturd,typeofworknoncourtrlo,typeofworknoncourtmw,typeofworknoncourtno,expecteddeliverydate){
					
					var assignto = assignto.value;					
					var form1 = document.getElementById("form1");
					
		    		form1.action = "/nationaleducationsociety/JobProcess/addQuery?staffid="+assignto+"&filetype="+filetype.value+"&typeofwork="+typeofwork.value+"&typeofworkcourt="+typeofworkcourt.value+"&typeofworknoncourt="+typeofworknoncourt.value+"&typeofworkcourtcases="+typeofworkcourtcases.value+"&typeofworkcourtdocs="+typeofworkcourtdocs.value+"&typeofworknoncourtabt="+typeofworknoncourtabt.value+"&typeofworknoncourtcd="+typeofworknoncourtcd.value+"&typeofworknoncourtsr="+typeofworknoncourtsr.value+"&typeofworknoncourtdr="+typeofworknoncourtdr.value+"&typeofworknoncourtcs="+typeofworknoncourtcs.value+"&typeofworknoncourturd="+typeofworknoncourturd.value+"&typeofworknoncourtrlo="+typeofworknoncourtrlo.value+"&typeofworknoncourtmw="+typeofworknoncourtmw.value+"&typeofworknoncourtno="+typeofworknoncourtno.value+"&expecteddeliverydate="+expecteddeliverydate.value+"";
		    		form1.method = "POST";
		    		form1.submit();
		        }
            
            function check(studentid){
            	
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
                }

            	
      	      	  document.getElementById("studentid_"+studentid).checked = true;  
      	      	  
      	      	  
            }
            
            $(function() {
        		$("#expecteddeliverydate").datepicker({
        			changeYear : true,
        			changeMonth : true,
        			dateFormat: 'dd/mm/yy',
        			yearRange: "-1:+1"
        		});
        		$("#anim").change(function() {
        			$("#expecteddeliverydate").datepicker("option", "showAnim", $(this).val());
        		});
        		
                $(".chosen-select").chosen({
      			  no_results_text: "Oops, nothing found!",
      			  width: "100%"
      			});
        	});
            
            function addRow() {
                var rowCount = document.getElementById('dataTableTasks').rows.length;    
                
                var col1="<td class='dataTextInActive'><input type='checkbox' class='chcktbl' id='items_"+rowCount+"' /><input type='hidden' name='itemids' id='items_id_"+rowCount+"' value='' /></td>";
                var col2="<td class='dataTextInActive'><select name='assignto' id='assignto_"+rowCount+"' style='width: 100%;'><option selected></option><c:forEach items='${employeeList}' var='employeeList'><option value='${employeeList.tid}:${employeeList.teachername}:${employeeList.contactnumber}'><c:out value='${employeeList.teachername}' /></option></c:forEach></select></td>";
                var col3="<td class='dataTextInActive'><input type='text' name='task' id='task_"+rowCount+"' class='textfieldvaluesshorts' style='width: 100%;'/></td>";
                var col4="<td class='dataTextInActive'><input type='text' name='description' id='description_"+rowCount+"' class='textfieldvaluesshorts' style='width: 100%;' /></td>";
                var col5="<td class='dataTextInActive'><input type='date' name='expecteddeliverydatetask' class='textfieldvaluesshorts' style='width: 100%;' id='expecteddeliverydatetask_"+rowCount+"' autocomplete='false'></td>";
                var newRow = $("<tr class='trClass'>"+col1+col2+col3+col4+col5+"</tr>");
            
                $(function() {
                    $("#dataTableTasks").find('tbody').append(newRow);
                });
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

        <form name="form1" id="form1" method="post">
            <div style="overflow: hidden" class="ui-tabs ui-widget ui-widget-content ui-corner-all">
                <table width="100%">
                    <tr>
                        <td class="headerTD">Create Job</td>
                    </tr>
                </table>
                
                <div class="form-table-wrapper">
                    <table class="form-table">
                        <tr>
                            <td><input type="hidden" id="employeeid_${employee.tid}" name="employeeIDs" value="<c:out value='${employee.tid}:${employee.contactnumber}:${employee.teachername}'/>"/></td>
                        </tr>
                        <tr>
                            <td class="alignLeft" style="font-weight: bold;font-size: 16px;">Teacher Name:</td>
                            <td style="font-weight: bold;font-size: 16px;color: #eb6000;text-transform: uppercase;"><c:out value="${employee.teachername}" /></td>
                        </tr>
                        <tr>
                            <td colspan="2"><br /></td>
                        </tr>
                        <tr>
                            <td class="alignLeft">Title:</td>
                            <td>
                                <input type="text" name="jobtitle" id="jobtitle" class="myclass" required>
                            </td>
                        </tr>
                        <tr>
                            <td colspan="2"><br></td>
                        </tr>
                        <tr>
                            <td class="alignLeft" style="font-weight: bold;font-size: 16px;">Description*</td>
                            <td>
                                <textarea name="jobquery" type="text" class="myclass" id="jobquery" required></textarea>
                            </td>
                        </tr>
                        <tr>
                            <td colspan="2"><br /></td>
                        </tr>
                        <tr>
                            <td class="alignLeft">Expected End Date:</td>
                            <td>
                                <input type="text" name="expecteddeliverydate" class="myclass" id="expecteddeliverydate" autocomplete="false" required>
                            </td>
                        </tr>
                        <tr>
                            <td colspan="2"><br></td>
                        </tr>
                    </table>
                </div>

                <div style="text-align: center; margin: 20px 0;">
                    <h2 style="text-decoration: underline;color: #eb6000; margin: 10px 0;">Tasks Details</h2>
                    <div class="button-wrapper">
                        <button type="button" id="addnewitem">Add Task</button>
                        <button type="button" id="removenewitem">Remove Task</button>
                    </div>
                </div>

                <table id="dataTableTasks">
                    <thead>
                        <tr>
                            <th class="headerText" style="width: 50px;">
                                <input type="checkbox" id="chckHeadReceived" />
                            </th>
                            <th class="headerText">Assign To</th>
                            <th class="headerText">Task</th>
                            <th class="headerText">Description</th>
                            <th class="headerText">Expected DD</th>
                        </tr>
                    </thead>
                    <tbody>
                    </tbody>
                </table>

                <div class="button-wrapper">
                    <button type="button" id="createquery">Save</button>
                </div>
            </div>
        </form>
    </body>
</html>