/*
 * Task 2 — ConcurrentModificationException Analysis
 *
 * 1. What is the exact cause?
 *
 * ConcurrentModificationException occurs when an ArrayList is structurally
 * modified while it is being iterated.
 *
 *
 * 2. What code pattern most likely triggered it?
 *
 * The likely pattern is removing an element directly from the same list
 * inside a for-each loop:
 *
 * for (Transaction transaction : transactions) {
 *     if (someCondition(transaction)) {
 *         transactions.remove(transaction);
 *     }
 * }
 *
 *
 * 3. Minimal safe fix:
 *
 * Use Iterator.remove() while iterating:
 *
 * Iterator<Transaction> iterator = transactions.iterator();
 * while (iterator.hasNext()) {
 *     Transaction transaction = iterator.next();
 *     if (someCondition(transaction)) {
 *         iterator.remove();
 *     }
 * }
 *
 */

public class Task2Analysis {
}