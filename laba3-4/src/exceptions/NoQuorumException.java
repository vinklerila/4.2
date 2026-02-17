package exceptions;

public class NoQuorumException extends Exception {
    private final int required;
    private final int present;

    public NoQuorumException(int required, int present) {
        this.required = required;
        this.present = present;
    }

    @Override
    public String getMessage() {
        return "Недостаточно участников для кворума: требуется " + required + ", присутствует " + present + ".";
    }

    public int getRequired() {
        return required;
    }

    public int getPresent() {
        return present;
    }
}
