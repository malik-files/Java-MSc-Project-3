To run the program (from terminal) use the commands from root (CS5001-p3/) otherwise run from an IDE

///Copied source from a stack overflow post titled "Java: How can I compile an entire directory structure of code ?"
///Accesible here: https://stackoverflow.com/questions/4764768/java-how-can-i-compile-an-entire-directory-structure-of-code#comment60554313_4765023 
///Poster: euphoria83
///Last accessed: 29/11/25


Commands:

javac $(find . -name "*.java")
java -cp ./src main.MVCMain

