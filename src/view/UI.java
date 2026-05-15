package view;

import controller.UserController;
import model.dto.CreateUserDto;
import model.dto.UpdateRequestDto;
import model.dto.UserResponseDto;
import utils.APIResponseTemplate;

import java.util.Scanner;

public class UI {
    public static final String RED = "\u001B[31m";
    public static final String RESET = "\u001B[0m";
    public static final String GREEN = "\u001B[32m";
    private final static UserView userView = new UserView();
    private final static UserController userController
            = new UserController();

    private static void thumbnail(){
        System.out.println("""
       ========== User Management System ==========
       1. Create User
       2. Search User by UUID
       3. Search User by name
       4. Delete User by UUID
       5. Update User by UUID
       6. List all Users
       0. Exit""");
    }

    private static int insertOption(){
        System.out.print("[+] Insert your option: ");
        return new Scanner(System.in).nextInt();
    }

    public static void getRendered(){
        while (true){
            thumbnail();
            System.out.println("============================================");

            switch (insertOption()){

                case 1->{
                    System.out.println("👤 Create user");
                    System.out.print("[+] Insert name: ");
                    String name = new Scanner(System.in).nextLine();
                    System.out.print("[+] Insert email: ");
                    String email = new Scanner(System.in).nextLine();
                    System.out.print("[+] Insert password: ");
                    String password = new Scanner(System.in).nextLine();

                    CreateUserDto createUserDto =
                            new CreateUserDto(name,email,password);

                    APIResponseTemplate<UserResponseDto> createdUser =
                            userController.createUser(createUserDto);

                    System.out.println(GREEN + "User created successfully" + RESET);

                    int currentIndex = userController.getAllUsers().data().size();

                    userView.printSingleUser(createdUser.data(), currentIndex);

                }

                case 2->{
                    try {
                        System.out.print("[+] Insert UUID: ");
                        String uuid = new Scanner(System.in).nextLine();

                        UserResponseDto user =
                                userController.getUserByUuid(uuid).data();
                        int index = 1;
                        for (UserResponseDto u : userController.getAllUsers().data()) {
                            if (u.uuid().equals(user.uuid())) {
                                break;
                            }
                            index++;
                        }

                        userView.printSingleUser(user, index);

                    } catch (RuntimeException e) {
                        System.out.println(RED + e.getMessage() + RESET);
                    }
                }

                case 3->{
                    System.out.print("[+] Insert name: ");
                    String name = new Scanner(System.in).nextLine();

                    var result = userController.searchUserByName(name).data();

                    if (result.isEmpty()) {
                        System.out.println(RED + "No user found with name: " + name + RESET);
                    } else {
                        userView.printUserTable(result);
                    }
                }

                case 4->{
                    try {
                        System.out.print("[+] Insert UUID: ");
                        String uuid = new Scanner(System.in).nextLine();

                        userController.getUserByUuid(uuid);
                        userController.deleteUserByUuid(uuid);

                        System.out.println(GREEN + "User deleted successfully!" + RESET);

                        userView.printUserTable(
                                userController.getAllUsers().data()
                        );

                    } catch (RuntimeException e) {
                        System.out.println(RED + e.getMessage() + RESET);
                    }
                }

                case 5->{
                    try {
                        System.out.print("[+] Insert UUID: ");
                        String uuid = new Scanner(System.in).nextLine();

                        userController.getUserByUuid(uuid);

                        System.out.print("[+] Insert new name: ");
                        String name = new Scanner(System.in).nextLine();

                        System.out.print("[+] Insert new email: ");
                        String email = new Scanner(System.in).nextLine();

                        System.out.print("[+] Insert new password: ");
                        String password = new Scanner(System.in).nextLine();

                        System.out.print("[+] Insert new profile: ");
                        String profile = new Scanner(System.in).nextLine();

                        UpdateRequestDto updateRequestDto =
                                new UpdateRequestDto(name, email, password, profile);

                        APIResponseTemplate<UserResponseDto> updatedUser =
                                userController.updateUserByUuid(uuid, updateRequestDto);

                        System.out.println(GREEN + "User updated successfully" + RESET);

                        userView.printUserTable(
                                userController.getAllUsers().data()
                        );

                        userView.printUserTable(
                                userController.getAllUsers().data()
                        );

                    } catch (RuntimeException e) {
                        System.out.println(RED + e.getMessage() + RESET);
                    }
                }

                case 6->{
                    userView.printUserTable(
                            userController.getAllUsers().data()
                    );
                }

                case 0->{
                    System.out.println("System closed...");
                    try{
                        Thread.sleep(100);
                    }catch (Exception ignore){}
                }

                default -> System.out.println(RED +"No Invalid option" + RESET);
            }
        }
    }
}