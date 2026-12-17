public abstract class person {
        private String name;
        private int age;

        protected person(String name, int age) {
            this.name = name;
            this.age = age;
        }

        public String getName() {
            return name;
        }

        public int getAge() {
            return age;
        }

        public abstract String getDetails();
    }

