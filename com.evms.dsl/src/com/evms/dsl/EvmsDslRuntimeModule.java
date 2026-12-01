package com.evms.dsl;

import org.eclipse.xtext.conversion.IValueConverterService;

public class EvmsDslRuntimeModule extends AbstractEvmsDslRuntimeModule {

	@Override
	public Class<? extends IValueConverterService> bindIValueConverterService() {
		return EvmsDslValueConverters.class;
	}
}