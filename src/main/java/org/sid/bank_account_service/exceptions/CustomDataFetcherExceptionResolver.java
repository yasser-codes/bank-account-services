package org.sid.bank_account_service.exceptions;

import java.security.PublicKey;
import java.util.List;

import org.springframework.graphql.execution.DataFetcherExceptionResolverAdapter;
import org.springframework.stereotype.Component;

import graphql.ErrorClassification;
import graphql.GraphQLError;
import graphql.language.SourceLocation;
import graphql.schema.DataFetchingEnvironment;


@Component
public class CustomDataFetcherExceptionResolver extends DataFetcherExceptionResolverAdapter {
	
	@Override
	protected GraphQLError resolveToSingleError(Throwable ex, DataFetchingEnvironment env) {
		
		return new GraphQLError() {

			@Override
			public String getMessage() {
				return ex.getMessage();
			}

			@Override
			public List<SourceLocation> getLocations() {
				return null;
			}

			@Override
			public ErrorClassification getErrorType() {
				return null;
			}
		};
	}
}
