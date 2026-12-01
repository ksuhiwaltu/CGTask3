import model.Model;
import model.Polygon;
import model.TriangulatedModel;
import org.junit.jupiter.api.Test;
import triangulation.Triangulator;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class TriangulatorTest {

    @Test
    public void triangulateQuadrilateral() {
        ArrayList<Integer> vertices = new ArrayList<>(List.of(0, 1, 2, 3));
        ArrayList<Integer> textureVertices = new ArrayList<>(List.of(0, 1, 2, 3));
        ArrayList<Integer> normals = new ArrayList<>(List.of(0, 1, 2, 3));

        Polygon polygon = new Polygon(vertices, textureVertices, normals);

        Model model = new Model();
        model.polygons.add(polygon);

        Triangulator triangulator = new Triangulator();
        TriangulatedModel result = triangulator.triangulate(model);

        assertEquals(2, result.getPolygons().size());

        for (Polygon triangle : result.getPolygons()) {
            assertEquals(3, triangle.getTextureVertexIndices().size());
            assertEquals(3, triangle.getVertexIndices().size());
            assertEquals(3, triangle.getNormalIndices().size());
        }

        assertEquals(List.of(0, 1, 2), result.getPolygons().get(0).getVertexIndices());
        assertEquals(List.of(0, 2, 3), result.getPolygons().get(1).getVertexIndices());
        assertEquals(List.of(0, 1, 2), result.getPolygons().get(0).getTextureVertexIndices());
        assertEquals(List.of(0, 2, 3), result.getPolygons().get(1).getTextureVertexIndices());
        assertEquals(List.of(0, 1, 2), result.getPolygons().get(0).getNormalIndices());
        assertEquals(List.of(0, 2, 3), result.getPolygons().get(1).getNormalIndices());
    }

    @Test
    public void triangulatePentagon() {
        ArrayList<Integer> vertices = new ArrayList<>(List.of(0, 1, 2, 3, 4));
        ArrayList<Integer> textureVertices = new ArrayList<>(List.of(0, 1, 2, 3, 4));
        ArrayList<Integer> normals = new ArrayList<>(List.of(0, 1, 2, 3, 4));

        Polygon polygon = new Polygon(vertices, textureVertices, normals);

        Model model = new Model();
        model.polygons.add(polygon);

        Triangulator triangulator = new Triangulator();
        TriangulatedModel result = triangulator.triangulate(model);

        assertEquals(3, result.getPolygons().size());

        for (Polygon triangle : result.getPolygons()) {
            assertEquals(3, triangle.getVertexIndices().size());
            assertEquals(3, triangle.getTextureVertexIndices().size());
            assertEquals(3, triangle.getNormalIndices().size());
        }

        assertEquals(List.of(0, 1, 2), result.getPolygons().get(0).getVertexIndices());
        assertEquals(List.of(0, 2, 3), result.getPolygons().get(1).getVertexIndices());
        assertEquals(List.of(0, 3, 4), result.getPolygons().get(2).getVertexIndices());

        assertEquals(List.of(0, 1, 2), result.getPolygons().get(0).getTextureVertexIndices());
        assertEquals(List.of(0, 2, 3), result.getPolygons().get(1).getTextureVertexIndices());
        assertEquals(List.of(0, 3, 4), result.getPolygons().get(2).getTextureVertexIndices());

        assertEquals(List.of(0, 1, 2), result.getPolygons().get(0).getNormalIndices());
        assertEquals(List.of(0, 2, 3), result.getPolygons().get(1).getNormalIndices());
        assertEquals(List.of(0, 3, 4), result.getPolygons().get(2).getNormalIndices());
    }
}
