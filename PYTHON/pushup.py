import cv2
import mediapipe as mp
import numpy as np
import pyttsx3
import csv
from datetime import datetime

exercise_name = "PUSHUP DETECTION"

engine = pyttsx3.init()

mp_pose = mp.solutions.pose
pose = mp_pose.Pose(min_detection_confidence=0.5, min_tracking_confidence=0.5)
mp_draw = mp.solutions.drawing_utils

cap = cv2.VideoCapture(0, cv2.CAP_DSHOW)

count = 0
stage = None


def calculate_angle(a, b, c):
    a = np.array(a)
    b = np.array(b)
    c = np.array(c)

    radians = np.arctan2(c[1]-b[1], c[0]-b[0]) - np.arctan2(a[1]-b[1], a[0]-b[0])
    angle = np.abs(radians * 180.0 / np.pi)

    if angle > 180:
        angle = 360 - angle

    return angle


def save_data(name, count):
    with open("workout_db.csv", "a", newline="") as f:
        writer = csv.writer(f)
        writer.writerow([datetime.now(), name, count])


while cap.isOpened():

    ret, frame = cap.read()
    if not ret:
        continue

    frame = cv2.flip(frame, 1)

    image = cv2.cvtColor(frame, cv2.COLOR_BGR2RGB)
    results = pose.process(image)
    image = cv2.cvtColor(image, cv2.COLOR_RGB2BGR)

    if results.pose_landmarks:

        landmarks = results.pose_landmarks.landmark

        shoulder = [
            landmarks[mp_pose.PoseLandmark.LEFT_SHOULDER.value].x,
            landmarks[mp_pose.PoseLandmark.LEFT_SHOULDER.value].y
        ]

        elbow = [
            landmarks[mp_pose.PoseLandmark.LEFT_ELBOW.value].x,
            landmarks[mp_pose.PoseLandmark.LEFT_ELBOW.value].y
        ]

        wrist = [
            landmarks[mp_pose.PoseLandmark.LEFT_WRIST.value].x,
            landmarks[mp_pose.PoseLandmark.LEFT_WRIST.value].y
        ]

        angle = calculate_angle(shoulder, elbow, wrist)

        # UP position
        if angle > 160:
            stage = "UP"

        # DOWN position → COUNT
        if angle < 90 and stage == "UP":
            stage = "DOWN"
            count += 1

            print("Count:", count)

            engine.say(str(count))
            engine.runAndWait()

            save_data("Pushup", count)

    # UI
    cv2.rectangle(image, (0, 0), (500, 120), (0, 0, 0), -1)

    cv2.putText(image, exercise_name, (15, 35),
                cv2.FONT_HERSHEY_SIMPLEX, 1, (255, 255, 255), 2)

    cv2.putText(image, "COUNT", (15, 80),
                cv2.FONT_HERSHEY_SIMPLEX, 1, (255, 255, 255), 2)

    cv2.putText(image, str(count), (180, 85),
                cv2.FONT_HERSHEY_SIMPLEX, 2, (0, 255, 0), 4)

    mp_draw.draw_landmarks(image, results.pose_landmarks, mp_pose.POSE_CONNECTIONS)

    cv2.imshow(exercise_name, image)

    if cv2.waitKey(1) & 0xFF == ord('q'):
        break

cap.release()
cv2.destroyAllWindows()