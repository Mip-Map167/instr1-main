public class Main {
    public static void main(String[] args) {
        Debugger debugger = new Debugger(4);
        debugger.Debug("Main: Программа запущена");
        MakeFile mf = new MakeFile(debugger);
        mf.makeFile(150);
        mf.maxSimularSimbols();
        debugger.Debug("Main: Программа завершена");
        debugger.Finish();
    }
}