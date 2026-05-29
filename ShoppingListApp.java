import javax.swing.*;

public class ShoppingListApp extends JFrame {
    private JPanel panel1;
    private JTextField itemInput;
    private JButton addButton;
    private JList<String> itemsList;
    private JButton deleteButton;

    private DefaultListModel<String> listModel;

    public ShoppingListApp(){
        listModel = new DefaultListModel<>();

        itemsList.setModel(listModel);

        addButton.addActionListener(e -> {
            String item = itemInput.getText().trim();

            if(!item.isEmpty()){
                listModel.addElement(item);
                itemInput.setText("");
            }
        });

        deleteButton.addActionListener(e -> {
            int selected = itemsList.getSelectedIndex();

            if(selected > -1){
                listModel.remove(selected);
            }
        });


        setContentPane(panel1);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setTitle("Lista zakupów");
        setSize(700, 400);
        setVisible(true);
    }

    public static void main(String[] args){
        new ShoppingListApp();
    }
}
