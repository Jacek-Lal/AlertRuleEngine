# AlertRuleEngine

AlertRuleEngine is a small, extensible rules engine for values. The application evaluates input values against a set of rules 
(for example divisibility) and outputs the labels produced by matching rules.
If multiple rules match a value, the output combines multiple labels.
If no rule matches a value, the value itself is printed.

### Requirements
- Java 17+ 

### Quick start
Run using the Maven Wrapper (in project root):

```
./mvnw clean compile
./mvnw -q exec:java
```


### Usage

When the program starts it prompts for input:
- a single value, or
- a comma-separated list of values (e.g. `1,2,15`), or
- press Enter to use the default list (numbers from 1 to 20), or
- type `exit` to close the program.

Although the current example rules operate on integers, the engine is designed to evaluate arbitrary values - you can 
add rules that accept other types or custom predicates by creating new classes that extend the base rule abstractions.

### Example interaction

```
Type in an integer or comma separated integers OR
Click Enter to use default list (integers from 1 to 20) OR
Type "exit" to close the program

# input: 3,5,7,15,105
LOW
ADVISORY
WARN
LOWADVISORY
LOWADVISORYWARN
```