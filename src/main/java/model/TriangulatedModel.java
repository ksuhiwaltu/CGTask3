package model;

import math.Vector2f;
import math.Vector3f;

import java.util.ArrayList;
import java.util.List;

public class TriangulatedModel extends Model {

    public TriangulatedModel(List<Vector3f> vertices, List<Vector2f> textureVertices, List<Vector3f> normals, List<Polygon> polygons ) {
        this.vertices = new ArrayList<>(vertices);
        this.textureVertices = new ArrayList<>(textureVertices);
        this.normals = new ArrayList<>(normals);
        this.polygons = new ArrayList<>(polygons);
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