package Lab_3;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;

public class Main {

    private Dictionary currentDictionary;
    private String currentDictionaryPath = null;

    public Main() {
        currentDictionary = null;
    }

    public void loadDictionary(String filename) {
        currentDictionaryPath = filename;
        currentDictionary = new Dictionary(filename);
    }

    public String getDescription() {
        return """
                Задание 3:
                • Выбор словаря (файл формата 'слово | перевод')
                • Ввод текста вручную ИЛИ загрузка из файла
                • Получение перевода текста
                
                Выберите словарь и нажмите 'Выполнить'.
                """;
    }

    public String translate(String text) {
        if (currentDictionary == null)
            return "Ошибка: словарь не выбран.";

        return currentDictionary.translateToString(text);
    }

    public String readFile(String path) {
        try {
            return new String(
                    java.nio.file.Files.readAllBytes(
                            java.nio.file.Paths.get(path)
                    ),
                    StandardCharsets.UTF_8
            );
        } catch (Exception e) {
            return "Не удалось прочитать файл: " + e.getMessage();
        }
    }
}
