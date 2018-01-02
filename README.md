# Iterator in Java

**Pattern type:** Behavioral (GoF).

A playlist exposes ordered traversal through Iterable. Each iterator owns its position.

## Design tradeoff

Clients can use a for-each loop and traverse independently. This immutable playlist copies its input.

## Big O complexity

Construction costs O(n) time and space. Each iterator uses O(1) space and O(1) time per step.

## Run the example and tests

```sh
javac IteratorExample.java PatternTest.java
java IteratorExample
java -ea PatternTest
```

Example output

```text
Intro
Finale
```
