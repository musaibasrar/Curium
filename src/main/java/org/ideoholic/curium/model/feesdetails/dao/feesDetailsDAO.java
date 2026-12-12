package org.ideoholic.curium.model.feesdetails.dao;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.hibernate.SessionFactory;
import org.hibernate.query.Query;
import org.ideoholic.curium.model.account.dao.AccountDAO;
import org.ideoholic.curium.model.account.dto.VoucherEntrytransactions;
import org.ideoholic.curium.model.feescategory.dto.Feescategory;
import org.ideoholic.curium.model.feescategory.dto.OtherFeecategory;
import org.ideoholic.curium.model.feescollection.dto.Feescollection;
import org.ideoholic.curium.model.feescollection.dto.Otherfeescollection;
import org.ideoholic.curium.model.feescollection.dto.Otherreceiptinfo;
import org.ideoholic.curium.model.feescollection.dto.Receiptinfo;
import org.ideoholic.curium.model.feesdetails.dto.Feesdetails;
import org.ideoholic.curium.model.stampfees.dao.StampFeesDAO;
import org.ideoholic.curium.model.stampfees.dto.Academicfeesstructure;
import org.ideoholic.curium.model.stampfees.dto.Academicotherfeesstructure;
import org.ideoholic.curium.model.student.dto.CreateStudentDto;
import org.ideoholic.curium.model.student.dto.Student;
import org.ideoholic.curium.model.student.dto.Studentfeesstructure;
import org.ideoholic.curium.model.student.dto.Studentotherfeesstructure;
import org.ideoholic.curium.util.DateUtil;
import org.ideoholic.curium.util.HibernateUtil;
import org.ideoholic.curium.util.Session;
import org.ideoholic.curium.util.Session.Transaction;

public class feesDetailsDAO {
        Session session = null;
    /**
     * * Hibernate Session Variable
     */
    Transaction transaction = null;
    /**
     * * Hibernate Transaction Variable
     */
  
    SessionFactory sessionFactory;
    
    private static final Logger logger = LogManager.getLogger(feesDetailsDAO.class);

        public feesDetailsDAO() {
                session = HibernateUtil.openCurrentSession();
        }

        @SuppressWarnings({ "finally", "unchecked" })
        public List<Feescategory> readListOfObjects() {
                
                List<Feescategory> results = new ArrayList<Feescategory>();
        try {
            
            transaction = session.beginTransaction();
            results = (List<Feescategory>) session.createQuery("From Feescategory").list();
            transaction.commit();
        } catch (Exception hibernateException) { transaction.rollback(); logger.error(hibernateException);
            
            hibernateException.printStackTrace();
        } finally {
    			HibernateUtil.closeSession();
            return results;
        }
        }

        @SuppressWarnings("finally")
        public Feesdetails create(Feesdetails feesdetails) {
                try {
            //this.session = sessionFactory.openCurrentSession();
            transaction = session.beginTransaction();
            session.save(feesdetails);


            transaction.commit();
            
        } catch (Exception hibernateException) { transaction.rollback(); logger.error(hibernateException);
            
            hibernateException.printStackTrace();
        } finally {
    			HibernateUtil.closeSession();
            return feesdetails;
        }
        }

        public Feesdetails readUniqueObject(Long feesDetailsid) {
                 Feesdetails feesdetails = new Feesdetails();
                try {
                    //this.session = HibernateUtil.getSessionFactory().openCurrentSession();

                    transaction = session.beginTransaction();
                    Query query = session.createQuery("From Feesdetails as feesdetails where feesdetails.feesdetailsid=" + feesDetailsid);
                    feesdetails = (Feesdetails) query.uniqueResult();
                    transaction.commit();
                } catch (Exception hibernateException) { transaction.rollback(); logger.error(hibernateException);
                    
                    hibernateException.printStackTrace();
                }finally {
        			HibernateUtil.closeSession();
        		}
                return feesdetails;
        }
        
        public Receiptinfo readFeesDetails(Long feesDetailsid) {
                 Receiptinfo feesdetails = new Receiptinfo();
                try {
                    //this.session = HibernateUtil.getSessionFactory().openCurrentSession();

                    transaction = session.beginTransaction();
                    Query query = session.createQuery("From Receiptinfo as feesdetails where feesdetails.receiptnumber=" + feesDetailsid);
                    feesdetails = (Receiptinfo) query.uniqueResult();
                    transaction.commit();
                } catch (Exception hibernateException) { logger.error(hibernateException);
                    
                    hibernateException.printStackTrace();
                    transaction.rollback();
                }finally {
        			HibernateUtil.closeSession();
        		}
                return feesdetails;
        }
        
        @SuppressWarnings("unchecked")
        public List<Feesdetails> readList(Long sid, String currentYear) {
                 
                 List<Feesdetails> results = new ArrayList<Feesdetails>();
                try {
                    transaction = session.beginTransaction();
                    String query = "From Feesdetails as feesdetails where feesdetails.sid='"+sid+"' AND feesdetails.academicyear='"+currentYear+"'";
                                results = (List<Feesdetails>) session.createQuery(query).list();
                                
                                
                  
                    transaction.commit();
                } catch (Exception hibernateException) { transaction.rollback(); logger.error(hibernateException);
                    
                    hibernateException.printStackTrace();
                }finally {
        			HibernateUtil.closeSession();
        		}
                return results;
        }

        public String feesSum(long id, String currentYear) {
                 
                String results = "";
                try {
                    //this.session = HibernateUtil.getSessionFactory().openCurrentSession();

                    transaction = session.beginTransaction();
                    
                                Query query =  session.createQuery("select sum(grandtotal) From Feesdetails as feesdetails where feesdetails.sid=" + id +"and feesdetails.academicyear='"+currentYear+"'");
                                results =  (String) query.uniqueResult();
                                /*
                                Query queryTotalFees =  session.createQuery("select totalfees From Academicfessstructure as afs where afs.sid=" + id +"and afs.academicyear="+currentYear);
                                results =  (String) queryTotalFees.uniqueResult();*/
                                
                  
                    transaction.commit();
                } catch (Exception hibernateException) { transaction.rollback(); logger.error(hibernateException);
                    
                    hibernateException.printStackTrace();
                }
                finally {
        			HibernateUtil.closeSession();
        		}
                return results;
        }

        public String dueAmount(long id, String currentYear) {
                
                String paidFees = "";
                String totalFees = "";
                String dueFees = "";
        try {
            //this.session = HibernateUtil.getSessionFactory().openCurrentSession();

            transaction = session.beginTransaction();
            
            String queryPaidFees = "select sum(grandtotal) from Feesdetails as feesdetails where feesdetails.sid=" + id +"and feesdetails.academicyear='"+currentYear+"'";
            String queryTotalFees = "select afs.totalfees from Academicfeesstructure as afs where afs.sid="+id+"and afs.academicyear='"+currentYear+"'";
                        Query queryPF =  session.createQuery(queryPaidFees);
                        paidFees =  (String) queryPF.uniqueResult();
                        Query queryTF =  session.createQuery(queryTotalFees);
                        totalFees =  (String) queryTF.uniqueResult();
                        transaction.commit();
        } catch (Exception hibernateException) { transaction.rollback(); logger.error(hibernateException);
            
            hibernateException.printStackTrace();
        }
        
        finally {
			HibernateUtil.closeSession();
		}
        return dueFees;
        }

        public String feesDetailsSum(String queryMain) {
                 
                String results = "";
                try {
                    //this.session = HibernateUtil.getSessionFactory().openCurrentSession();

                    transaction = session.beginTransaction();
                                Query query =  session.createQuery(queryMain);
                                results =  (String) query.uniqueResult();
                                
                  
                    transaction.commit();
                } catch (Exception hibernateException) { transaction.rollback(); logger.error(hibernateException);
                    
                    hibernateException.printStackTrace();
                }finally {
        			HibernateUtil.closeSession();
        		}
                return results;
        }

        public String feesTotal(long id, String currentYear) {
                 
                String results = "";
                try {
                    //this.session = HibernateUtil.getSessionFactory().openCurrentSession();

                    transaction = session.beginTransaction();
                   
                                
                                Query queryTotalFees =  session.createQuery("select totalfees From Academicfeesstructure as afs where afs.sid=" + id +"and afs.academicyear='"+currentYear+"'");
                                results =  (String) queryTotalFees.uniqueResult();
                                
                  
                    transaction.commit();
                } catch (Exception hibernateException) { transaction.rollback(); logger.error(hibernateException);
                    
                    hibernateException.printStackTrace();
                }finally {
        			HibernateUtil.closeSession();
        		}
                return results;
        }

        public List<Object[]> readListOfStudents(int branchId) {
                List<Object[]> results = new ArrayList<Object[]>();

                try {
                        // this.session =
                        // HibernateUtil.getSessionFactory().openCurrentSession();
                        transaction = session.beginTransaction();

						/*
						 * results = (List<Parents>) session.
						 * createQuery("FROM Parents p where p.Student.sid in (select f.sid from Studentfeesstructure f where f.branchid = "
						 * +branchId+")") .list();
						 */
                        Query q = session.createQuery("select s.sid, s.name, s.classstudying, s.studentexternalid, s.admissionnumber, s.admissiondate, p.fathersname from Student s JOIN Parents p ON s.sid=p.Student.sid where s.branchid="+branchId+" and s.sid in (select f.sid from Studentfeesstructure f where f.branchid = "+branchId+")").setCacheable(true).setCacheRegion("commonregion");
                        results= (List<Object[]>)q.list();
                        transaction.commit();

                } catch (Exception hibernateException) { transaction.rollback(); logger.error(hibernateException);
                        
                        hibernateException.printStackTrace();

                } finally {
            			HibernateUtil.closeSession();
                        return results;
                }
        }
        
        
        public List<Student> readListOfAllBranchStudents() {
            List<Student> results = new ArrayList<Student>();

            try {
                    transaction = session.beginTransaction();

                    results = (List<Student>) session.createQuery("FROM Student s where s.archive = 0 and s.sid in (select f.sid from Studentfeesstructure f) ")
                                    .list();
                    transaction.commit();

            } catch (Exception hibernateException) { transaction.rollback(); logger.error(hibernateException);
                    
                    hibernateException.printStackTrace();

            } finally {
        			HibernateUtil.closeSession();
                    return results;
            }
    }

		public boolean cancelFeesReceipt(int receiptId, List<Feescollection> feesCollection, String updateReceiptDrAccount, String updateReceiptCrAccount, String cancelReceiptVoucher, String updateJournalDrAccount, String updateJournalCrAccount, String cancelJournalVoucher) {
			
			boolean result = false;

            try {
                    transaction = session.beginTransaction();
                    
	                    Query query = session.createQuery("update Receiptinfo set cancelreceipt=1 where receiptnumber="+receiptId);
	                    query.executeUpdate();
                    
                    for (Feescollection feescoll : feesCollection) {
                    	Query queryStudentFS = session.createQuery("update Studentfeesstructure set feespaid=feespaid-"+feescoll.getAmountpaid()+" where sfsid="+feescoll.getSfsid());
                    	queryStudentFS.executeUpdate();
                    	Long feesPaid = (Long) session.createQuery("select feespaid from Studentfeesstructure where sfsid = :sfsid")
                    		    .setParameter("sfsid", feescoll.getSfsid())
                    		    .uniqueResult();

                    		if (feesPaid != null && feesPaid == 0) {
                    		    session.createQuery("delete from Feescollection where sfsid = :sfsid")
                    		           .setParameter("sfsid", feescoll.getSfsid())
                    		           .executeUpdate();
                    		}
					}
                    
                    // Receipt voucher reversal (independent of the journal voucher)
                    if(updateReceiptDrAccount!=null && updateReceiptCrAccount!=null && cancelReceiptVoucher != null) {
	                    Query updateReceiptDr = session.createQuery(updateReceiptDrAccount);
	        			updateReceiptDr.executeUpdate();
	        			Query updateReceiptCr = session.createQuery(updateReceiptCrAccount);
	        			updateReceiptCr.executeUpdate();
	        			Query cancelReceiptVoucherQuery = session.createQuery(cancelReceiptVoucher);
	        			cancelReceiptVoucherQuery.executeUpdate();
                    }

                    // Journal voucher reversal - only when a journal voucher exists (not empty / zero)
                    if(updateJournalDrAccount!=null && updateJournalCrAccount!=null && cancelJournalVoucher!=null) {
	        			Query updateJournalDr = session.createQuery(updateJournalDrAccount);
	        			updateJournalDr.executeUpdate();
	        			Query updateJournalCr = session.createQuery(updateJournalCrAccount);
	        			updateJournalCr.executeUpdate();
	        			Query cancelJournalVoucherQuery = session.createQuery(cancelJournalVoucher);
	        			cancelJournalVoucherQuery.executeUpdate();
                    }
                    
                    transaction.commit();
                    result = true;
            } catch (Exception hibernateException) { transaction.rollback(); logger.error(hibernateException);
                    
                    hibernateException.printStackTrace();

            }finally {
    			HibernateUtil.closeSession();
    		}
            return result;
			
		}

		public boolean undoFeesReceipt(int receiptId, List<Feescollection> feesCollection) {
			
			boolean result = false;

            try {
                    transaction = session.beginTransaction();
                    
	                    Query query = session.createQuery("update Receiptinfo set cancelreceipt=0 where receiptnumber="+receiptId);
	                    query.executeUpdate();
                    
                    for (Feescollection feescoll : feesCollection) {
                    	Query queryStudentFS = session.createQuery("update Studentfeesstructure set feespaid=feespaid+"+feescoll.getAmountpaid()+" where sfsid="+feescoll.getSfsid());
                    	queryStudentFS.executeUpdate();
					}
                    
                    transaction.commit();
                    result = true;
            } catch (Exception hibernateException) { transaction.rollback(); logger.error(hibernateException);
                    
                    hibernateException.printStackTrace();

            }finally {
    			HibernateUtil.closeSession();
    		}
            return result;
			
		}

		public Otherreceiptinfo readOtherFeesDetails(long feesDetailsid) {
			Otherreceiptinfo feesdetails = new Otherreceiptinfo();
           try {
               //this.session = HibernateUtil.getSessionFactory().openCurrentSession();

               transaction = session.beginTransaction();
               Query query = session.createQuery("From Otherreceiptinfo as feesdetails where feesdetails.receiptnumber=" + feesDetailsid);
               feesdetails = (Otherreceiptinfo) query.uniqueResult();
               transaction.commit();
           } catch (Exception hibernateException) { transaction.rollback(); logger.error(hibernateException);
               
               hibernateException.printStackTrace();
           }finally {
   			HibernateUtil.closeSession();
   		}
           return feesdetails;
   }
		

		public boolean cancelOtherFeesReceipt(int receiptId, List<Otherfeescollection> feesCollection, String updateReceiptDrAccount, String updateReceiptCrAccount, String cancelReceiptVoucher, String updateJournalDrAccount, String updateJournalCrAccount, String cancelJournalVoucher) {
			
			boolean result = false;

            try {
                    transaction = session.beginTransaction();
                    
	                    Query query = session.createQuery("update Otherreceiptinfo set cancelreceipt=1 where receiptnumber="+receiptId);
	                    query.executeUpdate();
                    
                    for (Otherfeescollection feescoll : feesCollection) {
                    	Query queryStudentFS = session.createQuery("update Studentotherfeesstructure set feespaid=feespaid-"+feescoll.getAmountpaid()+" where sfsid="+feescoll.getSfsid());
                    	queryStudentFS.executeUpdate();
					}
                    
                    if(updateReceiptDrAccount!=null && updateReceiptCrAccount!=null && cancelReceiptVoucher != null && updateJournalDrAccount!=null && updateJournalCrAccount!=null && cancelJournalVoucher!=null) {
	                    Query updateReceiptDr = session.createQuery(updateReceiptDrAccount);
	        			updateReceiptDr.executeUpdate();
	        			Query updateReceiptCr = session.createQuery(updateReceiptCrAccount);
	        			updateReceiptCr.executeUpdate();
	        			Query cancelReceiptVoucherQuery = session.createQuery(cancelReceiptVoucher);
	        			cancelReceiptVoucherQuery.executeUpdate();
	        			
	        			Query updateJournalDr = session.createQuery(updateJournalDrAccount);
	        			updateJournalDr.executeUpdate();
	        			Query updateJournalCr = session.createQuery(updateJournalCrAccount);
	        			updateJournalCr.executeUpdate();
	        			Query cancelJournalVoucherQuery = session.createQuery(cancelJournalVoucher);
	        			cancelJournalVoucherQuery.executeUpdate();
                    }
                    
                    transaction.commit();
                    result = true;
            } catch (Exception hibernateException) { transaction.rollback(); logger.error(hibernateException);
                    
                    hibernateException.printStackTrace();

            }finally {
    			HibernateUtil.closeSession();
    		}
            return result;
			
		}

		public void stampOtherFees(Integer stdIds, String setYear, CreateStudentDto dto, String currentAcademicYear, String branchId, String userId) {

		if(currentAcademicYear!=null){
			String[] feesCategoryIds = dto.getOtherFeesCategory();
			if(feesCategoryIds!=null) {

				String[] studentIds = {stdIds.toString()};
				if(studentIds!=null){
					Academicotherfeesstructure academicfessstructure = new Academicotherfeesstructure();
					List<Academicotherfeesstructure> listOfacademicfessstructure = new ArrayList<Academicotherfeesstructure>();
					List<Studentotherfeesstructure> listOfstudentfeesstructure = new ArrayList<Studentotherfeesstructure>();

					String feesTotalAmount = dto.getOtherFeesTotalAmount();
					Long grandTotal = 0l;

					String[] feesAmount = dto.getOtherFeesAmount();
					String[] concession = dto.getOtherFeesConcession();
					String[] totalInstallments = dto.getOtherTotalInstallments();

					List<Integer> ids = new ArrayList();
					listOfacademicfessstructure.clear();
					for (String id : studentIds) {
						System.out.println("id" + id);
						academicfessstructure = new Academicotherfeesstructure();
						academicfessstructure.setSid(Integer.valueOf(id));
						academicfessstructure.setAcademicyear(setYear);
						academicfessstructure.setUserid(Integer.parseInt(userId));
						academicfessstructure.setTotalfees(feesTotalAmount);
						grandTotal = grandTotal + Long.parseLong(academicfessstructure.getTotalfees());
						academicfessstructure.setBranchid(Integer.parseInt(branchId));
						academicfessstructure.setUserid(Integer.parseInt(userId));

						listOfacademicfessstructure.add(academicfessstructure);
						// ids.add(Integer.valueOf(id));

					}

					for (String id : studentIds) {

						for(int i=0; i < feesCategoryIds.length ; i++){
							String[] feesCategoryIdsdiv = 	feesCategoryIds[i].split("--");
							
							Studentotherfeesstructure studentfeesstructure = new Studentotherfeesstructure();
							OtherFeecategory feescategory = new OtherFeecategory();
							studentfeesstructure.setSid(Integer.valueOf(id));
							feescategory.setIdfeescategory(Integer.parseInt(feesCategoryIdsdiv[0]));
							studentfeesstructure.setOtherfeescategory(feescategory);
							studentfeesstructure.setFeesamount(Long.parseLong(feesAmount[Integer.parseInt(feesCategoryIdsdiv[1])]));
							studentfeesstructure.setFeespaid((long) 0);
							studentfeesstructure.setWaiveoff((long) 0);
							studentfeesstructure.setTotalinstallment(Integer.parseInt(totalInstallments[Integer.parseInt(feesCategoryIdsdiv[1])]));
							studentfeesstructure.setAcademicyear(setYear);
							studentfeesstructure.setBranchid(Integer.parseInt(branchId));
							studentfeesstructure.setUserid(Integer.parseInt(userId));
							studentfeesstructure.setConcession(Integer.parseInt(concession[Integer.parseInt(feesCategoryIdsdiv[1])]));
							listOfstudentfeesstructure.add(studentfeesstructure);
						}



					}
					new StampFeesDAO().addotherStampFees(listOfacademicfessstructure,currentAcademicYear,listOfstudentfeesstructure);

				}
			}
		}
	}

}
