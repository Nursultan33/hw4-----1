package kz.kaznu.nursultan;

public class Box {
    private int length;
    private int width;
    private int height;
    private String colour;
    private String item;
    private boolean isBoxOpened;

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

    public void setItem(String item) {
        this.item = item;
    }

    public boolean getIsBoxOpened() {
        return isBoxOpened;
    }

    public void setsBozOpened(boolean isBoxOpened) {
        this.isBoxOpened = isBoxOpened;
    }

    public Box(final int length, final int width, final int height, String colour, String item, boolean isBoxOpened) {
        this.length = length;
        this.width = width;
        this.height = height;
        this.colour = colour;
        this.item = item;
        this.isBoxOpened = false;
    }

    public boolean isBoxOpened() {
        return false;
    }

    public void open() {
        System.out.println("Коробка открыта");
        this.isBoxOpened = true;
    }

    public void close() {
        System.out.println("Коробка закрыта");
        this.isBoxOpened = false;
    }

    public void paint(String colour) {
        System.out.println("Коробку перекрасили в " + colour);
        this.colour = colour;
    }

    public void info() {
        System.out.println("Состояние коробки: " + length + "x" + width + "x" + height + ", " + this.colour + ", " + this.item);
    }

    public boolean isBoxEmpty() {
        if("пусто".equals(this.item)) {
            return true;
        }
        return false;
    }

    public void putItem(String item) {
        if (isBoxEmpty() && isBoxOpened) {
            System.out.println("Вы положили " + item);
            this.item = item;
        } else if(!isBoxEmpty() && isBoxOpened) {
            System.out.println("Нет места для " + item);
        } else {
            System.out.println("Сначала откройте коробку, чтобы положить " + item);
        }
    }

    public void getItem(String item) {
        if (!isBoxEmpty() && isBoxOpened) {
            System.out.println("Вы вытащили " + item);
            this.item = "пусто";
        } else if (isBoxOpened && isBoxOpened) {
            System.out.println("Такого предмета нет в коробке: " + item);
        } else {
            System.out.println("Сначала нужно открыть коробку, чтобы положить " + item);
        }
    }


}
