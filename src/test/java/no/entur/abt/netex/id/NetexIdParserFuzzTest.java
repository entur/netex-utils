package no.entur.abt.netex.id;

/*-
 * #%L
 * Netex utils
 * %%
 * Copyright (C) 2019 - 2026 Entur
 * %%
 * Licensed under the EUPL, Version 1.1 or – as soon they will be
 * approved by the European Commission - subsequent versions of the
 * EUPL (the "Licence");
 * 
 * You may not use this work except in compliance with the Licence.
 * You may obtain a copy of the Licence at:
 * 
 * https://joinup.ec.europa.eu/software/page/eupl
 * 
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the Licence is distributed on an "AS IS" basis,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the Licence for the specific language governing permissions and
 * limitations under the Licence.
 * #L%
 */

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import no.entur.abt.netex.utils.IllegalNetexIDException;
import com.code_intelligence.jazzer.junit.FuzzTest;

class NetexIdParserFuzzTest {

	private final NetexIdValidatingParser parser = NetexIdValidatingParser.getInstance();

	@FuzzTest(maxDuration = "300s")
	void validatingParserIsConsistentWithValidator(String id) {
		if (parser.validate(id)) {
			String rebuilt = parser.getCodespace(id) + ":" + parser.getType(id) + ":" + parser.getValue(id);
			assertEquals(id, rebuilt);
		} else {
			assertThrows(IllegalNetexIDException.class, () -> parser.getCodespace(id));
			assertThrows(IllegalNetexIDException.class, () -> parser.getType(id));
			assertThrows(IllegalNetexIDException.class, () -> parser.getValue(id));
		}
	}
}
