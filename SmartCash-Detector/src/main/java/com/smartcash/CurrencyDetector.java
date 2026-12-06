package com.smartcash;

import org.opencv.core.Core;
import org.opencv.core.Mat;
import org.opencv.core.Core.MinMaxLocResult;
import org.opencv.imgcodecs.Imgcodecs;
import org.opencv.imgproc.Imgproc;

import java.io.File;

public class CurrencyDetector {

    private static final String DATASET_PATH = "currency_dataset";

    public String detectCurrency(Mat frame) {

        String detectedCurrency = "Unknown";
        double highestScore = 0.0;

        File dataset = new File(DATASET_PATH);

        if (!dataset.exists()) {
            return "Dataset Not Found";
        }

        for (File folder : dataset.listFiles()) {

            if (!folder.isDirectory()) {
                continue;
            }

            for (File image : folder.listFiles()) {

                Mat template = Imgcodecs.imread(
                        image.getAbsolutePath()
                );

                if (template.empty()) {
                    continue;
                }

                if (frame.cols() < template.cols()
                        || frame.rows() < template.rows()) {
                    template.release();
                    continue;
                }

                Mat result = new Mat();

                Imgproc.matchTemplate(
                        frame,
                        template,
                        result,
                        Imgproc.TM_CCOEFF_NORMED
                );

                MinMaxLocResult match = Core.minMaxLoc(result);

                if (match.maxVal > highestScore) {
                    highestScore = match.maxVal;
                    detectedCurrency = folder.getName();
                }

                template.release();
                result.release();
            }
        }

        if (highestScore < 0.65) {
            return "Unknown";
        }

        return detectedCurrency;
    }
}