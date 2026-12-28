# Lab 02 - Answers

## In the lab

**Part 1.** Which line fails, and is it at compile time or at run time?

- My prediction: Line 12 fails when running, because the box holds an Integer and we cast it to a String. The compiler doesn't notice because get() returns an Object.
- What happened: It compiled and printed "Name: Sara", then crashed at run time on line 12 with a ClassCastException, because an Integer cannot be cast to a String.

**Part 3.** What does the compiler say when `max` has no bound, and why?

The compiler says "The method compareTo(T) is undefined for the type T". It is right because T can be any type, and not every type can be compared.

**Part 4.** Why does Java refuse to pass a `List<Integer>` to `sum(List<Number>)`?

- My prediction: No, because they are different list types.
- After the experiment: Java refused the call. If it was allowed, sum could run numbers.add(3.14) and put a Double inside a List<Integer>, which breaks the list's type.

## At home

**Q1.** Compiler message for the wrongly ordered pipeline, and what it means:

The compiler says "The method trim() is undefined for the type Integer". After the length step the value is an Integer, not a String, and Integer has no trim(). The compiler finds the wrong order before the program runs.

**Q2.** Why does `then` need its own type parameter `S`? Why is `R` not enough?

R is the type the pipeline gives now, but a new step can change it to a different type. S is the output type of the new step, so the result is a Pipeline<T, S>. With only R, every step would have to return the same type, and we could not go from String to Integer.

**Q3.** What would go wrong if `then` changed the current pipeline and returned `this`?

Two pipelines made from the same base would affect each other. For example, if base adds 1 and we call base.then(n -> n * 2), base itself would also double. Then base.execute(5) would return 12 instead of 6.

**Q4.** The `List<Transformer<?, ?>>` design: where is a cast needed, and what is lost?

They need a cast in execute, when they pass the result of one step to the next, and when they return the final result as R. The compiler can no longer check that the output of one step fits the input of the next. A wrong order would only fail at run time with a ClassCastException.
