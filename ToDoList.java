import javax.swing.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class ToDoList extends JFrame {

    private JPanel panel1;
    private JList<String> taskList;
    private JButton deleteBtn;
    private JButton dodajButton;
    private JTextField taskInput;
    private JLabel taskCounter;

    private DefaultListModel<String> listModel;

    public ToDoList() {
        listModel = new DefaultListModel<>();
        taskList.setModel(listModel);
        updateCounter();

        dodajButton.addActionListener(e -> {
            String task = taskInput.getText().trim();

            if (task.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Pole nie może być puste!");
                return;
            }

            listModel.addElement(task);
            taskInput.setText("");
            updateCounter();
        });

        deleteBtn.addActionListener(e -> {
            int selectedIndex = taskList.getSelectedIndex();

            if (selectedIndex != -1) {
                listModel.remove(selectedIndex);
                updateCounter();
            }
        });

        taskList.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                if (e.getClickCount() == 2) {
                    int index = taskList.locationToIndex(e.getPoint());

                    if (index != -1) {
                        listModel.remove(index);
                        updateCounter();
                    }
                }
            }
        });

        setContentPane(panel1);
        setSize(700, 500);
        setTitle("To-Do List");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }


    private void updateCounter() {
        taskCounter.setText("Liczba zadań: " + listModel.getSize());
    }

    public static void main(String[] args) {
        new ToDoList();
    }
}