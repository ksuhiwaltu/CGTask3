import model.Model;
import model.Polygon;
import model.TriangulatedModel;
import org.junit.jupiter.api.Test;
import triangulation.Triangulator;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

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

    @Test
    public void triangulateMultiplePolygons() {

        Polygon quadrilateral = new Polygon(new ArrayList<>(List.of(0, 1, 2, 3)), new ArrayList<>(List.of(10, 11, 12, 13)), new ArrayList<>(List.of(20, 21, 22, 23)));

        Polygon pentagon = new Polygon(new ArrayList<>(List.of(4, 5, 6, 7, 8)), new ArrayList<>(List.of(14, 15, 16, 17, 18)), new ArrayList<>(List.of(24, 25, 26, 27, 28)));

        Model model = new Model();
        model.polygons.add(quadrilateral);
        model.polygons.add(pentagon);

        Triangulator triangulator = new Triangulator();
        TriangulatedModel result = triangulator.triangulate(model);

        assertEquals(5, result.getPolygons().size());

        for (Polygon triangle : result.getPolygons()) {
            assertEquals(3, triangle.getVertexIndices().size());
            assertEquals(3, triangle.getTextureVertexIndices().size());
            assertEquals(3, triangle.getNormalIndices().size());
        }

        assertEquals(List.of(0, 1, 2), result.getPolygons().get(0).getVertexIndices());
        assertEquals(List.of(0, 2, 3), result.getPolygons().get(1).getVertexIndices());
        assertEquals(List.of(4, 5, 6), result.getPolygons().get(2).getVertexIndices());
        assertEquals(List.of(4, 6, 7), result.getPolygons().get(3).getVertexIndices());
        assertEquals(List.of(4, 7, 8), result.getPolygons().get(4).getVertexIndices());

        assertEquals(List.of(10, 11, 12), result.getPolygons().get(0).getTextureVertexIndices());
        assertEquals(List.of(10, 12, 13), result.getPolygons().get(1).getTextureVertexIndices());
        assertEquals(List.of(14, 15, 16), result.getPolygons().get(2).getTextureVertexIndices());
        assertEquals(List.of(14, 16, 17), result.getPolygons().get(3).getTextureVertexIndices());
        assertEquals(List.of(14, 17, 18), result.getPolygons().get(4).getTextureVertexIndices());

        assertEquals(List.of(20, 21, 22), result.getPolygons().get(0).getNormalIndices());
        assertEquals(List.of(20, 22, 23), result.getPolygons().get(1).getNormalIndices());
        assertEquals(List.of(24, 25, 26), result.getPolygons().get(2).getNormalIndices());
        assertEquals(List.of(24, 26, 27), result.getPolygons().get(3).getNormalIndices());
        assertEquals(List.of(24, 27, 28), result.getPolygons().get(4).getNormalIndices());

        assertEquals(2, model.polygons.size());
    }

    @Test
    public void triangulateTriangle() {

        Polygon polygon = new Polygon(new ArrayList<>(List.of(2, 5, 7)), new ArrayList<>(List.of(10, 14, 18)), new ArrayList<>(List.of(20, 21, 23)));

        Model model = new Model();
        model.polygons.add(polygon);

        Triangulator triangulator = new Triangulator();
        TriangulatedModel result = triangulator.triangulate(model);

        assertEquals(1, result.getPolygons().size());

        assertEquals(List.of(2, 5, 7),
                result.getPolygons().get(0).getVertexIndices());

        assertEquals(List.of(10, 14, 18),
                result.getPolygons().get(0).getTextureVertexIndices());

        assertEquals(List.of(20, 21, 23),
                result.getPolygons().get(0).getNormalIndices());
    }

    @Test
    public void triangulateEmptyModel() {

        Model model = new Model();

        Triangulator triangulator = new Triangulator();
        TriangulatedModel result = triangulator.triangulate(model);

        assertEquals(0, result.getPolygons().size());
    }

    @Test
    public void triangulateInvalidPolygon() {

        Polygon polygon = new Polygon(new ArrayList<>(List.of(0, 1)), new ArrayList<>(List.of(0, 1)), new ArrayList<>(List.of(0, 1)));

        Model model = new Model();
        model.polygons.add(polygon);

        Triangulator triangulator = new Triangulator();

        assertThrows(IllegalArgumentException.class, () -> triangulator.triangulate(model));
    }

    @Test
    public void triangulateWithoutTextureVertices() {

        Polygon polygon = new Polygon(new ArrayList<>(List.of(0, 1, 2, 3)), new ArrayList<>(), new ArrayList<>(List.of(20, 21, 22, 23)));

        Model model = new Model();
        model.polygons.add(polygon);

        Triangulator triangulator = new Triangulator();
        TriangulatedModel result = triangulator.triangulate(model);

        assertEquals(2, result.getPolygons().size());

        assertEquals(List.of(0, 1, 2), result.getPolygons().get(0).getVertexIndices());
        assertEquals(List.of(0, 2, 3), result.getPolygons().get(1).getVertexIndices());

        assertEquals(List.of(), result.getPolygons().get(0).getTextureVertexIndices());
        assertEquals(List.of(), result.getPolygons().get(1).getTextureVertexIndices());

        assertEquals(List.of(20, 21, 22), result.getPolygons().get(0).getNormalIndices());
        assertEquals(List.of(20, 22, 23), result.getPolygons().get(1).getNormalIndices());
    }

    @Test
    public void triangulateWithoutNormals() {

        Polygon polygon = new Polygon(new ArrayList<>(List.of(0, 1, 2, 3)), new ArrayList<>(List.of(10, 11, 12, 13)), new ArrayList<>());

        Model model = new Model();
        model.polygons.add(polygon);

        Triangulator triangulator = new Triangulator();
        TriangulatedModel result = triangulator.triangulate(model);

        assertEquals(2, result.getPolygons().size());

        assertEquals(List.of(0, 1, 2), result.getPolygons().get(0).getVertexIndices());
        assertEquals(List.of(0, 2, 3), result.getPolygons().get(1).getVertexIndices());

        assertEquals(List.of(10, 11, 12), result.getPolygons().get(0).getTextureVertexIndices());
        assertEquals(List.of(10, 12, 13), result.getPolygons().get(1).getTextureVertexIndices());

        assertEquals(List.of(), result.getPolygons().get(0).getNormalIndices());
        assertEquals(List.of(), result.getPolygons().get(1).getNormalIndices());
    }

    @Test
    public void triangulateInvalidTextureIndices() {

        Polygon polygon = new Polygon(new ArrayList<>(List.of(0, 1, 2, 3)), new ArrayList<>(List.of(10, 11)), new ArrayList<>(List.of(20, 21, 22, 23)));

        Model model = new Model();
        model.polygons.add(polygon);

        Triangulator triangulator = new Triangulator();

        assertThrows(IllegalArgumentException.class, () -> triangulator.triangulate(model));
    }

    @Test
    public void triangulateInvalidNormalIndices() {

        Polygon polygon = new Polygon(new ArrayList<>(List.of(0, 1, 2, 3)), new ArrayList<>(List.of(10, 11, 12, 13)), new ArrayList<>(List.of(20, 21)));

        Model model = new Model();
        model.polygons.add(polygon);

        Triangulator triangulator = new Triangulator();

        assertThrows(IllegalArgumentException.class, () -> triangulator.triangulate(model));
    }

    @Test
    public void triangulateWithoutTextureVerticesAndNormals() {

        Polygon polygon = new Polygon(new ArrayList<>(List.of(0, 1, 2, 3)), new ArrayList<>(), new ArrayList<>());

        Model model = new Model();
        model.polygons.add(polygon);

        Triangulator triangulator = new Triangulator();
        TriangulatedModel result = triangulator.triangulate(model);

        assertEquals(2, result.getPolygons().size());

        assertEquals(List.of(0, 1, 2), result.getPolygons().get(0).getVertexIndices());
        assertEquals(List.of(0, 2, 3), result.getPolygons().get(1).getVertexIndices());

        assertEquals(List.of(), result.getPolygons().get(0).getTextureVertexIndices());
        assertEquals(List.of(), result.getPolygons().get(1).getTextureVertexIndices());

        assertEquals(List.of(), result.getPolygons().get(0).getNormalIndices());
        assertEquals(List.of(), result.getPolygons().get(1).getNormalIndices());
    }
}
