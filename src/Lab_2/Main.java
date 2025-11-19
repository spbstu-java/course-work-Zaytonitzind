package Lab_2;


import Lab_2.annotations.Repeater;
import Lab_2.figures.Square;

import java.lang.reflect.Method;
import java.lang.reflect.Modifier;

public class Main {
    private final Square a;
    private final Square b;

   public Main()
   {
       a = new Square(5, 0, 0);
       b = new Square(3, 3, 1);
   }

    public String getDescription() {
        return """
                Задание 2:
                Аннотации, рефлексия, вызов методов со специальной аннотацией.
                Нажмите 'Выполнить', чтобы увидеть обработку методов Square.""";
    }

    public String runTask() {
        StringBuilder output = new StringBuilder();

        try {
            Method[] methods = Square.class.getDeclaredMethods();

            for (Method method : methods) {

                if (method.isAnnotationPresent(Repeater.class)) {
                    int modifiers = method.getModifiers();
                    Repeater rep = method.getAnnotation(Repeater.class);

                    // Если protected/private — делаем доступным
                    if (Modifier.isPrivate(modifiers) || Modifier.isProtected(modifiers)) {
                        method.setAccessible(true);
                    }

                    for (int i = 0; i < rep.times(); i++) {
                        output.append(callMethod(method)).append("\n");
                    }
                }
            }

        } catch (Exception e) {
            return "Ошибка выполнения: " + e.getMessage();
        }

        return output.toString();
    }

    private String callMethod(Method method) {
        try {
            if (method.getParameterCount() == 0) {

                Object result = method.invoke(a);

                if (result != null)
                    return String.valueOf(result);
                else
                    return "[Вызван метод] " + method.getName();

            } else {
                Object[] params = new Object[method.getParameterCount()];

                for (int i = 0; i < params.length; i++) {
                    Class<?> type = method.getParameterTypes()[i];

                    if (type == Square.class)
                        params[i] = b;
                    else
                        params[i] = null;
                }

                method.invoke(a, params);

                return "[Вызван метод] " + method.getName();

            }
        } catch (Exception e) {
            return "[Ошибка вызова метода " + method.getName() + "] " + e.getMessage();
        }
    }
}
