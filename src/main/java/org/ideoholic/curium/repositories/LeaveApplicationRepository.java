package org.ideoholic.curium.repositories;

import java.util.Date;
import java.util.List;

import org.ideoholic.curium.model.hr.dto.Leaveapplication;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface LeaveApplicationRepository extends JpaRepository<Leaveapplication, Integer> {

	List<Leaveapplication> findByAcademicyearAndBranchid(String currentAcademicYear, Integer branchId);

	List<Leaveapplication> findByTeacherTidAndAcademicyear(Integer teacherId, String academicYear);

	@Query("from Leaveapplication l where l.branchid = :branchId"
			+ " and (:academicYear is null or l.academicyear = :academicYear)"
			+ " and (:fromDate is null or l.fromdate >= :fromDate)"
			+ " and (:toDate is null or l.todate <= :toDate)")
	List<Leaveapplication> findLeaveApprovals(@Param("academicYear") String academicYear,
			@Param("fromDate") Date fromDate, @Param("toDate") Date toDate, @Param("branchId") Integer branchId);
}


