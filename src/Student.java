public class Student {
    boolean studying;

    public void study() {
        System.out.println("Новое сообщение.");
    }

    public static class JavaStudent extends Student {

        public JavaStudent() {
            this.studying = true;
        }

        @Override
        public void study() {
            System.out.println("Я очень занят. Прохожу курс по Java.");
        }
    }

    public static class LazyStudent extends Student {

        public LazyStudent() {
            this.studying = false;
        }

        @Override
        public void study() {
            System.out.println("Сегодня не учусь, мне лень.");
        }
    }
}