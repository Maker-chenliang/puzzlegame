package UI;

import javax.swing.*;
import javax.swing.border.BevelBorder;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.util.Random;

public class GameJFrame extends JFrame implements KeyListener, ActionListener {
    public GameJFrame() {
        //初始化
        initJFrame();
        //初始化菜单
        initJMenubar();
        //添加图片
        initImage();
        //显示
        this.setVisible(true);
    }

    JMenuItem replay = new JMenuItem("重新游戏");
    JMenuItem relogin = new JMenuItem("重新登录");
    JMenuItem closegame = new JMenuItem("关闭游戏");
    JMenuItem account = new JMenuItem("公众号");
    JMenuItem girl = new JMenuItem("美女");
    JMenuItem animal = new JMenuItem("动物");
    JMenuItem sport = new JMenuItem("运动");

    String path = "image\\animal\\animal3\\";
    int x = 0, y = 0;
    int win[][] = {{1, 2, 3, 4}, {5, 6, 7, 8}, {9, 10, 11, 12}, {13, 14, 15, 0}};
    int step1 = 0;

    public int[][] sort() {
        int arr1[] = {0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15};
        Random u = new Random();
        for (int i = 0; i < 16; i++) {
            int j = u.nextInt(arr1.length);
            int temp = arr1[i];
            arr1[i] = arr1[j];
            arr1[j] = temp;
        }

        int arr2[][] = new int[4][4];
        for (int i = 0; i < 16; i++) {
            if (arr1[i] == 0) {
                x = i / 4;
                y = i % 4;
            }
            arr2[i / 4][i % 4] = arr1[i];

        }
        return arr2;
    }

    int arr3[][] = sort();

    private void initImage() {
        //int number = 1;
        this.getContentPane().removeAll();
        if (vitory()) {
            JLabel win = new JLabel(new ImageIcon("image/win.png"));
            win.setBounds(203, 283, 197, 73);
            this.getContentPane().add(win);
        }
        JLabel setp = new JLabel("步数" + step1);
        setp.setBounds(50, 30, 100, 20);
        this.getContentPane().add(setp);

        for (int j = 0; j < 4; j++) {
            for (int i = 0; i < 4; i++) {
                ImageIcon icon = new ImageIcon(path + arr3[j][i] + ".jpg");
                JLabel jLabel = new JLabel(icon);
                jLabel.setBounds(105 * i + 83, 105 * j + 134, 105, 105);
                //this.add(jLabel);
                jLabel.setBorder(new BevelBorder(1));
                this.getContentPane().add(jLabel);
                //number++;
            }
        }
        JLabel background = new JLabel(new ImageIcon("image\\background.png"));
        background.setBounds(40, 40, 508, 560);
        this.getContentPane().add(background);
        this.getContentPane().repaint();
    }

    private void initJFrame() {
        this.setSize(603, 680);
        this.setTitle("拼图游戏1.0");
        //显示在上层
        this.setAlwaysOnTop(true);
        //居中
        this.setLocationRelativeTo(null);
        //进程关闭
        this.setDefaultCloseOperation(3);
        this.setLayout(null);
        this.addKeyListener(this);
    }

    private void initJMenubar() {
        JMenuBar jmenubar = new JMenuBar();
        JMenu funtion = new JMenu("功能");
        JMenu aboutme = new JMenu("关于我们");
        JMenu changepi = new JMenu("更换图片");
        funtion.add(changepi);
        funtion.add(replay);
        funtion.add(relogin);
        funtion.add(closegame);
        changepi.add(sport);
        changepi.add(animal);
        changepi.add(girl);
        aboutme.add(account);
        replay.addActionListener(this);
        relogin.addActionListener(this);
        closegame.addActionListener(this);
        account.addActionListener(this);
        girl.addActionListener(this);
        animal.addActionListener(this);
        sport.addActionListener(this);

        jmenubar.add(funtion);
        jmenubar.add(aboutme);
        this.setJMenuBar(jmenubar);
    }

    @Override
    public void keyTyped(KeyEvent e) {

    }

    @Override
    public void keyPressed(KeyEvent e) {
        int code = e.getKeyCode();
        if (code != 65) {
            return;
        } else {
            this.getContentPane().removeAll();
            JLabel all = new JLabel(new ImageIcon(path + "all.jpg"));
            all.setBounds(83, 134, 420, 420);
            this.getContentPane().add(all);
            JLabel background = new JLabel(new ImageIcon("image\\background.png"));
            background.setBounds(40, 40, 508, 560);
            this.getContentPane().add(background);
            this.getContentPane().repaint();

        }
    }

    @Override
    public void keyReleased(KeyEvent e) {
        if (vitory() == true) {
            return;
        }
        int code = e.getKeyCode();

        if (code == 37) {
            if (y == 0) {
                return;
            }
            System.out.println("向左移动");
            arr3[x][y] = arr3[x][y - 1];
            arr3[x][y - 1] = 0;
            step1++;
            y--;
            initImage();
        } else if (code == 38) {
            if (x == 0) {
                return;
            }
            System.out.println("向上移动");
            arr3[x][y] = arr3[x - 1][y];
            arr3[x - 1][y] = 0;
            step1++;
            x--;
            initImage();
        } else if (code == 39) {
            if (y == 3) {
                return;
            }
            System.out.println("向右移动");
            arr3[x][y] = arr3[x][y + 1];
            arr3[x][y + 1] = 0;
            step1++;
            y++;
            initImage();
        } else if (code == 40) {
            if (x == 3) {
                return;
            }
            System.out.println("向下移动");
            arr3[x][y] = arr3[x + 1][y];
            arr3[x + 1][y] = 0;
            step1++;
            x++;
            initImage();
        } else if (code == 65) {
            initImage();
        } else if (code == 87) {
            arr3 = new int[][]
                    {
                            {1, 2, 3, 4},
                            {5, 6, 7, 8},
                            {9, 10, 11, 12},
                            {13, 14, 15, 0}
                    };
            initImage();
        }

    }

    public boolean vitory() {
        for (int i = 0; i < win.length; i++) {
            for (int j = 0; j < win.length; j++) {
                if (arr3[i][j] != win[i][j]) {
                    return false;
                }
            }

        }
        return true;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        Random u = new Random();
        int i = u.nextInt(1, 14);
        Object objects = e.getSource();
        if (objects == replay) {
            System.out.println("重新游戏");
            arr3 = sort();
            step1 = 0;
            initImage();
        }
        if (objects == relogin) {
            System.out.println("重新登录");
            this.setVisible(false);
            new LoginJFrame();
        }
        if (objects == closegame) {
            System.out.println("关闭游戏");
            System.exit(0);
        }
        if (objects == account) {
            System.out.println("公众号");
            JDialog jDialog = new JDialog();
            JLabel jLabel = new JLabel(new ImageIcon("image/about.png"));
            jLabel.setBounds(0, 0, 258, 258);
            jDialog.getContentPane().add(jLabel);
            jDialog.setSize(344, 344);
            jDialog.setAlwaysOnTop(true);
            jDialog.setLocationRelativeTo(null);
            jDialog.setModal(true);
            jDialog.setVisible(true);
        }
        if (objects == girl) {

            System.out.println("美女");
            this.path = "image/girl/girl" + i + "/";
            arr3 = sort();
            step1 = 0;
            initImage();
        }
        if (objects == animal) {
            System.out.println("动物");
            this.path="image/animal/animal"+i+"/";
            arr3 = sort();
            step1 = 0;
            initImage();
        }
        if(objects==sport)
        {
            System.out.println("运动");
            this.path="image/sport/sport"+i+"/";
            arr3 = sort();
            step1 = 0;
            initImage();
        }
    }
}
