package Studentsystem.com.Placeholder;

import javax.swing.*;
import java.awt.*;
import java.awt.event.FocusAdapter;
import java.awt.event.FocusEvent;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class PlaceholderPasswordField extends JPasswordField {
    private String placeholder;
    private boolean isPlaceholderVisible;

    public PlaceholderPasswordField(String placeholder) {
        this.placeholder = placeholder;
        setForeground(Color.GRAY);
        setEchoChar((char) 0); // Show text instead of bullet when placeholder is visible
        setText(placeholder);
        isPlaceholderVisible = true;

        // Focus listener to handle focus gained/lost behavior
        addFocusListener(new FocusAdapter() {
            @Override
            public void focusGained(FocusEvent e) {
                if (isPlaceholderVisible) {
                    setText("");
                    setForeground(Color.BLACK);
                    setEchoChar('\u2022'); // Set echo char to bullet
                    isPlaceholderVisible = false;
                }
            }

            @Override
            public void focusLost(FocusEvent e) {
                if (getPassword().length == 0) {
                    setForeground(Color.GRAY);
                    setEchoChar((char) 0); // Remove echo char to show placeholder
                    setText(placeholder);
                    isPlaceholderVisible = true;
                }
            }
        });

        // Mouse listener to handle mouse entered/exited behavior
        addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                if (isPlaceholderVisible) {
                    setText("");
                    setForeground(Color.BLACK);
                    setEchoChar('\u2022'); // Set echo char to bullet
                    isPlaceholderVisible = false;
                }
            }

            @Override
            public void mouseExited(MouseEvent e) {
                if (getPassword().length == 0) {
                    setForeground(Color.GRAY);
                    setEchoChar((char) 0); // Remove echo char to show placeholder
                    setText(placeholder);
                    isPlaceholderVisible = true;
                }
            }
        });

        // Key listener to handle key typing behavior and move cursor
        addKeyListener(new KeyAdapter() {
            @Override
            public void keyTyped(KeyEvent e) {
                if (isPlaceholderVisible) {
                    setText("");
                    setForeground(Color.BLACK);
                    setEchoChar('\u2022'); // Set echo char to bullet
                    isPlaceholderVisible = false;
                }

                // Move cursor to the end of the text after each valid input
                SwingUtilities.invokeLater(() -> {
                    setCaretPosition(getPassword().length);
                });
            }
        });
    }

    public  PlaceholderPasswordField() {

    }

    @Override
    public char[] getPassword() {
        char[] password = super.getPassword();
        return isPlaceholderVisible ? new char[0] : password;
    }
}
