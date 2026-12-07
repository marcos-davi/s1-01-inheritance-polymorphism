package level3.exercise1;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.lang.reflect.Modifier;
import java.util.List;
import org.junit.jupiter.api.Test;

class NewsroomManagerTest {
    @Test
    void mainIsPublicAndEditorDnisAreValidatedAndNormalized() throws NoSuchMethodException {
        assertTrue(Modifier.isPublic(Main.class.getMethod("main", String[].class).getModifiers()));

        NewsroomManager manager = new NewsroomManager();
        assertFalse(manager.addEditor(" ", "DNI-1"));
        assertFalse(manager.addEditor("Ana", null));
        assertTrue(manager.addEditor(" Ana ", " DNI-1 "));
        assertFalse(manager.addEditor("Bea", "dni-1"));
    }

    @Test
    void editorNewsAreReturnedAsAnUnmodifiableView() {
        NewsroomManager manager = new NewsroomManager();
        assertTrue(manager.addEditor("Ana", "DNI-1"));
        assertTrue(manager.assignNewsToEditor("DNI-1", new FootballNews("Headline", "Liga", "Barça", "Benzema")));

        List<News> news = manager.getNewsByEditor("DNI-1");
        assertEquals(1, news.size());
        assertThrows(UnsupportedOperationException.class, news::clear);
        assertTrue(manager.removeNewsFromEditor("DNI-1", " headline "));
        assertTrue(manager.getNewsByEditor("DNI-1").isEmpty());
    }
}
