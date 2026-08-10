# Task 2 — ConcurrentModificationException Analysis

## 1. What is the exact cause of ConcurrentModificationException in Java?

The exception occurs when an ArrayList is structurally modified while it is being iterated, for example by using add() or remove() directly on the same list during iteration.

## 2. What code pattern at line 142 most likely triggered this error?

The most likely pattern is removing an element directly from the list while iterating over it:

```java
for (Transaction transaction : transactions) {
    if (someCondition(transaction)) {
        transactions.remove(transaction);
    }
}
```

The ArrayList iterator detects that the list was modified outside the iterator and throws ConcurrentModificationException.

## 3. Provide the minimal code change that resolves this safely.

Use an Iterator and remove elements through iterator.remove():

```java
Iterator<Transaction> iterator = transactions.iterator();

while (iterator.hasNext()) {
    Transaction transaction = iterator.next();

    if (someCondition(transaction)) {
        iterator.remove();
    }
}
```

This safely performs the modification through the iterator being used for iteration.
