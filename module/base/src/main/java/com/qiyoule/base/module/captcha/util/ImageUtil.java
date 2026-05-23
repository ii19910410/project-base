package com.qiyoule.base.module.captcha.util;

import cn.hutool.core.codec.Base64Encoder;
import lombok.Data;
import lombok.experimental.Accessors;

import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.Base64;
import java.util.Random;
import java.util.List;
/**
 * 图片操作工具类
 * @author huwei
 * @date 2023/9/19 14:07
 */
public class ImageUtil {

    /**
     * 字体高度
     */
    private static int FONT_HEIGHT = 30;
    /**
     * 图片类型
     */
    private static final String IMAGE_TYPE = "png";

    /**
     * base64 字符串转图片
     * @param base64
     * @return
     */
    public static BufferedImage base64ToImageDefaultNull(String base64) {
        try {
            Base64.Decoder decoder = Base64.getDecoder();
            byte[] bytes = decoder.decode(base64);
            ByteArrayInputStream inputStream = new ByteArrayInputStream(bytes);
            BufferedImage bufferedImage = ImageIO.read(inputStream);
            inputStream.close();
            return bufferedImage;
        } catch (IOException e) {
            //转化失败
            e.printStackTrace();
        }
        return null;
    }

    /**
     * 图片转字节数组
     * @param image
     * @return
     */
    public static byte[] imageToByteArray(BufferedImage image){
        return imageToByteArray(image ,IMAGE_TYPE);
    }

    /**
     * 图片转字节数组
     * @param image
     * @param imageType 图片类型
     * @return
     */
    public static byte[] imageToByteArray(BufferedImage image ,String imageType){
        try{
            ByteArrayOutputStream os = new ByteArrayOutputStream();
            ImageIO.write(image ,imageType ,os);
            byte[] bytes = os.toByteArray();
            os.close();
            return bytes;
        } catch (Exception e){ }
        return null;
    }

    /**
     * 图片转base64
     * @param image
     * @return
     */
    public static String imageToBase64(BufferedImage image){
        return imageToBase64(image ,IMAGE_TYPE);
    }

    /**
     * 图片转base64
     * @param image
     * @param imageType
     * @return
     */
    public static String imageToBase64(BufferedImage image ,String imageType){
        byte[] bytes = imageToByteArray(image ,imageType);
        if(bytes == null){
            return null;
        }
        return Base64Encoder.encode(bytes);
    }

    /**
     * <p>旋转图片</p>
     * <p>只能输出png图片，输出jpg图片错误</p>
     * @param originalImage 原始图片
     * @param angle 旋转角度
     * @return
     */
    public static BufferedImage rotateImage(BufferedImage originalImage , int angle){
        //做360度限定处理
        angle = angle % 360;
        // 创建一个新的画布，大小为原始图片对角线的长度
        int canvasSize = (int) Math.ceil(Math.sqrt(originalImage.getWidth() * originalImage.getWidth() + originalImage.getHeight() * originalImage.getHeight()));
        BufferedImage canvas = new BufferedImage(canvasSize, canvasSize, BufferedImage.TYPE_INT_ARGB);

        // 获取画布的中心坐标
        int centerX = canvasSize / 2;
        int centerY = canvasSize / 2;

        // 创建一个 Graphics2D 对象并将原始图片绘制到画布的中心位置
        Graphics2D g2d = (Graphics2D) canvas.getGraphics();
        g2d.setClip(new java.awt.geom.Ellipse2D.Float(0, 0, canvasSize, canvasSize));
        g2d.translate(centerX, centerY);
        // 设置旋转角度，这里是45度
        g2d.rotate(Math.toRadians(angle));
        g2d.drawImage(originalImage, -originalImage.getWidth() / 2, -originalImage.getHeight() / 2, null);
        g2d.dispose();

        // 裁剪画布中的旋转图片为原始尺寸
        int x = (canvasSize - originalImage.getWidth()) / 2;
        int y = (canvasSize - originalImage.getHeight()) / 2;
        return canvas.getSubimage(x, y, originalImage.getWidth(), originalImage.getHeight());
    }

    /**
     * 剪裁图片为圆形
     * @param originalImage
     * @return
     */
    public static BufferedImage cropCircularImage(BufferedImage originalImage){
        // 创建一个正方形画布，大小与旋转后的图片尺寸相同
        int imageSize = Math.min(originalImage.getWidth(), originalImage.getHeight());
        // 创建一个新的圆形画布
        BufferedImage circularImage = new BufferedImage(imageSize, imageSize, BufferedImage.TYPE_INT_ARGB);
        // 在圆形画布中绘制圆形图像
        Graphics2D g2dCircle = circularImage.createGraphics();
        g2dCircle.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2dCircle.setClip(new java.awt.geom.Ellipse2D.Float(0, 0, imageSize, imageSize));
        g2dCircle.drawImage(originalImage, 0, 0, null);
        g2dCircle.dispose();

        return circularImage;
    }

    /**
     * 生成图片
     * @param width
     * @param height
     * @return
     */
    public static BufferedImage generateImage(int width ,int height) {
        // 定义图像buffer
        BufferedImage buffImg = new BufferedImage(width, height, BufferedImage.TYPE_INT_RGB);
        Graphics2D gd = buffImg.createGraphics();
        // 将图像填充为白色
        gd.setColor(randomColor());
        gd.fillRect(0, 0, width, height);

        // 创建字体，字体的大小应该根据图片的高度来定。
        Font font = new Font("Fixedsys", Font.BOLD, FONT_HEIGHT);
        // 设置字体。
        gd.setFont(font);
        gd.setColor(Color.BLACK);

        gd.drawRect(0, 0, width - 1, height - 1);

        randomImageContent(gd ,width ,height);

        gd.dispose();
        return buffImg;
    }

    private static void randomImageContent(Graphics2D gd ,int width ,int height){
        // 随机产生干扰线，使图象中的认证码不易被其它程序探测到。
        Random random = new Random();
        for (int i = 0; i < 250; i++) {
            gd.setColor(randomColor());
            int x = random.nextInt(width);
            int y = random.nextInt(height);
            gd.drawArc(x, y, 1, 1, 0, 360);
        }
        for (int i = 0; i < 25; i++) {
            gd.setColor(randomColor());
            int x = random.nextInt(width);
            int y = random.nextInt(height);
            int xl = random.nextInt(100);
            int yl = random.nextInt(100);
            gd.drawLine(x, y, x, y + yl);
            gd.setColor(randomColor());
            gd.drawLine(y, x, y + yl, x);
        }
    }

    /**
     * 生成图片，并设置文字在固定位置
     * @param width
     * @param height
     * @param pointTextList
     * @return
     */
    public static BufferedImage generateImageAndSetPointText(int width ,int height ,List<PointText> pointTextList) {
        // 创建一个 BufferedImage 对象
        BufferedImage image = new BufferedImage(width, height, BufferedImage.TYPE_INT_RGB);
        // 获取图形上下文对象
        Graphics2D g2d = image.createGraphics();
        // 设置背景颜色
        g2d.setColor(randomColor());
        g2d.fillRect(0, 0, width, height);

        //字体设置
        Font font = new Font("Arial", Font.BOLD, FONT_HEIGHT);
        g2d.setFont(font);
        g2d.setColor(Color.BLACK);

        //设置文字
        for(PointText pointText : pointTextList){
            g2d.drawString(pointText.getText(), pointText.getX(), pointText.getY());
        }

        randomImageContent(g2d ,width ,height);

        // 释放图形上下文资源
        g2d.dispose();

        return image;
    }

    /**
     * 生成随机颜色
     *
     * @return
     */
    private static Color randomColor() {
        Random random = new Random();
        int r = random.nextInt(256);
        int g = random.nextInt(256);
        int b = random.nextInt(256);
        return new Color(r, g, b);
    }


    /**
     * 文本和点位类
     * @author huwei
     * @date 2023/9/21 10:27
     */
    @Data
    @Accessors(chain = true)
    public static class PointText{
        private String text;
        private int x;
        private int y;
    }
}
