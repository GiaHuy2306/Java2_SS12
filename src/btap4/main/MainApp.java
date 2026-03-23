package btap4.main;

import btap4.model.Result;
import btap4.service.ResultService;

import java.util.ArrayList;
import java.util.List;

public class MainApp {
    public static void main(String[] args) {
        List<Result> list = new ArrayList<>();

        for (int i = 1; i <= 1000; i++) {
            list.add(new Result(i, "Blood Test", 4.5 + i));
        }

        ResultService service = new ResultService();

        long start = System.currentTimeMillis();

        service.insertBatch(list);

        long end = System.currentTimeMillis();

        System.out.println("Thời gian thực thi: " + (end - start) + " ms");
    }
}
