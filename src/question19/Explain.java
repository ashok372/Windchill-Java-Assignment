package question19;

public class Explain {
}

/*Issue in the Code
The issue was that the code used == to compare the String "RELEASED".
In Java, == checks whether both variables refer to the same object,
not whether the text is the same. Because of this, the comparison may fail
 even if the state is "RELEASED".
 */


/*How I Fixed It

I replaced == with .equals(). The .equals() method compares the actual text inside the
.So it correctly checks whether the part state is "RELEASED" and prints only the
released parts.
 */