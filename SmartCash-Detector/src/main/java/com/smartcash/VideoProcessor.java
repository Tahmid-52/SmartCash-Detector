package com.smartcash;

import nu.pattern.OpenCV;
import org.opencv.core.Mat;
import org.opencv.videoio.VideoCapture;
import org.opencv.videoio.Videoio;

import java.io.File;

public class VideoProcessor {

    public static String processVideo(File videoFile) {

        OpenCV.loadLocally();

        VideoCapture capture =
                new VideoCapture(videoFile.getAbsolutePath());

        if (!capture.isOpened()) {
            return "Error: Cannot open video!";
        }

        CurrencyDetector detector = new CurrencyDetector();

        double fps = capture.get(Videoio.CAP_PROP_FPS);

        if (fps <= 0) {
            fps = 30;
        }

        int frameInterval = Math.max(1, (int) Math.round(fps));

        Mat frame = new Mat();

        int frameIndex = 0;

        String payment = "";
        String change = "";

        String previousDetection = "Unknown";

        while (capture.read(frame)) {

            if (frameIndex % frameInterval == 0) {

                String detected = detector.detectCurrency(frame);

                if (!detected.equals("Unknown")
                        && !detected.equals("Dataset Not Found")
                        && !detected.equals(previousDetection)) {

                    if (payment.isEmpty()) {

                        payment = detected;

                    } else if (change.isEmpty()) {

                        change = detected;
                        break;
                    }
                }

                previousDetection = detected;
            }

            frameIndex++;
        }

        capture.release();
        frame.release();

        if (payment.isEmpty() || change.isEmpty()) {
            return "Could not detect two different notes!";
        }

        int paymentAmount = Integer.parseInt(payment);
        int changeAmount = Integer.parseInt(change);

        if (changeAmount > paymentAmount) {
            return "Invalid Transaction!\nChange cannot be greater than payment.";
        }

        Transaction transaction =
                new Transaction(paymentAmount, changeAmount);

        TransactionManager.addTransaction(transaction);

        int netCash = paymentAmount - changeAmount;

        return "Currency Detection Successful!\n\n"
                + "Customer Payment: ৳" + paymentAmount
                + "\nChange Returned: ৳" + changeAmount
                + "\nNet Cash Received: ৳" + netCash
                + "\n\nTransaction Saved Successfully!";
    }
}