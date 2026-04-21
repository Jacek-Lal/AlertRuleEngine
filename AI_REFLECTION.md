### 1. Which AI tools did you use while working on this task? (e.g., ChatGPT, GitHub Copilot, Claude, none). If none, state that and skip questions 2-3.

I used only Claude when working on this task.

### 2. **Describe one interaction with AI that helped you.** Paste the prompt you gave and a summary of the response. Explain what you took from it and why it was useful.
#### Background:
I was at a point where my rules were already abstracted into an `abstract class Rule`. I was trying to 
unify my code in `Main` class to work for many different rule classes, but my `evaluateByRules` method didn't work for 
subclasses of `Rule<Integer>` and resulted in a compile-time error.

#### My prompt:
```
/ Main class pasted here for context /
java: incompatible types: java.util.List<org.example.GreaterThanRule> cannot be converted to java.util.List<Rule<Integer>>
```

#### Response summary:
Response explained that this is a generics invariance problem and suggested to use wildcard and change `List<Rule<Integer>>`
to `<List<? extends Rule<Integer>>` in method signature.

#### Key takeaways:
I used wildcard in method signature as suggested and code worked as intended. It also made this method work for any other rule type
when I later changed `Rule<Integer>` to `Rule<T>`. The most important takeaway from this is to use wildcards in parts of code that can
operate on many subclasses of some general class, which is particularly useful in engine-like designs.

### 3. **Describe one AI suggestion that you modified or rejected.** What did the AI suggest? Why didn't you use it as-is? What did you do instead?
#### Background:
My solution was already complete and working, but I wanted to explore some other ways I could approach rule abstraction
that I might have not thought about and possibly improve something.

#### My prompt:
```
/ Main class, Rule class and DivisibleByRule class pasted here /
this is my approach to abstract rules, what could be other approach for this task
```

#### Response summary:
Response suggested to use `@FunctionalInterface` along with lambda expressions to evaluate rules and a wrapper class
to include rule labels for more flexibility with less boilerplate code.

```
@FunctionalInterface
public interface Rule {
    boolean evaluate(int value);
}
public record LabeledRule(String label, Rule rule) {}

List<LabeledRule> rules = List.of(
    new LabeledRule("LOW",      value -> value % 3 == 0),
    new LabeledRule("ADVISORY", value -> value % 5 == 0)
);
```

#### Key takeaways:
Although the suggested approach would be correct for a trivial task with a small number of rules, I decided to stick with
a classic OOP approach with subclassing an abstract class to emphasize project name (RuleEngine),
context (measurement readings from sensors) and requirement from Stage 3 ("Design interfaces and/or classes that make 
the system open for extension"). It makes adding new rule classes for different types and implementing type-specific 
behavior straightforward.