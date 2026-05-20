package ca.uhn.fhir.jpa.starter.web.error;

/**
 * JSON-serializable view of a {@link FhirError} entry, returned by {@link FhirErrorMessageController} so that a
 * frontend application can render a human-readable message for an error returned by the FHIR API.
 */
public record FhirErrorMessage(
		String key, int httpStatus, String issueType, String title, String message, String exceptionClass) {

	public static FhirErrorMessage from(FhirError error) {
		return new FhirErrorMessage(
				error.getKey(),
				error.getHttpStatus(),
				error.getIssueType(),
				error.getTitle(),
				error.getMessage(),
				error.getExceptionClass());
	}
}
