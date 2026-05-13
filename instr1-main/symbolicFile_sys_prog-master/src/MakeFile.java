import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.util.Random;

public class MakeFile {
    String fileName = "random_symbols.txt";
    char[] xyz = {'x', 'y','z'};
    Debugger debugger;
    public MakeFile(Debugger debugger){
        this.debugger = debugger;
        this.debugger.Debug("MakeFile: Создан объект");
    }
    public void makeFile(int howMuchSymbols){
        File file = new File(fileName);
        if(!file.exists()){
            try{
                boolean created = file.createNewFile();
                debugger.Info("MakeFile: Создан файл random_symbols.txt");
                if(created){
                    FileWriter writer = new FileWriter(fileName);
                    writer.write(textForFile(howMuchSymbols));
                    debugger.Info("MakeFile: Произведена запись содержимого в random_symbols.txt");
                    writer.close();
                }else{
                    System.out.println("Ошибка: не удалось создать файл");
                    debugger.Error("MakeFile: Не удалось создать файл random_symbols.txt");
                }
            }catch(Exception e){
                System.out.println("Ошибка: "+e.getMessage());
                debugger.Error("MakeFile: "+e.getMessage());
            }
        }
    }
    private String textForFile(int howMuchSymbols){
        Random ran = new Random();
        StringBuilder text= new StringBuilder();
        for(int i = 0;i<howMuchSymbols; i++){
            text.append(xyz[ran.nextInt(0, 3)]);
        }
        debugger.Info("MakeFile: Сгенерировано содержимое для файла");
        return text.toString();
    }

    public void maxSimularSimbols(){
        int s1=0;
        int s2=0;
        int current = 0;
        int max = 0;
        try(BufferedReader fr = new BufferedReader(new FileReader(fileName))){
            while(s1 !=-1){
                s1 = fr.read();
                if(s1==s2){
                    current++;
                }else{
                    if (current > max) {
                        max = current+1;
                    }
                    current=0;
                }
                s2 = s1;
            }
        }catch(Exception e){
            System.out.println("Ошибка: "+e.getMessage());
            debugger.Error("MakeFile: "+e.getMessage());
        }
        debugger.Info("MakeFile: Произведён подсчёт максимальной последовательности одинаковых символов");
        System.out.println("Максимальная последовательность = "+max);
        debugger.Debug("MakeFile: Максимальная последовательность = "+max);
    }
}
