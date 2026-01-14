package mcp.computer.test;

import com.zrq.mcp.server.ComputerFunctionRequest;
import com.zrq.mcp.server.ComputerFunctionResponse;
import com.zrq.mcp.server.ComputerService;
import org.junit.jupiter.api.Test;

/**
 * @author zrq
 * @time 2026/1/14 17:02
 * @description
 */
public class ComputerMcpTest {

    @Test
    public void test1() {
        ComputerService service = new ComputerService();
        ComputerFunctionResponse response = service.queryConfig(new ComputerFunctionRequest());
        System.out.println("response = " + response);
    }
}
