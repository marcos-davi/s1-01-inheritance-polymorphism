package level3.exercise1;

import java.util.ArrayList;
import java.util.List;

public class NewsroomManager {
    private final List<Editor> editors;

    public NewsroomManager() {
        this.editors = new ArrayList<>();

    }


    public boolean addEditor(String name, String dni) {
        if (isBlank(name) || isBlank(dni)) {
            return false;
        }
        String normalizedName = name.trim();
        String normalizedDni = dni.trim();
        if (findEditorByDni(normalizedDni) != null) {
            return false;
        }
        editors.add(new Editor(normalizedName, normalizedDni));
        return true;
    }

    public boolean removeEditor(String dni) {
        Editor editorToDelete = findEditorByDni(dni);
        if (editorToDelete == null) {
            return false;
        } else {
            return this.editors.remove(editorToDelete);

        }
    }

    /**
     * //Another code version with removeIf
     * <p>
     * public boolean removeEditor(String dni) {
     * if (dni == null) {
     * return false;
     * }
     * return this.editors.removeIf(editor -> dni.equalsIgnoreCase(editor.getDni()));
     * }
     */

    public boolean assignNewsToEditor(String dni, News news) {
        Editor editor = findEditorByDni(dni);
        if (editor == null || news == null || isBlank(news.getHeadline())) {
            return false;
        }
        editor.addNews(news);
        return true;
    }

    public boolean removeNewsFromEditor(String dni, String headline) {
        Editor editorToRemoveNews = findEditorByDni(dni);
        if (editorToRemoveNews == null) {
            return false;
        }
        return editorToRemoveNews.removeNews(headline);
    }

    public List<News> getNewsByEditor(String dni) {
        Editor editorListNews = findEditorByDni(dni);
        if (editorListNews == null) {
            return null;
        }
        return editorListNews.getNewsList();

    }

    private Editor findEditorByDni(String dni) {
        if (isBlank(dni)) {
            return null;
        }
        String normalizedDni = dni.trim();
        for (Editor editor : editors) {
            String storedDni = editor.getDni();
            if (storedDni != null && normalizedDni.equalsIgnoreCase(storedDni.trim())) {
                return editor;
            }
        }
        return null;
    }

    public double calculateNewsPrice(String dni, String headline) {
        Editor editor = findEditorByDni(dni);
        if (editor == null) {
            return -1.0;
        }
        News news = findNewsByHeadline(editor, headline);
        if (news == null) {
            return -1.0;
        }
        return news.calculatePrice();
    }

    public int calculateNewsScore(String dni, String headline) {
        Editor editor = findEditorByDni(dni);
        if (editor == null) {
            return -1;
        }
        News news = findNewsByHeadline(editor, headline);
        if (news == null) {
            return -1;
        }
        return news.calculateScore();
    }

    private News findNewsByHeadline(Editor editor, String headline) {
        if (editor == null || isBlank(headline)) {
            return null;
        }
        String normalizedHeadline = headline.trim();
        for (News news : editor.getNewsList()) {
            String storedHeadline = news.getHeadline();
            if (storedHeadline != null
                    && normalizedHeadline.equalsIgnoreCase(storedHeadline.trim())) {
                return news;
            }
        }
        return null;
    }


    private boolean isBlank(String value) {
        return value == null || value.trim().isEmpty();
    }
}
