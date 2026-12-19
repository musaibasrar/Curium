package org.ideoholic.curium.model.sendsms.service;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLEncoder;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Calendar;
import java.util.List;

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
import org.ideoholic.curium.util.PropertiesUtil;
import org.ideoholic.curium.util.SMSReportResponse;
import org.springframework.stereotype.Service;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLEncoder;
import java.text.DecimalFormat;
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

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
@RequiredArgsConstructor
public class SmsService {
	
	private final SmsDAO smsDao;

	private final PropertiesUtil propertiesUtil;
	
	public ResultResponse sendAllSMS(SendSMSDto dto, String branchId) {

		int noOfRecords = 100;
		int offset=0;
		
		if(branchId!=null){
		int maxRetries = 3;
		int attempts = 0;
			String queryMain ="From Parents as parents where ";
			String querySub = "";
			String addClass =dto.getAddClass();
			String addSec = dto.getAddSec();
			String conClassStudying = "";
			
			if(addClass.contains("ALL")){
				querySub = querySub + "parents.student.archive=0 and parents.student.passedout=0 AND parents.student.droppedout=0 and parents.student.leftout=0 AND parents.student.branchid="+Integer.parseInt(branchId);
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
					querySub = querySub + "parents.student.classstudying like '"+classStudying+"' AND parents.student.archive=0 and parents.student.passedout=0 AND parents.student.droppedout=0 and parents.student.leftout=0 AND parents.student.branchid="+Integer.parseInt(branchId);
				}	
			}
			
			queryMain = queryMain+querySub;

			double totalNumbers = smsDao.countNumbers(queryMain);
			int resultSMS=0;
			int iterations = (int) Math.ceil(totalNumbers/100);
			
			log.info("main query:"+queryMain);
			
			for(int i=0;i<iterations;i++){
				List<Object> pContacts = smsDao.readListOfObjectsPaginationALL(offset, noOfRecords, queryMain);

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
		log.info("Numbers are *** "+numbers);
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

			double totalNumbers = smsDao.countNumbers(queryMain);
			int resultSMS=0;
			int iterations = (int) Math.ceil(totalNumbers/100);
			
			log.info("main query:"+queryMain);
			
			for(int i=0;i<iterations;i++){
				List<Object> teacherContacts = smsDao.readListOfObjectsPaginationALL(offset, noOfRecords, queryMain);
				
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
	        
	        String sendsms = propertiesUtil.getPropertiesValue(templateType+"sendsms");
	        
	        if("yes".equalsIgnoreCase(sendsms)) {
	        	
	        String smsuser = propertiesUtil.getPropertiesValue("smsuser");
	        String smssender = propertiesUtil.getPropertiesValue("smssender");
	        String apikey = propertiesUtil.getPropertiesValue("apikey");
	        String peid = propertiesUtil.getPropertiesValue("peid");
	        String templateid = propertiesUtil.getPropertiesValue(templateType+"templateid");
	        String templatemessage = propertiesUtil.getPropertiesValue(templateType+"templatemessage");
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
		String data="username=" + URLEncoder.encode(smsuser, "UTF-8");
		data +="&message=" + URLEncoder.encode(templatemessage, "UTF-8");
		data +="&sendername=" + URLEncoder.encode(smssender, "UTF-8");
		data +="&smstype=" + "TRANS";
		data +="&numbers=" + URLEncoder.encode(phonenumbers, "UTF-8");
		data +="&apikey=" + apikey;
		data +="&peid=" + peid;
		data +="&templateid=" + templateid;
		// Send data
		
		String POST_URL = "http://sms.bulksmsind.in/sendSMS?"+data;
		log.info(templateType+": URL "+POST_URL);
		log.debug(templateType+": URL "+POST_URL);
        URL obj = new URL(POST_URL);
		HttpURLConnection con = (HttpURLConnection) obj.openConnection();
		con.setRequestMethod("POST");

		// For POST only - START
		con.setDoOutput(true);
		OutputStream os = con.getOutputStream();
		os.write("CURIUM".getBytes());
		os.flush();
		os.close();
		// For POST only - END

		responseCode = con.getResponseCode();
		log.info("POST Response Code :: " + responseCode);

		if (responseCode == HttpURLConnection.HTTP_OK) { //success
			BufferedReader in = new BufferedReader(new InputStreamReader(
					con.getInputStream()));
			String inputLine;
			StringBuffer response = new StringBuffer();

			while ((inputLine = in.readLine()) != null) {
				response.append(inputLine);
			}
			in.close();

			// print result
			log.info(response.toString());
		} else {
			log.error("POST request not worked");
		}}}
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
		        String smsuser = propertiesUtil.getPropertiesValue("smsuser");
		        String smssender = propertiesUtil.getPropertiesValue("smssender");
		        String apikey = propertiesUtil.getPropertiesValue("apikey");
		        String peid = propertiesUtil.getPropertiesValue("peid");
			 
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
