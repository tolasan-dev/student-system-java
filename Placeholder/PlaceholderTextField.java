package Studentsystem.com.Placeholder;

import javax.swing.*;
import java.awt.*;
import java.awt.event.FocusAdapter;
import java.awt.event.FocusEvent;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

public class PlaceholderTextField extends JTextField {
    private String placeholder;
    private boolean isPlaceholderVisible;

    public PlaceholderTextField(String placeholder) {
        this.placeholder = placeholder;
        setForeground(Color.GRAY);
        setText(placeholder);
        isPlaceholderVisible = true;
        setCaretColor(getBackground()); // Hide the cursor initially

        // Focus listener to handle focus gained/lost behavior
        addFocusListener(new FocusAdapter() {
            @Override
            public void focusGained(FocusEvent e) {
                if (isPlaceholderVisible) {
                    setText("");
                    setForeground(Color.BLACK);
                    isPlaceholderVisible = false;
                    setCaretColor(Color.BLACK); // Show the cursor when typing starts
                }
            }

            @Override
            public void focusLost(FocusEvent e) {
                if (getText().isEmpty()) {
                    setForeground(Color.GRAY);
                    setText(placeholder);
                    isPlaceholderVisible = true;
                    setCaretColor(getBackground()); // Hide the cursor when placeholder is visible
                }
            }
        });

        // Key listener to handle input behavior
        addKeyListener(new KeyAdapter() {
            @Override
            public void keyTyped(KeyEvent e) {
                if (isPlaceholderVisible) {
                    setText("");
                    setForeground(Color.BLACK);
                    isPlaceholderVisible = false;
                    setCaretColor(Color.BLACK); // Show the cursor when typing starts
                }
            }
        });
    }

    @Override
    public String getText() {
        String text = super.getText();
        return isPlaceholderVisible ? "" : text;
    }
}
