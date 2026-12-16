
package design_patterns;

public class BuilderPattern {

    private int id;
    private String name;
    private int sal;

    // Private constructor
    private BuilderPattern(Builder builder) {
        this.id = builder.id;
        this.name = builder.name;
        this.sal = builder.sal;
    }

    // Getter methods
    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getSal() {
        return sal;
    }

    // Static nested Builder class
    public static class Builder {

        private int id;
        private String name;
        private int sal;

        public Builder setId(int id) {
            this.id = id;
            return this;
        }

        public Builder setName(String name) {
            this.name = name;
            return this;
        }

        public Builder setSal(int sal) {
            this.sal = sal;
            return this;
        }

        public BuilderPattern build() {
            return new BuilderPattern(this);
        }
    }

    public static void main(String[] args) {

        BuilderPattern emp = new BuilderPattern.Builder()
                .setId(101)
                .setName("Ruthvik")
                .setSal(50000)
                .build();

        System.out.println("ID: " + emp.getId());
        System.out.println("Name: " + emp.getName());
        System.out.println("Salary: " + emp.getSal());
    }
}
