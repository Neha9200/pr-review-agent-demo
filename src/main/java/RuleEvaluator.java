public class RuleEvaluator {

    private Boolean isActive;

    public boolean evaluate(Boolean flag) {
        // Bug: unboxing a null Boolean throws NPE
        if (flag) {
            return true;
        }
        return false;
    }

    public Boolean getIsActive() {
        return isActive;
    }
}