import cv2
import mediapipe as mp
import pyttsx3

exercise_name = "HIGH KNEES DETECTION"

# Voice
engine = pyttsx3.init()

# Mediapipe
mp_pose = mp.solutions.pose
pose = mp_pose.Pose()

mp_draw = mp.solutions.drawing_utils

# Camera
cap = cv2.VideoCapture(0)

count = 0
stage = "DOWN"

while True:

    ret, frame = cap.read()

    if not ret:
        break

    frame = cv2.flip(frame, 1)

    rgb = cv2.cvtColor(frame, cv2.COLOR_BGR2RGB)

    results = pose.process(rgb)

    image = cv2.cvtColor(rgb, cv2.COLOR_RGB2BGR)

    try:

        landmarks = results.pose_landmarks.landmark

        # LEFT KNEE
        knee_y = landmarks[
            mp_pose.PoseLandmark.LEFT_KNEE.value
        ].y

        # LEFT HIP
        hip_y = landmarks[
            mp_pose.PoseLandmark.LEFT_HIP.value
        ].y

        # Knee Up
        if knee_y < hip_y and stage == "DOWN":

            stage = "UP"

            count += 1

            engine.stop()
            engine.say(str(count))
            engine.runAndWait()
            
        # Knee Down
        if knee_y > hip_y:

            stage = "DOWN"

    except:
        pass

    # Top Box
    cv2.rectangle(image, (0,0), (500,120), (0,0,0), -1)

    cv2.putText(
        image,
        exercise_name,
        (15,35),
        cv2.FONT_HERSHEY_SIMPLEX,
        1,
        (255,255,255),
        2
    )

    cv2.putText(
        image,
        "COUNT",
        (15,80),
        cv2.FONT_HERSHEY_SIMPLEX,
        1,
        (255,255,255),
        2
    )

    cv2.putText(
        image,
        str(count),
        (180,85),
        cv2.FONT_HERSHEY_SIMPLEX,
        2,
        (0,255,0),
        4
    )

    # Draw Skeleton
    if results.pose_landmarks:

        mp_draw.draw_landmarks(
            image,
            results.pose_landmarks,
            mp_pose.POSE_CONNECTIONS
        )

    cv2.imshow(exercise_name, image)

    if cv2.waitKey(1) & 0xFF == ord('q'):
        break

cap.release()
cv2.destroyAllWindows()
    