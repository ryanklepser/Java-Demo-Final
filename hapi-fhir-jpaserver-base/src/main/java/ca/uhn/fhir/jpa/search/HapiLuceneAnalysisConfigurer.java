package ca.uhn.fhir.jpa.search;

/*-
 * #%L
 * HAPI FHIR JPA Server
 * %%
 * Copyright (C) 2014 - 2022 Smile CDR, Inc.
 * %%
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *      http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 * #L%
 */

import org.hibernate.search.backend.lucene.analysis.LuceneAnalysisConfigurationContext;
import org.hibernate.search.backend.lucene.analysis.LuceneAnalysisConfigurer;
import org.springframework.stereotype.Component;

/**
 * Factory for defining the analysers.
 */
@Component
public class HapiLuceneAnalysisConfigurer implements LuceneAnalysisConfigurer {

	public static final String STANDARD_ANALYZER = "standardAnalyzer";
	public static final String NORM_STRING_ANALYZER = "normStringAnalyzer";
	public static final String EXACT_ANALYZER = "exactAnalyzer";

	@Override
	public void configure(LuceneAnalysisConfigurationContext theLuceneCtx) {
		theLuceneCtx.analyzer("autocompleteEdgeAnalyzer").custom()
			.tokenizer("pattern").param("pattern", "(.*)").param("group", "1")
			.tokenFilter("lowercase")
			.tokenFilter("stop")
			.tokenFilter("edgeNGram")
			.param("minGramSize", "3")
			.param("maxGramSize", "50");

		theLuceneCtx.analyzer("autocompletePhoneticAnalyzer").custom()
			.tokenizer("standard")
			.tokenFilter("stop")
			.tokenFilter("phonetic").param("encoder", "DoubleMetaphone")
			.tokenFilter("snowballPorter").param("language", "English");

		theLuceneCtx.analyzer("autocompleteNGramAnalyzer").custom()
			.tokenizer("standard")
			.tokenFilter("wordDelimiter")
			.tokenFilter("lowercase")
			.tokenFilter("nGram")
			.param("minGramSize", "3")
			.param("maxGramSize", "20");

		theLuceneCtx.analyzer("autocompleteWordEdgeAnalyzer").custom()
			.tokenizer("standard")
			.tokenFilter("lowercase")
			.tokenFilter("stop")
			.tokenFilter("edgeNGram")
			.param("minGramSize", "3")
			.param("maxGramSize", "20");

		theLuceneCtx.analyzer(STANDARD_ANALYZER).custom()
			.tokenizer("standard")
			.tokenFilter("lowercase")
			.tokenFilter("asciifolding");

		theLuceneCtx.analyzer(NORM_STRING_ANALYZER).custom()
			.tokenizer("keyword")
			.tokenFilter("lowercase")
			.tokenFilter("asciifolding");

		theLuceneCtx.analyzer(EXACT_ANALYZER).custom()
			.tokenizer("keyword");

		theLuceneCtx.analyzer("conceptParentPidsAnalyzer").custom()
			.tokenizer("whitespace");

		theLuceneCtx.analyzer("termConceptPropertyAnalyzer").custom()
			.tokenizer("whitespace");
	}
}
