import java.io.*;
import java.util.*;

class Book implements Serializable
{
    int id;
    String name;
    String author;
    boolean issued;

    Book(int id,String name,String author,boolean issued)
    {
        this.id=id;
        this.name=name;
        this.author=author;
        this.issued=issued;
    }

    public String toString()
    {
        return id+","+name+","+author+","+issued;
    }
}

public class LibraryManagement
{
    static final String FILE_NAME="library.txt";
    static Scanner sc=new Scanner(System.in);

    public static void main(String args[])
    {
        while(true)
        {
            System.out.println("\n===== Library Management System =====");
            System.out.println("1. Add Book");
            System.out.println("2. View Books");
            System.out.println("3. Issue Book");
            System.out.println("4. Return Book");
            System.out.println("5. Search Book");
            System.out.println("6. Exit");

            System.out.print("Enter choice: ");
            int choice=sc.nextInt();

            switch(choice)
            {
                case 1: addBook(); break;
                case 2: viewBooks(); break;
                case 3: issueBook(); break;
                case 4: returnBook(); break;
                case 5: searchBook(); break;
                case 6: System.out.println("Exiting..."); return;
                default: System.out.println("Invalid Choice");
            }
        }
    }

    static void addBook()
    {
        try
        {
            FileWriter fw=new FileWriter(FILE_NAME,true);

            System.out.print("Enter Book ID: ");
            int id=sc.nextInt();
            sc.nextLine();

            System.out.print("Enter Book Name: ");
            String name=sc.nextLine();

            System.out.print("Enter Author Name: ");
            String author=sc.nextLine();

            fw.write(id+","+name+","+author+",false\n");
            fw.close();

            System.out.println("Book Added Successfully");
        }
        catch(Exception e)
        {
            System.out.println("Error: "+e);
        }
    }

    static List<Book> readBooks()
    {
        List<Book> list=new ArrayList<>();

        try
        {
            File file=new File(FILE_NAME);
            if(!file.exists())
                return list;

            BufferedReader br=new BufferedReader(new FileReader(file));
            String line;

            while((line=br.readLine())!=null)
            {
                String data[]=line.split(",");
                Book b=new Book(
                    Integer.parseInt(data[0]),
                    data[1],
                    data[2],
                    Boolean.parseBoolean(data[3])
                );
                list.add(b);
            }
            br.close();
        }
        catch(Exception e)
        {
            System.out.println(e);
        }
        return list;
    }

    static void writeBooks(List<Book> list)
    {
        try
        {
            FileWriter fw=new FileWriter(FILE_NAME,false);

            for(Book b:list)
            {
                fw.write(b.toString()+"\n");
            }
            fw.close();
        }
        catch(Exception e)
        {
            System.out.println(e);
        }
    }

    static void viewBooks()
    {
        List<Book> list=readBooks();

        if(list.isEmpty())
        {
            System.out.println("No Books Found");
            return;
        }

        for(Book b:list)
        {
            System.out.println("ID:"+b.id+
            " Name:"+b.name+
            " Author:"+b.author+
            " Issued:"+b.issued);
        }
    }

    static void issueBook()
    {
        List<Book> list=readBooks();

        System.out.print("Enter Book ID to Issue: ");
        int id=sc.nextInt();

        boolean found=false;

        for(Book b:list)
        {
            if(b.id==id)
            {
                if(!b.issued)
                {
                    b.issued=true;
                    System.out.println("Book Issued Successfully");
                }
                else
                {
                    System.out.println("Already Issued");
                }
                found=true;
            }
        }

        if(!found)
            System.out.println("Book Not Found");

        writeBooks(list);
    }

    static void returnBook()
    {
        List<Book> list=readBooks();

        System.out.print("Enter Book ID to Return: ");
        int id=sc.nextInt();

        boolean found=false;

        for(Book b:list)
        {
            if(b.id==id)
            {
                if(b.issued)
                {
                    b.issued=false;
                    System.out.println("Book Returned Successfully");
                }
                else
                {
                    System.out.println("Book Already Available");
                }
                found=true;
            }
        }

        if(!found)
            System.out.println("Book Not Found");

        writeBooks(list);
    }

    static void searchBook()
    {
        List<Book> list=readBooks();
        sc.nextLine();

        System.out.print("Enter Book Name to Search: ");
        String name=sc.nextLine();

        boolean found=false;

        for(Book b:list)
        {
            if(b.name.equalsIgnoreCase(name))
            {
                System.out.println("ID:"+b.id+
                " Name:"+b.name+
                " Author:"+b.author+
                " Issued:"+b.issued);
                found=true;
            }
        }

        if(!found)
            System.out.println("Book Not Found");
    }
}
