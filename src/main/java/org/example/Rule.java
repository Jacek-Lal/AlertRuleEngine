package org.example;

public abstract class Rule<T> implements Comparable<Rule<T>> {

    private final T ruleValue;
    private final String label;

    protected Rule(T ruleValue, String label){
        this.ruleValue = ruleValue;
        this.label = label;
    }

    protected abstract boolean evaluate(T value);

    public T getRuleValue() {
        return this.ruleValue;
    }

    public String getLabel() {
        return this.label;
    }

    @Override
    public int compareTo(Rule<T> other){
        return this.getClass().getSimpleName()
                .compareTo(other.getClass().getSimpleName());
    }
}
