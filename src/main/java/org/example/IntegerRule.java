package org.example;

public abstract class IntegerRule extends Rule<Integer> {
    protected IntegerRule(Integer ruleValue, String label) {
        super(ruleValue, label);
    }

    @Override
    public int compareTo(Rule<Integer> other) {
        int typeCompare = super.compareTo(other);
        if (typeCompare != 0) {
            return typeCompare;
        }

        return this.getRuleValue().compareTo(other.getRuleValue());
    }
}
