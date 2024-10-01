package ku.cs.models.faculties;

public class Faculty {
    private String code;
    private String name;

    public Faculty(String code, String name) {
        this.code = code;
        this.name = name;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public void setName(String name) {
        this.name = name;
    }

    public boolean isCode(String code) {
        return this.code.equals(code);
    }

    public boolean isName(String name) {
        return this.name.equals(name);
    }

    public boolean isFacultyNameContains(String name) {
        return this.name.contains(name);
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof Faculty other))
            return false;

        return this.code.equals(other.getCode());
    }

    @Override
    public String toString() {
        return String.format("%s %s", code, name);
    }
}
