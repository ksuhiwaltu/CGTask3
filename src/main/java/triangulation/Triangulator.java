package triangulation;

import model.Model;
import model.Polygon;
import model.TriangulatedModel;

import java.util.ArrayList;
import java.util.List;

public class Triangulator {

    public TriangulatedModel triangulate(Model model) {

        ArrayList<Polygon> triangles = new ArrayList<>();

        for (Polygon polygon : model.polygons) {
            List<Integer> vertexIndices = polygon.getVertexIndices();
            List<Integer> textureVertexIndices = polygon.getTextureVertexIndices();
            List<Integer> normalIndices = polygon.getNormalIndices();

            for (int i = 1; i < vertexIndices.size() - 1; i++) {
                ArrayList<Integer> triangleVertices = new ArrayList<>(List.of(vertexIndices.get(0), vertexIndices.get(i), vertexIndices.get(i + 1)));
                ArrayList<Integer> triangleTextureVertices = new ArrayList<>(List.of(textureVertexIndices.get(0), textureVertexIndices.get(i), textureVertexIndices.get(i + 1)));
                ArrayList<Integer> triangleNormals = new ArrayList<>(List.of(normalIndices.get(0), normalIndices.get(i), normalIndices.get(i + 1)));

                Polygon triangle = new Polygon(triangleVertices, triangleTextureVertices, triangleNormals);

                triangles.add(triangle);
            }

        }
        return new TriangulatedModel(model.vertices, model.textureVertices, model.normals, triangles);
    }
}
