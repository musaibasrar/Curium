package org.ideoholic.curium.model.feescategory.dto;

import java.util.ArrayList;
import java.util.List;

import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Summary of a bulk concession import.
 */
@Data
@NoArgsConstructor
public class ConcessionImportResponseDto implements java.io.Serializable {

	private static final long serialVersionUID = 1L;

	private boolean success;
	private String message;
	private String academicYear;
	private int totalRecords;
	private int successCount;
	private int failedCount;
	private int duplicateCount;
	private int validationErrorCount;
	private int emptyRowCount;
	private List<ConcessionImportRowDto> rows = new ArrayList<ConcessionImportRowDto>();

	public boolean isHasErrors() {
		return failedCount > 0;
	}
}
