package ca.uhn.fhir.jpa.starter.web.error;

import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

/**
 * Exposes the catalog of human-readable FHIR error messages so a frontend application can preload it and look up a
 * friendly message for any error the FHIR API returns.
 *
 * <p>Errors are keyed on the HTTP status code combined with the FHIR {@code OperationOutcome.issue.code}
 * ({@code IssueType}), which is the precise pair a frontend can read from an error response.
 *
 * <ul>
 *   <li>{@code GET /error-messages} &mdash; the full catalog.
 *   <li>{@code GET /error-messages/lookup?httpStatus=404&issueType=not-found} &mdash; resolve a single message,
 *       falling back to the closest match (same status, then a generic message) so the frontend always gets a
 *       displayable result.
 * </ul>
 */
@CrossOrigin
@RestController
@RequestMapping(value = "error-messages", produces = MediaType.APPLICATION_JSON_VALUE)
public class FhirErrorMessageController {

	@GetMapping
	public List<FhirErrorMessage> getAll() {
		return Arrays.stream(FhirError.values())
				.filter(error -> error != FhirError.UNKNOWN)
				.map(FhirErrorMessage::from)
				.toList();
	}

	@GetMapping("lookup")
	public FhirErrorMessage lookup(
			@RequestParam(name = "httpStatus") int httpStatus,
			@RequestParam(name = "issueType", required = false) String issueType) {
		return FhirErrorMessage.from(resolve(httpStatus, issueType));
	}

	private FhirError resolve(int httpStatus, String issueType) {
		List<FhirError> sameStatus = Arrays.stream(FhirError.values())
				.filter(error -> error.getHttpStatus() == httpStatus)
				.toList();

		if (issueType != null && !issueType.isBlank()) {
			Optional<FhirError> exact = sameStatus.stream()
					.filter(error -> error.getIssueType().equalsIgnoreCase(issueType))
					.findFirst();
			if (exact.isPresent()) {
				return exact.get();
			}
		}

		return sameStatus.stream().findFirst().orElse(FhirError.UNKNOWN);
	}
}
