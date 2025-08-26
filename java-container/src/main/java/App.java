import static spark.Spark.*;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.util.Map;
import spark.Request;
import spark.Response;

public class App {
    private static ObjectMapper mapper = new ObjectMapper();
    public static void main(String[] args) {
        ipAddress("0.0.0.0");  // bind to all interfaces (not just localhost)
        port(8080); // listen on localhost:8080
        post("/engageability", App::engageability);
    }

    private static String engageability(Request req, Response res) {
        res.type("application/json");
        try {
            InputData request = mapper.readValue(req.body(), InputData.class);
            
            String status = "success";
    
            OutputData response = new OutputData();
            response.trackId = request.trackId;

            long now = System.currentTimeMillis();
            long seconds = now / 1000;
            long micros = (now % 1000) * 1000;
            
            response.messageTime = new OutputData.TimeStamp(seconds, micros);
            response.earliestTimeToLaunch = new OutputData.TimeStamp(seconds + 5, micros);
            response.latestTimeToLaunch = new OutputData.TimeStamp(seconds + 10, micros);
            response.predictedInterceptPoint = new OutputData.PredictedInterceptPoint(1000.0, 2000.0, 3000.0);
            response.engageability = "ENGAGEABLE";

            return mapper.writeValueAsString(response);

        } catch (Exception e) {
            res.status(400);
            try {
                return mapper.writeValueAsString(Map.of("error", res.body()));
            } catch (Exception err) {
                return "{\"error\": \"Invalid input\"}";
            }
            
        }
    }
    public static class InputData {
        public int trackId;
        public double time;

        public static class Vector {
            public double x;
            public double y;
            public double z;
        }

        public Vector position;
        public Vector velocity;
        public Vector acceleration;

        public static class PositionCovariance {
            public double xx;
            public double xy;
            public double xz;
            public double yy;
            public double yz;
            public double zz;
        }

        public PositionCovariance positionCovariance;

        public int trackQuality; // Range 1-15
        public int trackCategory; // 0 = AIR, 1 = SURFACE
        public int requestedPayload;

        public static class OwnshipLocation {
            public double latitude;
            public double longitude;
            public double altitude;
        }

        public OwnshipLocation ownshipLocation;

        public static class SensorParameters {
            public double azimuthError;      // degrees
            public double elevationError;    // degrees
            public double rangeError;        // meters
            public double updateRateInterval; // seconds
        }

        public SensorParameters sensorParameters;
    }

    public static class OutputData {
        public static class TimeStamp {
            public long seconds;
            public long microseconds;

            public TimeStamp(long seconds, long microseconds){
                this.seconds = seconds;
                this.microseconds = microseconds;
            }
        }
        public static class PredictedInterceptPoint {
            public double x;
            public double y;
            public double z;

            public PredictedInterceptPoint(double x, double y, double z){
                this.x = x;
                this.y = y;
                this.z = z;
            }
        }
        public TimeStamp messageTime;
        public int trackId;
        public TimeStamp earliestTimeToLaunch;
        public TimeStamp latestTimeToLaunch;
        public PredictedInterceptPoint predictedInterceptPoint;
        public String engageability;  // "ENGAGEABLE"
        
        public OutputData(){
            //
        }
    }
}