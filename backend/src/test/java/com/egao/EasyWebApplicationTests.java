package com.egao;

import com.egao.common.module.push.service.PushMsgService;
import org.junit.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
public class EasyWebApplicationTests {

    @Autowired
    private PushMsgService pushMsgService;

    @Test
    public void contextLoads() {
    }

}
