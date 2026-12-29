package org.ideoholic.curium.model.feescategory.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * One row of the bulk concession import Excel along with its processing result.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ConcessionImportRowDto implements java.io.Serializable {

	private static final long serialVersionUID = 1L;

	public static final String STATUS_SUCCESS = "Success";
	public static final String STATUS_VALIDATION_ERROR = "Validation Error";
	public static final String STATUS_DUPLICATE = "Duplicate";
	public static final String STATUS_FAILED = "Failed";

	private int rowNumber;
	private String sid;
	private String studentName;
	private String feeCategory;
	private String feeParticular;
	private String concessionType;
	private String concessionValue;
	private String remarks;
	private String concessionAmount;
	private String status;
	private String message;
}
