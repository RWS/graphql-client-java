package com.sdl.web.pca.client.jsonmapper;

import tools.jackson.core.JsonParser;
import tools.jackson.databind.DeserializationContext;
import tools.jackson.databind.JsonNode;
import tools.jackson.databind.deser.std.StdDeserializer;

import com.sdl.web.pca.client.contentmodel.generated.Component;
import com.sdl.web.pca.client.contentmodel.generated.ContentComponent;

public class ContentComponentDeserializer extends StdDeserializer<ContentComponent> {

    public ContentComponentDeserializer(Class<ContentComponent> contentComponentClass) {
        super(contentComponentClass);
    }

    @Override
    public ContentComponent deserialize(JsonParser parser, DeserializationContext context) {
        JsonNode node = context.readTree(parser);
        return context.readTreeAsValue(node, Component.class);
    }
}
