import java.io.File;
import java.io.FileWriter;
import java.time.Instant;

public class Debugger {
    String fileName = "debug_file.txt";
    File file = new File(fileName);
    FileWriter writer;
    int level;
    public Debugger(int level){
        if(!file.exists()){
            try{
                file.createNewFile();
                writer = new FileWriter(fileName);
            }catch(Exception e){
                System.out.println("Ошибка: "+e.getMessage());
            }
        }else{
            try{
                writer = new FileWriter(fileName);
            }catch(Exception e){
                System.out.println("Ошибка: "+e.getMessage());
            }
        }
        this.level = level;
    }

    public void Debug(String text){
        if(level>=4){
            try{
                Instant now = Instant.now();
                writer.write(now+" DEBUG "+text+"\n");
            }catch(Exception e){
                System.out.println("Ошибка: "+e.getMessage());
            }
        }
    }

    public void Info(String text){
        if(level>=3){
            try{
                Instant now = Instant.now();
                writer.write(now+" INFO "+text+"\n");
            }catch(Exception e){
                System.out.println("Ошибка: "+e.getMessage());
            }
        }
    }

    public void Warn(String text){
        if(level>=2){
            try{
                Instant now = Instant.now();
                writer.write(now+" WARN "+text+"\n");
            }catch(Exception e){
                System.out.println("Ошибка: "+e.getMessage());
            }
        }
    }

    public void Error(String text){
        try{
            Instant now = Instant.now();
            writer.write(now+" ERROR "+text+"\n");
        }catch(Exception e){
            System.out.println("Ошибка: "+e.getMessage());
        }
    }

    public void Finish(){
        try{
            writer.close();
        }catch(Exception e){
            System.out.println("Ошибка: "+e.getMessage());
        }
    }
}
