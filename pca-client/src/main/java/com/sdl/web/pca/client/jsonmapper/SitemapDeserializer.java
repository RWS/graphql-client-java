package com.sdl.web.pca.client.jsonmapper;

import tools.jackson.core.JsonParser;
import tools.jackson.databind.DeserializationContext;
import tools.jackson.databind.JsonNode;
import tools.jackson.databind.deser.std.StdDeserializer;

import com.sdl.web.pca.client.contentmodel.generated.PageSitemapItem;
import com.sdl.web.pca.client.contentmodel.generated.SitemapItem;
import com.sdl.web.pca.client.contentmodel.generated.TaxonomySitemapItem;

public class SitemapDeserializer extends StdDeserializer<SitemapItem> {

    public SitemapDeserializer(Class<SitemapItem> itemClass) {
        super(itemClass);
    }

    @Override
    public SitemapItem deserialize(JsonParser parser, DeserializationContext context) {
        JsonNode node = context.readTree(parser);

        String type = node.get("type").asString();
        return switch (type) {
            case "TaxonomyNode" -> context.readTreeAsValue(node, TaxonomySitemapItem.class);
            case "Page" -> context.readTreeAsValue(node, PageSitemapItem.class);
            default -> context.reportInputMismatch(SitemapItem.class, "Unable to deserialize SitemapItem " + type);
        };
    }
}
