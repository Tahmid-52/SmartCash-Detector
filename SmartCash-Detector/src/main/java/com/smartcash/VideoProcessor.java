package com.smartcash;

import nu.pattern.OpenCV;

import org.opencv.core.Mat;
import org.opencv.videoio.VideoCapture;
import org.opencv.videoio.Videoio;
import org.opencv.imgcodecs.Imgcodecs;

import java.io.File;

public class VideoProcessor {

    public static String processVideo(File videoFile) {

        OpenCV.loadLocally();

        VideoCapture capture =
                new VideoCapture(videoFile.getAbsolutePath());

        if (!capture.isOpened()) {
            return "Error: Cannot open video!";
        }

        double width =
                capture.get(Videoio.CAP_PROP_FRAME_WIDTH);

        double height =
                capture.get(Videoio.CAP_PROP_FRAME_HEIGHT);

        double fps =
                capture.get(Videoio.CAP_PROP_FPS);

        double totalFrames =
                capture.get(Videoio.CAP_PROP_FRAME_COUNT);

        if (fps <= 0) {
            fps = 30;
        }

        int frameInterval = Math.max(1, (int) Math.round(fps));

        File outputFolder = new File("video_frames");

        if (!outputFolder.exists()) {
            outputFolder.mkdirs();
        }

        Mat frame = new Mat();

        int frameIndex = 0;
        int savedFrames = 0;

        while (capture.read(frame) && savedFrames < 10) {

            if (frameIndex % frameInterval == 0) {

                String fileName = String.format(
                        "video_frames/frame_%02d.jpg",
                        savedFrames + 1
                );

                Imgcodecs.imwrite(fileName, frame);

                savedFrames++;
            }

            frameIndex++;
        }

        capture.release();
        frame.release();

        return String.format(
                "Video Processing Successful!\n\n" +
                        "Resolution: %.0f x %.0f\n" +
                        "FPS: %.2f\n" +
                        "Total Frames: %.0f\n" +
                        "Extracted Frames: %d\n\n" +
                        "Frames saved in video_frames folder!",
                width, height, fps, totalFrames, savedFrames
        );
    }
}