package GUI;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import Entity.*;
import File.*;

public class EventRegistrationPage extends JFrame implements ActionListener {

    Font font15 = new Font("Consolas", Font.BOLD, 15);

    JLabel titleLabel, idLabel, nameLabel, emailLabel, phoneLabel, eventLabel, ticketLabel, searchLabel;
    JTextField idTf, nameTf, emailTf, phoneTf, searchTf;
    JComboBox<String> eventCombo, ticketCombo;
    JTextArea screen;

    JButton addBtn, updateBtn, deleteBtn, loadBtn, saveBtn, clearBtn, searchBtn;

    EventRegistration[] regs = new EventRegistration[100];

    public EventRegistrationPage() {
        super("Event Registration System");
        this.setSize(800, 600);
        this.setLocation(200, 50);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setLayout(null);

        JPanel panel = new JPanel();
        panel.setBounds(0, 0, 800, 600);
        panel.setLayout(null);
        panel.setBackground(new Color(255, 250, 240));
        this.add(panel);

        FileIO.loadFromFile(regs);

        titleLabel = createLabel(panel, 10, 0, 400, 30, "Event Registration System");

        idLabel = createLabel(panel, 10, 50, 100, 30, "Reg ID");
        idTf = createTextField(panel, 120, 50, 150, 30, "");

        nameLabel = createLabel(panel, 10, 90, 100, 30, "Name");
        nameTf = createTextField(panel, 120, 90, 150, 30, "");

        emailLabel = createLabel(panel, 10, 130, 100, 30, "Email");
        emailTf = createTextField(panel, 120, 130, 150, 30, "");

        phoneLabel = createLabel(panel, 10, 170, 100, 30, "Phone");
        phoneTf = createTextField(panel, 120, 170, 150, 30, "");

        eventLabel = createLabel(panel, 10, 210, 100, 30, "Event");
        String events[] = {"Tech Talk", "Workshop", "Seminar", "Cultural Fest"};
        eventCombo = new JComboBox<>(events);
        eventCombo.setBounds(120, 210, 150, 30);
        eventCombo.setFont(font15);
        panel.add(eventCombo);

        ticketLabel = createLabel(panel, 10, 250, 100, 30, "Ticket");
        String tickets[] = {"Regular", "VIP"};
        ticketCombo = new JComboBox<>(tickets);
        ticketCombo.setBounds(120, 250, 150, 30);
        ticketCombo.setFont(font15);
        panel.add(ticketCombo);

        addBtn = createButton(panel, 300, 50, 120, 30, "Insert", new Color(70, 130, 180));
        updateBtn = createButton(panel, 300, 90, 120, 30, "Update", new Color(34, 139, 34));
        deleteBtn = createButton(panel, 300, 130, 120, 30, "Delete", new Color(178, 34, 34));

        loadBtn = createButton(panel, 300, 170, 120, 30, "Get", new Color(72, 61, 139));
        saveBtn = createButton(panel, 300, 210, 120, 30, "Save", new Color(123, 104, 238));
        clearBtn = createButton(panel, 300, 250, 120, 30, "Clear", new Color(105, 105, 105));

        searchTf = createTextField(panel, 450, 50, 150, 30, "");
        searchBtn = createButton(panel, 610, 50, 120, 30, "Search", new Color(255, 140, 0));

        screen = new JTextArea();
        screen.setFont(font15);
        JScrollPane scrollPane = new JScrollPane(screen);
        scrollPane.setBounds(10, 310, 760, 240);
        panel.add(scrollPane);

        updateScreen();

        this.setVisible(true);
    }

    JLabel createLabel(JPanel panel, int x, int y, int w, int h, String text) {
        JLabel label = new JLabel(text);
        label.setBounds(x, y, w, h);
        label.setFont(font15);
        panel.add(label);
        return label;
    }

    JTextField createTextField(JPanel panel, int x, int y, int w, int h, String text) {
        JTextField tf = new JTextField(text);
        tf.setBounds(x, y, w, h);
        tf.setFont(font15);
        panel.add(tf);
        return tf;
    }

    JButton createButton(JPanel panel, int x, int y, int w, int h, String text, Color bgColor) {
        JButton btn = new JButton(text);
        btn.setBounds(x, y, w, h);
        btn.setFont(font15);
        btn.setBackground(bgColor);
        btn.setForeground(Color.white);
        btn.addActionListener(this);
        panel.add(btn);
        return btn;
    }

    void updateScreen() {
        String all = "";
        for (EventRegistration r : regs) {
            if (r != null) {
                all += r.getRegistrationInfo() + "\n";
            }
        }
        screen.setText(all);
    }

    public void actionPerformed(ActionEvent e) {
        try {
            if (e.getSource() == addBtn) {
                String id = idTf.getText();
                if (!idExists(id)) {
                    regs[getEmptyIndex()] = new EventRegistration(
                            id,
                            nameTf.getText(),
                            emailTf.getText(),
                            phoneTf.getText(),
                            eventCombo.getSelectedItem().toString(),
                            ticketCombo.getSelectedItem().toString()
                    );
                    updateScreen();
                } else JOptionPane.showMessageDialog(this, "ID already exists!");
            }
            else if (e.getSource() == updateBtn) {
                int idx = getIndexById(idTf.getText());
                if (idx != -1) {
                    regs[idx].setName(nameTf.getText());
                    regs[idx].setEmail(emailTf.getText());
                    regs[idx].setPhone(phoneTf.getText());
                    regs[idx].setEvent(eventCombo.getSelectedItem().toString());
                    regs[idx].setTicket(ticketCombo.getSelectedItem().toString());
                    updateScreen();
                } else JOptionPane.showMessageDialog(this, "Registration not found!");
            }
            else if (e.getSource() == deleteBtn) {
                int idx = getIndexById(idTf.getText());
                if (idx != -1) {
                    regs[idx] = null;
                    updateScreen();
                } else JOptionPane.showMessageDialog(this, "Registration not found!");
            }
            else if (e.getSource() == loadBtn) {
                FileIO.loadFromFile(regs);
                updateScreen();
            }
            else if (e.getSource() == saveBtn) {
                FileIO.saveChangesInFile(regs);
                JOptionPane.showMessageDialog(this, "Saved Successfully!");
            }
            else if (e.getSource() == clearBtn) {
                idTf.setText("");
                nameTf.setText("");
                emailTf.setText("");
                phoneTf.setText("");
                searchTf.setText("");
            }
            else if (e.getSource() == searchBtn) {
                int idx = getIndexById(searchTf.getText());
                if (idx != -1) {
                    EventRegistration r = regs[idx];
                    idTf.setText(r.getId());
                    nameTf.setText(r.getName());
                    emailTf.setText(r.getEmail());
                    phoneTf.setText(r.getPhone());
                    eventCombo.setSelectedItem(r.getEvent());
                    ticketCombo.setSelectedItem(r.getTicket());
                } else JOptionPane.showMessageDialog(this, "Registration not found!");
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Invalid Input!");
        }
    }

    int getEmptyIndex() {
        for (int i = 0; i < regs.length; i++)
            if (regs[i] == null) return i;
        return -1;
    }

    int getIndexById(String id) {
        for (int i = 0; i < regs.length; i++)
            if (regs[i] != null && regs[i].getId().equals(id)) return i;
        return -1;
    }

    boolean idExists(String id) {
        return getIndexById(id) != -1;
    }
}
