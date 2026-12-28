package com.fxd927.mekanismgeneticengineering.common.datagen.model;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import net.minecraft.core.Direction;
import net.minecraft.resources.Identifier;
import org.jspecify.annotations.Nullable;

public class MGEModelBuilder {

    @Nullable
    private final String parent;
    private final Map<String, String> textures = new LinkedHashMap<>();
    private final List<ElementBuilder> elements = new ArrayList<>();
    private final Map<String, MGEModelBuilder> children = new LinkedHashMap<>();
    @Nullable
    private TransformsBuilder transforms;
    @Nullable
    private Boolean ambientOcclusion;

    private MGEModelBuilder(@Nullable String parent) {
        this.parent = parent;
    }

    public static MGEModelBuilder withParent(String parent) {
        return new MGEModelBuilder(parent);
    }

    public static MGEModelBuilder nested() {
        return new MGEModelBuilder(null);
    }

    public MGEModelBuilder texture(String key, Identifier texture) {
        return texture(key, texture.toString());
    }

    public MGEModelBuilder texture(String key, String texture) {
        textures.put(key, texture);
        return this;
    }

    public MGEModelBuilder renderType(String renderType) {
        return this;
    }

    public MGEModelBuilder ao(boolean ambientOcclusion) {
        this.ambientOcclusion = ambientOcclusion;
        return this;
    }

    public ElementBuilder element() {
        ElementBuilder element = new ElementBuilder(this);
        elements.add(element);
        return element;
    }

    public TransformsBuilder transforms() {
        if (transforms == null) {
            transforms = new TransformsBuilder(this);
        }
        return transforms;
    }

    public MGEModelBuilder child(String name, MGEModelBuilder child) {
        children.put(name, child);
        return this;
    }

    public JsonObject toJson() {
        JsonObject json = new JsonObject();
        if (!children.isEmpty()) {
            json.addProperty("loader", "neoforge:composite");
        }
        if (parent != null) {
            json.addProperty("parent", parent);
        }
        if (ambientOcclusion != null) {
            json.addProperty("ambientocclusion", ambientOcclusion);
        }
        if (transforms != null) {
            json.add("display", transforms.toJson());
        }
        if (!textures.isEmpty()) {
            JsonObject textureJson = new JsonObject();
            textures.forEach(textureJson::addProperty);
            json.add("textures", textureJson);
        }
        if (!elements.isEmpty()) {
            JsonArray elementJson = new JsonArray();
            for (ElementBuilder element : elements) {
                elementJson.add(element.toJson());
            }
            json.add("elements", elementJson);
        }
        if (!children.isEmpty()) {
            JsonObject childrenJson = new JsonObject();
            children.forEach((name, child) -> childrenJson.add(name, child.toJson()));
            json.add("children", childrenJson);
        }
        return json;
    }

    private static JsonArray array(float... values) {
        JsonArray array = new JsonArray();
        for (float value : values) {
            array.add(value);
        }
        return array;
    }

    private static String name(Direction direction) {
        return direction.getSerializedName();
    }

    public static class ElementBuilder {

        private final MGEModelBuilder parent;
        private final Map<Direction, FaceBuilder> faces = new LinkedHashMap<>();
        private float[] from = {0, 0, 0};
        private float[] to = {16, 16, 16};
        private int lightEmission;

        private ElementBuilder(MGEModelBuilder parent) {
            this.parent = parent;
        }

        public ElementBuilder from(float x, float y, float z) {
            this.from = new float[]{x, y, z};
            return this;
        }

        public ElementBuilder to(float x, float y, float z) {
            this.to = new float[]{x, y, z};
            return this;
        }

        public ElementBuilder emissivity(int blockLight, int skyLight) {
            this.lightEmission = Math.max(blockLight, skyLight);
            return this;
        }

        public FaceBuilder face(Direction direction) {
            return faces.computeIfAbsent(direction, k -> new FaceBuilder(this));
        }

        public MGEModelBuilder end() {
            return parent;
        }

        private JsonObject toJson() {
            JsonObject json = new JsonObject();
            json.add("from", array(from));
            json.add("to", array(to));
            if (lightEmission > 0) {
                json.addProperty("light_emission", lightEmission);
            }
            JsonObject faceJson = new JsonObject();
            faces.forEach((direction, face) -> faceJson.add(name(direction), face.toJson()));
            json.add("faces", faceJson);
            return json;
        }
    }

    public static class FaceBuilder {

        private final ElementBuilder parent;
        private float @Nullable [] uvs;
        @Nullable
        private String texture;
        @Nullable
        private Direction cullface;

        private FaceBuilder(ElementBuilder parent) {
            this.parent = parent;
        }

        public FaceBuilder uvs(float u1, float v1, float u2, float v2) {
            this.uvs = new float[]{u1, v1, u2, v2};
            return this;
        }

        public FaceBuilder texture(String texture) {
            this.texture = texture;
            return this;
        }

        public FaceBuilder cullface(Direction cullface) {
            this.cullface = cullface;
            return this;
        }

        public ElementBuilder end() {
            return parent;
        }

        private JsonObject toJson() {
            JsonObject json = new JsonObject();
            if (uvs != null) {
                json.add("uv", array(uvs));
            }
            if (texture == null) {
                throw new IllegalStateException("A face is missing its texture");
            }
            json.addProperty("texture", texture);
            if (cullface != null) {
                json.addProperty("cullface", name(cullface));
            }
            return json;
        }
    }

    public static class TransformsBuilder {

        private final MGEModelBuilder parent;
        private final Map<String, TransformBuilder> transforms = new LinkedHashMap<>();

        private TransformsBuilder(MGEModelBuilder parent) {
            this.parent = parent;
        }

        public TransformBuilder transform(String context) {
            return transforms.computeIfAbsent(context.toLowerCase(Locale.ROOT), k -> new TransformBuilder(this));
        }

        public MGEModelBuilder end() {
            return parent;
        }

        private JsonObject toJson() {
            JsonObject json = new JsonObject();
            transforms.forEach((context, transform) -> json.add(context, transform.toJson()));
            return json;
        }
    }

    public static class TransformBuilder {

        private final TransformsBuilder parent;
        private float @Nullable [] rotation;
        private float @Nullable [] translation;
        private float @Nullable [] scale;

        private TransformBuilder(TransformsBuilder parent) {
            this.parent = parent;
        }

        public TransformBuilder rotation(float x, float y, float z) {
            this.rotation = new float[]{x, y, z};
            return this;
        }

        public TransformBuilder translation(float x, float y, float z) {
            this.translation = new float[]{x, y, z};
            return this;
        }

        public TransformBuilder scale(float x, float y, float z) {
            this.scale = new float[]{x, y, z};
            return this;
        }

        public TransformsBuilder end() {
            return parent;
        }

        private JsonObject toJson() {
            JsonObject json = new JsonObject();
            if (rotation != null) {
                json.add("rotation", array(rotation));
            }
            if (translation != null) {
                json.add("translation", array(translation));
            }
            if (scale != null) {
                json.add("scale", array(scale));
            }
            return json;
        }
    }
}
