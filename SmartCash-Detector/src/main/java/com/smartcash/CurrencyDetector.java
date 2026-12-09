package com.smartcash;

import org.opencv.core.*;
import org.opencv.features2d.BFMatcher;
import org.opencv.features2d.DescriptorMatcher;
import org.opencv.features2d.ORB;
import org.opencv.imgcodecs.Imgcodecs;
import org.opencv.imgproc.Imgproc;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

public class CurrencyDetector {

    private static final String DATASET_PATH = "currency_dataset";

    public String detectCurrency(Mat frame) {

        if (frame == null || frame.empty()) {
            return "Unknown";
        }

        ORB orb = ORB.create(1500);

        Mat grayFrame = new Mat();
        MatOfKeyPoint frameKeypoints = new MatOfKeyPoint();
        Mat frameDescriptors = new Mat();

        Imgproc.cvtColor(
                frame,
                grayFrame,
                Imgproc.COLOR_BGR2GRAY
        );

        orb.detectAndCompute(
                grayFrame,
                new Mat(),
                frameKeypoints,
                frameDescriptors
        );

        if (frameDescriptors.empty()) {
            return "Unknown";
        }

        File dataset = new File(DATASET_PATH);

        if (!dataset.exists()) {
            return "Dataset Not Found";
        }

        String bestCurrency = "Unknown";
        int highestMatches = 0;

        BFMatcher matcher = BFMatcher.create(
                Core.NORM_HAMMING,
                false
        );

        for (File folder : dataset.listFiles()) {

            if (!folder.isDirectory()) {
                continue;
            }

            File[] images = folder.listFiles();

            if (images == null) {
                continue;
            }

            for (File image : images) {

                Mat template = Imgcodecs.imread(
                        image.getAbsolutePath()
                );

                if (template.empty()) {
                    continue;
                }

                Mat grayTemplate = new Mat();
                MatOfKeyPoint templateKeypoints = new MatOfKeyPoint();
                Mat templateDescriptors = new Mat();

                Imgproc.cvtColor(
                        template,
                        grayTemplate,
                        Imgproc.COLOR_BGR2GRAY
                );

                orb.detectAndCompute(
                        grayTemplate,
                        new Mat(),
                        templateKeypoints,
                        templateDescriptors
                );

                if (!templateDescriptors.empty()
                        && templateDescriptors.rows() >= 2) {

                    List<MatOfDMatch> matches = new ArrayList<>();

                    matcher.knnMatch(
                            templateDescriptors,
                            frameDescriptors,
                            matches,
                            2
                    );

                    int goodMatches = 0;

                    for (MatOfDMatch match : matches) {

                        DMatch[] pair = match.toArray();

                        if (pair.length >= 2
                                && pair[0].distance < 0.75 * pair[1].distance) {

                            goodMatches++;
                        }

                        match.release();
                    }

                    if (goodMatches > highestMatches) {

                        highestMatches = goodMatches;
                        bestCurrency = folder.getName();
                    }
                }

                template.release();
                grayTemplate.release();
                templateKeypoints.release();
                templateDescriptors.release();
            }
        }

        matcher.clear();

        grayFrame.release();
        frameKeypoints.release();
        frameDescriptors.release();

        System.out.println(
                "Detected: " + bestCurrency
                        + " | Good Matches: " + highestMatches
        );

        if (highestMatches < 8) {
            return "Unknown";
        }

        return bestCurrency;
    }
}