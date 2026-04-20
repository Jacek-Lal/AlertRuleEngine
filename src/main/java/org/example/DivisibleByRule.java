package org.example;

class DivisibleByRule extends IntegerRule {

    DivisibleByRule(int ruleValue, String label) {
        super(ruleValue, label);
    }

    @Override
    public boolean evaluate(Integer value) {
        return value % this.getRuleValue() == 0;
    }
}
