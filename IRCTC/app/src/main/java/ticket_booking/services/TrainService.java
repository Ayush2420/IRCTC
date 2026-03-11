package ticket_booking.services;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import ticket_booking.entities.Train;
import ticket_booking.entities.User;

import java.io.File;
import java.io.IOException;
import java.util.List;
import java.util.stream.Collectors;

public class TrainService {
   // private Train train;

    private final List<Train> trainList;
    private ObjectMapper objectMapper = new ObjectMapper();

    private static final String Trains_PATH="app/src/main/java/ticket/booking/localDb/trains.json";

    public TrainService() throws IOException {
        File trains = new File(Trains_PATH);
        /// to map the value user_id=>userId

        trainList =  objectMapper.readValue(trains, new TypeReference<List<Train>>() {});
    }
    public List<Train> searchTrains(String src,String dest){
        return trainList.stream().filter(train->validTrain(train,src,dest)).collect(Collectors.toList());
    }
    private boolean validTrain(Train train,String src,String dest){
        List<String> stationOrder =train.getStations();
        int srcIndex=stationOrder.indexOf(src.toLowerCase());
        int destIndex=stationOrder.indexOf(dest.toLowerCase());
        return srcIndex!=-1 && destIndex!=-1 && srcIndex<destIndex;
    }

}
