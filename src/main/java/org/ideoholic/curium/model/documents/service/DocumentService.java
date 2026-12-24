package org.ideoholic.curium.model.documents.service;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.OutputStream;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;

import javax.servlet.http.HttpServletResponse;

import org.apache.poi.ss.usermodel.BorderStyle;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.HorizontalAlignment;
import org.apache.poi.ss.usermodel.IndexedColors;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.xssf.usermodel.XSSFCellStyle;
import org.apache.poi.xssf.usermodel.XSSFFont;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.ideoholic.curium.dto.ResultResponse;
import org.ideoholic.curium.model.documents.dao.DocumentDAO;
import org.ideoholic.curium.model.documents.dto.CharacterDto;
import org.ideoholic.curium.model.documents.dto.CharacterResponseDto;
import org.ideoholic.curium.model.documents.dto.ParentDto;
import org.ideoholic.curium.model.documents.dto.SearchStudentDto;
import org.ideoholic.curium.model.documents.dto.SearchStudentResponseDto;
import org.ideoholic.curium.model.documents.dto.StudentNameSearchDto;
import org.ideoholic.curium.model.documents.dto.StudyCertificate;
import org.ideoholic.curium.model.documents.dto.TcResponseDto;
import org.ideoholic.curium.model.documents.dto.TransferCertificateDto;
import org.ideoholic.curium.model.documents.dto.TransferCertificateResponseDto;
import org.ideoholic.curium.model.documents.dto.TransferStatus;
import org.ideoholic.curium.model.documents.dto.Transfercertificate;
import org.ideoholic.curium.model.employee.dto.PrintMultipleRecordsResponseDto;
import org.ideoholic.curium.model.parents.dto.ParentListResponseDto;
import org.ideoholic.curium.model.parents.dto.Parents;
import org.ideoholic.curium.model.printids.dao.PrintIdsDAO;
import org.ideoholic.curium.model.std.service.StandardService;
import org.ideoholic.curium.model.student.dao.StudentDetailsDAO;
import org.ideoholic.curium.model.student.dto.Student;
import org.ideoholic.curium.model.student.dto.StudentIdsDto;
import org.ideoholic.curium.util.DataUtil;
import org.ideoholic.curium.util.DateUtil;
import org.springframework.stereotype.Service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
@RequiredArgsConstructor
public class DocumentService {
	

	private final DocumentDAO documentDao;
	
	private final PrintIdsDAO printIdsDao;

	private final StandardService standardService;
	
	private final StudentDetailsDAO studentDetailsDao;

	private final HttpServletResponse response;
	
	
	/**
    * Size of a byte buffer to read/write file
    */
   private static final int BUFFER_SIZE = 4096;
	
	
		public ResultResponse transferCertificate(String branchid) {
		if (branchid != null) {
			try {
				List<Parents> list = studentDetailsDao
						.getStudentsList("from Parents where branchid = " + Integer.parseInt(branchid));
				return ResultResponse.builder().success(true).resultList(list).build();
			} catch (Exception e) {
				e.printStackTrace();
			}
		}

		return ResultResponse.builder().success(false).build();
	}

	public TransferCertificateResponseDto generateTransferCertificate(TransferCertificateDto transferCertificateDto) {
		TransferCertificateResponseDto transferCertificateResponseDto = new TransferCertificateResponseDto();
		Parents parents = new Parents();
		Transfercertificate tc = new Transfercertificate();
		String transferCertificateString = null;
		
		int studentId = DataUtil.parseInt(transferCertificateDto.getStudentId());
		String leavingReason = DataUtil.emptyString(transferCertificateDto.getReason());
		String bookno = DataUtil.emptyString(transferCertificateDto.getBookNo());
		String tcno = DataUtil.emptyString(transferCertificateDto.getTcNo());
		String caste = DataUtil.emptyString(transferCertificateDto.getCaste());
		String classinword = DataUtil.emptyString(transferCertificateDto.getClassInWord());
		String lastexam = DataUtil.emptyString(transferCertificateDto.getLastExam());
		String failpass = DataUtil.emptyString(transferCertificateDto.getFailPass());
		String firstsubject = DataUtil.emptyString(transferCertificateDto.getFirstSubject());
		String secondsubject = DataUtil.emptyString(transferCertificateDto.getSecondSubject());
		String thirdsubject = DataUtil.emptyString(transferCertificateDto.getThirdSubject());
		String Fourthsubject = DataUtil.emptyString(transferCertificateDto.getFourthSubject());
		String Fifthsubject = DataUtil.emptyString(transferCertificateDto.getFifthSubject());
		String sixthsubject = DataUtil.emptyString(transferCertificateDto.getSixthSubject());
		String pinfig = DataUtil.emptyString(transferCertificateDto.getPinFig());
		String pinword = DataUtil.emptyString(transferCertificateDto.getPinWord());
		String dues = DataUtil.emptyString(transferCertificateDto.getDues());
		String concession = DataUtil.emptyString(transferCertificateDto.getConcession());
		String workingdays = DataUtil.emptyString(transferCertificateDto.getWorkingDays());
		String present = DataUtil.emptyString(transferCertificateDto.getPresent());
		String ncc = DataUtil.emptyString(transferCertificateDto.getNcc());
		String game = DataUtil.emptyString(transferCertificateDto.getGame());
		String conduct = DataUtil.emptyString(transferCertificateDto.getConduct());
		String datecert = DataUtil.emptyString(transferCertificateDto.getDateCert());
		String Remarks = DataUtil.emptyString(transferCertificateDto.getRemarks());
		Date dateOfTc = DateUtil.dateParserUpdateStd(transferCertificateDto.getDateOfTc());
		String studentAdmissionStatus = DataUtil.emptyString(transferCertificateDto.getStudentAdmissionStatus());
		
		Student student = studentDetailsDao.readUniqueObject(studentId);
		student.setReasonleaving(leavingReason);
		
			switch (studentAdmissionStatus) {
		
			    case "passedout":
			        student.setPassedout(1);
			        break;
		
			    case "leftout":
			        student.setLeftout(1);
			        break;
		
			    default:
			        break;
			}

		 
			 tc.setSid(studentId);
			 tc.setApplicationstatus("applied");
			 tc.setDateofissues(dateOfTc);
			 tc.setNoofissues(1);
			 
			 Transfercertificate transferCertificate = documentDao.getTransferCertificateDetails(tc.getSid()); 
			 if(transferCertificate != null){
				 String getStudentInfo  = "from Parents as parents where parents.student.sid="+studentId;
				 parents = studentDetailsDao.getStudentRecords(getStudentInfo);
				 String dateinword=new DateUtil().generateDateInWord(parents.getStudent().getDateofbirth());
				 transferCertificateResponseDto.setReason(leavingReason); 
				 transferCertificateResponseDto.setBookNo(bookno);
				 transferCertificateResponseDto.setTcNo(tcno);
				 transferCertificateResponseDto.setCaste(caste);
				 transferCertificateResponseDto.setClassInWord(classinword);	
				 transferCertificateResponseDto.setDateInWord(dateinword);
				 transferCertificateResponseDto.setLastExam(lastexam);	
				 transferCertificateResponseDto.setFailPass(failpass);	
				 transferCertificateResponseDto.setFirstSubject(firstsubject);
				 transferCertificateResponseDto.setSecondSubject(secondsubject);	
				 transferCertificateResponseDto.setThirdSubject(thirdsubject);
				 transferCertificateResponseDto.setFourthSubject(Fourthsubject);
				 transferCertificateResponseDto.setFifthSubject(Fifthsubject);
				 transferCertificateResponseDto.setSixthSubject(sixthsubject);
				 transferCertificateResponseDto.setPinFig(pinfig);
				 transferCertificateResponseDto.setPinWord(pinword);	
				 transferCertificateResponseDto.setDues(dues);
				 transferCertificateResponseDto.setConcession(concession);
				 transferCertificateResponseDto.setWorkingDays(workingdays);
				 transferCertificateResponseDto.setPresent(present);
				 transferCertificateResponseDto.setNcc(ncc);
				 transferCertificateResponseDto.setGame(game);
				 transferCertificateResponseDto.setConduct(conduct);
				 transferCertificateResponseDto.setDateCert(datecert);
				 transferCertificateResponseDto.setRemarks(Remarks);
				 transferCertificateResponseDto.setParents(parents);
				 transferCertificateResponseDto.setTc(tc);
				 transferCertificateResponseDto.setStatus(TransferStatus.TCEXISTS);
				 return transferCertificateResponseDto;
			 }else {
					transferCertificateString = documentDao.generateTransferCertificate(tc,student);
			}
		 
		 
		 if("true".equalsIgnoreCase(transferCertificateString)){
			 String getStudentInfo  = "from Parents as parents where parents.student.sid="+studentId;
			 parents = studentDetailsDao.getStudentRecords(getStudentInfo);
			 String dateinword=new DateUtil().generateDateInWord(parents.getStudent().getDateofbirth());
			 transferCertificateResponseDto.setReason(leavingReason); 
			 transferCertificateResponseDto.setBookNo(bookno);
			 transferCertificateResponseDto.setTcNo(tcno);
			 transferCertificateResponseDto.setCaste(caste);
			 transferCertificateResponseDto.setClassInWord(classinword);	
			 transferCertificateResponseDto.setDateInWord(dateinword);
			 transferCertificateResponseDto.setLastExam(lastexam);	
			 transferCertificateResponseDto.setFailPass(failpass);	
			 transferCertificateResponseDto.setFirstSubject(firstsubject);
			 transferCertificateResponseDto.setSecondSubject(secondsubject);	
			 transferCertificateResponseDto.setThirdSubject(thirdsubject);
			 transferCertificateResponseDto.setFourthSubject(Fourthsubject);
			 transferCertificateResponseDto.setFifthSubject(Fifthsubject);
			 transferCertificateResponseDto.setSixthSubject(sixthsubject);
			 transferCertificateResponseDto.setPinFig(pinfig);
			 transferCertificateResponseDto.setPinWord(pinword);	
			 transferCertificateResponseDto.setDues(dues);
			 transferCertificateResponseDto.setConcession(concession);
			 transferCertificateResponseDto.setWorkingDays(workingdays);
			 transferCertificateResponseDto.setPresent(present);
			 transferCertificateResponseDto.setNcc(ncc);
			 transferCertificateResponseDto.setGame(game);
			 transferCertificateResponseDto.setConduct(conduct);
			 transferCertificateResponseDto.setDateCert(datecert);
			 transferCertificateResponseDto.setRemarks(Remarks);
			 transferCertificateResponseDto.setParents(parents);
			 transferCertificateResponseDto.setTc(tc);
			 transferCertificateResponseDto.setStatus(TransferStatus.TCNEW);
			 return transferCertificateResponseDto;
		 }
		 transferCertificateResponseDto.setStatus(TransferStatus.TCFAILED);
		return transferCertificateResponseDto;
	}


		

		public TcResponseDto printTransferCertificate(int studentId) {
			TcResponseDto tcResponseDto = new TcResponseDto();
			Parents parents = new Parents();
			Transfercertificate tc = new Transfercertificate();

			tc = documentDao.getTransferCertificateDetails(studentId);

			String getStudentInfo = "from Parents as parents where parents.student.sid=" + studentId;
			parents = studentDetailsDao.getStudentRecords(getStudentInfo);
			tcResponseDto.setParents(parents);
			tcResponseDto.setTc(tc);

			if (tc.getTcid() != null) {
				tcResponseDto.setSuccess(true);
			} else {
				tcResponseDto.setSuccess(false);
			}
			return tcResponseDto;
		}

		
	public ParentListResponseDto admissionAbstract(String branchid) {
		ParentListResponseDto studentListAaResponseDto = ParentListResponseDto.builder().build();
		if(branchid!=null){
			try {
				List<Parents> list = studentDetailsDao.getStudentsList("from Parents where branchid = "+Integer.parseInt(branchid.toString()));
				studentListAaResponseDto.setParentsList(list);
				
				 ResultResponse resultResponse = standardService.viewClasses(branchid);
				 studentListAaResponseDto.setClasssecList(resultResponse.getResultList());
				studentListAaResponseDto.setSuccess(true);
			} catch (Exception e) {
				e.printStackTrace();
			}
		}
		//studentListAaResponseDto.setSuccess(false);
		return studentListAaResponseDto;
	
	}
	

	public SearchStudentResponseDto searchForStudents(SearchStudentDto searchStudentDto, String branchid) {
		SearchStudentResponseDto searchStudentResponseDto = SearchStudentResponseDto.builder().build();
		List<Parents> searchStudentList = new ArrayList<>();
		if (branchid != null) {
			String queryMain = "From Parents as parents where";
			String studentname = DataUtil.emptyString(searchStudentDto.getNameSearch());
			String admissionNumber = DataUtil.emptyString(searchStudentDto.getAdmNo());
			String addClass = searchStudentDto.getClassSearch();
			String addSec = searchStudentDto.getSecSearch();
			String conClassStudying = "";

			if (!addClass.equalsIgnoreCase("")) {

				conClassStudying = addClass + "--" + "%";

			}
			if (!addSec.equalsIgnoreCase("")) {
				conClassStudying = addClass;
				conClassStudying = conClassStudying + "--" + addSec + "%";
			}

			String classStudying = DataUtil.emptyString(conClassStudying);
			String querySub = "";

			if (!studentname.equalsIgnoreCase("")) {
				querySub = " parents.student.name like '%" + studentname + "%'";
			}

			if (!classStudying.equalsIgnoreCase("") && !querySub.equalsIgnoreCase("")) {
				querySub = querySub + " AND parents.student.classstudying like '" + classStudying + "'";
			} else if (!classStudying.equalsIgnoreCase("")) {
				querySub = querySub + " parents.student.classstudying like '" + classStudying + "'";
			}

			if (!admissionNumber.equalsIgnoreCase("") && !querySub.equalsIgnoreCase("")) {
				querySub = querySub + " AND parents.student.admissionnumber = '" + admissionNumber + "'";
			} else if (!admissionNumber.equalsIgnoreCase("")) {
				querySub = querySub + " parents.student.admissionnumber = '" + admissionNumber + "'";
			}

			if (!"".equalsIgnoreCase(querySub)) {
				queryMain = queryMain + querySub
						+ " AND parents.student.archive=0 and parents.student.passedout=0 AND parents.student.droppedout=0 and parents.student.leftout=0 AND parents.branchid="
						+ Integer.parseInt(branchid)
						+ " order by parents.student.admissionnumber ASC";
				log.debug("QUERY*********** {}", queryMain);
				searchStudentList = studentDetailsDao.getStudentsList(queryMain);
			}
			searchStudentResponseDto.setSuccess(true);
		}
		searchStudentResponseDto.setSearchStudentList(searchStudentList);
		return searchStudentResponseDto;

	}

	
		public ResultResponse exportAdmissionAbstract(StudentIdsDto studentIdsDto, String branchid) {
		
		
		List<Parents> listOfStudentRecords = new LinkedList<Parents>();

		if (studentIdsDto.getStudentIds() != null) {
			for (String id : studentIdsDto.getStudentIds()) {
				if (id != null || id != "") {
					String queryMain = "From Parents as parents where parents.branchid="+branchid+" AND parents.student.id = "+id+" order by parents.student.admissionnumber ASC";

					Parents searchStudentRecords = studentDetailsDao.getStudentRecords(queryMain);
					listOfStudentRecords.add(searchStudentRecords);
				}

			}
			try {
				if (exportDataToExcel(listOfStudentRecords)) {
					return ResultResponse.builder().success(true).build();
				} 

			} catch (Exception e) {
				e.printStackTrace();
			}
		}

		 return ResultResponse.builder().success(false).build();

	}


		
	private boolean exportDataToExcel(List<Parents> listOfStudentRecords) {

		boolean writeSucees = false;
		
		try {

			// Creating an excel file
			XSSFWorkbook workbook = new XSSFWorkbook();
			XSSFSheet sheet = workbook.createSheet("Page 1");
			XSSFSheet sheetTwo = workbook.createSheet("Page 2");
			Map<String, Object[]> data = new HashMap<String, Object[]>();
			Map<String, Object[]> dataTwo = new HashMap<String, Object[]>();
			Map<String, Object[]> headerDataTop = new HashMap<String, Object[]>();
			Map<String, Object[]> headerDataSN = new HashMap<String, Object[]>();
			Map<String, Object[]> headerData = new HashMap<String, Object[]>();
			Map<String, Object[]> headerDataTwo = new HashMap<String, Object[]>();
			
			headerDataTop.put("HeaderTop",
					new Object[] { "ADMISSION ABSTRACT"});
			
			headerDataSN.put("HeaderSN",
					new Object[] { "Name of school: "});
			
			headerData.put("Header",
					new Object[] { "Admission No.", "Cumulative Record No. with date of opening", "Name in Full", "Boy or Girl", "Date of Birth",
							"Father and mother Name and occupation", "Parents Annual Income", "Number Of Dependence", "Nationality, Religion and caste",
							"Mother Tongue", "Guardian Name and Address"});
			
			headerDataTwo.put("Header",
					new Object[] { "Permanent address of the Pupil", "Last schoool attended", "Standard last studied", "No.& date of transfer certificate",
							"Standard to which admitted with school", "Date of admission", "Subsequent progress", "Class of leaving",
							"Date of leaving school", "Reason for leaving", "No. & date of transfer cerificate issed", "Remarks"});
			
			int i = 1;
			for (Parents studentDetails : listOfStudentRecords) {
				data.put(Integer.toString(i),
						new Object[] { studentDetails.getStudent().getAdmissionnumber(), studentDetails.getStudent().getCrecord()+"/"+studentDetails.getStudent().getCrecorddate(),
								studentDetails.getStudent().getName(),
								studentDetails.getStudent().getGender(),
								getStringDate(studentDetails.getStudent().getDateofbirth()),
								studentDetails.getFathersname()+" / "+studentDetails.getMothersname(),
								studentDetails.getParentsannualincome(),
								studentDetails.getNoofdependents(),
								studentDetails.getStudent().getNationality()+","+studentDetails.getStudent().getReligion()+" and "+studentDetails.getStudent().getCaste(),
								studentDetails.getStudent().getMothertongue(), ""});
				
				dataTwo.put(Integer.toString(i),
						new Object[] { studentDetails.getAddresspermanent(), studentDetails.getStudent().getSchoollastattended(),
								studentDetails.getStudent().getStdlaststudied(),
								studentDetails.getStudent().getNooftc()+"/"+studentDetails.getStudent().getDateoftc(),
								studentDetails.getStudent().getClassadmittedin(),
								getStringDate(studentDetails.getStudent().getAdmissiondate()),
								studentDetails.getStudent().getSubsequentprogress(),
								studentDetails.getStudent().getClassonleaving(),
								getStringDate(studentDetails.getStudent().getDateleaving()),
								studentDetails.getStudent().getReasonleaving(),
								studentDetails.getStudent().getNotcissued()+"/"+studentDetails.getStudent().getDatetcissued(),
								studentDetails.getStudent().getRemarks()});
				i++;
			}
			
			//Fonts
			 XSSFFont font= workbook.createFont();
			    font.setFontHeightInPoints((short)20);
			    font.setFontName("Arial");
			    font.setColor(IndexedColors.BLACK.getIndex());
			    font.setBold(true);
			    font.setItalic(false);
			    
			 XSSFFont headerFont= workbook.createFont();
			 	headerFont.setFontName("Arial");
			 	headerFont.setColor(IndexedColors.BLACK.getIndex());
			 	headerFont.setBold(true);
			 	headerFont.setItalic(false);    

			
			//styles
			 XSSFCellStyle style = workbook.createCellStyle();
			 style.setFont(font);
			 
			 XSSFCellStyle stylePage2 = workbook.createCellStyle();
			 stylePage2.setFont(headerFont);
			 
			 XSSFCellStyle styleHeader = workbook.createCellStyle();
			 styleHeader.setFont(headerFont);
			 styleHeader.setWrapText(true);
			 styleHeader.setAlignment(HorizontalAlignment.CENTER); 
			 styleHeader.setRotation((short)90);
			 styleHeader.setBorderBottom(BorderStyle.THIN);
			 styleHeader.setBorderTop(BorderStyle.THIN);
			 styleHeader.setBorderRight(BorderStyle.THIN);
			 styleHeader.setBorderLeft(BorderStyle.THIN);
			 
			 XSSFCellStyle styleRows = workbook.createCellStyle();
			 styleRows.setBorderTop(BorderStyle.THIN);
			 styleRows.setBorderRight(BorderStyle.THIN);
			 styleRows.setBorderLeft(BorderStyle.THIN);
			 
			 //End Style
			 
			// Sheet One
			
			Row headerRow = sheet.createRow(0);
			Object[] objArrHeaderTop = headerDataTop.get("HeaderTop");
			int cellnumber = 2;
			for (Object obj : objArrHeaderTop) {
				Cell cell = headerRow.createCell(cellnumber++);
				if (obj instanceof String)
					cell.setCellValue((String) obj);
					cell.setCellStyle(style);
			}
			
			Row headerRowSN = sheet.createRow(2);
			Object[] objArrHeaderSN = headerDataSN.get("HeaderSN");
			int cellnumSN = 2;
			for (Object obj : objArrHeaderSN) {
				Cell cell = headerRowSN.createCell(cellnumSN++);
				if (obj instanceof String)
					cell.setCellValue((String) obj);
					cell.setCellStyle(stylePage2);
			}
			
			Row headerRowT = sheet.createRow(4);
			Object[] objArrHeader = headerData.get("Header");
			int cellnum1 = 0;
			for (Object obj : objArrHeader) {
				Cell cell = headerRowT.createCell(cellnum1++);
				if (obj instanceof String)
					cell.setCellValue((String) obj);
					cell.setCellStyle(styleHeader);
			}
			
			Set<String> keyset = data.keySet();
			int rownum = 5;
			for (String key : keyset) {
				Row row = sheet.createRow(rownum++);
				Object[] objArr = data.get(key);
				int cellnum = 0;
				for (Object obj : objArr) {
					Cell cell = row.createCell(cellnum++);
					if (obj instanceof Date)
						cell.setCellValue((Date) obj);
					else if (obj instanceof Boolean)
						cell.setCellValue((Boolean) obj);
					else if (obj instanceof String)
						cell.setCellValue((String) obj);
					else if (obj instanceof Double)
						cell.setCellValue((Double) obj);
					
					cell.setCellStyle(styleRows);
				}
			}
			
			// Sheet Two
			Row headerRowTwo = sheetTwo.createRow(0);
			Object[] objArrHeaderTwo = headerDataTwo.get("Header");
			int cellnumTwo = 0;
			for (Object obj : objArrHeaderTwo) {
				Cell cell = headerRowTwo.createCell(cellnumTwo++);
				if (obj instanceof String)
					cell.setCellValue((String) obj);
					cell.setCellStyle(styleHeader);
			}
			Set<String> keysetTwo= dataTwo.keySet();
			int rownumTwo = 1;
			for (String key : keysetTwo) {
				Row row = sheetTwo.createRow(rownumTwo++);
				Object[] objArr = dataTwo.get(key);
				int cellnum = 0;
				for (Object obj : objArr) {
					Cell cell = row.createCell(cellnum++);
					if (obj instanceof Date)
						cell.setCellValue((Date) obj);
					else if (obj instanceof Boolean)
						cell.setCellValue((Boolean) obj);
					else if (obj instanceof String)
						cell.setCellValue((String) obj);
					else if (obj instanceof Double)
						cell.setCellValue((Double) obj);
					cell.setCellStyle(styleRows);
				}
			}
			
			
				FileOutputStream out = new FileOutputStream(new File(System.getProperty("java.io.tmpdir")+"/admissionabstract.xlsx"));
				workbook.write(out);
				out.close();
				writeSucees = true;
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		return writeSucees;
	}


	private Object getStringDate(Date date) {
		
		if(date!=null) {
		    SimpleDateFormat formatter=new SimpleDateFormat("dd/MM/yyyy");  
			return formatter.format(date);
		}
		return null;
	}


	public ResultResponse downlaodFile() {
		try {

			File downloadFile = new File(System.getProperty("java.io.tmpdir")+"/admissionabstract.xlsx");
	        FileInputStream inStream = new FileInputStream(downloadFile);

	        // get MIME type of the file
			String mimeType = "application/vnd.ms-excel";

			// set content attributes for the response
			response.setContentType(mimeType);
			// response.setContentLength((int) bis.length());

			// set headers for the response
			String headerKey = "Content-Disposition";
			String headerValue = String.format("attachment; filename=\"%s\"",
					"admissionabstract.xlsx");
			response.setHeader(headerKey, headerValue);

			// get output stream of the response
			OutputStream outStream = response.getOutputStream();

			byte[] buffer = new byte[BUFFER_SIZE];
			int bytesRead = -1;

			// write bytes read from the input stream into the output stream
			while ((bytesRead = inStream.read(buffer)) != -1) {
				outStream.write(buffer, 0, bytesRead);
			}

			inStream.close();
			outStream.close();
			return ResultResponse.builder().success(true).build();
		} catch (Exception e) {
			log.error(e.getMessage(), e);
		}
		return ResultResponse.builder().success(false).build();
	}


	public SearchStudentResponseDto multiClassSearchAdmissoinReport(StudentNameSearchDto studentNameSearchDto,String branchid) {

		SearchStudentResponseDto searchStudentResponseDto= new SearchStudentResponseDto();
		List<Parents> searchStudentList = new ArrayList<>();
		
		if(branchid!=null){
		
		String queryMain = "From Parents as parents where parents.student.yearofadmission = '"+studentNameSearchDto.getYearOfAdmission()+"' AND ";
		String studentname = DataUtil.emptyString(studentNameSearchDto.getNameSearch());
		String[] addClass = studentNameSearchDto.getClassSearch();
		//String addSec = request.getParameter("secsearch");
		StringBuffer conClassStudying = new StringBuffer();

			int i = 0;
			for (String classOne : addClass) {
				
				if(i>0) {
					conClassStudying.append("' OR parents.student.classstudying LIKE '"+classOne+"--"+"%");
				}else {
					conClassStudying.append(classOne+"--"+"%");
				}
				
				i++;
			}
			
		
		/*if (!addSec.equalsIgnoreCase("")) {
			//conClassStudying = addClass;
			conClassStudying = conClassStudying+"--"+addSec+"%";
		}*/

		String classStudying = DataUtil.emptyString(conClassStudying.toString());
		String querySub = "";

		if (!studentname.equalsIgnoreCase("")) {
			querySub = " parents.student.name like '%" + studentname + "%' and parents.student.branchid="+Integer.parseInt(branchid);
		}

		if (!classStudying.equalsIgnoreCase("")
				&& !querySub.equalsIgnoreCase("")) {
			querySub = querySub + " AND (parents.student.classstudying like '"
					+ classStudying + "') AND parents.student.branchid="+Integer.parseInt(branchid)+" order by parents.student.admissionnumber ASC";
		} else if (!classStudying.equalsIgnoreCase("")) {
			querySub = querySub + " (parents.student.classstudying like '"
					+ classStudying + "') AND parents.student.branchid="+Integer.parseInt(branchid)+" order by parents.student.admissionnumber ASC";
		}

		if(!"".equalsIgnoreCase(querySub)) {
			queryMain = queryMain + querySub;
			searchStudentList = studentDetailsDao.getStudentsList(queryMain);
		}
		
	}
		searchStudentResponseDto.setSearchStudentList(searchStudentList);
        
		return searchStudentResponseDto;
	}


	public SearchStudentResponseDto multiClassSearchPendingAdmissoinReport(StudentNameSearchDto studentNameSearchDto,
			String branchid, String currentAcademicYear) {

		SearchStudentResponseDto searchStudentResponseDto = new SearchStudentResponseDto();
		List<Parents> searchStudentList = new ArrayList<>();

		if (branchid != null) {

			String queryMain = "From Parents as parents where parents.student.promotedyear != '" + currentAcademicYear
					+ "' AND ";
			String studentname = DataUtil.emptyString(studentNameSearchDto.getNameSearch());
			String[] addClass = studentNameSearchDto.getClassSearch();
			// String addSec = request.getParameter("secsearch");
			StringBuffer conClassStudying = new StringBuffer();

			int i = 0;
			for (String classOne : addClass) {

				if (i > 0) {
					conClassStudying.append("' OR parents.student.classstudying LIKE '" + classOne + "--" + "%");
				} else {
					conClassStudying.append(classOne + "--" + "%");
				}

				i++;
			}

			/*
			 * if (!addSec.equalsIgnoreCase("")) { //conClassStudying = addClass;
			 * conClassStudying = conClassStudying+"--"+addSec+"%"; }
			 */

			String classStudying = DataUtil.emptyString(conClassStudying.toString());
			String querySub = "";

			if (!studentname.equalsIgnoreCase("")) {
				querySub = " parents.student.name like '%" + studentname + "%' and parents.student.branchid="
						+ Integer.parseInt(branchid);
			}

			if (!classStudying.equalsIgnoreCase("") && !querySub.equalsIgnoreCase("")) {
				querySub = querySub + " AND (parents.student.classstudying like '" + classStudying
						+ "') AND parents.student.branchid=" + Integer.parseInt(branchid)
						+ " order by parents.student.admissionnumber ASC";
			} else if (!classStudying.equalsIgnoreCase("")) {
				querySub = querySub + " (parents.student.classstudying like '" + classStudying
						+ "') AND parents.student.branchid=" + Integer.parseInt(branchid)
						+ " order by parents.student.admissionnumber ASC";
			}

			if (!"".equalsIgnoreCase(querySub)) {
				queryMain = queryMain + querySub;
				searchStudentList = studentDetailsDao.getStudentsList(queryMain);
			}

		}

		searchStudentResponseDto.setSearchStudentList(searchStudentList);
		return searchStudentResponseDto;

	}	
	
	public CharacterResponseDto printCharacterCertificate(CharacterDto characterDto) {
		CharacterResponseDto characterResponseDto = new CharacterResponseDto();
		String[] characterList = characterDto.getCharacterStudent();
		characterResponseDto.setCharacterStudent(characterList);
		return characterResponseDto;
	}


	public List<ParentDto> GenerateCharacterCertificate(StudentIdsDto studentIdsDto) {
		ParentDto parentDto = null;
		String[] studentIds = studentIdsDto.getStudentIds();
		List<ParentDto> parentsList = new ArrayList<>();

		if (studentIds != null) {
			for (String studentId : studentIds) {
				String getStudentInfo = "from Parents as parents where parents.student.sid = " + studentId;
				Parents parents = studentDetailsDao.getStudentRecords(getStudentInfo);
				parentDto = new ParentDto();
				parentDto.setParents(parents);
				parentsList.add(parentDto);
			}
		}

		return parentsList;
	}
	
	public ParentDto generateStudyCertificate(StudentIdsDto studentIdsDto, String academicyear, String branchId, String userId) {
		ParentDto parentDto = null;
		String[] studentIds = studentIdsDto.getStudentIds();
		
		List<Parents> parentsList = new ArrayList<>();

		if (studentIds != null) {
			for (String studentId : studentIds) {
				String getStudentInfo = "from Parents as parents where parents.student.sid = " + studentId;
				Parents parents = studentDetailsDao.getStudentRecords(getStudentInfo);
				if (parents != null && parents.getStudent() != null) {
					StudyCertificate studyCertificate = new StudyCertificate();
					studyCertificate.setName(parents.getStudent().getName());
					studyCertificate.setFatherName(parents.getFathersname());
					studyCertificate.setReason("education");
					studyCertificate.setClassStudying(parents.getStudent().getClassstudying());
					studyCertificate.setAcademicYear(academicyear);
					studyCertificate.setBranchId(Integer.parseInt(branchId));
					studyCertificate.setDateofissues(new Date());
					studyCertificate.setSid(parents.getStudent().getSid());
					studyCertificate.setUid(parents.getStudent().getStudentexternalid());
					studyCertificate.setUserid(Integer.parseInt(userId));
					boolean success = documentDao.add(studyCertificate);
					if (success) {
						parentDto = new ParentDto();
						parentDto.setParents(parents);
						parentsList.add(parents);
						parentDto.setParentsList(parentsList);
					}
				}
			}
		}
		
		return parentDto;
	}
		 
		 public CharacterResponseDto viewTcDetail() {
				CharacterResponseDto characterResponseDto = new CharacterResponseDto();
				List<Transfercertificate> tc = documentDao.getTCertificateDetails();
				List<Integer> sid = new ArrayList<>(); 
				for (Transfercertificate transfercertificate : tc) {
					sid.add(transfercertificate.getSid());
				}
				List<Parents> listofParents = studentDetailsDao.getReferredList(sid);
				
				for (Parents parents : listofParents) {
					int studentId = parents.getStudent().getSid();
					
					for (Transfercertificate transferCert : tc) {
						int tcSid = transferCert.getSid();
						if(studentId==tcSid) {
							Student student = parents.getStudent();
							student.setNotcissued(transferCert.getNoofissues());
							student.setNooftc(transferCert.getTcid());
							student.setDatetcissued(transferCert.getDateofissues());
							parents.setStudent(student);
						}
						
					}
				}
				characterResponseDto.setListofParents(listofParents);
				return characterResponseDto;
			}


			public CharacterResponseDto printTcList(CharacterDto characterDto, String branchId) {
				CharacterResponseDto characterResponseDto = new CharacterResponseDto();
				String[] feesIds = characterDto.getSIds();
				List<Transfercertificate> tc = documentDao.getTCertificateDetails();
				List<Integer> sid = new ArrayList<>(); 
				for (String id : feesIds) {
				    sid.add(Integer.parseInt(id));
				}
						List<Parents> listofParents = studentDetailsDao.getReferredList(sid);
				
				for (Parents parents : listofParents) {
					int studentId = parents.getStudent().getSid();
					
					for (Transfercertificate transferCert : tc) {
						int tcSid = transferCert.getSid();
						if(studentId==tcSid) {
							Student student = parents.getStudent();
							student.setNotcissued(transferCert.getNoofissues());
							student.setNooftc(transferCert.getTcid());
							student.setDatetcissued(transferCert.getDateofissues());
							parents.setStudent(student);
						}
						
					}
				}
				characterResponseDto.setListofParents(listofParents);
				characterResponseDto.setSuccess(true);
				return characterResponseDto;
			}

			public CharacterResponseDto viewScDetail(String branchId) {
				CharacterResponseDto characterResponseDto = new CharacterResponseDto();
				List<StudyCertificate>  studyCertificate = documentDao.getStudentCertificateList(Integer.parseInt(branchId));
				characterResponseDto.setStudyCertificate(studyCertificate);
				return characterResponseDto;
			}

			public CharacterResponseDto printScList(CharacterDto characterDto, String branchId) {
				CharacterResponseDto characterResponseDto = new CharacterResponseDto();
				String[] sIds = characterDto.getSIds();
				List<StudyCertificate> listStudyCertificate = documentDao.getListOfIssuedStudyCertificate(sIds, Integer.parseInt(branchId));
				characterResponseDto.setStudyCertificate(listStudyCertificate);
				characterResponseDto.setSuccess(true);
				return characterResponseDto;
			}

			public PrintMultipleRecordsResponseDto printAdmissionAbstract(StudentIdsDto studentIdsDto, String string) {
				PrintMultipleRecordsResponseDto printMultipleEmployeesResponseDto = new PrintMultipleRecordsResponseDto();
		        String[] studentIDs = studentIdsDto.getStudentIds();
		        Parents parentsDetails = new Parents();
		     
		        	
		          int i = 1;
		       
		          for (String id : studentIDs) {

		              
		        	  log.debug("Value of i is {}", i);
		               parentsDetails = printIdsDao.printMultipleIds(id);
		               
		               //PersonalDetails personal = new PersonalDetailsDAO().printMultiple(pid);

		               if (parentsDetails != null) {
		            	   printMultipleEmployeesResponseDto.getResultParams().put("studentname" + i + "", parentsDetails.getStudent().getName());
		            	   printMultipleEmployeesResponseDto.getResultParams().put("fathersname" + i + "", parentsDetails.getFathersname());
		            	   printMultipleEmployeesResponseDto.getResultParams().put("mothersname" + i + "", parentsDetails.getMothersname());
		            	   printMultipleEmployeesResponseDto.getResultParams().put("classsection" + i + "", parentsDetails.getStudent().getClassstudying());
		            	   printMultipleEmployeesResponseDto.getResultParams().put("studentpic" + i + "", parentsDetails.getStudent().getStudentpic());
		            	   printMultipleEmployeesResponseDto.getResultParams().put("contactnumber" + i + "", parentsDetails.getContactnumber());
		            	   printMultipleEmployeesResponseDto.getResultParams().put("address" + i + "", parentsDetails.getAddresspermanent());
		            	   printMultipleEmployeesResponseDto.getResultParams().put("dateofbirth" + i + "", DateUtil.dateParserddMMYYYY(parentsDetails.getStudent().getDateofbirth()));
		            	   printMultipleEmployeesResponseDto.getResultParams().put("rollnumber" + i + "", parentsDetails.getStudent().getSts());
		            	   printMultipleEmployeesResponseDto.getResultParams().put("admissionnumber" + i + "", parentsDetails.getStudent().getAdmissionnumber());
		            	   printMultipleEmployeesResponseDto.getResultParams().put("profession" + i + "", DataUtil.emptyString(parentsDetails.getProfession()));
		            	   printMultipleEmployeesResponseDto.getResultParams().put("noofdependence" + i + "", DataUtil.emptyString(parentsDetails.getNoofdependents() != null? parentsDetails.getNoofdependents().toString(): ""));
		            	   printMultipleEmployeesResponseDto.getResultParams().put("annualincome" + i + "", DataUtil.emptyString(parentsDetails.getParentsannualincome()));
		            	   printMultipleEmployeesResponseDto.getResultParams().put("religion" + i + "", DataUtil.emptyString(parentsDetails.getStudent().getReligion()));
		            	   printMultipleEmployeesResponseDto.getResultParams().put("nationality" + i + "", DataUtil.emptyString(parentsDetails.getStudent().getNationality()));
		            	   printMultipleEmployeesResponseDto.getResultParams().put("caste" + i + "", DataUtil.emptyString(parentsDetails.getStudent().getCaste()));
		            	   printMultipleEmployeesResponseDto.getResultParams().put("gender" + i + "",parentsDetails.getStudent().getGender());
		            	   printMultipleEmployeesResponseDto.getResultParams().put("sts" + i + "",parentsDetails.getStudent().getSts());
		            	   printMultipleEmployeesResponseDto.getResultParams().put("mothertongue" + i + "",DataUtil.emptyString(parentsDetails.getStudent().getMothertongue()));
		            	   printMultipleEmployeesResponseDto.getResultParams().put("schoollastattended" + i + "",DataUtil.emptyString(parentsDetails.getStudent().getSchoollastattended()));
		            	   printMultipleEmployeesResponseDto.getResultParams().put("stdlastattended" + i + "",DataUtil.emptyString(parentsDetails.getStudent().getStdlaststudied()));
		            	   printMultipleEmployeesResponseDto.getResultParams().put("admissiondate" + i + "",DataUtil.emptyString(DateUtil.dateParserddMMYYYY(parentsDetails.getStudent().getAdmissiondate())));  
		            	   printMultipleEmployeesResponseDto.getResultParams().put("classonleaving" + i + "",DataUtil.emptyString(parentsDetails.getStudent().getClassonleaving()));
		            	   printMultipleEmployeesResponseDto.getResultParams().put("dateofleaving" + i + "",DataUtil.emptyString(DateUtil.dateParserddMMYYYY(parentsDetails.getStudent().getDateleaving())));
		            	   printMultipleEmployeesResponseDto.getResultParams().put("reasonofleaving" + i + "",parentsDetails.getStudent().getReasonleaving());
		            	   printMultipleEmployeesResponseDto.getResultParams().put("crecord" + i + "",DataUtil.emptyString(parentsDetails.getStudent().getCrecord()));
		            	   printMultipleEmployeesResponseDto.getResultParams().put("crecorddate" + i + "",DataUtil.emptyString(DateUtil.dateParserddMMYYYY(parentsDetails.getStudent().getCrecorddate())));
		            	   printMultipleEmployeesResponseDto.getResultParams().put("subsequentprogress" + i + "",DataUtil.emptyString(parentsDetails.getStudent().getSubsequentprogress()));
		            	   printMultipleEmployeesResponseDto.getResultParams().put("notcissued" + i + "", DataUtil.emptyString(parentsDetails.getStudent().getNotcissued() != null? parentsDetails.getStudent().getNotcissued().toString(): ""));
		            	   printMultipleEmployeesResponseDto.getResultParams().put("datetcissued" + i + "",DataUtil.emptyString(DateUtil.dateParserddMMYYYY(parentsDetails.getStudent().getDatetcissued())));
		            	   printMultipleEmployeesResponseDto.getResultParams().put("remark" + i + "",parentsDetails.getStudent().getRemarks());
		            	   printMultipleEmployeesResponseDto.getResultParams().put("age" + i + "",DataUtil.emptyString(parentsDetails.getStudent().getAge()));
		            	   //result = true;
		               }

		               i++;
		           }
		       
		       printMultipleEmployeesResponseDto.setTotalNumberOfRecords(i - 1);
		       
		       
		        if (parentsDetails == null) {
		        	printMultipleEmployeesResponseDto.setSuccess(false);
		        } else {
		        	printMultipleEmployeesResponseDto.setSuccess(true);
		        }
		        return printMultipleEmployeesResponseDto;
			}
			
			public SearchStudentResponseDto multiClassSearchRegistrationReport(StudentNameSearchDto studentNameSearchDto, String branchid) {

				SearchStudentResponseDto searchStudentResponseDto = new SearchStudentResponseDto();
				List<Parents> searchStudentList = new ArrayList<Parents>();
				
				if(branchid!=null){
				
				String queryMain = "From Parents as parents where parents.Student.yearofadmission = '"+studentNameSearchDto.getYearOfAdmission()+"' AND parents.Student.stream = 'Registration' AND ";
				String studentname = DataUtil.emptyString(studentNameSearchDto.getNameSearch());
				String[] addClass = studentNameSearchDto.getClassSearch();
				//String addSec = request.getParameter("secsearch");
				StringBuffer conClassStudying = new StringBuffer();

					int i = 0;
					for (String classOne : addClass) {
						
						if(i>0) {
							conClassStudying.append("' OR parents.Student.classstudying LIKE '"+classOne+"--"+"%");
						}else {
							conClassStudying.append(classOne+"--"+"%");
						}
						
						i++;
					}
					
				
				/*if (!addSec.equalsIgnoreCase("")) {
					//conClassStudying = addClass;
					conClassStudying = conClassStudying+"--"+addSec+"%";
				}*/

				String classStudying = DataUtil.emptyString(conClassStudying.toString());
				String querySub = "";

				if (!studentname.equalsIgnoreCase("")) {
					querySub = " parents.Student.name like '%" + studentname + "%' and parents.Student.branchid="+Integer.parseInt(branchid);
				}

				if (!classStudying.equalsIgnoreCase("")
						&& !querySub.equalsIgnoreCase("")) {
					querySub = querySub + " AND (parents.Student.classstudying like '"
							+ classStudying + "') AND parents.Student.branchid="+Integer.parseInt(branchid)+" order by parents.Student.admissionnumber ASC";
				} else if (!classStudying.equalsIgnoreCase("")) {
					querySub = querySub + " (parents.Student.classstudying like '"
							+ classStudying + "') AND parents.Student.branchid="+Integer.parseInt(branchid)+" order by parents.Student.admissionnumber ASC";
				}

				if(!"".equalsIgnoreCase(querySub)) {
					queryMain = queryMain + querySub;
					searchStudentList = studentDetailsDao.getStudentsList(queryMain);
				}
				
			}
				searchStudentResponseDto.setSearchStudentList(searchStudentList);

				return searchStudentResponseDto;
			}
			
		public TransferCertificateResponseDto generateTransferCertificatePreview(TransferCertificateDto transferCertificateDto) {
			TransferCertificateResponseDto transferCertificateResponseDto = new TransferCertificateResponseDto();
			Student student = new Student();
			Parents parents = new Parents();
			Transfercertificate tc = new Transfercertificate();
			String transferCertificateString = null;
			
			int studentId = DataUtil.parseInt(transferCertificateDto.getStudentId());
			String leavingReason = DataUtil.emptyString(transferCertificateDto.getReason());
			String bookno = DataUtil.emptyString(transferCertificateDto.getBookNo());
			String tcno = DataUtil.emptyString(transferCertificateDto.getTcNo());
			String caste = DataUtil.emptyString(transferCertificateDto.getCaste());
			String classinword = DataUtil.emptyString(transferCertificateDto.getClassInWord());
			String lastexam = DataUtil.emptyString(transferCertificateDto.getLastExam());
			String failpass = DataUtil.emptyString(transferCertificateDto.getFailPass());
			String firstsubject = DataUtil.emptyString(transferCertificateDto.getFirstSubject());
			String secondsubject = DataUtil.emptyString(transferCertificateDto.getSecondSubject());
			String thirdsubject = DataUtil.emptyString(transferCertificateDto.getThirdSubject());
			String Fourthsubject = DataUtil.emptyString(transferCertificateDto.getFourthSubject());
			String Fifthsubject = DataUtil.emptyString(transferCertificateDto.getFifthSubject());
			String sixthsubject = DataUtil.emptyString(transferCertificateDto.getSixthSubject());
			String pinfig = DataUtil.emptyString(transferCertificateDto.getPinFig());
			String pinword = DataUtil.emptyString(transferCertificateDto.getPinWord());
			String dues = DataUtil.emptyString(transferCertificateDto.getDues());
			String concession = DataUtil.emptyString(transferCertificateDto.getConcession());
			String workingdays = DataUtil.emptyString(transferCertificateDto.getWorkingDays());
			String present = DataUtil.emptyString(transferCertificateDto.getPresent());
			String ncc = DataUtil.emptyString(transferCertificateDto.getNcc());
			String game = DataUtil.emptyString(transferCertificateDto.getGame());
			String conduct = DataUtil.emptyString(transferCertificateDto.getConduct());
			String datecert = DataUtil.emptyString(transferCertificateDto.getDateCert());
			String Remarks = DataUtil.emptyString(transferCertificateDto.getRemarks());
			Date dateOfTc = DateUtil.dateParserUpdateStd(transferCertificateDto.getDateOfTc());
			String studentAdmissionStatus = DataUtil.emptyString(transferCertificateDto.getStudentAdmissionStatus());
			
			student.setReasonleaving(leavingReason);
			student.setSid(studentId);
			 
				 tc.setSid(studentId);
				 tc.setApplicationstatus("applied");
				 tc.setDateofissues(dateOfTc);
				 tc.setNoofissues(1);
				 
				 Transfercertificate transferCertificate = new DocumentDAO().getTransferCertificateDetails(tc.getSid()); 
				 if(transferCertificate != null){
					 String getStudentInfo  = "from Parents as parents where parents.Student.sid="+studentId;
					 parents = new studentDetailsDAO().getStudentRecords(getStudentInfo);
					 String dateinword = new DateUtil().generateDateInWord(parents.getStudent().getDateofbirth());
					 transferCertificateResponseDto.setReason(leavingReason); 
					 transferCertificateResponseDto.setBookNo(bookno);
					 transferCertificateResponseDto.setTcNo(tcno);
					 transferCertificateResponseDto.setCaste(caste);
					 transferCertificateResponseDto.setClassInWord(classinword);	
					 transferCertificateResponseDto.setDateInWord(dateinword);
					 transferCertificateResponseDto.setLastExam(lastexam);	
					 transferCertificateResponseDto.setFailPass(failpass);	
					 transferCertificateResponseDto.setFirstSubject(firstsubject);
					 transferCertificateResponseDto.setSecondSubject(secondsubject);	
					 transferCertificateResponseDto.setThirdSubject(thirdsubject);
					 transferCertificateResponseDto.setFourthSubject(Fourthsubject);
					 transferCertificateResponseDto.setFifthSubject(Fifthsubject);
					 transferCertificateResponseDto.setSixthSubject(sixthsubject);
					 transferCertificateResponseDto.setPinFig(pinfig);
					 transferCertificateResponseDto.setPinWord(pinword);	
					 transferCertificateResponseDto.setDues(dues);
					 transferCertificateResponseDto.setConcession(concession);
					 transferCertificateResponseDto.setWorkingDays(workingdays);
					 transferCertificateResponseDto.setPresent(present);
					 transferCertificateResponseDto.setNcc(ncc);
					 transferCertificateResponseDto.setGame(game);
					 transferCertificateResponseDto.setConduct(conduct);
					 transferCertificateResponseDto.setDateCert(datecert);
					 transferCertificateResponseDto.setRemarks(Remarks);
					 transferCertificateResponseDto.setParents(parents);
					 transferCertificateResponseDto.setTc(tc);
					 transferCertificateResponseDto.setStatus(TransferStatus.TCEXISTS);
					 return transferCertificateResponseDto;
				 }
			 
			 
			 if("true".equalsIgnoreCase(transferCertificateString)){
				 String getStudentInfo  = "from Parents as parents where parents.Student.sid="+studentId;
				 parents = new studentDetailsDAO().getStudentRecords(getStudentInfo);
				 String dateinword = new DateUtil().generateDateInWord(parents.getStudent().getDateofbirth());
				 transferCertificateResponseDto.setReason(leavingReason); 
				 transferCertificateResponseDto.setBookNo(bookno);
				 transferCertificateResponseDto.setTcNo(tcno);
				 transferCertificateResponseDto.setCaste(caste);
				 transferCertificateResponseDto.setClassInWord(classinword);	
				 transferCertificateResponseDto.setDateInWord(dateinword);
				 transferCertificateResponseDto.setLastExam(lastexam);	
				 transferCertificateResponseDto.setFailPass(failpass);	
				 transferCertificateResponseDto.setFirstSubject(firstsubject);
				 transferCertificateResponseDto.setSecondSubject(secondsubject);	
				 transferCertificateResponseDto.setThirdSubject(thirdsubject);
				 transferCertificateResponseDto.setFourthSubject(Fourthsubject);
				 transferCertificateResponseDto.setFifthSubject(Fifthsubject);
				 transferCertificateResponseDto.setSixthSubject(sixthsubject);
				 transferCertificateResponseDto.setPinFig(pinfig);
				 transferCertificateResponseDto.setPinWord(pinword);	
				 transferCertificateResponseDto.setDues(dues);
				 transferCertificateResponseDto.setConcession(concession);
				 transferCertificateResponseDto.setWorkingDays(workingdays);
				 transferCertificateResponseDto.setPresent(present);
				 transferCertificateResponseDto.setNcc(ncc);
				 transferCertificateResponseDto.setGame(game);
				 transferCertificateResponseDto.setConduct(conduct);
				 transferCertificateResponseDto.setDateCert(datecert);
				 transferCertificateResponseDto.setRemarks(Remarks);
				 transferCertificateResponseDto.setParents(parents);
				 transferCertificateResponseDto.setTc(tc);
				 transferCertificateResponseDto.setStatus(TransferStatus.TCNEW);
				 return transferCertificateResponseDto;
			 }
			 transferCertificateResponseDto.setStatus(TransferStatus.TCFAILED);
			return transferCertificateResponseDto;
		}
			 
}
