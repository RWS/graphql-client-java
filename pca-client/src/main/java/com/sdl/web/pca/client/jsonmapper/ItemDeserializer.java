package com.sdl.web.pca.client.jsonmapper;

import tools.jackson.core.JsonParser;
import tools.jackson.databind.DeserializationContext;
import tools.jackson.databind.JsonNode;
import tools.jackson.databind.deser.std.StdDeserializer;

import com.sdl.web.pca.client.contentmodel.generated.Component;
import com.sdl.web.pca.client.contentmodel.generated.ComponentPresentation;
import com.sdl.web.pca.client.contentmodel.generated.Item;
import com.sdl.web.pca.client.contentmodel.generated.Keyword;
import com.sdl.web.pca.client.contentmodel.generated.Page;
import com.sdl.web.pca.client.contentmodel.generated.Publication;
import com.sdl.web.pca.client.contentmodel.generated.StructureGroup;
import com.sdl.web.pca.client.contentmodel.generated.Template;
import com.sdl.web.pca.client.util.ItemTypes;

public class ItemDeserializer extends StdDeserializer<Item> {

    public ItemDeserializer(Class<Item> itemClass) {
        super(itemClass);
    }

    @Override
    public Item deserialize(JsonParser parser, DeserializationContext context) {
        JsonNode node = context.readTree(parser);

        ItemTypes type = ItemTypes.getById(node.get("itemType").asInt());

        return switch (type) {
            case PUBLICATION -> context.readTreeAsValue(node, Publication.class);
            case COMPONENT -> context.readTreeAsValue(node, Component.class);
            case PUBLICATION_TARGET, KEYWORD -> context.readTreeAsValue(node, Keyword.class);
            case PAGE -> context.readTreeAsValue(node, Page.class);
            case STRUCTURE_GROUP -> context.readTreeAsValue(node, StructureGroup.class);
            case COMPONENT_TEMPLATE -> context.readTreeAsValue(node, Template.class);
            case COMPONENT_PRESENTATION -> context.readTreeAsValue(node, ComponentPresentation.class);
            default -> context.reportInputMismatch(Item.class, "Unable to deserialize Item " + type);
        };
    }
}
