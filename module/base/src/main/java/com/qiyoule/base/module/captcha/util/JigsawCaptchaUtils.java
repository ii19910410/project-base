
package com.qiyoule.base.module.captcha.util;

import org.springframework.core.io.Resource;
import org.springframework.core.io.support.PathMatchingResourcePatternResolver;
import org.springframework.core.io.support.ResourcePatternResolver;
import org.springframework.util.Base64Utils;
import org.springframework.util.FileCopyUtils;

import java.awt.*;
import java.awt.image.BufferedImage;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

/**
 * 拼图验证码工具类
 * @author huwei
 * @date 2023/9/18 21:30
 */
public class JigsawCaptchaUtils {
    /**
     * 拼图滑块缓存对象
     */
    private static final Map<Integer, String> SLIDING_BLOCK_CACHE = new ConcurrentHashMap();
    /**
     * 滑块资源路径
     */
    private static final String SLIDING_BLOCK_IMAGE_PATH = "classpath:static/images/jigsaw/slidingBlock/*.png";


    /**
     * 随机获取滑块图片
     * @return
     */
    public static BufferedImage randomGetSlidingBlockImage() {
        if(SLIDING_BLOCK_CACHE.isEmpty()){
            synchronized (SLIDING_BLOCK_IMAGE_PATH){
                if(SLIDING_BLOCK_CACHE.isEmpty()){
                    loadSlidingBlockImages();
                }
            }
        }
        int randomKeyIndex = new Random().nextInt(SLIDING_BLOCK_CACHE.size());
        return ImageUtil.base64ToImageDefaultNull(SLIDING_BLOCK_CACHE.get(randomKeyIndex));
    }

    /**
     * 抠图
     * @param originalImage 原图
     * @param jigsawImage 抠去图片
     * @param pointX 抠图x坐标
     * @param pointY 抠图y坐标
     * @return
     */
    public static BufferedImage pictureCut(BufferedImage originalImage, BufferedImage jigsawImage ,int pointX ,int pointY) {
        int jigsawWidth = jigsawImage.getWidth();
        int jigsawHeight = jigsawImage.getHeight();
        BufferedImage newJigsawImage = new BufferedImage(jigsawWidth, jigsawHeight, jigsawImage.getType());
        Graphics2D graphics = newJigsawImage.createGraphics();
        int bold = 5;
        //如果需要生成RGB格式，需要做如下配置,Transparency 设置透明
        newJigsawImage = graphics.getDeviceConfiguration().createCompatibleImage(jigsawWidth, jigsawHeight, Transparency.TRANSLUCENT);
        // 新建的图像根据模板颜色赋值,源图生成遮罩
        cutByTemplate(originalImage, jigsawImage, newJigsawImage, pointX, pointY);

        //再次抠图，用于混淆
        Random random = new Random();
        int randomWidth =  pointX - random.nextInt(pointX);
        int randomHeight = pointY - random.nextInt(pointY);
        cutByTemplate(originalImage ,jigsawImage ,newJigsawImage ,randomWidth ,randomHeight);

        // 设置“抗锯齿”的属性
        graphics.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        graphics.setStroke(new BasicStroke(bold, BasicStroke.CAP_BUTT, BasicStroke.JOIN_BEVEL));
        graphics.drawImage(newJigsawImage, 0, 0, null);
        graphics.dispose();

        return newJigsawImage;
    }

    /**
     * 生成拼图坐标
     * @param originalWidth
     * @param originalHeight
     * @param jigsawWidth
     * @param jigsawHeight
     * @return
     */
    public static Point generateJigsawPoint(int originalWidth, int originalHeight, int jigsawWidth, int jigsawHeight) {
        Random random = new Random();
        int widthDifference = originalWidth - jigsawWidth;
        int heightDifference = originalHeight - jigsawHeight;
        int x, y = 0;
        if (widthDifference <= 0) {
            x = 5;
        } else {
            x = random.nextInt(originalWidth - jigsawWidth - 130) + 100;
        }
        if (heightDifference <= 0) {
            y = 5;
        } else {
            y = random.nextInt(originalHeight - jigsawHeight) + 5;
        }
        return new Point(x, y);
    }

    /**
     *
     * @param oriImage      原图
     * @param templateImage 模板图
     * @param newImage      新抠出的小图
     * @param x             随机扣取坐标X
     * @param y             随机扣取坐标y
     * @throws Exception
     */
    private static void cutByTemplate(BufferedImage oriImage, BufferedImage templateImage, BufferedImage newImage, int x, int y) {
        //临时数组遍历用于高斯模糊存周边像素值
        int[][] martrix = new int[3][3];
        int[] values = new int[9];

        int xLength = templateImage.getWidth();
        int yLength = templateImage.getHeight();
        // 模板图像宽度
        for (int i = 0; i < xLength; i++) {
            // 模板图片高度
            for (int j = 0; j < yLength; j++) {
                // 如果模板图像当前像素点不是透明色 copy源文件信息到目标图片中
                int rgb = templateImage.getRGB(i, j);
                if (rgb < 0) {
                    newImage.setRGB(i, j, oriImage.getRGB(x + i, y + j));

                    //抠图区域高斯模糊
                    readPixel(oriImage, x + i, y + j, values);
                    fillMatrix(martrix, values);
                    oriImage.setRGB(x + i, y + j, avgMatrix(martrix));
                }

                //防止数组越界判断
                if (i == (xLength - 1) || j == (yLength - 1)) {
                    continue;
                }
                int rightRgb = templateImage.getRGB(i + 1, j);
                int downRgb = templateImage.getRGB(i, j + 1);
                //描边处理，,取带像素和无像素的界点，判断该点是不是临界轮廓点,如果是设置该坐标像素是白色
                if ((rgb >= 0 && rightRgb < 0) || (rgb < 0 && rightRgb >= 0) || (rgb >= 0 && downRgb < 0) || (rgb < 0 && downRgb >= 0)) {
                    newImage.setRGB(i, j, Color.white.getRGB());
                    oriImage.setRGB(x + i, y + j, Color.white.getRGB());
                }
            }
        }

    }

    private static void readPixel(BufferedImage img, int x, int y, int[] pixels) {
        int xStart = x - 1;
        int yStart = y - 1;
        int current = 0;
        for (int i = xStart; i < 3 + xStart; i++) {
            for (int j = yStart; j < 3 + yStart; j++) {
                int tx = i;
                if (tx < 0) {
                    tx = -tx;

                } else if (tx >= img.getWidth()) {
                    tx = x;
                }
                int ty = j;
                if (ty < 0) {
                    ty = -ty;
                } else if (ty >= img.getHeight()) {
                    ty = y;
                }
                pixels[current++] = img.getRGB(tx, ty);

            }
        }
    }

    private static void fillMatrix(int[][] matrix, int[] values) {
        int filled = 0;
        for (int i = 0; i < matrix.length; i++) {
            int[] x = matrix[i];
            for (int j = 0; j < x.length; j++) {
                x[j] = values[filled++];
            }
        }
    }

    private static int avgMatrix(int[][] matrix) {
        int r = 0;
        int g = 0;
        int b = 0;
        for (int i = 0; i < matrix.length; i++) {
            int[] x = matrix[i];
            for (int j = 0; j < x.length; j++) {
                if (j == 1) {
                    continue;
                }
                Color c = new Color(x[j]);
                r += c.getRed();
                g += c.getGreen();
                b += c.getBlue();
            }
        }
        return new Color(r / 8, g / 8, b / 8).getRGB();
    }
    /**
     * 加载滑块
     */
    private synchronized static void loadSlidingBlockImages(){
        Map<Integer, String> map = new HashMap<>(16);
        ResourcePatternResolver resolver = new PathMatchingResourcePatternResolver();
        try {
            Resource[] resources = resolver.getResources(SLIDING_BLOCK_IMAGE_PATH);
            for (int i = 0; i < resources.length; i++) {
                Resource resource = resources[i];
                byte[] bytes = FileCopyUtils.copyToByteArray(resource.getInputStream());
                String string = Base64Utils.encodeToString(bytes);
                map.put(i, string);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        SLIDING_BLOCK_CACHE.putAll(map);
    }
}
