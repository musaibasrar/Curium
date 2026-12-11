package org.ideoholic.curium.model.attendance.dao;

import java.sql.Timestamp;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import org.hibernate.query.Query;
import org.ideoholic.curium.util.Session;
import org.ideoholic.curium.util.Session.Transaction;

import org.ideoholic.curium.model.attendance.dto.Attendancemaster;
import org.ideoholic.curium.model.attendance.dto.Holidaysmaster;
import org.ideoholic.curium.model.attendance.dto.Staffdailyattendance;
import org.ideoholic.curium.model.attendance.dto.Studentdailyattendance;
import org.ideoholic.curium.model.attendance.dto.Weeklyoff;
import org.ideoholic.curium.model.employee.dto.Teacher;
import org.ideoholic.curium.model.student.dto.Student;
import org.ideoholic.curium.util.DateUtil;
import org.ideoholic.curium.util.HibernateUtil;

public class AttendanceDAO {
	Session session = null;
	/**
	 * * Hibernate Session Variable
	 */
	Transaction transaction = null;
	
	private static final Logger logger = LogManager.getLogger(AttendanceDAO.class);

	public AttendanceDAO() {
		session = HibernateUtil.openCurrentSession();
	}

	public List<Teacher> readListOfObjects() {
		// TODO Auto-generated method stub
		return null;
	}

	public List<Holidaysmaster> readListOfHolidays(String currentAcademicYear, int branchId) {
		List<Holidaysmaster> holidayMaster = new ArrayList<Holidaysmaster>();
		try{
			transaction = session.beginTransaction();
			holidayMaster = session.createQuery("From Holidaysmaster where academicyear='"+currentAcademicYear+"' and branchid="+branchId).list();
			transaction.commit();
		}catch (Exception e) { transaction.rollback(); logger.error(e);
			
		} finally {
			HibernateUtil.closeSession();
		}
		
		return holidayMaster;
	}

	public boolean saveHolidays(Holidaysmaster holidayMaster) {
		try {
			transaction = session.beginTransaction();
			session.save(holidayMaster);
			transaction.commit();
			return true;

		} catch (Exception hibernateException) { transaction.rollback(); logger.error(hibernateException);
			
			hibernateException.printStackTrace();
		} finally {
			HibernateUtil.closeSession();
		}
		return false;
	}

	public boolean saveWeeklyOff(Weeklyoff weeklyOff) {
		try {
			transaction = session.beginTransaction();
			session.save(weeklyOff);
			transaction.commit();
			return true;

		} catch (Exception hibernateException) { transaction.rollback(); logger.error(hibernateException);
			
			hibernateException.printStackTrace();
		}finally {
			HibernateUtil.closeSession();
		}
		return false;
	}

	public boolean deleteMultiple(List<Integer> holidayIds) {
		try{
			transaction = session.beginTransaction();
			Query query = session.createQuery("delete from Holidaysmaster as holidaysmaster where holidaysmaster.shid IN (:holidayIds)");
			query.setParameterList("holidayIds", holidayIds);
			query.executeUpdate();
			transaction.commit();
			return true;
		}catch (Exception e) { transaction.rollback(); logger.error(e);
			
			e.printStackTrace();
		}finally {
			HibernateUtil.closeSession();
		}
		
		return false;
	}

	public boolean deleteWeekOffs(List<Integer> weekOffIds) {
		try{
			transaction = session.beginTransaction();
			Query query = session.createQuery("delete from Weeklyoff as weeklyoff where weeklyoff.wid IN (:weekOffIds)");
			query.setParameterList("weekOffIds", weekOffIds);
			query.executeUpdate();
			transaction.commit();
			return true;
		}catch (Exception e) { transaction.rollback(); logger.error(e);
			
			e.printStackTrace();
		}finally {
			HibernateUtil.closeSession();
		}
		
		return false;
	}

	@SuppressWarnings("unchecked")
	public List<Weeklyoff> readListOfWeekOff(String academicYear, int branchId) {
			List<Weeklyoff> weeklyOff = new ArrayList<Weeklyoff>();
			try{
				transaction = session.beginTransaction();
				weeklyOff = session.createQuery("from Weeklyoff where academicyear='"+academicYear+"' and branchid="+branchId).list();
				transaction.commit();
			}catch (Exception e) { transaction.rollback(); logger.error(e);
				e.printStackTrace();
			}finally {
				HibernateUtil.closeSession();
			}
			
		return weeklyOff;
	}

	public List<Weeklyoff> readListOfWeeklyOff(List<Integer> weeklyOffList,
			String academicYear, int branchid) {
		List<Weeklyoff> weeklyOff = new ArrayList<Weeklyoff>();
		try{
			transaction = session.beginTransaction();
			Query query = session.createQuery("from Weeklyoff where academicyear='"+academicYear+"' and wid IN (:ids) and branchid="+branchid);
			query.setParameterList("ids", weeklyOffList);
			weeklyOff = query.list();
			transaction.commit();
		}catch (Exception e) { transaction.rollback(); logger.error(e);
			e.printStackTrace();
		} finally {
			HibernateUtil.closeSession();
		}
		
	return weeklyOff;

	}
	
	public List<Weeklyoff> readListOfWeeklyOff(List<Integer> weeklyOffList,
			String academicYear) {
		List<Weeklyoff> weeklyOff = new ArrayList<Weeklyoff>();
		try{
			transaction = session.beginTransaction();
			Query query = session.createQuery("from Weeklyoff where academicyear='"+academicYear+"' and wid IN (:ids) ");
			query.setParameterList("ids", weeklyOffList);
			weeklyOff = query.list();
			transaction.commit();
		}catch (Exception e) { transaction.rollback(); logger.error(e);
			e.printStackTrace();
		} finally {
			HibernateUtil.closeSession();
		}
		
	return weeklyOff;

	}

	public List<Holidaysmaster> readListOfholidays(
			List<Integer> holidaysIntList, String currentAcademicYear, int branchId) {
		List<Holidaysmaster> holidayMaster = new ArrayList<Holidaysmaster>();
		try{
			transaction = session.beginTransaction();
			Query query = session.createQuery("From Holidaysmaster where academicyear='"+currentAcademicYear+"' and shid IN (:ids) and branchid="+branchId);
			query.setParameterList("ids", holidaysIntList);
			holidayMaster = query.list();
			transaction.commit();
		}catch (Exception e) { transaction.rollback(); logger.error(e);
			
		}finally {
			HibernateUtil.closeSession();
		}
		
		return holidayMaster;
	}
	
	public List<Holidaysmaster> readListOfholidays(
			List<Integer> holidaysIntList, String currentAcademicYear) {
		List<Holidaysmaster> holidayMaster = new ArrayList<Holidaysmaster>();
		try{
			transaction = session.beginTransaction();
			Query query = session.createQuery("From Holidaysmaster where academicyear='"+currentAcademicYear+"' and shid IN (:ids) ");
			query.setParameterList("ids", holidaysIntList);
			holidayMaster = query.list();
			transaction.commit();
		}catch (Exception e) { transaction.rollback(); logger.error(e);
			
		} finally {
			HibernateUtil.closeSession();
		}
		
		return holidayMaster;
	}

	public List<Holidaysmaster> readListOfHolidaysForMonth(Date startDate, Date endDate, String currentAcademicYear, int branchId) {
		List<Holidaysmaster> holidayMaster = new ArrayList<Holidaysmaster>();
		try{
			transaction = session.beginTransaction();
			Query query = session.createQuery("From Holidaysmaster where academicyear='"+currentAcademicYear+"' and branchid="+branchId+" and todate >= :startDate and fromdate <= :endDate");
			query.setParameter("startDate", startDate);
			query.setParameter("endDate", endDate);
			holidayMaster = query.list();
			transaction.commit();
		}catch (Exception e) { transaction.rollback(); logger.error(e);
			
		} finally {
			HibernateUtil.closeSession();
		}
		
		return holidayMaster;
	}

	public boolean addAttendanceMaster(Attendancemaster attendanceMaster) {

		try {
			transaction = session.beginTransaction();
			session.save(attendanceMaster);
			transaction.commit();
			return true;
		} catch (Exception e) { transaction.rollback(); logger.error(e);
				e.printStackTrace();
		}finally {
			HibernateUtil.closeSession();
		}
		return false;
	}

	public boolean addAttendanceMaster(List<Attendancemaster> attendanceMasterList) {
		try {
			transaction = session.beginTransaction();
			for (Attendancemaster attendancemaster : attendanceMasterList) {
				session.saveOrUpdate(attendancemaster);
			}
			transaction.commit();
			return true;
		}catch (Exception e) { transaction.rollback(); logger.error(e);
				e.printStackTrace();
		}finally {
			HibernateUtil.closeSession();
		}
		return false;
	}

	public List<Attendancemaster> getAttendanceMasterDetails(String attendeeId, int branchId) {
		List<Attendancemaster> studentAttendanceMaster = new ArrayList<Attendancemaster>();
		try{
			transaction = session.beginTransaction();
			studentAttendanceMaster = session.createQuery("From Attendancemaster where attendeeid = "+attendeeId+" and branchid="+branchId).list();
			transaction.commit();
		}catch (Exception e) { transaction.rollback(); logger.error(e);
			e.printStackTrace();
		}finally {
			HibernateUtil.closeSession();
		}
		return studentAttendanceMaster;
	}

	public List<Attendancemaster> getAttendanceMasterDetails(List<String> attendeeIds, int branchId) {
		List<Attendancemaster> studentAttendanceMaster = new ArrayList<Attendancemaster>();
		if(attendeeIds == null || attendeeIds.isEmpty()) {
			return studentAttendanceMaster;
		}
		try{
			transaction = session.beginTransaction();
			Query query = session.createQuery("From Attendancemaster where attendeeid IN (:ids) and branchid="+branchId);
			query.setParameterList("ids", attendeeIds);
			studentAttendanceMaster = query.list();
			transaction.commit();
		}catch (Exception e) { transaction.rollback(); logger.error(e);
			e.printStackTrace();
		}finally {
			HibernateUtil.closeSession();
		}
		return studentAttendanceMaster;
	}
	
	public List<Attendancemaster> getAttendanceMasterDetails(String attendeeId) {
		List<Attendancemaster> studentAttendanceMaster = new ArrayList<Attendancemaster>();
		try{
			transaction = session.beginTransaction();
			studentAttendanceMaster = session.createQuery("From Attendancemaster where attendeeid = "+attendeeId+"").list();
			transaction.commit();
		}catch (Exception e) { transaction.rollback(); logger.error(e);
			e.printStackTrace();
		}finally {
			HibernateUtil.closeSession();
		}
		return studentAttendanceMaster;
	}

	public boolean saveStudentAttendance(List<Studentdailyattendance> listStudentAttendance) {
		
		try{
			transaction = session.beginTransaction();
			
			for (Studentdailyattendance studentdailyattendance : listStudentAttendance) {
				Studentdailyattendance studentDailyAttendanceDetails = new Studentdailyattendance();
				Query query = session.createQuery("from Studentdailyattendance  where" +
						" attendeeid='"+studentdailyattendance.getAttendeeid()+"' and " +
								"date= CURDATE() and academicyear = '"+studentdailyattendance.getAcademicyear()+"'");
				studentDailyAttendanceDetails = (Studentdailyattendance) query.uniqueResult();
				if(studentDailyAttendanceDetails == null){
					session.save(studentdailyattendance);
				}else{
					Query queryTwo = session.createSQLQuery("update Studentdailyattendance set attendancestatus = " +
							"'"+studentdailyattendance.getAttendancestatus()+"' where attendanceid = " +
									"'"+studentDailyAttendanceDetails.getAttendanceid()+"'");
					queryTwo.executeUpdate();
				}
			}
			
			transaction.commit();
			return true;
		}catch (Exception e) { transaction.rollback(); logger.error(e);
			logger.info(e);
			System.out.println(""+e);
		}finally {
			HibernateUtil.closeSession();
		}
		return false;
	}

	public List<Studentdailyattendance> readListOfStudentAttendance(String currentAcademicYear, String date, String studentExternalId, int branchId) {
		
		List<Studentdailyattendance> studentDailyAttendance = new ArrayList<Studentdailyattendance>();
		
		try{
			transaction = session.beginTransaction();
			studentDailyAttendance = session.createQuery("from Studentdailyattendance  where date = '"+date+"' and academicyear = '"+currentAcademicYear+"' and attendeeid = '"+studentExternalId+"' and branchid="+branchId).list();
			transaction.commit();
		}catch (Exception e) { transaction.rollback(); logger.error(e);
			logger.info(e);
			System.out.println("column "+e);
		}finally {
			HibernateUtil.closeSession();
		}
		return studentDailyAttendance;
	}

	public List<Studentdailyattendance> getStudentDailyAttendance(String studentExternalId, String startDate, String endDate, String academicYear, int branchId) {

	    List<Studentdailyattendance> studentDailyAttendance = new ArrayList<>();

	    try {
	        transaction = session.beginTransaction();

	        SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");

	        String hql = "FROM Studentdailyattendance " +
	                     "WHERE attendeeid = :studentId " +
	                     "AND academicyear = :academicYear " +
	                     "AND date BETWEEN :startDate AND :endDate";

	        Query query = session.createQuery(hql);
	        query.setParameter("studentId", studentExternalId);
	        query.setParameter("academicYear", academicYear);
	        query.setParameter("startDate", formatter.parse(startDate));
	        query.setParameter("endDate", formatter.parse(endDate));

	        studentDailyAttendance = query.list();
	        transaction.commit();

	    } catch (Exception e) {
	        if(transaction != null) transaction.rollback();
	        logger.error(e);
	        e.printStackTrace();
	    } finally {
	        HibernateUtil.closeSession();
	    }
	    return studentDailyAttendance;
	}

	public boolean updateStudentAttendanceDetails(List<Integer> attendanceIdsList, List<String> studentAttendanceStatusList, String academicYear) {
		try{
			transaction = session.beginTransaction();
			int i =0;
			for (Integer attIn : attendanceIdsList) {
				Query query = session.createQuery("update Studentdailyattendance set attendancestatus = '"+studentAttendanceStatusList.get(i)+"' where attendanceid = '"+attIn+"'");
				query.executeUpdate();
				
				i++;
			}
			transaction.commit();
			return true;
		}catch (Exception e) { transaction.rollback(); logger.error(e);
			System.out.println("error "+e);
		}finally {
			HibernateUtil.closeSession();
		}
		return false;
	}

	public List<Studentdailyattendance> getStudentDailyAttendanceGraph(
			String studentExternalIdGraph, String timestampFrom,
			String timestampto, String currentAcademicYear, int branchId) {
		List<Studentdailyattendance> studentDailyAttendance = new ArrayList<Studentdailyattendance>();
		try {
			transaction = session.beginTransaction();
			studentDailyAttendance = session.createQuery("from Studentdailyattendance  where date between '"+timestampFrom+"' and '"+timestampto+"' and academicyear = '"+currentAcademicYear+"' and attendeeid = '"+studentExternalIdGraph+"' and branchid="+branchId).list();
			transaction.commit();
		} catch (Exception e) { transaction.rollback(); logger.error(e);
			// TODO: handle exception
		}finally {
			HibernateUtil.closeSession();
		}
		return studentDailyAttendance;
	}

	public String checkAndMarkStudentAttendance(List<Studentdailyattendance> studentDailyAttendanceList, Date dateofAttendance) {
		
		String result = null;
		String attDate=  DateUtil.dateParseryyyymmdd(dateofAttendance);
		
		try {
			transaction = session.beginTransaction();
		
			for (Studentdailyattendance studentDailyAttendance : studentDailyAttendanceList) {
				Studentdailyattendance studentDailyAttendanceDetails = new Studentdailyattendance();
				Query query = session.createQuery("from Studentdailyattendance  where attendeeid='"+studentDailyAttendance.getAttendeeid()+"' and date= '"+attDate+"' and academicyear = '"+studentDailyAttendance.getAcademicyear()+"'");
				studentDailyAttendanceDetails = (Studentdailyattendance) query.uniqueResult();
				if(studentDailyAttendanceDetails == null){
					session.save(studentDailyAttendance);
				}else{
					return "error-Can't Mark the attendance twice!!!";
				}
			}
			
			transaction.commit();
			return "success-Attedance has been marked successfully.";
		} catch (Exception e) { if (transaction != null) transaction.rollback(); logger.error(e);
			System.out.println(""+e);
		}finally {
			HibernateUtil.closeSession();
		}
		return result;
	}

	public String checkAndMarkStudentMonthlyAttendance(List<Studentdailyattendance> studentDailyAttendanceList, Date dateofAttendance) {

		String result = null;

		try {
			transaction = session.beginTransaction();

			for (Studentdailyattendance studentDailyAttendance : studentDailyAttendanceList) {
				Date attendanceDate = studentDailyAttendance.getDate() != null ? studentDailyAttendance.getDate() : dateofAttendance;
				Query query = session.createQuery("from Studentdailyattendance where attendeeid = :attendeeid and date = :attDate and academicyear = :academicYear and branchid = :branchId");
				query.setParameter("attendeeid", studentDailyAttendance.getAttendeeid());
				query.setParameter("attDate", attendanceDate);
				query.setParameter("academicYear", studentDailyAttendance.getAcademicyear());
				query.setParameter("branchId", studentDailyAttendance.getBranchid());
				Studentdailyattendance existingAttendance = (Studentdailyattendance) query.uniqueResult();

				if(existingAttendance == null) {
					session.save(studentDailyAttendance);
				} else {
					existingAttendance.setAttendancestatus(studentDailyAttendance.getAttendancestatus());
					existingAttendance.setIntime(studentDailyAttendance.getIntime());
					existingAttendance.setOuttime(studentDailyAttendance.getOuttime());
				}
			}

			transaction.commit();
			return "success-Attedance has been marked successfully.";
		} catch (Exception e) { if (transaction != null) transaction.rollback(); logger.error(e);
			System.out.println(""+e);
		} finally {
			HibernateUtil.closeSession();
		}
		return result;
	}

	public void markDailyAttendanceJob(List<Studentdailyattendance> studentDailyAttendance) {

		
		try{
			transaction = session.beginTransaction();
			
			for (Studentdailyattendance student : studentDailyAttendance) {
				Studentdailyattendance studentSingle = new Studentdailyattendance();
				Query query = session.createQuery("from Studentdailyattendance where attendeeid = '"+student.getAttendeeid()+"' and academicyear='"+student.getAcademicyear()+"' and date=CURDATE()");
				studentSingle = (Studentdailyattendance) query.uniqueResult();
			
				if(studentSingle == null){
					session.save(student);
				}
			}
			transaction.commit();
		}catch (Exception e) { transaction.rollback(); logger.error(e);
			System.out.println(""+e);
		}finally {
			HibernateUtil.closeSession();
		}
	}

	public Map<String, List<Studentdailyattendance>> readListOfStudentAttendanceExport(
			String currentAcademicYear, String timestampFrom, String timestampto,
			List<Student> searchStudentList, int branchId) {
		
		Map<String, List<Studentdailyattendance>> mapStudentAttendance = new HashMap<String, List<Studentdailyattendance>>();
		
		try{
			transaction = session.beginTransaction();
			
			for (Student student : searchStudentList) {
				List<Studentdailyattendance> studentAttendance = new ArrayList<Studentdailyattendance>();
				studentAttendance = session.createQuery("from Studentdailyattendance  where date between '"+timestampFrom+"' and '"+timestampto+"' and academicyear = '"+currentAcademicYear+"' and attendeeid = '"+student.getStudentexternalid()+"' and branchid="+branchId).list();
				mapStudentAttendance.put(student.getName(), studentAttendance);
			}
			transaction.commit();
		}catch (Exception e) { transaction.rollback(); logger.error(e);
			System.out.println(""+e);
		}finally {
			HibernateUtil.closeSession();
		}
		return mapStudentAttendance;
	}

	public boolean saveStaffAttendance(List<Staffdailyattendance> listStaffAttendance) {
		
		try{
			transaction = session.beginTransaction();
			
			for (Staffdailyattendance staffdailyattendance : listStaffAttendance) {
				Staffdailyattendance staffDaily = new Staffdailyattendance();
				
				Query query = session.createQuery("from Staffdailyattendance  where attendeeid='"+staffdailyattendance.getAttendeeid()+"' and date= CURDATE() and academicyear = '"+staffdailyattendance.getAcademicyear()+"'");
				staffDaily = (Staffdailyattendance) query.uniqueResult();
				
				if(staffDaily == null){
					session.save(staffdailyattendance);
				}else{
					Query queryTwo = session.createSQLQuery("update Staffdailyattendance set attendancestatus = '"+staffdailyattendance.getAttendancestatus()+"' where attendanceid = '"+staffDaily.getAttendanceid()+"'");
					queryTwo.executeUpdate();
				}
			}
			
			transaction.commit();
			return true;
		}catch (Exception e) { transaction.rollback(); logger.error(e);
			logger.info(e);
			System.out.println(""+e);
		}finally {
			HibernateUtil.closeSession();
		}
		return false;
	}

	public List<Staffdailyattendance> readListOfStaffAttendance(String currentAcademicYear,
			Timestamp timestamp, String teacherexternalid, int branchId) {
		
List<Staffdailyattendance> staffDailyAttendance = new ArrayList<Staffdailyattendance>();
		
		try{
			transaction = session.beginTransaction();
			staffDailyAttendance = session.createQuery("from Staffdailyattendance  where date = '"+timestamp+"' and academicyear = '"+currentAcademicYear+"' and attendeeid = '"+teacherexternalid+"' and branchid="+branchId).list();
			transaction.commit();
		}catch (Exception e) { transaction.rollback(); logger.error(e);
			logger.info(e);
			System.out.println("column "+e);
		}finally {
			HibernateUtil.closeSession();
		}
		return staffDailyAttendance;
	}

	public boolean updateStaffAttendanceDetails(List<Integer> attendanceIdsList,
			List<String> staffAttendanceStatusList) {
		try{
			transaction = session.beginTransaction();
			int i =0;
			for (Integer attIn : attendanceIdsList) {
				Query query = session.createSQLQuery("update Staffdailyattendance set attendancestatus = '"+staffAttendanceStatusList.get(i)+"' where attendanceid = '"+attIn+"'");
				query.executeUpdate();
				i++;
			}
			transaction.commit();
			return true;
		}catch (Exception e) { transaction.rollback(); logger.error(e);
			System.out.println("error "+e);
		}finally {
			HibernateUtil.closeSession();
		}
		return false;
	}

	public List<Staffdailyattendance> getStaffDailyAttendance(
			String staffExternalId, Timestamp fromTimestamp,
			Timestamp toTimestamp, String currentAcademicYear, int branchId) {
		List<Staffdailyattendance> staffDailyAttendance = new ArrayList<Staffdailyattendance>();
		try {
			transaction = session.beginTransaction();
			staffDailyAttendance = session.createQuery("from Staffdailyattendance  where date between '"+fromTimestamp+"' and '"+toTimestamp+"' and academicyear = '"+currentAcademicYear+"' and attendeeid = '"+staffExternalId+"' and branchid="+branchId).list();
			transaction.commit();
		} catch (Exception e) { transaction.rollback(); logger.error(e);
			// TODO: handle exception
		}finally {
			HibernateUtil.closeSession();
		}
		return staffDailyAttendance;
	}

	public boolean checkStaffAttendance(List<Staffdailyattendance> staffDailyAttendanceList) {

		boolean result = false;
		try {
			transaction = session.beginTransaction();
			
			for (Staffdailyattendance staffDailyAttendance : staffDailyAttendanceList) {
				Staffdailyattendance staffDailyAttendanceDetails = new Staffdailyattendance();
				Query query = session.createQuery("from Staffdailyattendance  where attendeeid='"+staffDailyAttendance.getAttendeeid()+"' and date= CURDATE() and academicyear = '"+staffDailyAttendance.getAcademicyear()+"'");
				staffDailyAttendanceDetails = (Staffdailyattendance) query.uniqueResult();
				if(staffDailyAttendanceDetails == null){
					session.save(staffDailyAttendance);
					session.flush();
			        session.clear();
				}else{
					Query queryTwo = session.createSQLQuery("update att_staffdailyattendance set attendancestatus = '"+staffDailyAttendance.getAttendancestatus()+"' where attendanceid = '"+staffDailyAttendanceDetails.getAttendanceid()+"'");
					queryTwo.executeUpdate();
					session.flush();
			        session.clear();
				}
			}
			
			transaction.commit();
			result = true;
		} catch (Exception e) { transaction.rollback(); logger.error(e);
			System.out.println(""+e);
		}finally {
			HibernateUtil.closeSession();
		}
		return result;
	}

	public Map<String, List<Staffdailyattendance>> readListOfStaffAttendanceExport(
			String currentAcademicYear, Timestamp timestampFrom, Timestamp timestampto,
			List<Teacher> staffList, int branchId) {

		Map<String, List<Staffdailyattendance>> mapStaffAttendance = new LinkedHashMap<String, List<Staffdailyattendance>>();
		try{
			transaction = session.beginTransaction();
			List<String> staffExternalIds = new ArrayList<String>();
			for (Teacher teacher : staffList) {
				staffExternalIds.add(teacher.getTeacherexternalid());
				mapStaffAttendance.put(teacher.getTeacherexternalid(), new ArrayList<Staffdailyattendance>());
			}
			if(!staffExternalIds.isEmpty()) {
				Query query = session.createQuery("from Staffdailyattendance where date between '"+timestampFrom+"' and '"+timestampto+"' and academicyear = '"+currentAcademicYear+"' and attendeeid IN (:ids) and branchid="+branchId+" order by attendeeid, date");
				query.setParameterList("ids", staffExternalIds);
				List<Staffdailyattendance> attendanceList = query.list();
				for (Staffdailyattendance staffdailyattendance : attendanceList) {
					List<Staffdailyattendance> staffAttendance = mapStaffAttendance.get(staffdailyattendance.getAttendeeid());
					if(staffAttendance == null) {
						staffAttendance = new ArrayList<Staffdailyattendance>();
						mapStaffAttendance.put(staffdailyattendance.getAttendeeid(), staffAttendance);
					}
					staffAttendance.add(staffdailyattendance);
				}
			}
			transaction.commit();
		}catch (Exception e) { transaction.rollback(); logger.error(e);
			System.out.println(""+e);
		}finally {
			HibernateUtil.closeSession();
		}
		return mapStaffAttendance;
		
	}

	public void markDailyAttendanceJobStaff(List<Staffdailyattendance> listStaffAttendance) {
		
		try{
			transaction = session.beginTransaction();
			
			for (Staffdailyattendance staff : listStaffAttendance) {
				Staffdailyattendance staffSingle = new Staffdailyattendance();
				Query query = session.createQuery("from Staffdailyattendance where attendeeid = '"+staff.getAttendeeid()+"' and academicyear='"+staff.getAcademicyear()+"' and date=CURDATE()");
				staffSingle = (Staffdailyattendance) query.uniqueResult();

				if(staffSingle == null){
					session.save(staff);
				}
			}
			transaction.commit();
		}catch (Exception e) { transaction.rollback(); logger.error(e);
			System.out.println(""+e);
		}finally {
			HibernateUtil.closeSession();
		}
	}
	
	public List<Studentdailyattendance> getStudentAttendance(String date) {
		List<Studentdailyattendance> studentdailyattendance = new ArrayList<Studentdailyattendance>();
		try {
			transaction = session.beginTransaction();
			studentdailyattendance = session.createQuery("from Studentdailyattendance  where date = '"+date+"'").list();
			transaction.commit();
		} catch (Exception e) { transaction.rollback(); logger.error(e);
		}finally {
			HibernateUtil.closeSession();
		}
		return studentdailyattendance;
	}
	
	public List<Studentdailyattendance> getStudentClassAttendance(String date, List<String> attendeeid) {
		List<Studentdailyattendance> studentdailyattendance = new ArrayList<Studentdailyattendance>();
		try {
			transaction = session.beginTransaction();
			Query query = session.createQuery("from Studentdailyattendance  where date = '"+date+"' and attendeeid IN (:ids)");
			query.setParameterList("ids", attendeeid);
			studentdailyattendance = query.list();
			transaction.commit();
		} catch (Exception e) { transaction.rollback(); logger.error(e);
		}finally {
			HibernateUtil.closeSession();
		}
		return studentdailyattendance;
	}
	
	public Studentdailyattendance getStudentTodaysAttendance(String userName, LocalDate currentDate) {
		Studentdailyattendance attendance = new Studentdailyattendance();
		try {
			transaction = session.beginTransaction();
			Query query = session.createQuery("from Studentdailyattendance  where attendeeid = '"+userName+"' and date = '"+currentDate+"'");
			attendance = (Studentdailyattendance) query.uniqueResult();
			transaction.commit();
		} catch (Exception e) { transaction.rollback(); logger.error(e);
		}finally {
			HibernateUtil.closeSession();
		}
		return attendance;
	}
	
	/*
	 * public List<Studentdailyattendance> getStudentTotalAttendance( String
	 * studentExternalId, String currentAcademicYear, int branchId) {
	 * List<Studentdailyattendance> studentDailyAttendance = new
	 * ArrayList<Studentdailyattendance>(); try { transaction =
	 * session.beginTransaction(); studentDailyAttendance =
	 * session.createQuery("from Studentdailyattendance  where  academicyear = '"
	 * +currentAcademicYear+"' and attendeeid = '"
	 * +studentExternalId+"' and branchid="+branchId).list(); transaction.commit();
	 * } catch (Exception e) { transaction.rollback(); logger.error(e); // TODO:
	 * handle exception }finally { HibernateUtil.closeSession(); } return
	 * studentDailyAttendance; }
	 */
	@SuppressWarnings("unchecked")
	public List<Studentdailyattendance> getStudentTotalAttendanceDateWise(String studentexternalid,
			String currentAcademicYear, int branchid, Date datePresent) {
		List<Studentdailyattendance> studentDailyAttendance = new ArrayList<Studentdailyattendance>();
		    Transaction transaction = null;
		    Session session = HibernateUtil.openCurrentSession();

		    try {
		        transaction = session.beginTransaction();

		        // Query: from start (no lower bound) till given date
		        studentDailyAttendance = session.createQuery(
		                "from Studentdailyattendance " +
		                "where date <= :datePresent " +
		                "and academicyear = :currentAcademicYear " +
		                "and attendeeid = :studentexternalid " +
		                "and branchid = :branchid")
		                .setParameter("datePresent", datePresent)
		                .setParameter("currentAcademicYear", currentAcademicYear)
		                .setParameter("studentexternalid", studentexternalid)
		                .setParameter("branchid", branchid)
		                .list();

		        transaction.commit();
		    } catch (Exception e) {
		        if (transaction != null) transaction.rollback();
		        logger.error("Error while fetching student attendance", e);
		    } finally {
		        HibernateUtil.closeSession();
		    }
		return studentDailyAttendance;
	}

}
