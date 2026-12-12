Switch expression is gets its type in a **very similar fashion** to conditional expressions.

So if all the types in all the cases are identical, that will be the **type of the switch expression**.

else : determine if all cases are one of : boolean , numeric , or reference.

if they are **Boolean** then will we will end up with a primitive **Boolean (boolean)**.

**For numeric** --> smallest primitive type that holds all results.

**For references** --> nearest common ancestor class + common interfaces.

Type of null in Expressions : a conditional or switch expression can produce a null value.

In conditional expression , the resulting type is simply the type of the other branch.

In a switch expression , null behaves **as a reference type that's assignment compatible** with other reference types and as if it implements interfaces.

Quick Question?

```Java
var x = switch(null){
  case null -> null ; 
  case String s when s.equals("") -> "",
  default -> 3; 
};
```

**Casting**

casts creates an **intermediate expression** : 

With ( approximately ) the same value.

A different ( but related ) type.

the resulting expression has typically approximately the same value.

Prefix an expression with a type in parentheses : 

(int) 3.2
