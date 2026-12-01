package model;

import math.Vector2f;
import math.Vector3f;

import java.util.List;

public class TriangulatedModel {
    private final List<Vector3f> vertices;
    private final List<Vector2f> textureVertices;
    private final List<Vector3f> normals;
    private final List<Polygon> polygons;

    public TriangulatedModel(List<Vector3f> vertices, List<Vector2f> textureVertices, List<Vector3f> normals, List<Polygon> polygons ) {
        this.vertices = List.copyOf(vertices);
        this.textureVertices = List.copyOf(textureVertices);
        this.normals = List.copyOf(normals);
        this.polygons = List.copyOf(polygons);
    }

    public List<Vector3f> getVertices() {
        return vertices;
    }

    public List<Vector2f> getTextureVertices() {
        return textureVertices;
    }

    public List<Vector3f> getNormals() {
        return normals;
    }

    public List<Polygon> getPolygons() {
        return polygons;
    }
}