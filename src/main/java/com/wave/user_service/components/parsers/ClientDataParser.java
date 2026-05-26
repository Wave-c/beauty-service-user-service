package com.wave.user_service.components.parsers;

import java.io.IOException;
import java.util.Base64;

import com.fasterxml.jackson.core.exc.StreamReadException;
import com.fasterxml.jackson.databind.DatabindException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.wave.user_service.dtos.domain.ParsedClientData;

public class ClientDataParser {
    public static ParsedClientData parse(String clientDataJson) throws StreamReadException, DatabindException, IOException {
        byte[] decoded = Base64.getDecoder().decode(clientDataJson);

        ObjectMapper mapper = new ObjectMapper();
        ParsedClientData data = mapper.readValue(decoded, ParsedClientData.class);

        return data;
    }
}
