package kz.kaznu.nursultan;

public class Box {
    private int length;
    private int width;
    private int height;
    private String colour;
    private String item;
    private String[] box = new String[1];

    public int getLength() {
        return length;
    }

    public void setLength(int length) {
        this.length = length;
    }

    public int getWidth() {
        return width;
    }

    public void setWidth(int width) {
        this.width = width;
    }

    public int getHeight() {
        return height;
    }

    public void setHeight(int height) {
        this.height = height;
    }

    public String getColour() {
        return colour;
    }

    public void setColour(String colour) {
        this.colour = colour;
    }

    public String getItem() {
        return item;
    }

    public void setItem(String colour) {
        this.item = colour;
    }

    public Box(final int length, final int width, final int height, String colour, String item) {
        this.length = length;
        this.width = width;
        this.height = height;
        this.colour = colour;
        this.item = item;
    }

    public boolean open() {
        if (close() || box[0] == null) {
            System.out.println("Коробка открыта");
        }
        System.out.println("Коробка уже открыта");
        return true;
    }

    public boolean close() {
        if (!open()) {
            System.out.println("Коробка уже закрыта");
        }
        System.out.println("Коробка закрыта");
        return true;
    }

    public void paint(String colour) {
        System.out.println("Коробку перекрасили в " + colour);
    }

    public void info() {
        System.out.println("Состояние коробки: " + length + "x" + width + "x" + height + ", " + colour + ", " + item);
    }

    public void putItem(String item) {
        if (!isBoxFull() && open()) {
            System.out.println("Вы положили " + item);
        }
        System.out.println("Нет места. Уже лежит " + box[0]);
    }

    public void getItem(String item) {
        if (isBoxFull() && open()) {
            System.out.println("Вы вытащили " + box[0]);
        }
        System.out.println("Такого предмета нет в коробке");
    }

    public boolean isBoxFull() {
        if (box[0] == null) {
            return false;
        }
        return true;
    }
}
