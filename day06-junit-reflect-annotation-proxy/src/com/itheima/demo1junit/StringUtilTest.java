package com.itheima.demo1junit;

import org.junit.Assert;
import org.junit.Test;

public class StringUtilTest {

    // 测试方法
    //必须是public，无参， void
    //必须添加@Test注解
    @Test
    public void testPrintNumber() {
        StringUtil.printNumber("张三abc");
        StringUtil.printNumber("");
        StringUtil.printNumber(null);
    }
    @Test
    public void testGetMaxIndex() {
        System.out.println(StringUtil.getMaxIndex("abcdefg"));
        System.out.println(StringUtil.getMaxIndex(""));
        System.out.println(StringUtil.getMaxIndex(null));

        //做断言
        Assert.assertEquals("测试失败",6, StringUtil.getMaxIndex("abcdefg"));
        Assert.assertEquals("测试失败",-1, StringUtil.getMaxIndex(""));
        Assert.assertEquals("测试失败",-1, StringUtil.getMaxIndex(null));
    }
}
