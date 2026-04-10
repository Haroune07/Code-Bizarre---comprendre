package org.example.service;

import java.util.function.Function;

public interface FunctionalMapper<JsonModel, JsonDto> extends Function<JsonModel, JsonDto> {}
