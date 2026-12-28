# Week 4: Stacks and Counters (D = 0)

## Task 1. Break it
- Hidden `IntList` methods that a stack user should not see: `add(int x)`, `get(int i)`, `set(int i, int x)`, `removeLast()`.
- A `NumberStack` **has** an `IntList` (composition), because a stack only uses a list internally to store its elements and must restrict access to the top element.

## Task 3. Predictions (`Main1`, D = 0)
- `a.peek()` -> `5`
- `a.size()` -> `2`
- `b.size()` -> `1`
- `h.getLast()` -> `B: push 40`
- `b.peek()` -> `5`
- `h.getLast()` -> `B: push 5`
- `h.getCount()` -> `5`

## Task 4. Output (`Main2`, D = 0)
- `Counter: 1`
- `StepCounter: 10`
- `LimitedCounter: 1 of 3`
- `Counter: 6`
- `StepCounter: 60`
- `LimitedCounter: 3 of 3`

## Task 5. Predict on paper
- Output of `new C().hi();` -> `ABCab`
- Direct superclass of `C`: `B`
- Indirect superclasses of `C`: `A`, `Object`

## Task 6. Break it on purpose
1. Delete `super(start);`: `Counter` has no no-argument constructor, so Java cannot insert an implicit `super()` call.
2. Use `value` instead of `getValue()`: `value` is `private` in `Counter`, so `LimitedCounter` cannot access it directly.
3. Rename `increment()` to `Increment()` with `@Override`: `Counter` does not have a method named `Increment()` (Java is case-sensitive), so `@Override` fails.
4. Remove `public` before `void increment()`: You cannot reduce the visibility of an overridden method (`public` cannot be narrowed to package-private).
