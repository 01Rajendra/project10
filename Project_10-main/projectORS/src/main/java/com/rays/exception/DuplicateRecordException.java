package com.rays.exception;

/**
 * DuplicateRecordException thrown when a duplicate record occurred
 * @authorHritesh Sharma
 */
public class DuplicateRecordException extends RuntimeException {

	/**
	 * @param msg
	 *            error message
	 */
	public DuplicateRecordException(String msg) {
		super(msg);
	}

}