package UI;

import javax.swing.*;

public class registerJFrame extends JFrame {
    //注册
    public registerJFrame()
    {
        this.setSize(488,430);
        this.setTitle("拼图游戏 注册");
        //显示在上层
        this.setAlwaysOnTop(true);
        //居中
        this.setLocationRelativeTo(null);
        //进程关闭
        this.setDefaultCloseOperation(3);
        //显示
        this.setVisible(true);
    }
}
