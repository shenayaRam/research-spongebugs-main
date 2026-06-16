package com.sorald;
import java.awt.*;
import javax.swing.*;

class LoginForm {

    private JPanel loginForm = new JPanel(new BorderLayout(5,5));
    private JTextField userID = new JTextField(12);
    private JPasswordField password = new JPasswordField(8);

    LoginForm() {
        initializeLoginForm();
    }

    /** 
     * Displays the log-in form inside a confirmation option pane. 
     * The result (OK/Cancel) of the option pane is returned for inspection.
     */
    public final int displayLoginForm(Component parent) {
        return JOptionPane.showConfirmDialog(
                parent, 
                loginForm, 
                "Log In", 
                JOptionPane.OK_CANCEL_OPTION, 
                JOptionPane.QUESTION_MESSAGE);
    }

    private final void initializeLoginForm() {
        JPanel labels = new JPanel(new GridLayout(0,1,5,5));
        loginForm.add(labels, BorderLayout.LINE_START);
        JPanel fields = new JPanel(new GridLayout(0,1,5,5));
        loginForm.add(fields);

        labels.add(new JLabel("User ID:", SwingConstants.TRAILING));
        labels.add(new JLabel("Password:", SwingConstants.TRAILING));

        JPanel userIdConstrain = new JPanel(
                new FlowLayout(FlowLayout.LEADING));
        userIdConstrain.add(userID);
        fields.add(userIdConstrain);

        JPanel passwordConstrain = new JPanel(
                new FlowLayout(FlowLayout.LEADING));
        passwordConstrain.add(password);
        fields.add(passwordConstrain);
    }

    public final String getUserID() {
        return userID.getText();
    }

    public final char[] getPasword() {
        return password.getPassword();
    }

    public static void main(String[] args) {
        Runnable r = new Runnable() {

            @Override
            public void run() {
                JLabel l = new JLabel("<html>"
                        + "<body style='width: 300px; height: 175px;>",
                        SwingConstants.CENTER);
                JFrame f = new JFrame("Secure Application");
                f.add(l);
                // Ensures JVM closes after frame(s) closed and
                // all non-daemon threads are finished
                f.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
                // See http://stackoverflow.com/a/7143398/418556 for demo.
                f.setLocationByPlatform(true);

                // ensures the frame is the minimum size it needs to be
                // in order display the components within it
                f.pack();
                // ensures the minimum size is enforced.
                f.setMinimumSize(f.getSize());
                f.setVisible(true);

                LoginForm lif = new LoginForm();
                int result = lif.displayLoginForm(f);
                // do the approrpaite action for this result
                if (result==JOptionPane.OK_OPTION) {
                    l.setText("Welcome " + lif.getUserID());
                } else {
                    l.setText("This application requires authentication!");
                }
            }
        };
        // Swing GUIs should be created and updated on the EDT
        // http://docs.oracle.com/javase/tutorial/uiswing/concurrency
        SwingUtilities.invokeLater(r);
    }
}

