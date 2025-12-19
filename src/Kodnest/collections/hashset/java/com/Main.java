package Kodnest.collections.hashset.java.com;
import java.util.Objects;
public class Main {
int roll;
String name;


void introduce() {
	System.out.println("The student of the class " + roll + " name is : " + name);
}

@Override
public boolean equals(Object obj) {
	if(this == obj) {
		return true;
	}
	if (obj == null || getClass() != obj.getClass()) {
		return false;
}
	Main o = (Main)  obj;
	return roll == o.roll  && name.equals(o.name);
	
}

@Override
public int hashCode() {
return Objects.hash(name, roll);
}
}