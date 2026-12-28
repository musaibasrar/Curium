package org.ideoholic.curium.model.feescategory.service;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.io.PrintWriter;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

import javax.servlet.http.HttpServletResponse;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.DataValidation;
import org.apache.poi.ss.usermodel.DataValidationConstraint;
import org.apache.poi.ss.usermodel.DataValidationHelper;
import org.apache.poi.ss.usermodel.Font;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.util.CellRangeAddressList;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.ideoholic.curium.dto.ResultResponse;
import org.ideoholic.curium.model.account.dao.AccountDAO;
import org.ideoholic.curium.model.account.dto.VoucherEntrytransactions;
import org.ideoholic.curium.model.documents.dto.SearchStudentDto;
import org.ideoholic.curium.model.documents.dto.SearchStudentResponseDto;
import org.ideoholic.curium.model.feescategory.dao.FeesCategoryDAO;
import org.ideoholic.curium.model.feescategory.dto.Concession;
import org.ideoholic.curium.model.feescategory.dto.ConcessionDto;
import org.ideoholic.curium.model.feescategory.dto.ConcessionImportResponseDto;
import org.ideoholic.curium.model.feescategory.dto.ConcessionImportRowDto;
import org.ideoholic.curium.model.feescategory.dto.FeesCategoryDto;
import org.ideoholic.curium.model.feescategory.dto.Feescategory;
import org.ideoholic.curium.model.feescategory.dto.FeescategoryResponseDto;
import org.ideoholic.curium.model.feescategory.dto.IdFeescategoryDto;
import org.ideoholic.curium.model.feescategory.dto.OtherFeecategory;
import org.ideoholic.curium.model.feescategory.dto.OtherFeecategoryDto;
import org.ideoholic.curium.model.feescategory.dto.OtherFeesCategoryResponseDto;
import org.ideoholic.curium.model.feescategory.dto.SearchFeesResponseDto;
import org.ideoholic.curium.model.feescategory.dto.StudentListResponseDto;
import org.ideoholic.curium.model.feescollection.dao.feesCollectionDAO;
import org.ideoholic.curium.model.feesdetails.dao.feesDetailsDAO;
import org.ideoholic.curium.model.parents.dto.ParentListResponseDto;
import org.ideoholic.curium.model.parents.dto.Parents;
import org.ideoholic.curium.model.std.dao.StandardDetailsDAO;
import org.ideoholic.curium.model.std.dto.Classhierarchy;
import org.ideoholic.curium.model.student.dao.StudentDetailsDAO;
import org.ideoholic.curium.model.student.dto.Student;
import org.ideoholic.curium.model.student.dto.StudentIdDto;
import org.ideoholic.curium.model.student.dto.Studentfeesstructure;
import org.ideoholic.curium.util.Constants;
import org.ideoholic.curium.util.DataUtil;
import org.ideoholic.curium.util.DateUtil;
import org.ideoholic.curium.util.PropertiesUtil;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;
import org.springframework.util.StringUtils;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.util.HtmlUtils;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
@RequiredArgsConstructor
public class FeesService {

			private static final Logger logger = LogManager.getLogger(FeesService.class);
        
            private final HttpServletResponse response;
			
		    private final AccountDAO accountDao;

			private final feesDetailsDAO feesDetailsDao;

			private final FeesCategoryDAO feesCategoryDao;

			private final feesCollectionDAO feesCollectionDAO;
			
			private final StudentDetailsDAO studentDetailsDao;

            /**
             * Size of a byte buffer to read/write file
             */
            private static final int BUFFER_SIZE = 4096;

            /** Text of the default option in the academic year dropdown on the report pages. */
            private static final String CURRENT_AND_NEXT_YEAR = "Current & Next Year";
        
			private final StandardDetailsDAO standardDetailsDao;
			
			private final PropertiesUtil propertiesUtil;        


        public FeescategoryResponseDto viewFees(String branchid,String currentAcademicYear ) {
        
        	FeescategoryResponseDto feescategoryResponseDto = new FeescategoryResponseDto();
                 
                 if(StringUtils.hasLength(branchid) && StringUtils.hasLength(currentAcademicYear)){
                	 String[] currentYear = currentAcademicYear.split("/");
              	   int cYear = Integer.parseInt(currentYear[0])+1;
              	   int cYear2 = Integer.parseInt(currentYear[1])+1;
              	   String nextYear = ""+cYear+"/"+cYear2+"";
                         try {
                                List<Feescategory> list = feesCategoryDao.readListOfFeeCategory(Integer.parseInt(branchid),currentAcademicYear,nextYear);
                                feescategoryResponseDto.setFeescategory(list);
                                feescategoryResponseDto.setSuccess(true);    
                        } catch (Exception e) {
                            e.printStackTrace();
                            feescategoryResponseDto.setSuccess(false);
                        }
                 }
                return feescategoryResponseDto;
        }


        public void addFeesParticular(FeesCategoryDto feesCategoryDto,String branchid,String userlogin) {
                
                if(StringUtils.hasLength(branchid)){
                	
                	String[] classesFeesCat = feesCategoryDto.getFromClass();
                	List<Feescategory> feesCategoryList = new ArrayList<>();
					if (classesFeesCat != null) {

						for (String feeCat : classesFeesCat) {
						if (feesCategoryDto.getMonths()==null) {
							Feescategory feescategorynew = new Feescategory();
							feescategorynew
									.setFeescategoryname(DataUtil.emptyString(feesCategoryDto.getFeesCategory()));
							feescategorynew.setParticularname(DataUtil.emptyString(feeCat) + "--");
							feescategorynew.setAmount(DataUtil.parseInt(feesCategoryDto.getAmount()));
							feescategorynew.setBranchid(Integer.parseInt(branchid));
							feescategorynew.setUserid(Integer.parseInt(userlogin));
							feescategorynew.setAcademicyear(DataUtil.emptyString(feesCategoryDto.getCategoryYear()));
							feescategorynew.setTotalinstallments(feesCategoryDto.getTotalInstallments());
							if (!feescategorynew.getFeescategoryname().equalsIgnoreCase("")
									&& !feescategorynew.getParticularname().equalsIgnoreCase("")
									&& feescategorynew.getAmount() != 0) {
								feesCategoryList.add(feescategorynew);
							}
						} else if (feesCategoryDto.getMonths().length > 1) {
							
							for (String monthlyFees : feesCategoryDto.getMonths()) {
								
								Feescategory feescategorynew = new Feescategory();
								feescategorynew.setFeescategoryname(monthlyFees+" "+DataUtil.emptyString(feesCategoryDto.getFeesCategory()));
								feescategorynew.setParticularname(DataUtil.emptyString(feeCat) + "--");
								feescategorynew.setAmount(DataUtil.parseInt(feesCategoryDto.getAmount()));
								feescategorynew.setBranchid(Integer.parseInt(branchid));
								feescategorynew.setUserid(Integer.parseInt(userlogin));
								feescategorynew.setAcademicyear(DataUtil.emptyString(feesCategoryDto.getCategoryYear()));
								feescategorynew.setTotalinstallments(feesCategoryDto.getTotalInstallments());
								if (!feescategorynew.getFeescategoryname().equalsIgnoreCase("")
										&& !feescategorynew.getParticularname().equalsIgnoreCase("")
										&& feescategorynew.getAmount() != 0) {
									feesCategoryList.add(feescategorynew);
								}
							
							}
						}
					}
                	boolean result =  feesCategoryDao.create(feesCategoryList);
                	
                        /*
                          Feescategory feescategory = new Feescategory();
                          feescategory.setFeescategoryname(DataUtil.emptyString(request.getParameter("feescategory")));
                        if(!DataUtil.emptyString(request.getParameter("fromclass")).equalsIgnoreCase("ALL") && !DataUtil.emptyString(request.getParameter("toclass")).equalsIgnoreCase("ALL")){
                                feescategory.setParticularname(DataUtil.emptyString(request.getParameter("fromclass"))+"--");
                        }else{
                                feescategory.setParticularname(DataUtil.emptyString(request.getParameter("fromclass"))+"--");
                        }
                        
                        feescategory.setAmount(DataUtil.parseInt(request.getParameter("amount")));
                        feescategory.setBranchid(Integer.parseInt(httpSession.getAttribute(BRANCHID).toString()));
                        feescategory.setUserid(Integer.parseInt(httpSession.getAttribute("userloginid").toString()));
                        feescategory.setAcademicyear(DataUtil.emptyString(request.getParameter("categoryyear")));
                        if(!feescategory.getFeescategoryname().equalsIgnoreCase("") && !feescategory.getParticularname().equalsIgnoreCase("") && feescategory.getAmount() != 0 ){
                                feescategory =  new FeesCategoryDAO().create(feescategory);
                        }*/
                }
              }
        }


		public void deleteMultiple(IdFeescategoryDto idFeescategoryDto) {
			String[] idFeesCategory = idFeescategoryDto.getIdFeesCategory();
			if (idFeesCategory != null) {
				List<Integer> ids = new ArrayList<>();
				for (String id : idFeesCategory) {
					log.debug("id:{}", id);
					ids.add(Integer.valueOf(id));
				}
				feesCategoryDao.deleteMultiple(ids);
			}
		}


		public ParentListResponseDto viewAllStudentsList(String branchId) {
			ParentListResponseDto parentResponseDto = new ParentListResponseDto();
			try {
				List<Object[]> list = feesDetailsDao.readListOfStudents(Integer.parseInt(branchId));

				List<Parents> parentDetails = new ArrayList<Parents>();
				for (Object[] parentdetails : list) {
					Parents parent = new Parents();
					Student student = new Student();
					student.setSid((Integer) parentdetails[0]);
					student.setName((String) parentdetails[1]);
					student.setClassstudying((String) parentdetails[2]);
					student.setStudentexternalid((String) parentdetails[3]);
					student.setAdmissionnumber((String) parentdetails[4]);
					student.setAdmissiondate((Date)parentdetails[5]);
					parent.setFathersname((String) parentdetails[6]);
					parent.setStudent(student);
					parentDetails.add(parent);
				}
				parentResponseDto.setParentsList(parentDetails);
				parentResponseDto.setSuccess(true);
			} catch (Exception e) {
				parentResponseDto.setSuccess(false);
			}
			return parentResponseDto;
		}


        public ResultResponse downlaodFile() {
                try {

                        File downloadFile = new File(System.getProperty("java.io.tmpdir")+"/feesdetails.xlsx");
                FileInputStream inStream = new FileInputStream(downloadFile);

                // get MIME type of the file
                        String mimeType = "application/vnd.ms-excel";

                        // set content attributes for the response
                        response.setContentType(mimeType);
                        // response.setContentLength((int) bis.length());

                        // set headers for the response
                        String headerKey = "Content-Disposition";
                        String headerValue = String.format("attachment; filename=\"%s\"",
                                        "feesdetails.xlsx");
                        response.setHeader(headerKey, headerValue);

                        // get output stream of the response
                        OutputStream outStream = response.getOutputStream();

                        byte[] buffer = new byte[Constants.BUFFER_SIZE];
                        int bytesRead = -1;

                        // write bytes read from the input stream into the output stream
                        while ((bytesRead = inStream.read(buffer)) != -1) {
                                outStream.write(buffer, 0, bytesRead);
                        }

                        inStream.close();
                        outStream.close();
                        ResultResponse.builder().success(true).build();
                } catch (Exception e) {
                	log.error(e.getMessage(), e);
                }
                return ResultResponse.builder().success(false).build();
        }


        public StudentIdDto deleteFeesCategory(ConcessionDto concessionDto,String branchid,String userid) {
                
        	     StudentIdDto studentIdDto = new StudentIdDto();
                 String[] idFeesCategory = concessionDto.getSfsid();
                 List<Integer> sfsId = new ArrayList<>();
                 List<Integer> feesCatId = new ArrayList<>();
                 List<VoucherEntrytransactions> transactionsList = new ArrayList<VoucherEntrytransactions>();
                 List<String> debitEntries = new ArrayList<String>();
                 List<String> creditEntries = new ArrayList<String>();
                 
                 String studentId = concessionDto.getId();
                 
                 if(idFeesCategory!=null){
                         
                         for (String string : idFeesCategory) {
                                 String[] test = string.split("_");
                                 sfsId.add(Integer.valueOf(test[0]));
                                 feesCatId.add(Integer.valueOf(test[1]));
                                 
                               //Accounts
                          		//Pass J.V. : credit the Fees as income & debit the cash
                                  List<Studentfeesstructure> sfs = studentDetailsDao.getStudentFeesStructureDetails(Integer.valueOf(test[0]));
                                  
                          		int drFees = getLedgerAccountId("unearnedstudentfeesincome"+Integer.parseInt(branchid));
                          		int crAccount = getLedgerAccountId("studentfeesreceivable"+Integer.parseInt(branchid));

                          		VoucherEntrytransactions transactions = new VoucherEntrytransactions();

                          		transactions.setDraccountid(drFees);
                          		transactions.setCraccountid(crAccount);
                          		transactions.setDramount(new BigDecimal(sfs.get(0).getFeesamount()));
                          		transactions.setCramount(new BigDecimal(sfs.get(0).getFeesamount()));
                          		transactions.setVouchertype(4);
                          		transactions.setTransactiondate(DateUtil.todaysDate());
                          		transactions.setEntrydate(DateUtil.todaysDate());
                          		transactions.setNarration("Towards Reversal of Fees Stamp");
                          		transactions.setCancelvoucher("no");
                          		transactions.setFinancialyear(accountDao.getCurrentFinancialYear(Integer.parseInt(branchid)).getFinancialid());
                          		transactions.setBranchid(Integer.parseInt(branchid));
                          		transactions.setUserid(Integer.parseInt(userid));

                          		String updateCrAccount="update Accountdetailsbalance set currentbalance=currentbalance-"+sfs.get(0).getFeesamount()+" where accountdetailsid="+crAccount;

                          		String updateDrAccount="update Accountdetailsbalance set currentbalance=currentbalance-"+sfs.get(0).getFeesamount()+" where accountdetailsid="+drFees;
                          		transactionsList.add(transactions);
                          		debitEntries.add(updateDrAccount);
                          		creditEntries.add(updateCrAccount);
                          		// End J.V
                          		
                        }
                feesCategoryDao.deleteFeesCategory(sfsId,feesCatId,studentId,transactionsList,debitEntries,creditEntries);
                
                studentIdDto.getStudentId();
                return studentIdDto;
                 }
                throw new IllegalArgumentException("Fees category for the given student does not exist");
                
        }


    public StudentListResponseDto viewAllBranchStudents() {
        
    	StudentListResponseDto studentListResponseDto = new StudentListResponseDto();
        try {
                List<Student> list = feesDetailsDao.readListOfAllBranchStudents();
                studentListResponseDto.setStudentList(list);
        } catch (Exception e) {
        }
        return studentListResponseDto;
    }
    
    public StudentIdDto waiveOffFees(ConcessionDto concessionDto, String academicYear, String branchId, String userId) {
        
    	StudentIdDto studentIdDto = new StudentIdDto();
        String[] idFeesCategory = concessionDto.getSfsid();
        List<Integer> sfsId = new ArrayList<Integer>();
        List<Integer> feesCatId = new ArrayList<Integer>();
        List<String> consession = new ArrayList<String>();
        List<Concession> concessionList = new ArrayList<Concession>();
        List<VoucherEntrytransactions> transactionsApplyList = new ArrayList<VoucherEntrytransactions>();
        List<String> updateDrAccountApplyList = new ArrayList<String>();
        List<String> updateCrAccountApplyList = new ArrayList<String>();
        
        String studentId = concessionDto.getId();
        
        if(idFeesCategory!=null){
                
                for (String string : idFeesCategory) {
                	
                		Concession con = new Concession();
                		String[] test = string.split("_");
                        sfsId.add(Integer.valueOf(test[0]));
                        String dueAmount = concessionDto.getRequestParams().get("dueamount:"+Integer.valueOf(test[0]));
                        //String concessionAmount = request.getParameter("waiveoff:"+Integer.valueOf(test[0]));
                        
                        	feesCatId.add(Integer.valueOf(test[1]));
                            con.setSfsid(Integer.valueOf(test[0]));
                            con.setFeescatid(Integer.valueOf(test[1]));
                            con.setConcessionOld(concessionDto.getRequestParams().get("waiveoff:"+Integer.valueOf(test[0])));
                            con.setConcession(dueAmount);
                            concessionList.add(con);
                            
                            
                          //Accounts
                    		//Pass J.V. : credit the Fees as income & debit the cash
                    		
                            //Apply New Concession
                            BigDecimal grandTotalConcessionApply = new BigDecimal(con.getConcession());
                            if(grandTotalConcessionApply.compareTo(BigDecimal.ZERO)==1) {
                    		int crFees = getLedgerAccountId("studentfeesreceivable"+Integer.parseInt(branchId));
                    		int drAccount = getLedgerAccountId("unearnedstudentfeesincome"+Integer.parseInt(branchId));
                    		
                    		VoucherEntrytransactions transactionsApply = new VoucherEntrytransactions();
                    		
                    		transactionsApply.setDraccountid(drAccount);
                    		transactionsApply.setCraccountid(crFees);
                    		transactionsApply.setDramount(grandTotalConcessionApply);
                    		transactionsApply.setCramount(grandTotalConcessionApply);
                    		transactionsApply.setVouchertype(4);
                    		transactionsApply.setTransactiondate(DateUtil.todaysDate());
                    		transactionsApply.setEntrydate(DateUtil.todaysDate());
                    		transactionsApply.setNarration("Towards Fees Waiveoff");
                    		transactionsApply.setCancelvoucher("no");
                    		transactionsApply.setFinancialyear(accountDao.getCurrentFinancialYear(Integer.parseInt(branchId)).getFinancialid());
                    		transactionsApply.setBranchid(Integer.parseInt(branchId));
                    		transactionsApply.setUserid(Integer.parseInt(userId));
                    		
                    		String updateDrAccountApply="update Accountdetailsbalance set currentbalance=currentbalance+"+grandTotalConcessionApply+" where accountdetailsid="+drAccount;

                    		String updateCrAccountApply="update Accountdetailsbalance set currentbalance=currentbalance+"+grandTotalConcessionApply+" where accountdetailsid="+crFees;
                    		
                    		updateDrAccountApplyList.add(updateDrAccountApply);
                    		updateCrAccountApplyList.add(updateCrAccountApply);
                    		transactionsApplyList.add(transactionsApply);
                            }
                    		// End J.V
                        
               }
                feesCategoryDao.waiveOffFees(concessionList,studentId,transactionsApplyList,updateDrAccountApplyList,updateCrAccountApplyList);
           studentIdDto.setStudentId(studentId);
           return studentIdDto;
        }
        
        throw new IllegalArgumentException("Fees category for the given student does not exist");
       
	}

	public SearchFeesResponseDto searchFeesWaiveofforConcessionReport(SearchStudentDto searchStudentDto,String searchCriteria,String branchid) {
		
		SearchFeesResponseDto searchFeesResponseDto = new SearchFeesResponseDto();
		List<Parents> searchStudentList = new ArrayList<Parents>();
		Map<Parents,List<Studentfeesstructure>> parentsStudentFeesStructure = new HashMap<Parents,List<Studentfeesstructure>>();
		
		if(branchid!=null){
			StringBuilder queryBuilder = new StringBuilder("FROM Parents as parents WHERE");
			Map<String, Object> params = new LinkedHashMap<>();
			String studentname = DataUtil.emptyString(searchStudentDto.getNameSearch());

			String[] addClass = searchStudentDto.getClassesSearch() != null
			        ? searchStudentDto.getClassesSearch()
			        : Constants.EMPTY_STRING_ARRAY;
			StringBuilder conClassStudying = new StringBuilder();
			
			int i = 0;
			for (String classOne : addClass) {

				if(i>0) {
					conClassStudying.append("' OR parents.student.classstudying LIKE '");
					conClassStudying.append(classOne);
					conClassStudying.append("--%");
				}else {
					conClassStudying.append(classOne+"--"+"%");
				}

				i++;
			}

			String classStudying = DataUtil.emptyString(conClassStudying.toString());

			if (!studentname.isEmpty()) {
			    queryBuilder.append(" parents.student.name LIKE :studentName AND");
			    params.put("studentName", "%" + studentname + "%");
			}

			if (!classStudying.isEmpty()) {
			    queryBuilder.append(" parents.student.classstudying LIKE :classStudying AND");
			    params.put("classStudying", classStudying);
			}

			// Always-required filters
			queryBuilder.append(" parents.student.archive = 0"
			    + " AND parents.student.passedout = 0"
			    + " AND parents.student.droppedout = 0"
			    + " AND parents.student.leftout = 0"
			    + " AND parents.branchid = :branchid");
			params.put("branchid", Integer.parseInt(branchid));

			String queryMain = queryBuilder.toString();
			log.debug("SEARCH QUERY ***** {}", queryMain);
			searchStudentList = studentDetailsDao.getStudentsList(queryMain, params);

			List<Integer> studentids = new ArrayList<>(); 
			for (Parents parents : searchStudentList) {
				studentids.add(parents.getStudent().getSid());
			}
			searchFeesResponseDto.setCurrentYearFromService(searchStudentDto.getAcademicyear());
			
			if (!CollectionUtils.isEmpty(studentids)) {
				List<Studentfeesstructure> listStudentsFeesStructure = feesCollectionDAO.getStudentsFeesStructure(studentids, searchStudentDto.getAcademicyear(), searchCriteria);

				for (Parents parents : searchStudentList) {
					List<Studentfeesstructure> singleStudent = new ArrayList<>();
					for (Studentfeesstructure fees : listStudentsFeesStructure) {
						int feeSid = fees.fetchSid();
						int sid = parents.getStudent().getSid();

						if (feeSid == sid) {
							singleStudent.add(fees);
						}
					}
					parentsStudentFeesStructure.put(parents, singleStudent);
				}
			}
		}
		if("waiveoff".equalsIgnoreCase(searchCriteria)) {
			searchFeesResponseDto.setStudentsFeesStructureDetailsWaiveoff(parentsStudentFeesStructure);
			searchFeesResponseDto.setStudentsFeesStructureDetailsConcession(null);
		}else if("concession".equalsIgnoreCase(searchCriteria)) {
			searchFeesResponseDto.setStudentsFeesStructureDetailsWaiveoff(null);
			searchFeesResponseDto.setStudentsFeesStructureDetailsConcession(parentsStudentFeesStructure);
		}
		
		return searchFeesResponseDto;
	}

	public SearchFeesResponseDto searchFeesWaiveofForConcessionReport(SearchStudentDto searchStudentDto,String searchCriteria,String branchid) {
		
		SearchFeesResponseDto searchFeesResponseDto = new SearchFeesResponseDto();
		List<Parents> searchStudentList = new ArrayList<Parents>();
		Map<Parents,List<Studentfeesstructure>> parentsStudentFeesStructure = new HashMap<Parents,List<Studentfeesstructure>>();
		
		if(branchid!=null){
			String queryMain = "From Parents as parents where";
			String studentname = DataUtil.emptyString(searchStudentDto.getNameSearch());

			String[] addClass = searchStudentDto.getClassesSearch();
			String addSec = searchStudentDto.getSecSearch();
			StringBuilder conClassStudying = new StringBuilder();
			
			if (addClass != null && addClass.length > 0) {
			int i = 0;
			for (String classOne : addClass) {

				if(i>0) {
					conClassStudying.append("' OR parents.student.classstudying LIKE '"+classOne+"--"+"%");
				}else {
					conClassStudying.append(classOne+"--"+"%");
				}

				i++;
			}}

			String classStudying = DataUtil.emptyString(conClassStudying.toString());
			String querySub = "";

			if (!studentname.equalsIgnoreCase("")) {
				querySub = " parents.student.name like '%" + studentname + "%' AND parents.student.archive=0 and parents.student.passedout=0 AND parents.student.droppedout=0 and parents.student.leftout=0 AND parents.branchid="+Integer.parseInt(branchid);
			}

			if (!classStudying.equalsIgnoreCase("")
					&& !querySub.equalsIgnoreCase("")) {
				querySub = querySub + " AND ( parents.Student.classstudying like '"
						+ classStudying + "') AND parents.Student.archive=0 and parents.Student.passedout=0 AND parents.Student.droppedout=0 and parents.Student.leftout=0 and parents.branchid="+Integer.parseInt(branchid);
			} else if (!classStudying.equalsIgnoreCase("")) {
				querySub = querySub + " (parents.Student.classstudying like '"
						+ classStudying + "') AND parents.Student.archive=0 and parents.Student.passedout=0 AND parents.Student.droppedout=0 and parents.Student.leftout=0 and parents.branchid="+Integer.parseInt(branchid);
			}

			queryMain = queryMain + querySub;
			/*
			 * queryMain =
			 * "FROM Parents as parents where  parents.student.dateofbirth = '2006-04-06'"
			 * ;
			 */
			log.debug("SEARCH QUERY ***** {}", queryMain);
			searchStudentList = studentDetailsDao.getStudentsList(queryMain);
			List<Integer> studentids = new ArrayList<>(); 
			
			for (Parents parents : searchStudentList) {
				studentids.add(parents.getStudent().getSid());
			}
			searchFeesResponseDto.setCurrentYearFromService(searchStudentDto.getAcademicyear());
			
			List<Studentfeesstructure> listStudentsFeesStructure = feesCollectionDAO.getStudentsFeesStructure(studentids, searchStudentDto.getAcademicyear(), searchCriteria);
			
			
			for (Parents parents : searchStudentList) {
				
				List<Studentfeesstructure> singleStudent = new ArrayList<Studentfeesstructure>();
				
				for (Studentfeesstructure fees : listStudentsFeesStructure) {
					
					int feeSid = fees.fetchSid();
					int sid = parents.getStudent().getSid();
						
					if(feeSid == sid) {
								singleStudent.add(fees);
						}
				}
				
				if(!singleStudent.isEmpty()) {
					parentsStudentFeesStructure.put(parents, singleStudent);
				}
			}
			
		}
		if("waiveoff".equalsIgnoreCase(searchCriteria)) {
			searchFeesResponseDto.setStudentsFeesStructureDetailsWaiveoff(parentsStudentFeesStructure);
			searchFeesResponseDto.setStudentsFeesStructureDetailsConcession(null);
		}else if("concession".equalsIgnoreCase(searchCriteria)) {
			searchFeesResponseDto.setStudentsFeesStructureDetailsWaiveoff(null);
			searchFeesResponseDto.setStudentsFeesStructureDetailsConcession(parentsStudentFeesStructure);
		}
		
		return searchFeesResponseDto;
	}


	public StudentIdDto applyConcession(ConcessionDto concessionDto, String academicYear, String branchId, String userId) {
		
		StudentIdDto studentIdDto = new StudentIdDto();
        String[] idFeesCategory = concessionDto.getSfsid();
        List<Integer> sfsId = new ArrayList<Integer>();
        List<Integer> feesCatId = new ArrayList<Integer>();
        List<String> consession = new ArrayList<String>();
        List<Concession> concessionList = new ArrayList<Concession>();
        List<VoucherEntrytransactions> transactionsReverseList = new ArrayList<VoucherEntrytransactions>();
        List<VoucherEntrytransactions> transactionsApplyList = new ArrayList<VoucherEntrytransactions>();
        List<String> updateDrAccountReverseList = new ArrayList<String>();
        List<String> updateCrAccountReverseList = new ArrayList<String>();
        List<String> updateDrAccountApplyList = new ArrayList<String>();
        List<String> updateCrAccountApplyList = new ArrayList<String>();
        String studentId = concessionDto.getId();
        
        if(idFeesCategory!=null){
                
                for (String string : idFeesCategory) {
                	
                		Concession con = new Concession();
                		con.setSid(Integer.parseInt(studentId));
                		String[] test = string.split("_");
                        sfsId.add(Integer.valueOf(test[0]));
                        String dueAmount = concessionDto.getRequestParams().get("dueamount:"+Integer.valueOf(test[0]));
                        String concessionAmount = concessionDto.getRequestParams().get("concession:"+Integer.valueOf(test[0]));
                        
                        if(Integer.parseInt(concessionAmount)<=Integer.parseInt(dueAmount)) {
                        	//feesCatId.add(Integer.valueOf(test[1]));
                            con.setSfsid(Integer.valueOf(test[0]));
                            //con.setFeescatid(Integer.valueOf(test[1]));
                            con.setConcessionOld(concessionDto.getRequestParams().get("concessionold:"+Integer.valueOf(test[0])));
                            con.setConcession(concessionDto.getRequestParams().get("concession:"+Integer.valueOf(test[0])));
                            con.setConcessionNotes(concessionDto.getRequestParams().get("concessionnotes:"+Integer.valueOf(test[0])));
                            concessionList.add(con);
                            
                            
                            
                            //Accounts
                    		//Pass J.V. : credit the Fees as income & debit the cash
                    		
                            
                            //Reverse Old Concession
                            BigDecimal grandTotalConcessionReverse = new BigDecimal(con.getConcessionOld());
                            if(grandTotalConcessionReverse.compareTo(BigDecimal.ZERO)==1) {
                            	int crFees = getLedgerAccountId("unearnedstudentfeesincome"+Integer.parseInt(branchId));
                        		int drAccount = getLedgerAccountId("studentfeesreceivable"+Integer.parseInt(branchId));
                        		
                        		VoucherEntrytransactions transactionsReverse = new VoucherEntrytransactions();
                        		
                        		transactionsReverse.setDraccountid(drAccount);
                        		transactionsReverse.setCraccountid(crFees);
                        		transactionsReverse.setDramount(grandTotalConcessionReverse);
                        		transactionsReverse.setCramount(grandTotalConcessionReverse);
                        		transactionsReverse.setVouchertype(4);
                        		transactionsReverse.setTransactiondate(DateUtil.todaysDate());
                        		transactionsReverse.setEntrydate(DateUtil.todaysDate());
                        		transactionsReverse.setNarration("Towards Fees Stamp");
                        		transactionsReverse.setCancelvoucher("no");
                        		transactionsReverse.setFinancialyear(accountDao.getCurrentFinancialYear(Integer.parseInt(branchId)).getFinancialid());
                        		transactionsReverse.setBranchid(Integer.parseInt(branchId));
                        		transactionsReverse.setUserid(Integer.parseInt(userId));
                        		
                        		String updateDrAccountReverse="update Accountdetailsbalance set currentbalance=currentbalance+"+grandTotalConcessionReverse+" where accountdetailsid="+drAccount;

                        		String updateCrAccountReverse="update Accountdetailsbalance set currentbalance=currentbalance+"+grandTotalConcessionReverse+" where accountdetailsid="+crFees;
                        		
                        		updateDrAccountReverseList.add(updateDrAccountReverse);
                        		updateCrAccountReverseList.add(updateCrAccountReverse);
                        		transactionsReverseList.add(transactionsReverse);
                            }
                            
                            //
                            
                            //Apply New Concession
                            BigDecimal grandTotalConcessionApply = new BigDecimal(con.getConcession());
                            if(grandTotalConcessionApply.compareTo(BigDecimal.ZERO)==1) {
                    		int crFees = getLedgerAccountId("studentfeesreceivable"+Integer.parseInt(branchId));
                    		int drAccount = getLedgerAccountId("unearnedstudentfeesincome"+Integer.parseInt(branchId));
                    		
                    		VoucherEntrytransactions transactionsApply = new VoucherEntrytransactions();
                    		
                    		transactionsApply.setDraccountid(drAccount);
                    		transactionsApply.setCraccountid(crFees);
                    		transactionsApply.setDramount(grandTotalConcessionApply);
                    		transactionsApply.setCramount(grandTotalConcessionApply);
                    		transactionsApply.setVouchertype(4);
                    		transactionsApply.setTransactiondate(DateUtil.todaysDate());
                    		transactionsApply.setEntrydate(DateUtil.todaysDate());
                    		transactionsApply.setNarration("Towards Fees Concession");
                    		transactionsApply.setCancelvoucher("no");
                    		transactionsApply.setFinancialyear(accountDao.getCurrentFinancialYear(Integer.parseInt(branchId)).getFinancialid());
                    		transactionsApply.setBranchid(Integer.parseInt(branchId));
                    		transactionsApply.setUserid(Integer.parseInt(userId));
                    		
                    		String updateDrAccountApply="update Accountdetailsbalance set currentbalance=currentbalance-"+grandTotalConcessionApply+" where accountdetailsid="+drAccount;

                    		String updateCrAccountApply="update Accountdetailsbalance set currentbalance=currentbalance-"+grandTotalConcessionApply+" where accountdetailsid="+crFees;
                    		
                    		updateDrAccountApplyList.add(updateDrAccountApply);
                    		updateCrAccountApplyList.add(updateCrAccountApply);
                    		transactionsApplyList.add(transactionsApply);
                            }
                    		// End J.V
                        }
                        
               }
                
           feesCategoryDao.applyConcession(concessionList,transactionsReverseList,transactionsApplyList,updateDrAccountReverseList,updateCrAccountReverseList,updateDrAccountApplyList,updateCrAccountApplyList);
           studentIdDto.setStudentId(studentId);
           return studentIdDto;
        }
        
        throw new IllegalArgumentException("Fees category for the given student does not exist");
       
	}


	public FeescategoryResponseDto viewFeesYearly(String academicYear,String branchid) throws IOException {
		FeescategoryResponseDto feescategoryResponseDto = new FeescategoryResponseDto();
		if (branchid != null) {
			List<Feescategory> list = feesCategoryDao.readListOfObjects(Integer.parseInt(branchid), academicYear);
			feescategoryResponseDto.setFeescategory(list);
			writeFeeCategoryTableHtml(list);
		}
		return feescategoryResponseDto;
	}

	/**
	 * Loads fee categories for the report pages and writes them as a checkbox table.
	 * "Current & Next Year" (or no year) loads the current + next year list, otherwise only the given year.
	 */
	public FeescategoryResponseDto viewFeesForReport(String academicYear, String branchid, String currentAcademicYear) throws IOException {
		if (!isCurrentAndNextYear(academicYear)) {
			return viewFeesYearly(academicYear, branchid);
		}
		FeescategoryResponseDto feescategoryResponseDto = viewFees(branchid, currentAcademicYear);
		writeFeeCategoryTableHtml(feescategoryResponseDto.getFeescategory());
		return feescategoryResponseDto;
	}

	private static boolean isCurrentAndNextYear(String academicYear) {
		return academicYear == null
				|| academicYear.trim().isEmpty()
				|| CURRENT_AND_NEXT_YEAR.equalsIgnoreCase(academicYear.trim());
	}

	/** Writes the fee categories as a checkbox table (used by the report pages via AJAX). */
	public void writeFeeCategoryTableHtml(List<Feescategory> feeCategories) throws IOException {
		response.setContentType("text/html;charset=UTF-8");
		response.setHeader("Cache-Control", "no-cache");
		PrintWriter out = response.getWriter();
		try {
			out.println(buildFeeCategoryTableHtml(feeCategories));
		} finally {
			out.flush();
			out.close();
		}
	}

	private String buildFeeCategoryTableHtml(List<Feescategory> feeCategories) {
		if (feeCategories == null || feeCategories.isEmpty()) {
			return "<span style='font-weight:bold;color:#325F6D;'>No fees categories found.</span>";
		}

		StringBuilder html = new StringBuilder();
		html.append("<div style='overflow:scroll;width:420px;height:250px;'>")
			.append("<table id='myTableFeesCat' width='100%' border='0' style='border-color:#4b6a84;'>")
			.append("<thead><tr>")
			.append("<th class='headerText'>Select</th>")
			.append("<th class='headerText'>Fees Details</th>")
			.append("</tr></thead><tbody>");

		for (Feescategory category : feeCategories) {
			html.append("<tr>")
				.append("<td class='dataText' style='background-color:white;'>")
				.append("<input type='checkbox' name='feescategory' class='chcktbl' value='")
				.append(category.getIdfeescategory())
				.append("'/></td>")
				.append("<td class='dataText' style='font-weight:bold;color:#325F6D;background-color:white;text-align:left'>")
				.append(escapeHtml(category.getFeescategoryname()))
				.append(" : <span style='color:#eb6000;'>")
				.append(escapeHtml(category.getParticularname()))
				.append("</span></td>")
				.append("</tr>");
		}

		html.append("</tbody></table></div>");
		return html.toString();
	}

	private static String escapeHtml(String value) {
		return HtmlUtils.htmlEscape(DataUtil.emptyString(value));
	}
	
	   public OtherFeesCategoryResponseDto viewOtherFees(String branchid, String currentAcademicYear ) {

		   OtherFeesCategoryResponseDto otherFeesCategoryResponseDto = new OtherFeesCategoryResponseDto();
           boolean result = false;
           List<OtherFeecategory> list = new ArrayList<>();

			if (StringUtils.hasLength(branchid) && StringUtils.hasLength(currentAcademicYear)) {
				String[] currentYear = currentAcademicYear.split("/");
				int cYear = Integer.parseInt(currentYear[0]) + 1;
				int cYear2 = Integer.parseInt(currentYear[1]) + 1;
				String nextYear = "" + cYear + "/" + cYear2 + "";
				try {
					list = feesCategoryDao.readListOfOtherFeeObjects(Integer.parseInt(branchid), currentAcademicYear, nextYear);
					// httpSession.setAttribute("otherfeescategory", list);
					result = true;
				} catch (Exception e) {
					e.printStackTrace();
					result = false;
				}
			}
          otherFeesCategoryResponseDto.setOtherFeesCategory(list);
          otherFeesCategoryResponseDto.setSuccess(result);
          return otherFeesCategoryResponseDto;
  }
	   
	   public void addOtherFeesParticular(OtherFeecategoryDto otherFeecategoryDto,String branchid,String userloginid) {

           OtherFeecategory ofeescategory = new OtherFeecategory();

           if(branchid!=null){

           	
           	String[] classesOtherFeesCat = otherFeecategoryDto.getFromClass();
           	List<OtherFeecategory> feesOtherCategoryList = new ArrayList<OtherFeecategory>();
           	
           	for (String feeCat : classesOtherFeesCat) {
           		OtherFeecategory otherFeescategorynew = new OtherFeecategory();
           		otherFeescategorynew.setFeescategoryname(DataUtil.emptyString(otherFeecategoryDto.getFeesCategory()));
           		otherFeescategorynew.setParticularname(DataUtil.emptyString(feeCat)+"--");
           		otherFeescategorynew.setAmount(DataUtil.parseInt(otherFeecategoryDto.getAmount()));
           		otherFeescategorynew.setBranchid(Integer.parseInt(branchid));
           		otherFeescategorynew.setUserid(Integer.parseInt(userloginid));
           		otherFeescategorynew.setAcademicyear(DataUtil.emptyString(otherFeecategoryDto.getCategoryYearOf()));
                   if(!otherFeescategorynew.getFeescategoryname().equalsIgnoreCase("") && !otherFeescategorynew.getParticularname().equalsIgnoreCase("") && otherFeescategorynew.getAmount() != 0 ){
                	   feesOtherCategoryList.add(otherFeescategorynew);
                   }
           		}
           		boolean result =  feesCategoryDao.createOtherFeescategory(feesOtherCategoryList);
                
           }
   }
	   
	   public void odeleteMultiple(IdFeescategoryDto idFeescategoryDto) {
           String[] idFeesCategory = idFeescategoryDto.getIdFeesCategory();
           if(idFeesCategory!=null){
          List<Integer> ids = new ArrayList<>();
          for (String id : idFeesCategory) {
              log.debug("id:{}", id);
              ids.add(Integer.valueOf(id));
          }
          feesCategoryDao.odeleteMultiple(ids);
           }
  }
	   
	   public FeescategoryResponseDto getFeeCategory(String classname,String yearofAdmissionStr,String currentAcademicYearStr,String branchid, String feesCategories) throws IOException {

		   FeescategoryResponseDto feescategoryResponseDto = new FeescategoryResponseDto();
	        if(branchid!=null){
	        	String[] yearofAdmission = yearofAdmissionStr.split("/");
	        	String[] currentAcademicYear = currentAcademicYearStr.split("/");
	        	String searchYear = null;
	        	int yoa = Integer.parseInt(yearofAdmission[0]);
	        	int ca = Integer.parseInt(currentAcademicYear[0]);
	        	
	        	if(yoa == ca || yoa < ca) {
	        		searchYear = currentAcademicYearStr;
	        	}else if (yoa > ca) {
	        		searchYear = yearofAdmissionStr;
	        	}
	        	
	            List<Feescategory> feecategoryList= feesCategoryDao.getfeecategoryofstudent(classname,searchYear,branchid);
	            feescategoryResponseDto.setFeescategory(feecategoryList);

	            int grandTotalAmount=0;
	            Locale indiaLocale = new Locale("en", "IN");
	    		PrintWriter out = response.getWriter(); 
	    		response.setContentType("text/xml");
	            response.setHeader("Cache-Control", "no-cache");

	    		if(feecategoryList.size() > 0) {

	    		        try {StringBuilder buffer = new StringBuilder();

buffer.append("<table id='dataTable' style='width:100%; border-collapse:collapse;'>")

      // Column width mapping — fixes <thead> misalignment 100%
      .append("<colgroup>")
      .append(" <col style='width:20%'>")  // Fees Category
      .append(" <col style='width:15%'>")  // Class
      .append(" <col style='width:15%'>")  // Fees Amount
      .append(" <col style='width:25%'>")  // Installments
      .append(" <col style='width:25%'>")  // Total Amount
      .append("</colgroup>")

      // ---------------------- HEADER -------------------------
      .append("<thead>")
      .append("<tr style='background:#4b6a84; color:white; height:22px; font-family:Tahoma;'>")
      .append(" <th><input  type='checkbox' id = 'chckHead' onclick='toggleFeesCount(this)' /></th>")
      .append(" <th>Fees Category</th>")
      .append(" <th>Class</th>")
      .append(" <th>Fees Amount</th>")
      .append(" <th>No. of Installments in a Year</th>")
      .append(" <th>Total Amount</th>")
      .append("</tr>")
      .append("</thead>")

      .append("<tbody>");

// ---------------------- BODY LOOP -------------------------
for(int i = 0; i < feecategoryList.size(); i++) {

    int totalAmountPerCategory = 0;
    grandTotalAmount += totalAmountPerCategory;
    boolean checkFeesCat = false;
    String checkBoxChecked = "";
    for (String category : feesCategories.split(",")) {
    	String feesCategoryName = feecategoryList.get(i).getFeescategoryname().toLowerCase();
    	String feeCat = category.toLowerCase();
        if (feesCategoryName.contains(feeCat)) {
        	checkFeesCat = true;
        	totalAmountPerCategory=feecategoryList.get(i).getTotalinstallments() * feecategoryList.get(i).getAmount();
        	break;
        }
    }
    
    if(checkFeesCat) {
    	checkBoxChecked= " checked";
    }

    buffer.append("<tr style='height:26px;'>")
    
    // Column 1 – Fee Category checkbox
    .append("<td style='text-align:center;'>")
    .append("<input type='checkbox' class='chcktbl' name='feescategory'")
    //.append(checkBoxChecked)
    .append(" id='feesCat_").append(i).append("'")
    .append(" value='").append(feecategoryList.get(i).getIdfeescategory()).append("--").append(i).append("'")
    .append(" onclick='updateFeesCategory(").append(i).append(")'/></td> ")

          // Column 1 – Fee Category checkbox
          .append("<td>")
          .append(feecategoryList.get(i).getFeescategoryname()).append("</td>")

          // Column 2 – Class
          .append("<td>")
          .append(feecategoryList.get(i).getParticularname())
          .append("<input type='hidden' name='feesConcession' id='feesConcession_").append(i).append("' value='0'/>")
          .append("<input type='hidden' name='feesIDS' class='feesId' id='fees_id_").append(i).append("' value='").append(feecategoryList.get(i).getIdfeescategory()).append("'/>")
          .append("</td>")

          // Column 3 – Fee Amount
          .append("<td><input class='feesAmount' size='18' type='text'")
          .append(" value='").append(feecategoryList.get(i).getAmount()).append("'")
          .append(" name='fessCat' id='hiddenfees_amount_").append(i).append("'/></td>")

          // Column 4 – No. of installments
          .append("<td>")
          .append("<input type='text' size='18' required")
          //.append(" value='").append(checkFeesCat ? feecategoryList.get(i).getTotalinstallments() : "0").append("'")
          .append(" value='").append("0").append("'")
          .append(" name='feesCount' id='feesCount_").append(i).append("'")
          .append(" onkeyup='calculate(").append(i).append(")' onclick='calculate(").append(i).append(")'/>")
          .append("<input type='hidden' name='totalinstallmentsactual' id='totalinstallmentsactual_").append(i).append("' value='").append(feecategoryList.get(i).getTotalinstallments()).append("'/>")
          .append("</td>")

          // Column 5 – Final Total
          .append("<td>")
          .append("<input class='feesFullAmount' size='18' type='text'")
          .append(" name='feesFullCat' id='hiddenfees_full_amount_").append(i).append("'")
          //.append(" value='").append(totalAmountPerCategory).append("'/>")
          .append(" value='").append("0").append("'/>")
          .append("</td>")

          .append("</tr>");
}

// ---------------------- FOOTER -------------------------
buffer.append("</tbody>")
      .append("<tfoot>")
      .append("<tr>")
      .append(" <td colspan='4' style='text-align:right; font-weight:bold;'>Total</td>")
      .append(" <td style='text-align:left;'>")
      .append("   <input type='text' size='18' style='font-weight:bold;' onclick='calculateGrandTotal()' id='feesTotalAmount' name='feesTotalAmount' value='").append(grandTotalAmount).append("'>")
      .append(" </td>")
      .append("</tr>")
      .append("</tfoot>")
      .append("</table>");

response.getWriter().println(buffer.toString());
} catch (Exception e) {
	    		            out.write("<input name='feescategoryempty'  type='text' class='textfieldvalues' id='feescategoryempty'  style='font-size: 14px;' readonly>");
	    		        } finally {
	    		            out.flush();
	    		            out.close();
	    		        }
	    		}else {

	    		        try {
	    		        		String buffer = "<input name='balance'  type='text' class='textfieldvalues' id='balance' value='0' style='font-size: 14px;' readonly>";
	    			        	response.getWriter().println(buffer);

	    		        } catch (Exception e) {
	    		            out.write("<input name='balance'  type='text' class='textfieldvalues' id='balance'  style='font-size: 14px;' readonly>");
	    		        } finally {
	    		            out.flush();
	    		            out.close();
	    		        }
	    		}


	        }
	        return feescategoryResponseDto;
	    }
	   
	   public StudentIdDto applyotherConcession(ConcessionDto concessionDto) {

		   StudentIdDto studentIdDto = new StudentIdDto();
	        String[] idFeesCategory = concessionDto.getSfsid();
	        List<Integer> sfsId = new ArrayList<Integer>();
	        List<Integer> feesCatId = new ArrayList<Integer>();
	        List<String> consession = new ArrayList<String>();
	        List<Concession> concessionList = new ArrayList<Concession>();

	        String studentId = concessionDto.getId();

	        if(idFeesCategory!=null){

	                for (String string : idFeesCategory) {

	                		Concession con = new Concession();
	                		String[] test = string.split("_");
	                        sfsId.add(Integer.valueOf(test[0]));
	                			                        String dueAmount = concessionDto.getRequestParams().get("dueamount:"+Integer.valueOf(test[0]));
	                        String concessionAmount = concessionDto.getRequestParams().get("concession:"+Integer.valueOf(test[0]));

	                        if(Integer.parseInt(concessionAmount)<=Integer.parseInt(dueAmount)) {
	                        	feesCatId.add(Integer.valueOf(test[1]));
	                            con.setSfsid(Integer.valueOf(test[0]));
	                            con.setFeescatid(Integer.valueOf(test[1]));
	                            con.setConcessionOld(concessionDto.getRequestParams().get("concessionold:"+Integer.valueOf(test[0])));
	                            con.setConcession(concessionDto.getRequestParams().get("concession:"+Integer.valueOf(test[0])));
	                            con.setConcessionNotes(concessionDto.getRequestParams().get("concessionnotes:"+Integer.valueOf(test[0])));
	                            concessionList.add(con);
	                        }

	               }
	                feesCategoryDao.applyotherConcession(concessionList,studentId);
	           studentIdDto.setStudentId(studentId);
	           return studentIdDto;
	        }

	        throw new IllegalArgumentException("Fees category for the given student does not exist");

		}
	   
		private int getLedgerAccountId(String itemAccount) {

			int result = 0;
	        	String ItemLedgerId = propertiesUtil.getPropertiesValue(itemAccount);

			    if(ItemLedgerId!=null) {
			    	result = Integer.parseInt(ItemLedgerId);
			    }else {
			    	String ItemLedger = propertiesUtil.getPropertiesValue(itemAccount.toLowerCase());
			    	result = Integer.parseInt(ItemLedger.toLowerCase());
			    }

			    return result;
		}

		public FeescategoryResponseDto getFeeCategoryHeadWise(String classname,String yearofAdmissionStr, String studentType,String currentAcademicYearStr,String branchid) throws IOException {

			FeescategoryResponseDto feescategoryResponseDto = new FeescategoryResponseDto();
	        if(branchid!=null){
	        	String[] yearofAdmission = yearofAdmissionStr.split("/");
	        	String[] currentAcademicYear = currentAcademicYearStr.split("/");
	        	String searchYear = yearofAdmissionStr;
	        	String searchClassName = null;
	        	
	            
	        	int diff = Integer.parseInt(currentAcademicYear[0])-Integer.parseInt(yearofAdmission[0]);
	        	//Get the Class for yearofadmission
	        	List<Classhierarchy> classHierarchyList = standardDetailsDao.viewClassHierarchy(Integer.parseInt(branchid));
	        	
	        	String[] classHierarchyArray = new String[classHierarchyList.size()];
	        	int j=0;
	        	for (Classhierarchy classHierarchy : classHierarchyList) {
			      	//classHierarchyArray[j]=classHierarchy.getLowerclass();
	        		classHierarchyArray[j]=classHierarchy.getUpperclass();
	        		j++;
				}

	        	 int classIndex = -1;

	             for (int i = 0; i < classHierarchyArray.length; i++) {
	                 if (classHierarchyArray[i].equals(classname)) {
	                	 classIndex = i;
	                     break;
	                 }
	             }
	             
	             if(diff>0  && classIndex>0 && !studentType.equalsIgnoreCase("Passedout")) {
	            	 searchClassName = classHierarchyArray[classIndex-diff];
	             }else {
	            	 searchClassName = classname;
	             }
	        	
	             List<Feescategory> feecategoryList= feesCategoryDao.getfeecategoryofstudent(searchClassName,searchYear,branchid);
		         feescategoryResponseDto.setFeescategory(feecategoryList);
		         feescategoryResponseDto.setFeesDueSearchYear(searchYear);
		         feescategoryResponseDto.setFeesDueSearchClass(searchClassName);
	            
	            Locale indiaLocale = new Locale("en", "IN");
	    		PrintWriter out = response.getWriter(); 
	    		response.setContentType("text/xml");
	            response.setHeader("Cache-Control", "no-cache");

	    		if(feecategoryList.size() > 0) {

	    		        try {
	    		        	String buffer = "<div style='overflow:scroll;width:350px; height: 250px;'><table id='dataTable'><thead><tr>"
	    		        			+ "   			        				                            <td style='padding-right: 30px;font-weight: bold;color:#eb6000'>Fees Category</td>"
	    		        			+ "																	</tr>"
	    		        			+ "   			        										</thead>";
	   		        		/*String buffer = "<select name='subgroupname' style='width: 240px' id='sgname' onchange='dropdowndist();getSSGroup();'>";
	   		        		buffer = buffer +  "<option></option>";*/
	   			        	for(int i =0; i<feecategoryList.size();i++){
	   			        		buffer = buffer +  "<tr><td>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;"
	   			        				+ "<label class='labelClass' style='font-weight: bold;color:#325F6D'> <input"
	   			        				+ "									 type='checkbox' name='feescategory' class='chcktbl' value="+feecategoryList.get(i).getIdfeescategory()+""
	   			        				+ "									size='18'> "+feecategoryList.get(i).getFeescategoryname()+" </label><input type='hidden' value='0' name='feesConcession' id='feesConcession_"+i+"' /><input type='hidden' class='feesId' name='feesIDS' id=fees_id_"+i+" value='"+feecategoryList.get(i).getIdfeescategory()+"'></td>"
	   			        						+ "</tr>";
	   			        	}
	   			        	buffer = buffer + "</table></div>";

	    			        	response.getWriter().println(buffer);

	    		        } catch (Exception e) {
	    		            out.write("<input name='feescategoryempty'  type='text' class='textfieldvalues' id='feescategoryempty'  style='font-size: 14px;' readonly>");
	    		        } finally {
	    		            out.flush();
	    		            out.close();
	    		        }
	    		}else {

	    		        try {
	    		        		String buffer = "<input name='balance'  type='text' class='textfieldvalues' id='balance' value='0' style='font-size: 14px;' readonly>";
	    			        	response.getWriter().println(buffer);

	    		        } catch (Exception e) {
	    		            out.write("<input name='balance'  type='text' class='textfieldvalues' id='balance'  style='font-size: 14px;' readonly>");
	    		        } finally {
	    		            out.flush();
	    		            out.close();
	    		        }
	    		}


	        }
	        return feescategoryResponseDto;
	    }
		
		public SearchStudentResponseDto getDndReport(String branchid) {

			SearchStudentResponseDto searchStudentResponseDto = new SearchStudentResponseDto();
			String queryMain = "From Parents as parents where parents.student.branchid="+Integer.parseInt(branchid)+" AND";
			String querySub = " parents.student.archive = 0 AND parents.student.passedout=0 AND parents.student.droppedout=0 and parents.student.leftout=0 AND crecorddate is not null order by parents.student.crecorddate DESC";
			queryMain = queryMain + querySub;

			List<Parents> searchStudentList = studentDetailsDao.getStudentsList(queryMain);
			searchStudentResponseDto.setSearchStudentList(searchStudentList);
			return searchStudentResponseDto;
		}
		
		public StudentIdDto deleteOtherFeesCategory(ConcessionDto concessionDto) {
            
			StudentIdDto studentIdDto = new StudentIdDto();
            String[] idFeesCategory = concessionDto.getSfsid();
            List<Integer> sfsId = new ArrayList<>();
            List<Integer> feesCatId = new ArrayList<>();
            
            String studentId = concessionDto.getId();
            
            if(idFeesCategory!=null){
                    
                    for (String string : idFeesCategory) {
                            String[] test = string.split("_");
                            sfsId.add(Integer.valueOf(test[0]));
                            feesCatId.add(Integer.valueOf(test[1]));
                   }
           feesCategoryDao.deleteOtherFeesCategory(sfsId,feesCatId,studentId);
           studentIdDto.setStudentId(studentId);
           return studentIdDto;
            }
           throw new IllegalArgumentException("Fees category for the given student does not exist");
           
   }
		
		public ParentListResponseDto viewAllStudentsListOtherFees(String branchid) {
			ParentListResponseDto parentResponseDto = new ParentListResponseDto();
			try {
				List<Object[]> list = feesDetailsDao.readListOfStudentsOtherFees(Integer.parseInt(branchid));

				List<Parents> parentDetails = new ArrayList<Parents>();
				for (Object[] parentdetails : list) {
					Parents parent = new Parents();
					Student student = new Student();
					student.setSid((Integer) parentdetails[0]);
					student.setName((String) parentdetails[1]);
					student.setClassstudying((String) parentdetails[2]);
					student.setStudentexternalid((String) parentdetails[3]);
					student.setAdmissionnumber((String) parentdetails[4]);
					parent.setFathersname((String) parentdetails[5]);
					parent.setStudent(student);
					parentDetails.add(parent);
				}
				parentResponseDto.setParentsList(parentDetails);
				parentResponseDto.setSuccess(true);
			} catch (Exception e) {
				parentResponseDto.setSuccess(false);
			}
			return parentResponseDto;
		}


		public OtherFeesCategoryResponseDto getOtherFeeCategory(String classname,String yearofAdmissionStr,String currentAcademicYearStr,String branchid)  throws IOException{

			OtherFeesCategoryResponseDto otherFeesCategoryResponseDto = new OtherFeesCategoryResponseDto();
		        if(branchid!=null){
		        	String[] yearofAdmission = yearofAdmissionStr.split("/");
		        	String[] currentAcademicYear = currentAcademicYearStr.split("/");
		        	String searchYear = null;
		        	int yoa = Integer.parseInt(yearofAdmission[0]);
		        	int ca = Integer.parseInt(currentAcademicYear[0]);
		        	
		        	if(yoa == ca || yoa < ca) {
		        		searchYear = currentAcademicYearStr;
		        	}else if (yoa > ca) {
		        		searchYear = yearofAdmissionStr;
		        	}
		        	
					List<OtherFeecategory> feecategoryList = feesCategoryDao.getOtherFeeCategory(classname, searchYear, Integer.parseInt(branchid));
		            otherFeesCategoryResponseDto.setOtherFeesCategory(feecategoryList);

		            Locale indiaLocale = new Locale("en", "IN");
		    		PrintWriter out = response.getWriter(); 
		    		response.setContentType("text/xml");
		            response.setHeader("Cache-Control", "no-cache");

		    		if(feecategoryList.size() > 0) {

		    		        try {
		    		        	String buffer = "<div style='overflow:scroll;width:750px; height: 250px;'><table id='dataTableOtherFees'><thead><tr>"
		    		        			+ "   			        				                            <td style='padding-right: 30px;font-weight: bold;color:#eb6000'>Fees Category</td>"
		    		        			+ "   			        											<td style='padding-right: 20px;font-weight: bold;color:#eb6000'>class</td>	"
		    		        			+ "																	<td style='padding-right: 100px;font-weight: bold;color:#eb6000'>Fees Amount</td>"
		    		        			+ "   			        											<td style='padding-right: 40px;font-weight: bold;color:#eb6000'>No.of installments in a Year</td>"
		    		        			+ "																	<td style='font-weight: bold;color:#eb6000'>Fees Total Amount</td></tr>"
		    		        			+ "   			        										</thead>";
		   		        		/*String buffer = "<select name='subgroupname' style='width: 240px' id='sgname' onchange='dropdowndist();getSSGroup();'>";
		   		        		buffer = buffer +  "<option></option>";*/
		   			        	for(int i =0; i<feecategoryList.size();i++){
		   			        		buffer = buffer +  "<tr><td>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;"
		   			        				+ "<label class='labelClass' style='font-weight: bold;color:#325F6D'> <input"
		   			        				+ "									 type='checkbox' name='otherFeesCategory' class='chcktblotherfees' value="+feecategoryList.get(i).getIdfeescategory()+"--"+i+""
		   			        				+ "									size='18'> "+feecategoryList.get(i).getFeescategoryname()+" : </label></td><td> <label style='font-weight: bold;color:#eb6000'>"+feecategoryList.get(i).getParticularname()+""
		   			        				+ "							</label> &nbsp;&nbsp;&nbsp;&nbsp;<input type='hidden' value='0' name='otherFeesConcession' id='otherFeesConcession_"+i+"' /> <input type='hidden' class='otherFeesId' name='otherFeesIDS' id=otherFees_id_"+i+" value='"+feecategoryList.get(i).getIdfeescategory()+"'></td><td><input class='otherFeesAmount' type='text' value='"+feecategoryList.get(i).getAmount()+"'   name='otherFessCat'  id=hiddenOtherFees_amount_"+i+" size='18'/></td><td> <input"
		   			        						+ "   			     type='text' value='0' name='otherFeesCount' id='otherFeesCount_"+i+"'"
		   			        						+ "   			        				+ \"								onclick='calculateOtherFees("+i+")' onkeyup='calculateOtherFees("+i+")' size='18' required><br></td>"
		   			        						+ "<td> <input class='otherFeesFullAmount' type='text' value='0' name='otherFeesFullCat' id='hiddenotherFees_full_amount_"+i+"' size='18'></td></tr>";
		   			        	}
		   			        	buffer = buffer + " <tfoot><tr><td colspan='4' align='right'>Total</td><td align='center'><input type='text' name='otherFeesTotalAmount' id='otherFeesTotalAmount' value='0' /></td></tr></table></div>";

		    			        	response.getWriter().println(buffer);

		    		        } catch (Exception e) {
		    		            out.write("<input name='otherfeescategoryempty'  type='text' class='textfieldvalues' id='otherfeescategoryempty'  style='font-size: 14px;' readonly>");
		    		        } finally {
		    		            out.flush();
		    		            out.close();
		    		        }
		    		}else {

		    		        try {
		    		        		String buffer = "<input name='balance'  type='text' class='textfieldvalues' id='balance' value='0' style='font-size: 14px;' readonly>";
		    			        	response.getWriter().println(buffer);

		    		        } catch (Exception e) {
		    		            out.write("<input name='balance'  type='text' class='textfieldvalues' id='balance'  style='font-size: 14px;' readonly>");
		    		        } finally {
		    		            out.flush();
		    		            out.close();
		    		        }
		    		}


		        }
		        return otherFeesCategoryResponseDto;
		    }


		public FeescategoryResponseDto getFeesMonths(String branchId) {
			FeescategoryResponseDto feescategoryResponseDto = new FeescategoryResponseDto();
			feescategoryResponseDto.setFeesMonths(propertiesUtil.getPropertiesValue("feesmonths"+branchId));
			return feescategoryResponseDto;
		}
		
		
		public void applyConcessionBulk(List<ConcessionDto> concessionDtoList, String academicYear, String branchId, String userId) {
			
			StudentIdDto studentIdDto = new StudentIdDto();
			boolean processed = false;
			
	        List<Integer> sfsId = new ArrayList<Integer>();
	        //List<Integer> feesCatId = new ArrayList<Integer>();
	        List<Concession> concessionList = new ArrayList<Concession>();
	        List<VoucherEntrytransactions> transactionsReverseList = new ArrayList<VoucherEntrytransactions>();
	        List<VoucherEntrytransactions> transactionsApplyList = new ArrayList<VoucherEntrytransactions>();
	        List<String> updateDrAccountReverseList = new ArrayList<String>();
	        List<String> updateCrAccountReverseList = new ArrayList<String>();
	        List<String> updateDrAccountApplyList = new ArrayList<String>();
	        List<String> updateCrAccountApplyList = new ArrayList<String>();
	        
	        
	        	for (ConcessionDto concessionDto : concessionDtoList) {
					
	        		String[] idfeescategory = concessionDto.getSfsid();
	        		String studentId = concessionDto.getId();
	        		
	        		if(idfeescategory!=null){
	        			
	        			processed = true;
	                
	                for (String string : idfeescategory) {
	                	
	                		Concession con = new Concession();
	                		con.setSid(Integer.parseInt(studentId));
	                		String[] test = string.split("_");
	                        sfsId.add(Integer.valueOf(test[0]));
	                        String dueAmount = concessionDto.getRequestParams().get("dueamount:"+Integer.valueOf(test[0]));
	                        String concessionAmount = concessionDto.getRequestParams().get("concession:"+Integer.valueOf(test[0]));
	                        
	                        if(Integer.parseInt(concessionAmount)<=Integer.parseInt(dueAmount)) {
	                        	//feesCatId.add(Integer.valueOf(test[1]));
	                            con.setSfsid(Integer.valueOf(test[0]));
	                            //con.setFeescatid(Integer.valueOf(test[1]));
	                            con.setConcessionOld(concessionDto.getRequestParams().get("concessionold:"+Integer.valueOf(test[0])));
	                            con.setConcession(concessionDto.getRequestParams().get("concession:"+Integer.valueOf(test[0])));
	                            con.setConcessionNotes(concessionDto.getRequestParams().get("concessionnotes:"+Integer.valueOf(test[0])));
	                            concessionList.add(con);
	                            
	                            
	                            
	                            //Accounts
	                    		//Pass J.V. : credit the Fees as income & debit the cash
	                    		
	                            
	                            //Reverse Old Concession
	                            BigDecimal grandTotalConcessionReverse = new BigDecimal(con.getConcessionOld());
	                            if(grandTotalConcessionReverse.compareTo(BigDecimal.ZERO)==1) {
	                            	int crFees = getLedgerAccountId("unearnedstudentfeesincome"+Integer.parseInt(branchId));
	                        		int drAccount = getLedgerAccountId("studentfeesreceivable"+Integer.parseInt(branchId));
	                        		
	                        		VoucherEntrytransactions transactionsReverse = new VoucherEntrytransactions();
	                        		
	                        		transactionsReverse.setDraccountid(drAccount);
	                        		transactionsReverse.setCraccountid(crFees);
	                        		transactionsReverse.setDramount(grandTotalConcessionReverse);
	                        		transactionsReverse.setCramount(grandTotalConcessionReverse);
	                        		transactionsReverse.setVouchertype(4);
	                        		transactionsReverse.setTransactiondate(DateUtil.todaysDate());
	                        		transactionsReverse.setEntrydate(DateUtil.todaysDate());
	                        		transactionsReverse.setNarration("Towards Fees Stamp");
	                        		transactionsReverse.setCancelvoucher("no");
	                        		transactionsReverse.setFinancialyear(accountDao.getCurrentFinancialYear(Integer.parseInt(branchId)).getFinancialid());
	                        		transactionsReverse.setBranchid(Integer.parseInt(branchId));
	                        		transactionsReverse.setUserid(Integer.parseInt(branchId));
	                        		
	                        		String updateDrAccountReverse="update Accountdetailsbalance set currentbalance=currentbalance+"+grandTotalConcessionReverse+" where accountdetailsid="+drAccount;

	                        		String updateCrAccountReverse="update Accountdetailsbalance set currentbalance=currentbalance+"+grandTotalConcessionReverse+" where accountdetailsid="+crFees;
	                        		
	                        		updateDrAccountReverseList.add(updateDrAccountReverse);
	                        		updateCrAccountReverseList.add(updateCrAccountReverse);
	                        		transactionsReverseList.add(transactionsReverse);
	                            }
	                            
	                            //
	                            
	                            //Apply New Concession
	                            BigDecimal grandTotalConcessionApply = new BigDecimal(con.getConcession());
	                            if(grandTotalConcessionApply.compareTo(BigDecimal.ZERO)==1) {
	                    		int crFees = getLedgerAccountId("studentfeesreceivable"+Integer.parseInt(branchId));
	                    		int drAccount = getLedgerAccountId("unearnedstudentfeesincome"+Integer.parseInt(branchId));;
	                    		
	                    		VoucherEntrytransactions transactionsApply = new VoucherEntrytransactions();
	                    		
	                    		transactionsApply.setDraccountid(drAccount);
	                    		transactionsApply.setCraccountid(crFees);
	                    		transactionsApply.setDramount(grandTotalConcessionApply);
	                    		transactionsApply.setCramount(grandTotalConcessionApply);
	                    		transactionsApply.setVouchertype(4);
	                    		transactionsApply.setTransactiondate(DateUtil.todaysDate());
	                    		transactionsApply.setEntrydate(DateUtil.todaysDate());
	                    		transactionsApply.setNarration("Towards Fees Concession");
	                    		transactionsApply.setCancelvoucher("no");
	                    		transactionsApply.setFinancialyear(accountDao.getCurrentFinancialYear(Integer.parseInt(branchId)).getFinancialid());
	                    		transactionsApply.setBranchid(Integer.parseInt(branchId));
	                    		transactionsApply.setUserid(Integer.parseInt(userId));
	                    		
	                    		String updateDrAccountApply="update Accountdetailsbalance set currentbalance=currentbalance+"+grandTotalConcessionApply+" where accountdetailsid="+drAccount;

	                    		String updateCrAccountApply="update Accountdetailsbalance set currentbalance=currentbalance+"+grandTotalConcessionApply+" where accountdetailsid="+crFees;
	                    		
	                    		updateDrAccountApplyList.add(updateDrAccountApply);
	                    		updateCrAccountApplyList.add(updateCrAccountApply);
	                    		transactionsApplyList.add(transactionsApply);
	                            }
	                    		// End J.V
	                        }
	                        
	               }
	        }
		}
	        	 feesCategoryDao.applyConcession(concessionList,transactionsReverseList,transactionsApplyList,updateDrAccountReverseList,updateCrAccountReverseList,updateDrAccountApplyList,updateCrAccountApplyList);
		           
	        	 if (!processed) {
	        	        throw new IllegalArgumentException("Fees category for the given student does not exist");
	        	    }
		}

		/**
		 * Loads fee categories for the clone screen.
		 * "Current & Next Year" (or no year) loads the current + next year list, otherwise only the given year.
		 */
		private FeescategoryResponseDto readFeesCategoryForYear(String branchid, String currentAcademicYear, String academicYear) {
			if (isCurrentAndNextYear(academicYear)) {
				return viewFees(branchid, currentAcademicYear);
			}
			FeescategoryResponseDto feescategoryResponseDto = new FeescategoryResponseDto();
			if (branchid != null) {
				feescategoryResponseDto.setFeescategory(
						feesCategoryDao.readListOfObjects(Integer.parseInt(branchid), academicYear.trim()));
				feescategoryResponseDto.setSuccess(true);
			}
			return feescategoryResponseDto;
		}

		/**
		 * Filters fee categories by academic year (DB query) and by the selected classes.
		 * No class selected means all classes.
		 */
		public FeescategoryResponseDto filterFeesCategoryByClass(String branchid, String currentAcademicYear,
				String[] classNames, String academicYear) {
			FeescategoryResponseDto feescategoryResponseDto = readFeesCategoryForYear(branchid, currentAcademicYear, academicYear);
			List<String> selectedClasses = new ArrayList<String>();
			if (classNames != null) {
				for (String className : classNames) {
					if (!DataUtil.emptyString(className).equalsIgnoreCase("")) {
						selectedClasses.add(className.trim() + "--");
					}
				}
			}
			if (feescategoryResponseDto.getFeescategory() != null && !selectedClasses.isEmpty()) {
				List<Feescategory> filtered = new ArrayList<Feescategory>();
				for (Feescategory fees : feescategoryResponseDto.getFeescategory()) {
					String particularName = DataUtil.emptyString(fees.getParticularname());
					for (String classPrefix : selectedClasses) {
						if (particularName.startsWith(classPrefix)) {
							filtered.add(fees);
							break;
						}
					}
				}
				feescategoryResponseDto.setFeescategory(filtered);
			}
			return feescategoryResponseDto;
		}

		public ResultResponse cloneFeesCategory(String[] selectedIds, Map<String, String> amounts,
				Map<String, String> installments, String targetYear, String branchid, String currentAcademicYear,
				String userlogin, String sourceAcademicYear) {

			if (selectedIds == null || selectedIds.length == 0) {
				return ResultResponse.builder().success(false).message("Please select at least one fees category to clone").build();
			}
			if (DataUtil.emptyString(targetYear).equalsIgnoreCase("")) {
				return ResultResponse.builder().success(false).message("Please select the academic year").build();
			}

			// Server-side validation: only ids belonging to this branch's displayed list (filtered year) are accepted
			FeescategoryResponseDto source = readFeesCategoryForYear(branchid, currentAcademicYear, sourceAcademicYear);
			Map<String, Feescategory> validRecords = new HashMap<String, Feescategory>();
			if (source.getFeescategory() != null) {
				for (Feescategory fees : source.getFeescategory()) {
					validRecords.put(String.valueOf(fees.getIdfeescategory()), fees);
				}
			}

			// Duplicate prevention: existing name + class combinations in the target year
			List<String> existing = new ArrayList<String>();
			for (Feescategory fees : feesCategoryDao.readListOfObjects(Integer.parseInt(branchid), targetYear)) {
				existing.add((fees.getFeescategoryname() + "|" + fees.getParticularname()).toLowerCase());
			}

			int cloned = 0, skipped = 0, invalid = 0;
			for (String id : selectedIds) {
				Feescategory original = validRecords.get(id);
				int amount = DataUtil.parseInt(amounts.get(id));
				int totalInstallments = DataUtil.parseInt(installments.get(id));
				if (original == null || amount <= 0 || totalInstallments <= 0) {
					invalid++;
					continue;
				}
				String key = (original.getFeescategoryname() + "|" + original.getParticularname()).toLowerCase();
				if (existing.contains(key)) {
					skipped++;
					continue;
				}
				FeesCategoryDto feesCategoryDto = new FeesCategoryDto();
				feesCategoryDto.setFromClass(new String[] { DataUtil.emptyString(original.getParticularname()).split("--")[0] });
				feesCategoryDto.setFeesCategory(original.getFeescategoryname());
				feesCategoryDto.setAmount(String.valueOf(amount));
				feesCategoryDto.setCategoryYear(targetYear);
				feesCategoryDto.setTotalInstallments(totalInstallments);
				feesCategoryDto.setMonths(null);
				addFeesParticular(feesCategoryDto, branchid, userlogin);
				existing.add(key);
				cloned++;
			}
			return ResultResponse.builder().success(cloned > 0)
					.message("Cloned: " + cloned + ", Skipped (already exists): " + skipped + ", Invalid: " + invalid)
					.build();
		}

		/**
		 * Loads other (bus) fee categories for the clone screen.
		 * "Current & Next Year" (or no year) loads the current + next year list, otherwise only the given year.
		 */
		private OtherFeesCategoryResponseDto readOtherFeesCategoryForYear(String branchid, String currentAcademicYear, String academicYear) {
			if (isCurrentAndNextYear(academicYear)) {
				return viewOtherFees(branchid, currentAcademicYear);
			}
			OtherFeesCategoryResponseDto otherFeesCategoryResponseDto = new OtherFeesCategoryResponseDto();
			if (branchid != null) {
				otherFeesCategoryResponseDto.setOtherFeesCategory(feesCategoryDao
						.readListOfOtherFeeObjects(Integer.parseInt(branchid), academicYear.trim(), academicYear.trim()));
				otherFeesCategoryResponseDto.setSuccess(true);
			}
			return otherFeesCategoryResponseDto;
		}

		/**
		 * Filters other (bus) fee categories by academic year (DB query) and by the selected classes.
		 * No class selected means all classes.
		 */
		public OtherFeesCategoryResponseDto filterOtherFeesCategoryByClass(String branchid, String currentAcademicYear,
				String[] classNames, String academicYear) {
			OtherFeesCategoryResponseDto otherFeesCategoryResponseDto = readOtherFeesCategoryForYear(branchid, currentAcademicYear, academicYear);
			List<String> selectedClasses = new ArrayList<String>();
			if (classNames != null) {
				for (String className : classNames) {
					if (!DataUtil.emptyString(className).equalsIgnoreCase("")) {
						selectedClasses.add(className.trim() + "--");
					}
				}
			}
			if (otherFeesCategoryResponseDto.getOtherFeesCategory() != null && !selectedClasses.isEmpty()) {
				List<OtherFeecategory> filtered = new ArrayList<OtherFeecategory>();
				for (OtherFeecategory fees : otherFeesCategoryResponseDto.getOtherFeesCategory()) {
					String particularName = DataUtil.emptyString(fees.getParticularname());
					for (String classPrefix : selectedClasses) {
						if (particularName.startsWith(classPrefix)) {
							filtered.add(fees);
							break;
						}
					}
				}
				otherFeesCategoryResponseDto.setOtherFeesCategory(filtered);
			}
			return otherFeesCategoryResponseDto;
		}

		public ResultResponse cloneOtherFeesCategory(String[] selectedIds, Map<String, String> amounts, String targetYear,
				String branchid, String currentAcademicYear, String userlogin, String sourceAcademicYear) {

			if (selectedIds == null || selectedIds.length == 0) {
				return ResultResponse.builder().success(false).message("Please select at least one fees category to clone").build();
			}
			if (DataUtil.emptyString(targetYear).equalsIgnoreCase("")) {
				return ResultResponse.builder().success(false).message("Please select the academic year").build();
			}

			// Server-side validation: only ids belonging to this branch's displayed list (filtered year) are accepted
			OtherFeesCategoryResponseDto source = readOtherFeesCategoryForYear(branchid, currentAcademicYear, sourceAcademicYear);
			Map<String, OtherFeecategory> validRecords = new HashMap<String, OtherFeecategory>();
			if (source.getOtherFeesCategory() != null) {
				for (OtherFeecategory fees : source.getOtherFeesCategory()) {
					validRecords.put(String.valueOf(fees.getIdfeescategory()), fees);
				}
			}

			// Duplicate prevention: existing name + class combinations in the target year
			List<String> existing = new ArrayList<String>();
			for (OtherFeecategory fees : feesCategoryDao.readListOfOtherFeeObjects(Integer.parseInt(branchid),
					targetYear, targetYear)) {
				existing.add((fees.getFeescategoryname() + "|" + fees.getParticularname()).toLowerCase());
			}

			int cloned = 0, skipped = 0, invalid = 0;
			for (String id : selectedIds) {
				OtherFeecategory original = validRecords.get(id);
				int amount = DataUtil.parseInt(amounts.get(id));
				if (original == null || amount <= 0) {
					invalid++;
					continue;
				}
				String key = (original.getFeescategoryname() + "|" + original.getParticularname()).toLowerCase();
				if (existing.contains(key)) {
					skipped++;
					continue;
				}
				OtherFeecategoryDto otherFeecategoryDto = new OtherFeecategoryDto();
				otherFeecategoryDto.setFromClass(new String[] { DataUtil.emptyString(original.getParticularname()).split("--")[0] });
				otherFeecategoryDto.setFeesCategory(original.getFeescategoryname());
				otherFeecategoryDto.setAmount(String.valueOf(amount));
				otherFeecategoryDto.setCategoryYearOf(targetYear);
				addOtherFeesParticular(otherFeecategoryDto, branchid, userlogin);
				existing.add(key);
				cloned++;
			}
			return ResultResponse.builder().success(cloned > 0)
					.message("Cloned: " + cloned + ", Skipped (already exists): " + skipped + ", Invalid: " + invalid)
					.build();
		}

		// ------------------------------------------------------------------
		// Bulk concession import (Excel)
		// ------------------------------------------------------------------

		private static final String[] CONCESSION_IMPORT_HEADERS = { "SID", "Student Name", "Fee Category",
				"Fee Particular", "Concession Type", "Concession Value", "Remarks" };
		private static final String CONCESSION_TYPE_FIXED = "Fixed Amount";
		private static final String CONCESSION_TYPE_PERCENTAGE = "Percentage";
		private static final int CONCESSION_NOTES_MAX_LENGTH = 200;
		/** Number of rows in the template prepared with dropdowns and the student name lookup. */
		private static final int CONCESSION_TEMPLATE_ROWS = 1000;

		/**
		 * Reads the uploaded Excel row by row and applies each valid concession through the
		 * existing {@link #applyConcession(ConcessionDto, String, String, String)} logic.
		 * Every row is applied in its own transaction, so one bad row never affects the others.
		 */
		public ConcessionImportResponseDto importConcessionFromExcel(MultipartFile uploadedFile, String academicYear,
				String branchId, String userId) {

			ConcessionImportResponseDto result = new ConcessionImportResponseDto();
			result.setAcademicYear(academicYear);

			if (uploadedFile == null || uploadedFile.isEmpty()) {
				result.setMessage("Please select an Excel file to import");
				return result;
			}
			if (DataUtil.emptyString(academicYear).isEmpty() || branchId == null) {
				result.setMessage("Academic year and branch are required");
				return result;
			}

			// Fee categories of the branch for the selected year: idfeescategory -> Feescategory
			Map<Integer, Feescategory> feesCategoryMap = new HashMap<Integer, Feescategory>();
			for (Feescategory feescategory : feesCategoryDao.readListOfObjects(Integer.parseInt(branchId), academicYear)) {
				feesCategoryMap.put(feescategory.getIdfeescategory(), feescategory);
			}

			Map<Integer, Student> studentCache = new HashMap<Integer, Student>();
			Map<Integer, List<Studentfeesstructure>> feesStructureCache = new HashMap<Integer, List<Studentfeesstructure>>();
			Set<Integer> processedSfsIds = new HashSet<Integer>();

			DataFormatter formatter = new DataFormatter();
			try (XSSFWorkbook workbook = new XSSFWorkbook(uploadedFile.getInputStream())) {
				XSSFSheet sheet = workbook.getSheetAt(0);

				// Older templates have the admission number in the first column, which must not be read as SID
				Row headerRow = sheet.getRow(0);
				String firstHeader = headerRow == null ? "" : formatter.formatCellValue(headerRow.getCell(0)).trim();
				if (!CONCESSION_IMPORT_HEADERS[0].equalsIgnoreCase(firstHeader)) {
					result.setMessage("The first column must be " + CONCESSION_IMPORT_HEADERS[0]
							+ ". Please download the latest template");
					return result;
				}

				// first row is the header
				int pendingEmptyRows = 0; // unused rows at the end of the template are not counted
				for (int rowIndex = 1; rowIndex <= sheet.getLastRowNum(); rowIndex++) {
					Row row = sheet.getRow(rowIndex);
					String[] values = new String[CONCESSION_IMPORT_HEADERS.length];
					boolean emptyRow = true;
					for (int col = 0; col < values.length; col++) {
						Cell cell = row == null ? null : row.getCell(col);
						values[col] = readCell(cell, formatter);
						if (!values[col].isEmpty()) {
							emptyRow = false;
						}
					}
					if (emptyRow) {
						pendingEmptyRows++;
						continue;
					}
					result.setEmptyRowCount(result.getEmptyRowCount() + pendingEmptyRows);
					pendingEmptyRows = 0;

					ConcessionImportRowDto rowDto = new ConcessionImportRowDto();
					rowDto.setRowNumber(rowIndex + 1); // Excel row number as seen by the user
					rowDto.setSid(values[0]);
					rowDto.setStudentName(values[1]);
					rowDto.setFeeCategory(values[2]);
					rowDto.setFeeParticular(values[3]);
					rowDto.setConcessionType(values[4]);
					rowDto.setConcessionValue(values[5]);
					rowDto.setRemarks(values[6]);

					try {
						processConcessionRow(rowDto, academicYear, branchId, userId, feesCategoryMap, studentCache,
								feesStructureCache, processedSfsIds);
					} catch (Exception e) {
						logger.error("Bulk concession import failed for row " + rowDto.getRowNumber(), e);
						markRow(rowDto, ConcessionImportRowDto.STATUS_FAILED,
								"Unexpected error while applying concession: " + e.getMessage());
					}
					result.getRows().add(rowDto);
				}
			} catch (Exception e) {
				logger.error("Unable to read bulk concession import file", e);
				result.setMessage("Unable to read the Excel file. Please use the downloaded template (.xlsx)");
				return result;
			}

			for (ConcessionImportRowDto rowDto : result.getRows()) {
				if (ConcessionImportRowDto.STATUS_SUCCESS.equals(rowDto.getStatus())) {
					result.setSuccessCount(result.getSuccessCount() + 1);
				} else if (ConcessionImportRowDto.STATUS_DUPLICATE.equals(rowDto.getStatus())) {
					result.setDuplicateCount(result.getDuplicateCount() + 1);
				} else if (ConcessionImportRowDto.STATUS_VALIDATION_ERROR.equals(rowDto.getStatus())) {
					result.setValidationErrorCount(result.getValidationErrorCount() + 1);
				}
			}
			result.setTotalRecords(result.getRows().size());
			result.setFailedCount(result.getTotalRecords() - result.getSuccessCount());
			result.setSuccess(result.getTotalRecords() > 0);
			result.setMessage(result.getTotalRecords() == 0 ? "No concession records found in the Excel file"
					: "Import completed");
			logger.info("Bulk concession import: branch " + branchId + ", year " + academicYear + ", total "
					+ result.getTotalRecords() + ", success " + result.getSuccessCount() + ", failed " + result.getFailedCount());
			return result;
		}

		private void processConcessionRow(ConcessionImportRowDto rowDto, String academicYear, String branchId,
				String userId, Map<Integer, Feescategory> feesCategoryMap, Map<Integer, Student> studentCache,
				Map<Integer, List<Studentfeesstructure>> feesStructureCache, Set<Integer> processedSfsIds) {

			// 1. Mandatory fields
			List<String> missing = new ArrayList<String>();
			if (rowDto.getSid().isEmpty()) missing.add("SID");
			if (rowDto.getFeeCategory().isEmpty()) missing.add("Fee Category");
			if (rowDto.getConcessionType().isEmpty()) missing.add("Concession Type");
			if (rowDto.getConcessionValue().isEmpty()) missing.add("Concession Value");
			if (!missing.isEmpty()) {
				markRow(rowDto, ConcessionImportRowDto.STATUS_VALIDATION_ERROR, "Mandatory field(s) missing: " + String.join(", ", missing));
				return;
			}

			// 2. Concession type and value
			String concessionType = resolveConcessionType(rowDto.getConcessionType());
			if (concessionType == null) {
				markRow(rowDto, ConcessionImportRowDto.STATUS_VALIDATION_ERROR,
						"Invalid concession type '" + rowDto.getConcessionType() + "'. Use " + CONCESSION_TYPE_FIXED + " or " + CONCESSION_TYPE_PERCENTAGE);
				return;
			}
			BigDecimal concessionValue;
			try {
				concessionValue = new BigDecimal(rowDto.getConcessionValue().replace(",", "").replace("%", "").trim());
			} catch (NumberFormatException e) {
				markRow(rowDto, ConcessionImportRowDto.STATUS_VALIDATION_ERROR, "Concession value must be numeric");
				return;
			}
			if (concessionValue.compareTo(BigDecimal.ZERO) <= 0) {
				markRow(rowDto, ConcessionImportRowDto.STATUS_VALIDATION_ERROR, "Concession value must be greater than zero");
				return;
			}
			if (CONCESSION_TYPE_PERCENTAGE.equals(concessionType) && concessionValue.compareTo(new BigDecimal(100)) > 0) {
				markRow(rowDto, ConcessionImportRowDto.STATUS_VALIDATION_ERROR, "Percentage concession cannot exceed 100%");
				return;
			}
			if (CONCESSION_TYPE_FIXED.equals(concessionType) && concessionValue.stripTrailingZeros().scale() > 0) {
				markRow(rowDto, ConcessionImportRowDto.STATUS_VALIDATION_ERROR, "Fixed concession amount must be a whole number");
				return;
			}

			// 3. Student: must exist and belong to the selected branch
			Integer sid;
			try {
				sid = Integer.valueOf(rowDto.getSid());
			} catch (NumberFormatException e) {
				markRow(rowDto, ConcessionImportRowDto.STATUS_VALIDATION_ERROR, "SID must be a valid number");
				return;
			}
			Student student = studentCache.get(sid);
			if (student == null) {
				student = studentDetailsDao.readUniqueObject(sid);
				studentCache.put(sid, student);
			}
			if (student == null || student.getSid() == null) {
				markRow(rowDto, ConcessionImportRowDto.STATUS_VALIDATION_ERROR, "SID does not exist");
				return;
			}
			if (!String.valueOf(student.getBranchid()).equals(branchId)
					|| (student.getArchive() != null && student.getArchive() != 0)) {
				markRow(rowDto, ConcessionImportRowDto.STATUS_VALIDATION_ERROR, "Student does not belong to the selected branch (or is archived)");
				return;
			}
			if (!rowDto.getStudentName().isEmpty()
					&& !normalise(rowDto.getStudentName()).equalsIgnoreCase(normalise(student.getName()))) {
				markRow(rowDto, ConcessionImportRowDto.STATUS_VALIDATION_ERROR,
						"Student name does not match. Name on record: " + student.getName());
				return;
			}

			// 4. Student must have fees stamped for the selected academic year
			List<Studentfeesstructure> feesStructures = feesStructureCache.get(student.getSid());
			if (feesStructures == null) {
				feesStructures = studentDetailsDao.getStudentFeesStructure(student.getSid(), academicYear);
				feesStructureCache.put(student.getSid(), feesStructures);
			}
			if (feesStructures == null || feesStructures.isEmpty()) {
				markRow(rowDto, ConcessionImportRowDto.STATUS_VALIDATION_ERROR, "No fees found for the student in academic year " + academicYear);
				return;
			}

			// 5. Fee category / particular must exist and be applicable to the student
			boolean categoryExists = false;
			boolean particularExists = rowDto.getFeeParticular().isEmpty();
			for (Feescategory feescategory : feesCategoryMap.values()) {
				if (normalise(feescategory.getFeescategoryname()).equalsIgnoreCase(normalise(rowDto.getFeeCategory()))) {
					categoryExists = true;
					if (!particularExists && particularMatches(feescategory.getParticularname(), rowDto.getFeeParticular())) {
						particularExists = true;
					}
				}
			}
			if (!categoryExists) {
				markRow(rowDto, ConcessionImportRowDto.STATUS_VALIDATION_ERROR, "Fee category does not exist for academic year " + academicYear);
				return;
			}
			if (!particularExists) {
				markRow(rowDto, ConcessionImportRowDto.STATUS_VALIDATION_ERROR, "Fee particular does not belong to the fee category");
				return;
			}

			List<Studentfeesstructure> matched = new ArrayList<Studentfeesstructure>();
			for (Studentfeesstructure sfs : feesStructures) {
				// sfs.idfeescategory is not mapped in Studentfeesstructure.hbm.xml, so use the association
				Feescategory feescategory = sfs.getFeescategory() == null ? null
						: feesCategoryMap.get(sfs.getFeescategory().getIdfeescategory());
				if (feescategory != null
						&& normalise(feescategory.getFeescategoryname()).equalsIgnoreCase(normalise(rowDto.getFeeCategory()))
						&& (rowDto.getFeeParticular().isEmpty() || particularMatches(feescategory.getParticularname(), rowDto.getFeeParticular()))) {
					matched.add(sfs);
				}
			}
			if (matched.isEmpty()) {
				markRow(rowDto, ConcessionImportRowDto.STATUS_VALIDATION_ERROR, "Fee category is not applicable to the student");
				return;
			}
			if (matched.size() > 1) {
				markRow(rowDto, ConcessionImportRowDto.STATUS_VALIDATION_ERROR,
						"Multiple fee records match this fee category. Please specify the Fee Particular");
				return;
			}
			Studentfeesstructure sfs = matched.get(0);

			// 6. Duplicate checks: same fee record twice in the file, or concession already applied
			if (!processedSfsIds.add(sfs.getSfsid())) {
				markRow(rowDto, ConcessionImportRowDto.STATUS_DUPLICATE, "Duplicate entry: concession for this fee is already present in an earlier row");
				return;
			}
			long existingConcession = sfs.getConcession() == null ? 0 : sfs.getConcession();
			if (existingConcession > 0) {
				markRow(rowDto, ConcessionImportRowDto.STATUS_DUPLICATE, "Concession of Rs. " + existingConcession
						+ " is already applied on this fee. Use the student fee page to modify it");
				return;
			}

			// 7. Amount calculation (same rules as the student fee page) and outstanding check
			long feesAmount = sfs.getFeesamount() == null ? 0 : sfs.getFeesamount();
			long feesPaid = sfs.getFeespaid() == null ? 0 : sfs.getFeespaid();
			long waiveOff = sfs.getWaiveoff() == null ? 0 : sfs.getWaiveoff();
			long dueAmount = feesAmount - feesPaid - waiveOff - existingConcession;
			if (dueAmount <= 0) {
				markRow(rowDto, ConcessionImportRowDto.STATUS_VALIDATION_ERROR, "No outstanding amount for this fee");
				return;
			}
			long concessionAmount;
			if (CONCESSION_TYPE_PERCENTAGE.equals(concessionType)) {
				concessionAmount = concessionValue.compareTo(new BigDecimal(100)) == 0 ? dueAmount
						: Math.round(feesAmount * concessionValue.doubleValue() / 100);
				if (concessionAmount <= 0) {
					markRow(rowDto, ConcessionImportRowDto.STATUS_VALIDATION_ERROR, "Calculated concession amount is zero");
					return;
				}
			} else {
				concessionAmount = concessionValue.longValue();
			}
			if (concessionAmount > dueAmount) {
				markRow(rowDto, ConcessionImportRowDto.STATUS_VALIDATION_ERROR, "Concession amount Rs. " + concessionAmount
						+ " exceeds the outstanding fee amount Rs. " + dueAmount);
				return;
			}
			rowDto.setConcessionAmount(String.valueOf(concessionAmount));

			// 8. Apply using the existing concession logic (fee structure + accounts in one transaction)
			String sfsId = String.valueOf(sfs.getSfsid());
			Map<String, String> requestParams = new HashMap<String, String>();
			requestParams.put("dueamount:" + sfsId, String.valueOf(dueAmount));
			requestParams.put("concession:" + sfsId, String.valueOf(concessionAmount));
			requestParams.put("concessionold:" + sfsId, String.valueOf(existingConcession));
			requestParams.put("concessionnotes:" + sfsId, sanitiseNotes(rowDto.getRemarks()));

			ConcessionDto concessionDto = new ConcessionDto();
			concessionDto.setId(String.valueOf(student.getSid()));
			concessionDto.setSfsid(new String[] { sfsId + "_" + sfs.getFeescategory().getIdfeescategory() });
			concessionDto.setRequestParams(requestParams);
			applyConcession(concessionDto, academicYear, branchId, userId);

			// The DAO rolls back and logs on failure, so confirm the concession was persisted
			List<Studentfeesstructure> updated = studentDetailsDao.getStudentFeesStructureDetails(sfs.getSfsid());
			if (updated.isEmpty() || updated.get(0).getConcession() == null
					|| updated.get(0).getConcession().longValue() != concessionAmount) {
				markRow(rowDto, ConcessionImportRowDto.STATUS_FAILED, "Concession could not be saved. No changes were made for this record");
				return;
			}
			sfs.setConcession((int) concessionAmount);
			markRow(rowDto, ConcessionImportRowDto.STATUS_SUCCESS, "Concession of Rs. " + concessionAmount + " applied");
		}

		/** Cell text as displayed. For formulas the result saved in the file is used, without re-evaluating. */
		private String readCell(Cell cell, DataFormatter formatter) {
			if (cell == null) {
				return "";
			}
			if (cell.getCellType() != CellType.FORMULA) {
				return formatter.formatCellValue(cell).trim();
			}
			switch (cell.getCachedFormulaResultType()) {
			case STRING:
				return cell.getStringCellValue().trim();
			case NUMERIC:
				return formatter.formatRawCellContents(cell.getNumericCellValue(), cell.getCellStyle().getDataFormat(),
						cell.getCellStyle().getDataFormatString()).trim();
			default:
				return "#ERROR";
			}
		}

		private void markRow(ConcessionImportRowDto rowDto, String status, String message) {
			rowDto.setStatus(status);
			rowDto.setMessage(message);
		}

		private String resolveConcessionType(String type) {
			String value = normalise(type).toLowerCase();
			if (value.equals("fixed amount") || value.equals("fixed") || value.equals("amount")) {
				return CONCESSION_TYPE_FIXED;
			}
			if (value.equals("percentage") || value.equals("percent") || value.equals("%")) {
				return CONCESSION_TYPE_PERCENTAGE;
			}
			return null;
		}

		/** Particulars are stored as "class--" (see addFeesParticular), so compare without the suffix. */
		private boolean particularMatches(String particularName, String excelParticular) {
			String stored = normalise(particularName);
			if (stored.endsWith("--")) {
				stored = stored.substring(0, stored.length() - 2);
			}
			String given = normalise(excelParticular);
			if (given.endsWith("--")) {
				given = given.substring(0, given.length() - 2);
			}
			return stored.equalsIgnoreCase(given);
		}

		private String normalise(String value) {
			return DataUtil.emptyString(value).trim().replaceAll("\\s+", " ");
		}

		/** Notes are written into an HQL string by the DAO, so quotes are stripped. */
		private String sanitiseNotes(String remarks) {
			String notes = DataUtil.emptyString(remarks).replace("'", "").replace("\\", "").trim();
			return notes.length() > CONCESSION_NOTES_MAX_LENGTH ? notes.substring(0, CONCESSION_NOTES_MAX_LENGTH) : notes;
		}

		/**
		 * Builds the downloadable import template for the branch and academic year. Only students
		 * with fees stamped for the year are listed, since a concession needs a fee record.
		 */
		public byte[] getConcessionImportTemplate(String academicYear, String branchId) throws IOException {
			List<Student> students = new ArrayList<Student>();
			List<Feescategory> feesCategories = new ArrayList<Feescategory>();
			if (branchId != null && !DataUtil.emptyString(academicYear).isEmpty()) {
				int branch = Integer.parseInt(branchId);
				students = studentDetailsDao.getListStudents("from Student s where s.branchid = " + branch
						+ " and (s.archive = 0 or s.archive is null) and s.sid in (select sfs.sid from Studentfeesstructure sfs"
						+ " where sfs.academicyear = '" + academicYear.replace("'", "''") + "') order by s.name, s.sid");
				feesCategories = feesCategoryDao.readListOfObjects(branch, academicYear);
			}
			return buildConcessionImportTemplate(academicYear, students, feesCategories);
		}

		/**
		 * Sheet 1: rows to fill, with dropdowns. Sheet 2: SID, name and class of the students.
		 * Sheet 3: fee categories/particulars, and the distinct category names used by the dropdown.
		 */
		private byte[] buildConcessionImportTemplate(String academicYear, List<Student> students,
				List<Feescategory> feesCategories) throws IOException {
			try (XSSFWorkbook workbook = new XSSFWorkbook(); ByteArrayOutputStream out = new ByteArrayOutputStream()) {
				XSSFSheet sheet = workbook.createSheet("Concessions");
				CellStyle headerStyle = createHeaderStyle(workbook);
				writeRow(sheet.createRow(0), CONCESSION_IMPORT_HEADERS, headerStyle);
				sheet.createFreezePane(0, 1);
				for (int i = 0; i < CONCESSION_IMPORT_HEADERS.length; i++) {
					sheet.setColumnWidth(i, 22 * 256);
				}

				XSSFSheet studentSheet = workbook.createSheet("Students");
				writeRow(studentSheet.createRow(0), new String[] { "SID", "Student Name", "Class" }, headerStyle);
				int studentRow = 1;
				for (Student student : students) {
					Row row = studentSheet.createRow(studentRow++);
					row.createCell(0).setCellValue(student.getSid());
					row.createCell(1).setCellValue(DataUtil.emptyString(student.getName()));
					// Stored as "class--section"
					row.createCell(2).setCellValue(DataUtil.emptyString(student.getClassstudying()).replace("--", " ").trim());
				}
				studentSheet.setColumnWidth(0, 12 * 256);
				studentSheet.setColumnWidth(1, 40 * 256);
				studentSheet.setColumnWidth(2, 20 * 256);

				String categorySheetName = "Fee Categories " + DataUtil.emptyString(academicYear).replace("/", "-");
				XSSFSheet categorySheet = workbook.createSheet(categorySheetName);
				writeRow(categorySheet.createRow(0), new String[] { "Fee Category", "Fee Particular", "Amount", "", "Category List" }, headerStyle);
				Set<String> addedCategories = new HashSet<String>();
				List<String> categoryNames = new ArrayList<String>();
				int categoryRow = 1;
				for (Feescategory feescategory : feesCategories) {
					String particular = DataUtil.emptyString(feescategory.getParticularname());
					if (particular.endsWith("--")) {
						particular = particular.substring(0, particular.length() - 2);
					}
					writeRow(categorySheet.createRow(categoryRow++), new String[] { feescategory.getFeescategoryname(), particular,
							String.valueOf(feescategory.getAmount()) }, null);
					String categoryName = normalise(feescategory.getFeescategoryname());
					if (!categoryName.isEmpty() && addedCategories.add(categoryName.toLowerCase())) {
						categoryNames.add(categoryName);
					}
				}
				for (int i = 0; i < categoryNames.size(); i++) {
					categorySheet.getRow(i + 1).createCell(4).setCellValue(categoryNames.get(i));
				}
				categorySheet.setColumnWidth(0, 30 * 256);
				categorySheet.setColumnWidth(1, 25 * 256);
				categorySheet.setColumnWidth(2, 12 * 256);
				categorySheet.setColumnWidth(4, 30 * 256);

				DataValidationHelper helper = sheet.getDataValidationHelper();
				if (!students.isEmpty()) {
					addDropdown(sheet, helper.createFormulaListConstraint("Students!$A$2:$A$" + studentRow), 0,
							"Please select a SID from the Students sheet");
					// Student name is filled in automatically once the SID is selected
					for (int i = 1; i <= CONCESSION_TEMPLATE_ROWS; i++) {
						String sidCell = "$A" + (i + 1);
						Cell nameCell = sheet.createRow(i).createCell(1);
						nameCell.setCellFormula("IF(" + sidCell + "=\"\",\"\",IFERROR(VLOOKUP("
								+ sidCell + ",Students!$A$2:$B$" + studentRow + ",2,FALSE),\"\"))");
						nameCell.setCellValue(""); // saved result until Excel recalculates
					}
				}
				if (!categoryNames.isEmpty()) {
					addDropdown(sheet, helper.createFormulaListConstraint("'" + categorySheetName.replace("'", "''")
							+ "'!$E$2:$E$" + (categoryNames.size() + 1)), 2, "Please select a fee category from the list");
				}
				addDropdown(sheet, helper.createExplicitListConstraint(new String[] { CONCESSION_TYPE_FIXED, CONCESSION_TYPE_PERCENTAGE }),
						4, "Please select " + CONCESSION_TYPE_FIXED + " or " + CONCESSION_TYPE_PERCENTAGE);

				workbook.setForceFormulaRecalculation(true);
				workbook.write(out);
				return out.toByteArray();
			}
		}

		private void addDropdown(XSSFSheet sheet, DataValidationConstraint constraint, int column, String errorMessage) {
			DataValidation validation = sheet.getDataValidationHelper().createValidation(constraint,
					new CellRangeAddressList(1, CONCESSION_TEMPLATE_ROWS, column, column));
			validation.setShowErrorBox(true);
			validation.createErrorBox("Invalid value", errorMessage);
			sheet.addValidationData(validation);
		}

		/** Builds an Excel of the failed rows of the last import with the reason for failure. */
		public byte[] getConcessionImportErrorFile(ConcessionImportResponseDto importResult) throws IOException {
			try (XSSFWorkbook workbook = new XSSFWorkbook(); ByteArrayOutputStream out = new ByteArrayOutputStream()) {
				XSSFSheet sheet = workbook.createSheet("Failed Concessions");
				String[] headers = new String[CONCESSION_IMPORT_HEADERS.length + 3];
				System.arraycopy(CONCESSION_IMPORT_HEADERS, 0, headers, 0, CONCESSION_IMPORT_HEADERS.length);
				headers[CONCESSION_IMPORT_HEADERS.length] = "Excel Row";
				headers[CONCESSION_IMPORT_HEADERS.length + 1] = "Status";
				headers[CONCESSION_IMPORT_HEADERS.length + 2] = "Error";
				writeRow(sheet.createRow(0), headers, createHeaderStyle(workbook));

				int rowIndex = 1;
				if (importResult != null) {
					for (ConcessionImportRowDto rowDto : importResult.getRows()) {
						if (ConcessionImportRowDto.STATUS_SUCCESS.equals(rowDto.getStatus())) {
							continue;
						}
						writeRow(sheet.createRow(rowIndex++), new String[] { rowDto.getSid(), rowDto.getStudentName(),
								rowDto.getFeeCategory(), rowDto.getFeeParticular(), rowDto.getConcessionType(),
								rowDto.getConcessionValue(), rowDto.getRemarks(), String.valueOf(rowDto.getRowNumber()),
								rowDto.getStatus(), rowDto.getMessage() }, null);
					}
				}
				for (int i = 0; i < headers.length; i++) {
					sheet.setColumnWidth(i, (i == headers.length - 1 ? 60 : 20) * 256);
				}
				workbook.write(out);
				return out.toByteArray();
			}
		}

		private CellStyle createHeaderStyle(XSSFWorkbook workbook) {
			CellStyle style = workbook.createCellStyle();
			Font font = workbook.createFont();
			font.setBold(true);
			style.setFont(font);
			return style;
		}

		private void writeRow(Row row, String[] values, CellStyle style) {
			for (int i = 0; i < values.length; i++) {
				Cell cell = row.createCell(i);
				cell.setCellValue(DataUtil.emptyString(values[i]));
				if (style != null) {
					cell.setCellStyle(style);
				}
			}
		}
}

