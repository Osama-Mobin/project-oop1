package File;

import Entity.*;
import java.io.*;
import java.util.*;

public class FileIO 
{

    
    public static void loadFromFile(EventRegistration[] regs) 
	{
        try 
		{
            Scanner sc = new Scanner(new File("./File/EventRegistrations.txt"));
            int idx = 0;

            while (sc.hasNextLine() && idx < regs.length) 
			{
                String data[] = sc.nextLine().split(";");
                regs[idx++] = new EventRegistration(data[0], data[1], data[2], data[3], data[4], data[5]);                        
                 
            }
            sc.close();
        }
        catch (Exception e) 
		{
            System.out.println("Load Error: " + e.getMessage());
        }
    }

    
    public static void saveChangesInFile(EventRegistration[] regs) 
	{
        try {
            FileWriter writer = new FileWriter(new File("./File/EventRegistrations.txt"));

            for (EventRegistration r : regs) 
			{
                if (r != null) 
				{
                    writer.write(r.getId() + ";" + r.getName() + ";" + r.getEmail() + ";" + r.getPhone() + ";" + r.getEvent() + ";" + r.getTicket() + "\n");
                     
                }
            }
            writer.close();
        }
        catch (IOException e) 
		{
            System.out.println("Save Error: " + e.getMessage());
        }
    }
}
