/*
What is the need of File Handling ?

==> As we know variables are used to store some meaningful value in our program but once the execution of the program
   is over, now we can't get those values so to hold those values permanently in our memory we use files.
==> Files are stored in the secondary storage devices so, we can use/read the data stored in the file anytime according to
    our requirement.
==> In order to work with File system java software people has provided number of predefined classes like File,
    FileInputStream, FileOutputStream and so on. All these classes are available in java.io package. We can read and
    write the data in the form of Stream.


Streams in java :
A Stream is nothing but flow of data or flow of characters to both the end.
Stream is divided into two categories
1) byte oriented Stream :-
   It used to handle characters, images, audio and video file in binary format.
2) character oriented Stream :-
It is used to handle the data in the form of characters or text.

  Now byte oriented or binary Stream can be categorized as "InputStream" and "OutputStream". input streams are
  used to read or receive the data where as output streams are used to write or send the data.
  Again Character oriented Stream is divided into Reader and Writer.
  Reader is used to read() the data from the file
  where as Writer is used to write the data to the file.
All Streams are represented by classes in java.io package.
InputStream is the super class for all kind of input operation where as OutputStream is the super class for all
kind of output Operation for byte oriented stream.
Where as Reader is the super class for all kind reading operation where as Writer is the super class for all kind
of writing operation in character oriented Stream.
File :
File :
It is a predefined class in java.io package through which we can create file and directory. By using this class we can
verify whether the file is existing or not.
File f = new File("abc.txt");
The above statement will not create any file, It actually create the file object and perform one of the following two task.
a) If abc.txt does not exist, It will not create it
b) if abc.txt does exist, the new file object will be refer to the referenec variable f
Now if the file does not exist then to create the file and verify whether file is existing or not, we should use the
following two methods :
1) public boolean exists() : Will verify whether file is existing or not and based on that, It will return true or
false.
2) public boolean createNewFile() : Will Create a new file only if file is not available, if file is already available
then return false.
File class has also a predefined method called getName(), to get the name of the file.


FileInputStream: reads raw bytes from a file.
FileOutputStream: writes raw bytes to a file.
BufferedInputStream / BufferedOutputStream: use buffering for faster performance.
ByteArrayInputStream: reads data from a byte array as if it were an input stream.
ByteArrayOutputStream: writes data into a byte array, which grows automatically.



Character Stream
The two main abstract classes for character streams are:

Reader: Base class for all character-based input streams (reading).
Writer: Base class for all character-based output streams (writing).
Since abstract classes cannot be used directly, we use their implementation classes to perform actual I/O operations.

FileReader: reads characters from a file.
FileWriter: writes characters to a file.
BufferedReader: reads text efficiently using buffering; also provides readLine() for reading lines.
BufferedWriter: writes text efficiently using buffering.
StringReader: reads characters from a string.
StringWriter: writes characters into a string buffer.

 */

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Scanner;

public class basicFilehandling {
    public static void main(String[] args) {
//        try {
//            File f = new File("C:\\Users\\new\\fileio.txt");
//            if (f.exists())
//                System.out.println("File is existing");
//
//            else {
//                System.out.println("File is not existing");
//            }
//
//            if (f.createNewFile())
//            {
//                System.out.println("File created: " +f.getName());
//            }
//            else
//            {
//                System.out.println("File is already existing. ............................................ ");
//            }
//        }
//        catch (IOException e)
//        {
//        System.err.println(e);
//        }




        // Reading File
        try {
            File Obj = new File("C:\\Users\\new\\fileio.txt");
            Scanner Reader = new Scanner(Obj);

            // Traversing File Data
            while (Reader.hasNextLine()) {
                String data = Reader.nextLine();
                System.out.println("rtyuiop"+data);
            }

            Reader.close();
        }

        // Exception Cases
        catch (FileNotFoundException e) {
            System.out.println("An error has occurred.");
            e.printStackTrace();
        }
   }
}
