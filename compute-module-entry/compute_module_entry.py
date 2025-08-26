import requests
from compute_modules.annotations import function
import logging

@function
def add(context, event):
    return str(event['x'] + event['y'])

@function
def hello(context, event):
    return 'Hello' + event['name']

@function
def calculate(context, event):
    args = {
        "x": event['x'],
        "y": event['y']
    }
    response = requests.post("http://localhost:5000/multiply", json=args)
    print("Successfully called container: ", response.json())
    if "error" in response.text.lower() or "invalid" in response.text.lower():
        return {
            "result": "error"
        }
    else:
        logging.basicConfig(level=logging.INFO)
        logging.info("Successfully called container at http://localhost:5000/multiply")
        return response.json()

@function
def engageability(context, event):
    args = {
        "trackId": event['trackId'],
        "time": event['time'],
        "position": event['position'],
        "velocity": event['velocity'],
        "acceleration": event['acceleration'],
        "positionCovariance": event['positionCovariance'],
        "trackQuality": event['trackQuality'],
        "trackCategory": event['trackCategory'],
        "requestedPayload": event['requestedPayload'],
        "ownshipLocation": event['ownshipLocation'],
        "sensorParameters": event['sensorParameters']
    }
    response = requests.post("http://localhost:8080/engageability", json=args)
    if "error" in response.text.lower() or "invalid" in response.text.lower():
        return {
            "timestamp": event['timestamp'],
            "idNumber": event['idNumber'],
            "message": "Request Failed"
        }
    else:
        logging.basicConfig(level=logging.INFO)
        logging.info("Successfully called container at http://localhost:8080/engageability")
        return response.json()