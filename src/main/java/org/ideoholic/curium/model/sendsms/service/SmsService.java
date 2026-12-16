package org.ideoholic.curium.model.sendsms.service;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.ideoholic.curium.dto.ResultResponse;
import org.ideoholic.curium.model.employee.dto.Teacher;
import org.ideoholic.curium.model.feescollection.dto.StudentFeesReport;
import org.ideoholic.curium.model.parents.dto.Parents;
import org.ideoholic.curium.model.sendsms.dao.SmsDAO;
import org.ideoholic.curium.model.sendsms.dto.SMSResponseDto;
import org.ideoholic.curium.model.sendsms.dto.SendSMSDto;
import org.ideoholic.curium.model.student.dto.Studentfeesstructure;
import org.ideoholic.curium.model.student.dto.Studentotherfeesstructure;
import org.ideoholic.curium.util.DataUtil;
import org.ideoholic.curium.util.SMSReportResponse;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.net.URLEncoder;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Properties;
import java.util.Set;

import org.ideoholic.curium.dto.ResultResponse;
import org.ideoholic.curium.model.employee.dto.Teacher;
import org.ideoholic.curium.model.feescollection.dto.StudentFeesReport;
import org.ideoholic.curium.model.parents.dto.Parents;
import org.ideoholic.curium.model.sendsms.dao.SmsDAO;
import org.ideoholic.curium.model.sendsms.dto.SMSResponseDto;
import org.ideoholic.curium.model.sendsms.dto.SendSMSDto;
import org.ideoholic.curium.model.student.dto.Studentfeesstructure;
import org.ideoholic.curium.util.DataUtil;
import org.ideoholic.curium.util.SMSReportResponse;
import org.springframework.stereotype.Service;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
public class SmsService {


	public ResultResponse sendAllSMS(SendSMSDto dto, String branchId) {

		int noOfRecords = 100;
		int offset=0;
		int maxRetries = 3;
		int attempts = 0;
		if(branchId!=null){
			String queryMain ="From Parents as parents where ";
			String querySub = "";
			String addClass =dto.getAddClass();
			String addSec = dto.getAddSec();
			String conClassStudying = "";
			
			if(addClass.contains("ALL")){
				querySub = querySub + "parents.Student.archive=0 and parents.Student.passedout=0 AND parents.Student.droppedout=0 and parents.Student.leftout=0 AND parents.Student.branchid="+Integer.parseInt(branchId);
			}else{
				if (!addClass.equalsIgnoreCase("")) {

					conClassStudying = addClass+"--" +"%";

				}
				if (!addSec.equalsIgnoreCase("")) {
					conClassStudying = addClass;
					conClassStudying = conClassStudying+"--"+addSec+"%";
				}
				
				String classStudying = DataUtil.emptyString(conClassStudying);
				
				if(!classStudying.equalsIgnoreCase("")){
					querySub = querySub + "parents.Student.classstudying like '"+classStudying+"' AND parents.Student.archive=0 and parents.Student.passedout=0 AND parents.Student.droppedout=0 and parents.Student.leftout=0 AND parents.Student.branchid="+Integer.parseInt(branchId);
				}	
			}
			
			queryMain = queryMain+querySub;

			double totalNumbers = new SmsDAO().countNumbers(queryMain);
			int resultSMS=0;
			int iterations = (int) Math.ceil(totalNumbers/100);
			
			log.info("main query:"+queryMain);
			
			for(int i=0;i<iterations;i++){
				List<Object> pContacts = new SmsDAO().readListOfObjectsPaginationALL(offset, noOfRecords, queryMain);

				//List<Parents> parentsContacts = (List<Parents>) Parents.class.cast(pContacts); 
				
				String numbers = null;
					StringBuilder sbN = new StringBuilder();

					if(!pContacts.isEmpty()){
						for (Object parents : pContacts) {
							Parents par = Parents.class.cast(parents);
							
							String phoneNo = par.getContactnumber();
							if(phoneNo!=null && !phoneNo.isEmpty()) {
								char[] contactNo = phoneNo.toCharArray();
								
								if(contactNo.length == 10) {
									sbN.append(par.getContactnumber());
									sbN.append(",");
								}
							}
						}
						numbers=sbN.toString();
						numbers = numbers.substring(0, numbers.length()-1);
						log.info("Numbers are *** "+numbers);
						
						String SMSTempType = dto.getSmsTempType();
						String message = dto.getMessage();
						
						while (attempts < maxRetries) {
						    resultSMS = sendSMS(numbers, message, SMSTempType);
						    
						    if (resultSMS == 200) {
						        break; // success, exit loop
						    }
						    
						    attempts++; // retry if not successful
						}
					}
					
				offset = offset+100;
			}
			if(resultSMS==200){
				return ResultResponse.builder().success(true).build();
			}
		}
		
        return ResultResponse.builder().build();
		
	}

	
	public ResultResponse sendNumbersSMS(SendSMSDto dto) {
		ResultResponse result = ResultResponse.builder().build();

		String numbers = DataUtil.emptyString(dto.getNumbers());
		int resultSMS = sendSMS(numbers,DataUtil.emptyString(dto.getMessageBodyNumbers()),"all");
		if(resultSMS==200){
			result.setSuccess(true);
		}
		return result;
	}

	public ResultResponse sendStaffSMS(SendSMSDto dto, String branchId) {
		ResultResponse result = ResultResponse.builder().build();

		int noOfRecords = 100;
		int offset=0;
		
		if(branchId!=null){
			String queryMain ="From Teacher as teacher where ";
			String querySub = "";
			String department = dto.getDepartment();
			
			if (!department.equalsIgnoreCase("")) {
				
					if(department.contains("ALL")){
							querySub = querySub + "teacher.currentemployee=1";
					}else{
							querySub = querySub + "teacher.department = '"+department+"' AND teacher.currentemployee=1";
					}
					
			queryMain = queryMain+querySub+ " AND teacher.branchid="+Integer.parseInt(branchId);

			double totalNumbers = new SmsDAO().countNumbers(queryMain);
			int resultSMS=0;
			int iterations = (int) Math.ceil(totalNumbers/100);
			
			log.info("main query:"+queryMain);
			
			for(int i=0;i<iterations;i++){
				List<Object> teacherContacts = new SmsDAO().readListOfObjectsPaginationALL(offset, noOfRecords, queryMain);
				
				//List<Teacher> teachersContact = (List<Teacher>) Teacher.class.cast(teacherContacts); 
						
				String numbers = null;
					StringBuilder sbN = new StringBuilder();

					if(!teacherContacts.isEmpty()){
						for (Object teacher : teacherContacts) {
							Teacher teach = Teacher.class.cast(teacher);
							sbN.append(teach.getContactnumber());
							sbN.append(",");
						}
						numbers=sbN.toString();
						numbers = numbers.substring(0, numbers.length()-1);
						log.info("Numbers are *** "+numbers);
						resultSMS = sendSMS(numbers,DataUtil.emptyString(dto.getMessageBodyStaff()),"staffall");
					}
					
				offset = offset+100;
			}
			if(resultSMS==200){
				result.setSuccess(true);
			}
		}
		}
		
        return result;
	}
	
	public int sendSMS(String numbers, String message, String templateType) {
		int responseCode = 0;
		try 
		{
			Properties properties = new Properties();
	        InputStream inputStream = this.getClass().getClassLoader().getResourceAsStream("Util.properties");
	        properties.load(inputStream);
	        
	        String sendsms = properties.getProperty(templateType+"sendsms");
	        
	        if("yes".equalsIgnoreCase(sendsms)) {

	        String smsuser = properties.getProperty("smsuser");
	        String smssender = properties.getProperty("smssender");
	        String apikey = properties.getProperty("apikey");
	        String peid = properties.getProperty("peid");
	        String templateid = properties.getProperty(templateType+"templateid");
	        String templatemessage = properties.getProperty(templateType+"templatemessage");
	        String[] messageSeq = message.split(":");
	        String var1 = "";
	        String var2 = "";
	        String var3 = "";
	        String var4 = "";
	        
	        int messageIterations = messageSeq.length;
	        
	        
	        switch (messageIterations) {
			case 1:
				var1=messageSeq[0];
				break;
			case 2:
				var1=messageSeq[0];
				var2=messageSeq[1];
				break;
			case 3:
				var1=messageSeq[0];
				var2=messageSeq[1];
				var3=messageSeq[2];
				break;
			case 4:
				var1=messageSeq[0];
				var2=messageSeq[1];
				var3=messageSeq[2];
				var4=messageSeq[3];
				break;

			default:
				break;
			}
	        
	        templatemessage = templatemessage.replace("var1", var1);
	        templatemessage = templatemessage.replace("var2", var2);
	        templatemessage = templatemessage.replace("var3", var3);
	        templatemessage = templatemessage.replace("var4", var4);
		// Construct data
		String phonenumbers=numbers;
		
		String POST_URL = "http://bulksms.saakshisoftware.in/api/mt/SendSMS?";
		 StringBuilder sgcPostContent = new StringBuilder(POST_URL);
         sgcPostContent.append("APIKey=").append(URLEncoder.encode(apikey, "UTF-8"));
         sgcPostContent.append("&senderid=").append(URLEncoder.encode(smssender, "UTF-8"));
         sgcPostContent.append("&channel=").append(URLEncoder.encode("trans", "UTF-8"));
         sgcPostContent.append("&DCS=").append(URLEncoder.encode("0", "UTF-8"));
         sgcPostContent.append("&flashsms=").append(URLEncoder.encode("0", "UTF-8"));
         sgcPostContent.append("&number=").append(URLEncoder.encode(phonenumbers, "UTF-8"));
         sgcPostContent.append("&text=").append(URLEncoder.encode(templatemessage, "UTF-8"));
         sgcPostContent.append("&route=").append(URLEncoder.encode("04", "UTF-8"));
         sgcPostContent.append("&DLTTemplateId=").append(URLEncoder.encode(templateid, "UTF-8"));
         sgcPostContent.append("&PEID=").append(URLEncoder.encode(peid, "UTF-8"));
				
		// Send data
		
		//String POST_URL = "http://bulksms.saakshisoftware.in/api/mt/SendSMS?"+data;
		log.info(templateType+": URL "+POST_URL);
		log.debug(templateType+": URL "+POST_URL);
        URL obj = new URL(sgcPostContent.toString());
        URLConnection myURLConnection = obj.openConnection();
        myURLConnection.connect();

		// For POST only - START
        BufferedReader reader = new BufferedReader(new InputStreamReader(myURLConnection.getInputStream()));
        
        String output;
        while ((output = reader.readLine()) != null) {
            System.out.println("OUTPUT: " + output);
            
         // Check if ErrorCode is present
            int errorCodeIndex = output.indexOf("\"ErrorCode\":\"");
            if (errorCodeIndex != -1) {
                int start = errorCodeIndex + "\"ErrorCode\":\"".length();
                int end = output.indexOf("\"", start);
                String errorCode = output.substring(start, end);

                if ("000".equals(errorCode)) {
                	responseCode=200;
                } else {
                    System.out.println("❌ Message not sent. ErrorCode: " + errorCode);
                }
            } else {
                System.out.println("⚠️ Invalid response format: ErrorCode not found.");
            }
        }

        // Close reader
        reader.close();

		} else {
			log.error("POST request not worked");
		}}
		catch (Exception e)
		{
			log.error("Error SMS "+e);
		}
		return responseCode;
	}
	
	public ResultResponse sendSMSFeesDueReminder(SendSMSDto dto) {
		if (dto == null) {
			return ResultResponse.builder().build();
		}

		List<StudentFeesReport> studentFeesReportList = dto.getStudentFeesReportList();
		String[] studentIds = dto.getStudentIds();

		if (studentFeesReportList == null || studentFeesReportList.isEmpty() || studentIds == null || studentIds.length == 0) {
			return ResultResponse.builder().build();
		}

		Set<String> selectedStudentIds = new HashSet<>();
		for (String studentId : studentIds) {
			if (studentId != null && !studentId.trim().isEmpty()) {
				selectedStudentIds.add(studentId.trim());
			}
		}

		if (selectedStudentIds.isEmpty()) {
			return ResultResponse.builder().build();
		}

		String[] feesIds = dto.getFeesIds();
		Set<String> selectedFeeCategoryIds = new HashSet<>();
		if (feesIds != null) {
			for (String feeId : feesIds) {
				if (feeId != null && !feeId.trim().isEmpty()) {
					selectedFeeCategoryIds.add(feeId.trim());
				}
			}
		}

		// Other fees category ids come separately because they can overlap with regular fees category ids
		String[] otherFeesIds = dto.getOtherFeesIds();
		Set<String> selectedOtherFeeCategoryIds = new HashSet<>();
		if (otherFeesIds != null) {
			for (String otherFeeId : otherFeesIds) {
				if (otherFeeId != null && !otherFeeId.trim().isEmpty()) {
					selectedOtherFeeCategoryIds.add(otherFeeId.trim());
				}
			}
		}

		// No category selected (either type) keeps the existing behaviour: every due in the report is included
		boolean filterBySelectedFeeCategory = !selectedFeeCategoryIds.isEmpty() || !selectedOtherFeeCategoryIds.isEmpty();

		Map<String, Long> dueAmountByStudentId = new LinkedHashMap<>();
		Map<String, String> phoneByStudentId = new LinkedHashMap<>();
		Map<String, String> nameByStudentId = new LinkedHashMap<>();
		Map<String, Set<String>> processedFeeCategoryByStudentId = new HashMap<>();

		for (StudentFeesReport studentFeesReport : studentFeesReportList) {
			if (studentFeesReport == null || studentFeesReport.getParents() == null || studentFeesReport.getParents().getStudent() == null
					|| studentFeesReport.getParents().getStudent().getSid() == null) {
				continue;
			}

			String studentId = String.valueOf(studentFeesReport.getParents().getStudent().getSid());
			if (!selectedStudentIds.contains(studentId)) {
				continue;
			}

			String phoneNo = studentFeesReport.getParents().getContactnumber();
			if (phoneNo != null) {
				phoneNo = phoneNo.trim();
			}
			if (phoneNo == null || phoneNo.length() != 10 || !phoneNo.matches("\\d{10}")) {
				continue;
			}

			if (!phoneByStudentId.containsKey(studentId)) {
				phoneByStudentId.put(studentId, phoneNo);
			}
			if (!nameByStudentId.containsKey(studentId)) {
				nameByStudentId.put(studentId, DataUtil.emptyString(studentFeesReport.getParents().getStudent().getName()));
			}

			List<Studentfeesstructure> feeStructures = studentFeesReport.getStudentFeesStructure();
			List<Studentotherfeesstructure> otherFeeStructures = studentFeesReport.getStudentOtherFeesStructure();
			if ((feeStructures == null || feeStructures.isEmpty()) && (otherFeeStructures == null || otherFeeStructures.isEmpty())) {
				continue;
			}

			Set<String> processedFeeCategoryIds = processedFeeCategoryByStudentId.computeIfAbsent(studentId, k -> new HashSet<>());
			long dueAmount = dueAmountByStudentId.getOrDefault(studentId, 0L);

			for (Studentfeesstructure feeStructure : (feeStructures != null ? feeStructures : Collections.<Studentfeesstructure>emptyList())) {
				if (feeStructure == null || feeStructure.getFeescategory().getIdfeescategory() == null) {
					continue;
				}

				String feeCategoryId = String.valueOf(feeStructure.getFeescategory().getIdfeescategory());
				if (filterBySelectedFeeCategory && !selectedFeeCategoryIds.contains(feeCategoryId)) {
					continue;
				}

				if (!processedFeeCategoryIds.add(feeCategoryId)) {
					continue;
				}

				long feesAmount = feeStructure.getFeesamount() != null ? feeStructure.getFeesamount() : 0L;
				long feesPaid = feeStructure.getFeespaid() != null ? feeStructure.getFeespaid() : 0L;
				long concession = feeStructure.getConcession() != null ? feeStructure.getConcession().longValue() : 0L;
				long waiveoff = feeStructure.getWaiveoff() != null ? feeStructure.getWaiveoff() : 0L;

				dueAmount = dueAmount + (feesAmount - feesPaid - concession - waiveoff);
			}

			if (otherFeeStructures != null) {
				for (Studentotherfeesstructure otherFeeStructure : otherFeeStructures) {
					if (otherFeeStructure == null || otherFeeStructure.getOtherfeescategory() == null
							|| otherFeeStructure.getOtherfeescategory().getIdfeescategory() == null) {
						continue;
					}

					String otherFeeCategoryId = String.valueOf(otherFeeStructure.getOtherfeescategory().getIdfeescategory());
					if (filterBySelectedFeeCategory && !selectedOtherFeeCategoryIds.contains(otherFeeCategoryId)) {
						continue;
					}

					// Prefixed so an other fees category never clashes with a regular fees category of the same id
					if (!processedFeeCategoryIds.add("other:" + otherFeeCategoryId)) {
						continue;
					}

					long feesAmount = otherFeeStructure.getFeesamount() != null ? otherFeeStructure.getFeesamount() : 0L;
					long feesPaid = otherFeeStructure.getFeespaid() != null ? otherFeeStructure.getFeespaid() : 0L;
					long concession = otherFeeStructure.getConcession() != null ? otherFeeStructure.getConcession().longValue() : 0L;
					long waiveoff = otherFeeStructure.getWaiveoff() != null ? otherFeeStructure.getWaiveoff() : 0L;

					dueAmount = dueAmount + (feesAmount - feesPaid - concession - waiveoff);
				}
			}

			dueAmountByStudentId.put(studentId, dueAmount);
		}

		boolean anySmsAttempted = false;
		boolean allSmsSucceeded = true;
		String reminderMessage = DataUtil.emptyString(dto.getMessage());
		String smsTemplateType = "feesreminderwithdueamount";

		for (Map.Entry<String, Long> entry : dueAmountByStudentId.entrySet()) {
			long dueAmount = entry.getValue() != null ? entry.getValue() : 0L;
			if (dueAmount <= 0) {
				continue;
			}

			String studentId = entry.getKey();
			String phoneNo = phoneByStudentId.get(studentId);
			if (phoneNo == null || phoneNo.length() != 10 || !phoneNo.matches("\\d{10}")) {
				continue;
			}

			String studentName = DataUtil.emptyString(nameByStudentId.get(studentId));
			studentName = studentName.substring(0, Math.min(18, studentName.length()));

			String message = "Rs." + dueAmount + " (" + studentName + ") : " + reminderMessage;
			anySmsAttempted = true;

			int resultSMS = sendSMS(phoneNo, message, smsTemplateType);
			if (resultSMS != HttpURLConnection.HTTP_OK) {
				allSmsSucceeded = false;
			}
		}

		if (anySmsAttempted && allSmsSucceeded) {
			return ResultResponse.builder().success(true).build();
		}

		return ResultResponse.builder().build();
	}


	public SMSResponseDto SMSDeliveryReport() {

		SMSResponseDto result = new SMSResponseDto();

		int responseCode = 0;
		List<SMSReportResponse> reportResponses = null;
		 try {
			 
			 
			 	Properties properties = new Properties();
		        InputStream inputStream = this.getClass().getClassLoader().getResourceAsStream("Util.properties");
		        properties.load(inputStream);
		        
		        String smsuser = properties.getProperty("smsuser");
		        String smssender = properties.getProperty("smssender");
		        String apikey = properties.getProperty("apikey");
		        String peid = properties.getProperty("peid");
			 
	            // Get the current date and two days earlier date
	            SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
	            Calendar calendar = Calendar.getInstance();
	            String toDate = dateFormat.format(calendar.getTime());
	            
	            calendar.add(Calendar.DAY_OF_YEAR, -1);
	            String fromDate = dateFormat.format(calendar.getTime());
	            
	            // Replace parameters in the URL
	            String apiUrl = String.format("http://sms.bulksmsind.in/getDLRReport?username=%s&apikey=%s&from=%s&to=%s&sendername=%s", 
	            		smsuser, apikey, fromDate, toDate, smssender);

	            // Create URL object
	            URL url = new URL(apiUrl);
	            HttpURLConnection connection = (HttpURLConnection) url.openConnection();

	            // Set request method
	            connection.setRequestMethod("GET");

	            // Get the response code
	            responseCode = connection.getResponseCode();
	            System.out.println("Response Code: " + responseCode);
	            
	            // Read the response
	            if (responseCode == HttpURLConnection.HTTP_OK) {
	                BufferedReader in = new BufferedReader(new InputStreamReader(connection.getInputStream()));
	                ObjectMapper objectMapper = new ObjectMapper();
	                reportResponses = objectMapper.readValue(in, new TypeReference<List<SMSReportResponse>>() {});
					/*
					 * String inputLine; StringBuilder content = new StringBuilder();
					 * 
					 * while ((inputLine = in.readLine()) != null) { content.append(inputLine); }
					 * // Print the response
	                System.out.println("Response Content: " + content.toString());
					 */

	                // Close connections
	                in.close();
	                connection.disconnect();

	                
	                
	            } else {
	                System.out.println("GET request failed");
	            }

	        } catch (Exception e) {
	            e.printStackTrace();
	        }
		 
		 if(responseCode==200) {
			 result.setSuccess(true);
			 result.setSmsDeliveryReport(reportResponses);

		 }
		 
		 return result;
	}


	public ResultResponse sendSMSFeesDueReminderWithFeesCat(SendSMSDto dto) {
		if (dto == null) {
			return ResultResponse.builder().build();
		}

		List<StudentFeesReport> studentFeesReportList = dto.getStudentFeesReportList();
		String[] studentIds = dto.getStudentIds();

		if (studentFeesReportList == null || studentFeesReportList.isEmpty() || studentIds == null || studentIds.length == 0) {
			return ResultResponse.builder().build();
		}

		Set<String> selectedStudentIds = new HashSet<>();
		for (String studentId : studentIds) {
			if (studentId != null && !studentId.trim().isEmpty()) {
				selectedStudentIds.add(studentId.trim());
			}
		}

		if (selectedStudentIds.isEmpty()) {
			return ResultResponse.builder().build();
		}

		String[] feesIds = dto.getFeesIds();
		Set<String> selectedFeeCategoryIds = new HashSet<>();
		boolean filterBySelectedFeeCategory = feesIds != null && feesIds.length > 0;

		if (filterBySelectedFeeCategory) {
			for (String feeId : feesIds) {
				if (feeId != null && !feeId.trim().isEmpty()) {
					selectedFeeCategoryIds.add(feeId.trim());
				}
			}
			if (selectedFeeCategoryIds.isEmpty()) {
				filterBySelectedFeeCategory = false;
			}
		}

		Map<String, Long> totalDueByStudentId = new LinkedHashMap<>();
		Map<String, Map<String, Long>> dueByStudentAndCategory = new LinkedHashMap<>();
		Map<String, String> phoneByStudentId = new LinkedHashMap<>();
		Map<String, String> nameByStudentId = new LinkedHashMap<>();
		Map<String, Set<String>> processedFeeCategoryByStudentId = new HashMap<>();

		for (StudentFeesReport studentFeesReport : studentFeesReportList) {
			if (studentFeesReport == null || studentFeesReport.getParents() == null || studentFeesReport.getParents().getStudent() == null
					|| studentFeesReport.getParents().getStudent().getSid() == null) {
				continue;
			}

			String studentId = String.valueOf(studentFeesReport.getParents().getStudent().getSid());
			if (!selectedStudentIds.contains(studentId)) {
				continue;
			}

			String phoneNo = studentFeesReport.getParents().getContactnumber();
			if (phoneNo != null) {
				phoneNo = phoneNo.trim();
			}
			if (phoneNo == null || phoneNo.length() != 10 || !phoneNo.matches("\\d{10}")) {
				continue;
			}

			phoneByStudentId.putIfAbsent(studentId, phoneNo);
			nameByStudentId.putIfAbsent(studentId, DataUtil.emptyString(studentFeesReport.getParents().getStudent().getName()));

			List<Studentfeesstructure> feeStructures = studentFeesReport.getStudentFeesStructure();
			if (feeStructures == null || feeStructures.isEmpty()) {
				continue;
			}

			Set<String> processedFeeCategoryIds = processedFeeCategoryByStudentId.computeIfAbsent(studentId, k -> new HashSet<>());
			Map<String, Long> categoryDueMap = dueByStudentAndCategory.computeIfAbsent(studentId, k -> new LinkedHashMap<>());
			long totalDue = totalDueByStudentId.getOrDefault(studentId, 0L);

			for (Studentfeesstructure feeStructure : feeStructures) {
				if (feeStructure == null || feeStructure.getFeescategory() == null || feeStructure.getFeescategory().getIdfeescategory() == null) {
					continue;
				}

				String feeCategoryId = String.valueOf(feeStructure.getFeescategory().getIdfeescategory());
				if (filterBySelectedFeeCategory && !selectedFeeCategoryIds.contains(feeCategoryId)) {
					continue;
				}

				if (!processedFeeCategoryIds.add(feeCategoryId)) {
					continue;
				}

				long feesAmount = feeStructure.getFeesamount() != null ? feeStructure.getFeesamount() : 0L;
				long feesPaid = feeStructure.getFeespaid() != null ? feeStructure.getFeespaid() : 0L;
				long concession = feeStructure.getConcession() != null ? feeStructure.getConcession().longValue() : 0L;
				long waiveoff = feeStructure.getWaiveoff() != null ? feeStructure.getWaiveoff() : 0L;
				long categoryDue = feesAmount - feesPaid - concession - waiveoff;

				if (categoryDue <= 0) {
					continue;
				}

				String categoryName = DataUtil.emptyString(feeStructure.getFeescategory().getFeescategoryname());
				if (categoryName.isEmpty()) {
					categoryName = "Fee";
				}

				categoryDueMap.put(categoryName, categoryDueMap.getOrDefault(categoryName, 0L) + categoryDue);
				totalDue += categoryDue;
			}

			totalDueByStudentId.put(studentId, totalDue);
		}

		boolean anySmsAttempted = false;
		boolean allSmsSucceeded = true;
		String reminderMessage = DataUtil.emptyString(dto.getMessage());
		String smsTemplateType = "feesreminderwithdueamount";

		for (Map.Entry<String, Long> entry : totalDueByStudentId.entrySet()) {
			long totalDue = entry.getValue() != null ? entry.getValue() : 0L;
			if (totalDue <= 0) {
				continue;
			}

			String studentId = entry.getKey();
			String phoneNo = phoneByStudentId.get(studentId);
			if (phoneNo == null || phoneNo.length() != 10 || !phoneNo.matches("\\d{10}")) {
				continue;
			}

			Map<String, Long> categoryDueMap = dueByStudentAndCategory.get(studentId);
			if (categoryDueMap == null || categoryDueMap.isEmpty()) {
				continue;
			}

			String studentName = DataUtil.emptyString(nameByStudentId.get(studentId));
			studentName = studentName.substring(0, Math.min(18, studentName.length()));

			StringBuilder categoryDetailsBuilder = new StringBuilder();
			for (Map.Entry<String, Long> categoryEntry : categoryDueMap.entrySet()) {
				if (categoryDetailsBuilder.length() > 0) {
					categoryDetailsBuilder.append(", ");
				}
				categoryDetailsBuilder.append(categoryEntry.getKey()).append(" Rs.").append(categoryEntry.getValue());
			}

			String message = "Rs." + totalDue + " (" + studentName + ") [" + categoryDetailsBuilder + "] : " + reminderMessage;
			anySmsAttempted = true;

			int resultSMS = sendSMS(phoneNo, message, smsTemplateType);
			if (resultSMS != HttpURLConnection.HTTP_OK) {
				allSmsSucceeded = false;
			}
		}

		if (anySmsAttempted && allSmsSucceeded) {
			return ResultResponse.builder().success(true).build();
		}

		return ResultResponse.builder().build();
	}
	
}
