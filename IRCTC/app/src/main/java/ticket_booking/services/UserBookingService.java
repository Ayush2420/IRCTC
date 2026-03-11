package ticket_booking.services;

import com.fasterxml.jackson.core.type.TypeReference;
import ticket_booking.entities.Train;
import ticket_booking.entities.User;

import com.fasterxml.jackson.databind.ObjectMapper;
import ticket_booking.utils.UserServiceUtil;

import java.io.File;
import java.io.IOException;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class UserBookingService {
    private User user;

    private List<User> userList;
    private ObjectMapper objectMapper = new ObjectMapper();

    private static final String USERS_PATH="app/src/main/java/ticket_booking/localDb/users.json";

    public UserBookingService(User userData) throws IOException {
        this.user=userData;
        loadUsers();
    }
    public UserBookingService() throws  IOException{
        loadUsers();
    }
    public  void loadUsers()throws  IOException{
        File users = new File(USERS_PATH);
        /// to map the value user_id=>userId

        userList= objectMapper.readValue(users, new TypeReference<List<User>>() {});
    }

    public Boolean loginUser() {
        // Optional is user if user we cant file it don't target the null pointer
        Optional<User> foundUser = userList.stream().filter(user1 -> {
            return user1.getName().equals(user.getName()) && UserServiceUtil.checkPassword(user.getPassword(),user1.getHashedPassword());
        }).findFirst();//first element form the list given
        return foundUser.isPresent();// return false if nothing found
    }

    public Boolean signUp(User user1){
        try{
            userList.add(user1);
            saveUserListToFile();/// use for store in local DB
            return Boolean.TRUE;
        }
        catch(IOException e){
            return Boolean.FALSE;
        }
    }

    private void saveUserListToFile() throws  IOException{
        File usersFile = new File(USERS_PATH);
        objectMapper.writeValue(usersFile,userList);/// serialization object to json
    }

    public  void fetchBooking(){
        user.printTickets();
    }

    public List<Train> getTrains(String src, String dest){
        try{
            TrainService trainService=new TrainService();
            return trainService.searchTrains(src,dest);
        } catch (IOException e) {
            return new ArrayList<>();
        }

    }

}

