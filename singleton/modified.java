//modified
import java.util.ArrayList;
public class Modified {
    private static Modified instance=null;
    private ArrayList<String> dataList;

    private Modified(){
        dataList = new ArrayList<>();
        System.out.println("Modified instance created");
    }

    public static Modified getInstance(){
        if(instance==null){
            instance=new Modified();
        }
        return instance;
    }

    public void addData(String data){
        dataList.add(data);
    }

    public ArrayList<String> getDataList(){
        return dataList;
    }

    public static void main(String[] args){
        Modified instance1=Modified.getInstance();
        instance1.addData("Hello");
        instance1.addData("World");

        Modified instance2=Modified.getInstance();
        System.out.println(instance2.getDataList());
    }
}