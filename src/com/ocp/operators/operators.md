Java Operators and Precedence
The precedence order for most of Java Operators is not a key feature of exam questions , but it's good idea to have at least a passing familiarity with some of the key points, **notably** that multiplicative operators , multiply , divide and remainder in particular 	, **will be executed before** addition and subtraction.

| Postfix             | ++ --                                                                          |
| ------------------- | ------------------------------------------------------------------------------ |
| Prefix / unary      | ++ -- ( +,- ,~(bitwise inversion operator), ! : unary  )                    |
| Multiplicative      | * / %                                                                          |
| Additive            | + -                                                                            |
| Shift               | << >> >>>                                                                      |
| Relational          | < > <= => instanceof                                                           |
| Equality            | == !=                                                                          |
| Bitwise and logical | & ^ (pipe symbole) &&  ( or with pipe symbol ) ( precedence left to right ) |
| Conditional         | ? :                                                                            |
| Assignment          | = += -= *= /= %= &= ^= pipe_symbol= <<= >>=  >>>=                            |

~ : will invert all the binary digits in a values representation.

! : should be contrasted with bitwise negation operator , because this one only works on logical values.

% : remainder operator sometimes wrongly called the modulus operator.

**Shift operators:** those ones will shift left or shift right in an arithmetic kind of sense, so each shift to the left will double the value that you have , as long as we don't take any notice of overflow and each shift to the right will have a numerical value. BUT again these things , when they're running on integer values , you will lose all the fractional parts , so there's somewhat approximate in that respect. three greater than symbols create for us the unsigned right shift. know that what this does is to move the bits of a binary representation to the right , and if you had a negative number , which would have a one bit in the most significant digit position , indicating that it's negative , that will not propagate in the usual way, the result will be that a negative number shifted with this unsigned right shift will immediately become a positive number that has no obvious correlation numerically with the value that we started out with.

**instanceof :** is reasonably well understood , it allows you to determine whether the object at the end of a reference , that is to say the type that is actually referred to , not the type of the reference expression itself , whether that is assignment compatible to some particular type that you can specify at compile time. notice the right hand side of instance of cannot be a variable , it must simply be the name of a type in a form that is meaningful to the compiler. ( smthing like String ( java.lang.string ) not string.class or double quotes  )

In Java , as was the case in C++ , when you perform an assignment , you're actually creating an expression which has a value.

Three key concepts:

* Expressions
* L-values
* Side effects

The simplest notion of a pure expression is something like **2 plus 3** ; in fact *2 itself is a literal expression and so is 3*. But when we think of expressions , we tend to think of things that have operations going on inside of them.

the important thing ( 2 + 3 = 5 ) is that this has a value and it has a type which in this case would be int. But **doesn't have storage** ; that is a way of saying you cannot assign to it.

it has its value and that's where things end.To try to clarify what i mean by that , let's consider another form of expression , such as the element at index 3 of an array.

array[3] : this has a value and a type , but it does imply storage and we can assign to it. clearly this is not the only form of expression that we can assign to.

at the very least we can also assign two simple variable.in other words , these kinds of expressions actually refer to storage and we can therefore write to them.the fact that we can assign to it, this assignability is what makes it an L value. The L in L value simply stands for the left side of an assignment , so **things** to which we can assign.

A third point is about side effects. some expressions actually alter stored values.clearly a simple assignment like x = 3 puts the value 3 into that L value expression x variable.BUT also if we take something on the lines of the pre-increment operator plus plus i , we are changing the value in **i** and these are known **as side effects.**

Notice though that to have a side effect there must be an **L value**, not just an **expression**.that is going to be modified by that side effect.

Quick Questions :

what happens ?

int i = 99;

sout(++i) // output 100 : the reason for this is that plus plus i increments the value of i , that's **the side effects** and does so before the plus plus i overall expression gives its value up. therefore the value of i has been changed before it is used to provide the value of the overall expression and we get 100.

sout(i++) // 99 : the reasoning is that the overall expression i + + gets its value from i before **the side effects has occured**.so after the printing the value of i will indeed be 100 but at the instant where the expression i + + is evaluated that expression takes the unchanged or the pre-change value of i.

sout(++i++) : does not compile : this plus plus i is a valid expression but it is not an L value. i is the L value but plus plus i is simply an expression and in order to apply the second plus plus we have to have an L value. Since we don't have an L value that second plus plus doesn't work.

Now let's take a moment and think about operand evaluation. Operands in Java are evaluted from left to right but this is done before we apply the operation.Side effects take place during the operand's evalutation.

What happens ?

```Java
int x = 1;
int z;
try {
  z = 100 / x++ ; 
}catch( Exception e ) {
  System.out.println('bang')
}
System.out.println(x);
```

**The Remainder Operator :**

Java uses **%** as the remainder operator. remainder is not "mod / modulus", in some others languages do in facts  use % to represent modulus operation.perhaps unfortunately does a lot of communality between these two operations. in effects if we have positive numbers we will get the same values from either , so 7 %( remainder ) 4 gives us 3 but 7 mod 4 also gives us 3.

What we find is that when we **use negative numbers** , we will get different results from the two types of operations.

The four situations using the remainder operators

```Shell
jshell$> 7 % 3 => 1
```

we know that we can divide 3 into 7 ( 7 / 3 )  , get 2 , and 1 left over.

```Shell
jshell$>-7 % 3 // we get -1
jshell$>7 % -3 // we get 1
```

what you'll notice is that the remainder operator takes a sign which comes from the left-hand operand and completely ignores the right-hand operand's sign.

if you're using a modulus type operation, the sign will come from the right-hand side.

**Question : what happens ?**

```Java
int [] ai = {0,1,2,3};
int idx = (int)(Math.random() * 101) - 50;
System.out.println(ia[idx % ai.length]);
```

in this case , we will sometimes get an array index out of bounds exception. ( ArrayIndexOutOfBoundsException )

**Equality Testing Operators**

Java tests expression equality using == and !=

* This works with primitives expressions.
* Less useful with reference types.

The reason being that when you use equals equals to compare **two reference type expressions**, you will find out whether both **references refer to the same object in memory**. That's not a useless test to make , but it's not often the one that you actually thought you wanted. Remember that the object equals method is intended for this purpose , but that the inherited equals method from java.lang.object, if it's not overridden, it is effectively equivalent to using the equals equals operator. The goal , of course , is the dot equals method , when overridden , will provide an equivalence type test. But be very careful . there are a lot of situations where the dot equals method is not overriden that you might expect it would be. A classic example *is the String builder* , which does not override that. In general , ***mutable data types in Java's API usually do not override*** the equals method.

**Short - circuit Evaluation**

* true **or** anything ---> **true**
* false **and** anything ---> **false**

=> These two identities are embedded into the behavior of the double ampersand ( && ) and double vertical ( pipe pipe )

By contrast , the single ampersand and single vertical bar operators , which are the bitwise AND and OR operators , will always evaluate both operands without regard to whether a short circuit might be possible. These , by the way , will work on Boolean values , even though they are also capable of working on numeric values.

**Assignment :**

Assignment in Java has value. The expression value is whether value is assigned.

x = 99 [ Assignment itself can be thought of as a side effect ]

**Assignment Operators :**

Java's assignments are operators that form an expression. As a side effect they modify an L Value.

When combined with an operation , assignment takes the form

```
<l-value> <op> = <expression> and all translate to <l-value> = <l-value> <op> <expression> except that l-value is evaluated only once.
```

=> plus plus , regardless of whether it's the pre-increment or the post-increment , has the highest of any of those , followed by multiplication , followed by the minus operation , followed by the equality [ ++, * , - , == , = ]

**Question :**

**What happens ?**

```Java
int x = 10;
System.out.println(x++);
System.out.println(++x);
```

```Java
String s1 = "Hello "
String s2 = new String("Hello")
System.out.println(s1 == s2)
```

It will out false ; Hello is a literal string , which will exist somewhere in memory. However , anytime that we use the new keyword in Java, there are only two possible outcomes.we either **create a brand new object of exactly the specified type** , or **we throw an exception.** in this case we have a new object , and that means that the location it is created at in memory must be a different location from any other object that has existed up to this point. Because of that , comparing the locations in memory of those two things must be false.

```Java
int [] ia1 = {0,1,2,3};
int [] ia2 = {10, 20, 30, 40};
int [] ia  = ia1;
int x = 0;
System.out.println((ia=ia2)[x=3]); // 40
```
