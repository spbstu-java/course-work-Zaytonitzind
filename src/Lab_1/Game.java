package Lab_1;

import java.awt.*;

interface Movement {
    String move(int distance);
}

class Walk implements Movement {
    public String move(int distance) {
        double time = (double) distance / 6;
        return String.format("Идем пешком, расстояние %d км, время на дорогу %.2f часов\n", distance, time);
    }
}

class Fly implements Movement {
    public String move(int distance) {
        double time = (double) distance / 390;
        return String.format("Летим как сапсан, расстояние %d км, время на дорогу %.2f часов\n", distance, time);
    }
}

class Ride implements Movement {
    public String move(int distance) {
        double time = (double) distance / 71;
        return String.format("Едем на лошади, расстояние %d км, время на дорогу %.2f часов\n", distance, time);
    }
}

class Stand implements Movement {
    public String move(int distance) {
        return "Стоим на месте";
    }
}


class Hero {
    private Movement movement;

    //В конструкторе сразу задаем базовую стратегию для избежания исключений
    public Hero() {
        this.chooseMovement(new Stand());
    }

    public void chooseMovement(Movement movement) {
        this.movement = movement;
    }

    public String move(int distance) {
        return movement.move(distance);
    }
}

public class Game {
    private enum State {
        MAIN_MENU,
        CHOOSE_MOVEMENT,
        SET_DISTANCE
    }

    private State state = State.MAIN_MENU;

    private final Hero hero = new Hero();
    private int distance = 0;

    public String getMenu() {
        return """
                1 - Выбрать метод перемещения
                2 - Задать расстояние в км
                3 - Вывести результат перемещения
                """;
    }

    // Вызывается GUI при вводе команды
    public String handleInput(String input) {
        return switch (state) {
            case MAIN_MENU -> handleMainMenu(input);
            case CHOOSE_MOVEMENT -> handleMovementChoice(input);
            case SET_DISTANCE -> handleDistanceInput(input);
        };
    }

    private String handleMainMenu(String input) {
        int cmd;
        try {
            cmd = Integer.parseInt(input.trim());
        } catch (Exception e) {
            return "Ошибка ввода\n" + getMenu();
        }

        return switch (cmd) {
            case 1 -> {
                state = State.CHOOSE_MOVEMENT;
                yield """
                        1 - Идти пешком
                        2 - Ехать на лошади
                        3 - Лететь
                        Любое другое значение — стоять
                        """;
            }
            case 2 -> {
                state = State.SET_DISTANCE;
                yield "Введите расстояние в км:";
            }
            case 3 -> hero.move(distance) + "\n" + getMenu();
            case 0 -> "Выход";
            default -> "Неверный ввод\n" + getMenu();
        };
    }

    private String handleMovementChoice(String input) {
        int cmd;
        try {
            cmd = Integer.parseInt(input.trim());
        } catch (Exception e) {
            cmd = -1;
        }

        switch (cmd) {
            case 1 -> hero.chooseMovement(new Walk());
            case 2 -> hero.chooseMovement(new Ride());
            case 3 -> hero.chooseMovement(new Fly());
            default -> hero.chooseMovement(new Stand());
        }

        state = State.MAIN_MENU;
        return "Метод перемещения выбран.\n" + getMenu();
    }

    private String handleDistanceInput(String input) {
        try {
            distance = Integer.parseInt(input.trim());
        } catch (Exception e) {
            return "Ошибка ввода, расстояние не изменено.\n" + getMenu();
        }

        state = State.MAIN_MENU;
        return "Расстояние установлено: " + distance + "\n" + getMenu();
    }
}