package CourseWork;
import javax.swing.*;
import java.awt.*;
import java.util.Objects;

public class MainApp extends JFrame {

    private final JComboBox<String> taskSelector;
    private final JTextArea inputArea;
    private final JTextArea outputArea;
    private final JPanel dictionaryPanel;
    private final JComboBox<String>  dictionarySelector;
    private final JComboBox<String>lab4MethodSelector;
    private final JPanel lab4Panel;

    private final Lab_1.Game lab1 = new Lab_1.Game();
    private final Lab_2.Main lab2 = new Lab_2.Main();
    private final Lab_3.Main lab3 = new Lab_3.Main();
    private final Lab_4.Main lab4 = new Lab_4.Main();

    public MainApp(){


        setTitle("Курсовая - задания 1–4");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1200, 800);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        //=================================================================================================================
        // Верхняя панель: выбор задания
        JPanel topPanel = new JPanel();

        //Выпадающее меню выбора задания
        topPanel.add(new JLabel("Выберите задание:"));
        taskSelector = new JComboBox<>(new String[]{"Не выбрано","Задание 1", "Задание 2", "Задание 3", "Задание 4"});
        topPanel.add(taskSelector);
        taskSelector.addActionListener(e -> onTaskChanged());


        //Выпадающее меню выбора словаря
        dictionarySelector = new JComboBox<>();
        dictionarySelector.addItem("Не выбрано");
        dictionarySelector.addItem("src/Lab_3/Dictionary_entries.txt");

        JButton addDictionaryButton = new JButton("Добавить словарь");
        addDictionaryButton.addActionListener(e -> addDictionary());

        JButton loadTextFromFileButton = new JButton("Загрузить текст");
        loadTextFromFileButton.addActionListener(e -> loadTextFile());

        // панель для словарных элементов
        //--------------------------------------------------------------------
        dictionaryPanel = new JPanel();
        dictionaryPanel.add(new JLabel("Словарь:"));
        dictionaryPanel.add(dictionarySelector);
        dictionaryPanel.add(addDictionaryButton);
        dictionaryPanel.add(loadTextFromFileButton);

        //--------------------------------------------------------------------


        //Выпадающее меню выбора методов
        lab4MethodSelector = new JComboBox<>();
        lab4MethodSelector.addItem("Выберите метод...");
        lab4MethodSelector.addItem("1 — Среднее значение");
        lab4MethodSelector.addItem("2 — Строки в UPPERCASE");
        lab4MethodSelector.addItem("3 — Уникальные квадраты");
        lab4MethodSelector.addItem("4 — Последний элемент");
        lab4MethodSelector.addItem("5 — Сумма чётных чисел");
        lab4MethodSelector.addItem("6 — Список строк → Map");

        //Панель для методов
        lab4Panel = new JPanel();
        lab4Panel.add(new JLabel("Метод:"));
        lab4Panel.add(lab4MethodSelector);


        //Установка значений по умолчанию для дополнительных панелей
        dictionaryPanel.setVisible(false);
        lab4Panel.setVisible(false);

        //Добавление верхней панели
        topPanel.add(lab4Panel);
        topPanel.add(dictionaryPanel);
        add(topPanel, BorderLayout.NORTH);

        //====================================================================================

        // Центральная область: вход/выход
        JPanel centerPanel = new JPanel(new GridLayout(1, 2, 10, 0));

        // Входной буфер
        inputArea = new JTextArea();
        JScrollPane inputScroll = new JScrollPane(inputArea);


        // Выходной буфер (только чтение)
        outputArea = new JTextArea();
        outputArea.setEditable(false);
        JScrollPane outputScroll = new JScrollPane(outputArea);

        centerPanel.add(inputScroll);
        centerPanel.add(outputScroll);
        add(centerPanel, BorderLayout.CENTER);


        // === Нижняя панель: кнопка Выполнить ===
        JPanel bottomPanel = new JPanel();
        JButton runButton = new JButton("Выполнить");
        runButton.addActionListener(e -> runTask());
        bottomPanel.add(runButton);
        add(bottomPanel, BorderLayout.SOUTH);


        setVisible(true);
    }
    private void runTask() {
        String selected = (String) taskSelector.getSelectedItem();
        String input = inputArea.getText();

        switch (Objects.requireNonNull(selected)) {
            case "Не выбрано":
                outputArea.setText("");
                inputArea.setText("");
                break;
            case "Задание 1":
                String response = lab1.handleInput(input);
                outputArea.setText(response);
                inputArea.setText("");  // очищаем ввод
                break;
            case "Задание 2":
                outputArea.setText(lab2.runTask());
                break;
            case "Задание 3":
                String selectedDict = (String) dictionarySelector.getSelectedItem();
                if (selectedDict == null || selectedDict.equals("Не выбрано")) {
                    outputArea.setText("Ошибка: словарь не выбран.");
                    return;
                }
                lab3.loadDictionary(selectedDict);
                outputArea.setText(lab3.translate(input));
                break;
            case "Задание 4":
                int methodIndex = lab4MethodSelector.getSelectedIndex();
                if (methodIndex <= 0) {
                    outputArea.setText("Выберите метод");
                    return;
                }

                String result = lab4.execute(methodIndex, inputArea.getText());
                outputArea.setText(result);
                break;
        }
    }

    private void onTaskChanged() {
        String selected = (String) taskSelector.getSelectedItem();

        switch (Objects.requireNonNull(selected)) {
            case "Задание 1" -> {
                dictionaryPanel.setVisible(false);
                lab4Panel.setVisible(false);
                outputArea.setText(lab1.getMenu());
            }
            case "Задание 2" -> {
                dictionaryPanel.setVisible(false);
                lab4Panel.setVisible(false);
                outputArea.setText(lab2.getDescription());
            }
            case "Задание 3" -> {
                dictionaryPanel.setVisible(true);
                lab4Panel.setVisible(false);
                outputArea.setText(lab3.getDescription());
            }
            case "Задание 4" -> {
                dictionaryPanel.setVisible(false);
                lab4Panel.setVisible(true);
                outputArea.setText(lab4.getDescription());
            }
            default -> {
                dictionaryPanel.setVisible(false);
                lab4Panel.setVisible(false);
                outputArea.setText("Задание не выбрано");
            }
        }

        // Очищаем ввод при смене задания
        inputArea.setText("");
    }

    //Функция добавления словаря из локального хранилища
    private void addDictionary() {
        JFileChooser chooser = new JFileChooser();
        if (chooser.showOpenDialog(this) == JFileChooser.APPROVE_OPTION) {
            String path = chooser.getSelectedFile().getAbsolutePath();
            dictionarySelector.addItem(path);
        }
    }

    //Функция чтения текстового файла
    private void loadTextFile() {
        JFileChooser chooser = new JFileChooser();
        if (chooser.showOpenDialog(this) == JFileChooser.APPROVE_OPTION) {
            String path = chooser.getSelectedFile().getAbsolutePath();
            String content = lab3.readFile(path);
            inputArea.setText(content);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(MainApp::new);
    }
}
