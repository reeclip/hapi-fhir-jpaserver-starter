package ca.uhn.fhir.jpa.starter.web.error;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

class FhirErrorMessageControllerTest {

	private final FhirErrorMessageController controller = new FhirErrorMessageController();

	@Test
	void getAllExposesEveryCatalogEntryExceptFallback() {
		List<FhirErrorMessage> all = controller.getAll();

		assertEquals(FhirError.values().length - 1, all.size());
		assertTrue(all.stream().noneMatch(m -> m.key().equals(FhirError.UNKNOWN.getKey())));
		assertTrue(all.stream().allMatch(m -> m.title() != null && !m.message().isBlank()));
	}

	@Test
	void lookupReturnsExactMatchOnStatusAndIssueType() {
		FhirErrorMessage message = controller.lookup(404, "not-found");

		assertEquals(404, message.httpStatus());
		assertEquals("not-found", message.issueType());
		assertEquals("404-not-found", message.key());
	}

	@Test
	void lookupFallsBackToStatusWhenIssueTypeUnknown() {
		FhirErrorMessage message = controller.lookup(404, "something-unmapped");

		assertEquals(404, message.httpStatus());
		assertNotNull(message.message());
	}

	@Test
	void lookupFallsBackToUnknownWhenStatusUnmapped() {
		FhirErrorMessage message = controller.lookup(418, null);

		assertEquals(FhirError.UNKNOWN.getKey(), message.key());
	}

	@Test
	void everyCatalogKeyIsUnique() {
		long distinct =
				java.util.Arrays.stream(FhirError.values()).map(FhirError::getKey).distinct().count();

		assertEquals(FhirError.values().length, distinct);
	}

	@Test
	void issueTypesAndStatusesArePopulated() {
		for (FhirError error : FhirError.values()) {
			assertFalse(error.getIssueType().isBlank());
			assertNotNull(error.getTitle());
		}
	}
}
