Bu repoda claudetan yardım alarak kendi başıma todolist yapmaya çalışıyorum. Switch ve while yapısını oturtmaya çalışıyorum. Ayrıca OOP'yi benimsemeye çalışıyorum.

## Çalıştırma

```bash
javac -d out src/*.java
java -cp out App
```

## Testler

JUnit gerektirmez, düz Java ile çalışır:

```bash
javac -encoding UTF-8 -d out src/*.java test/*.java
java -cp out TodoListTest
```

Çıktının sonunda `17 passed, 0 failed` görmelisin.
