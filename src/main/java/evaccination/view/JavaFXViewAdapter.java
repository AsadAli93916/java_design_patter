package evaccination.view;

import javafx.scene.control.TextArea;

public class JavaFXViewAdapter extends ConsoleView {

    private TextArea textArea;

    public JavaFXViewAdapter(TextArea textArea) {
        this.textArea = textArea;
    }

    @Override
    public void showMessage(String message) {
        if (textArea != null) {
            textArea.appendText(message + "\n");
        }
    }
}
