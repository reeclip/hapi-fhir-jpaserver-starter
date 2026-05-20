package ca.uhn.fhir.jpa.starter.web.error;

/**
 * Catalog of the errors that the FHIR server can return through its REST API.
 *
 * <p>Every entry corresponds to an HTTP status code combined with a FHIR {@code OperationOutcome.issue.code}
 * ({@code IssueType}) value, which is the precise way a frontend can identify what went wrong. Each entry also
 * carries a short human-readable title and a longer message that a frontend application can display to end users.
 *
 * <p>The {@code exceptionClass} value (when present) is the HAPI FHIR
 * {@code ca.uhn.fhir.rest.server.exceptions} exception that produces the response, included for reference only.
 */
public enum FhirError {
	// --- 304 ---
	NOT_MODIFIED(
			304,
			"informational",
			"Not modified",
			"The resource has not changed since the version you already have, so no new data was returned.",
			"NotModifiedException"),

	// --- 400 Bad Request ---
	INVALID_REQUEST(
			400,
			"invalid",
			"Invalid request",
			"The request could not be understood by the server. Please check the request and try again.",
			"InvalidRequestException"),
	INVALID_STRUCTURE(
			400,
			"structure",
			"Malformed resource",
			"The submitted resource has a structural problem. Please verify the resource format and try again.",
			"InvalidRequestException"),
	REQUIRED_ELEMENT_MISSING(
			400,
			"required",
			"Missing required information",
			"A required field is missing from the request. Please complete all required fields and try again.",
			"InvalidRequestException"),
	INVALID_VALUE(
			400,
			"value",
			"Invalid value",
			"One or more values in the request are not allowed. Please correct them and try again.",
			"InvalidRequestException"),
	VERSION_NOT_SPECIFIED(
			400,
			"processing",
			"Version not specified",
			"This update requires a resource version, but none was provided. Please reload the resource and try again.",
			"ResourceVersionNotSpecifiedException"),

	// --- 401 Unauthorized ---
	AUTHENTICATION_REQUIRED(
			401,
			"login",
			"Sign-in required",
			"You need to sign in to perform this action. Please log in and try again.",
			"AuthenticationException"),

	// --- 403 Forbidden ---
	FORBIDDEN(
			403,
			"forbidden",
			"Access denied",
			"You do not have permission to perform this action.",
			"ForbiddenOperationException"),
	SECURITY(
			403,
			"security",
			"Security restriction",
			"This action was blocked by a security restriction.",
			"ForbiddenOperationException"),

	// --- 404 Not Found ---
	RESOURCE_NOT_FOUND(
			404,
			"not-found",
			"Not found",
			"The requested resource could not be found. It may have been removed or never existed.",
			"ResourceNotFoundException"),

	// --- 405 Method Not Allowed ---
	METHOD_NOT_ALLOWED(
			405,
			"not-supported",
			"Operation not allowed",
			"This operation is not allowed on this resource.",
			"MethodNotAllowedException"),

	// --- 409 Conflict ---
	VERSION_CONFLICT(
			409,
			"conflict",
			"Edit conflict",
			"The resource was changed by someone else since you loaded it. Please reload and apply your changes again.",
			"ResourceVersionConflictException"),
	DUPLICATE(
			409,
			"duplicate",
			"Duplicate resource",
			"A resource matching this request already exists.",
			"ResourceVersionConflictException"),

	// --- 410 Gone ---
	RESOURCE_GONE(
			410,
			"deleted",
			"Resource deleted",
			"This resource has been deleted and is no longer available.",
			"ResourceGoneException"),

	// --- 412 Precondition Failed ---
	PRECONDITION_FAILED(
			412,
			"processing",
			"Precondition failed",
			"A condition required for this request was not met. Please review the request and try again.",
			"PreconditionFailedException"),
	MULTIPLE_MATCHES(
			412,
			"multiple-matches",
			"Multiple matches found",
			"The conditional request matched more than one resource, so it could not be completed unambiguously.",
			"PreconditionFailedException"),

	// --- 413 Payload Too Large ---
	PAYLOAD_TOO_LARGE(
			413,
			"too-long",
			"Request too large",
			"The request is larger than the server allows. Please reduce the amount of data and try again.",
			"PayloadTooLargeException"),

	// --- 422 Unprocessable Entity ---
	UNPROCESSABLE_ENTITY(
			422,
			"processing",
			"Validation failed",
			"The resource could not be processed because it failed validation. Please review the reported issues and try again.",
			"UnprocessableEntityException"),
	INVARIANT_VIOLATION(
			422,
			"invariant",
			"Business rule violation",
			"The resource violates a validation rule. Please correct the reported issues and try again.",
			"UnprocessableEntityException"),
	CODE_INVALID(
			422,
			"code-invalid",
			"Invalid code",
			"A coded value in the resource is not valid for its value set. Please choose a valid code and try again.",
			"UnprocessableEntityException"),

	// --- 500 Internal Server Error ---
	INTERNAL_ERROR(
			500,
			"exception",
			"Server error",
			"Something went wrong on the server. Please try again later, and contact support if the problem persists.",
			"InternalErrorException"),

	// --- 501 Not Implemented ---
	NOT_IMPLEMENTED(
			501,
			"not-supported",
			"Not supported",
			"This operation is not supported by the server.",
			"NotImplementedOperationException"),

	// --- Fallback ---
	UNKNOWN(
			0,
			"processing",
			"Unexpected error",
			"An unexpected error occurred. Please try again, and contact support if the problem persists.",
			"BaseServerResponseException");

	private final int httpStatus;
	private final String issueType;
	private final String title;
	private final String message;
	private final String exceptionClass;

	FhirError(int httpStatus, String issueType, String title, String message, String exceptionClass) {
		this.httpStatus = httpStatus;
		this.issueType = issueType;
		this.title = title;
		this.message = message;
		this.exceptionClass = exceptionClass;
	}

	/** Stable lookup key in the form {@code <httpStatus>-<issueType>}, e.g. {@code 404-not-found}. */
	public String getKey() {
		return httpStatus + "-" + issueType;
	}

	public int getHttpStatus() {
		return httpStatus;
	}

	public String getIssueType() {
		return issueType;
	}

	public String getTitle() {
		return title;
	}

	public String getMessage() {
		return message;
	}

	public String getExceptionClass() {
		return exceptionClass;
	}
}
