import java.util.*;

class StudentManagementSystem {
    // Batch status
    public static final int ENROLLMENTOPEN = 1;
    public static final int ENROLLMENTCLOSED = 0;


    // Batch data
    public static int[] batchNameArray = { 105, 106, 107, 108, 109, 110 };
    public static int[] batchStatusArray = { 0, 0, 0, 0, 1, 1 };

    // Student data

    public static String[] regNoArray = {
            "PR24105001", "PR24105002", "PR24105003", "PR24105004", "PR24105005",
            "PR24105006", "PR24105007", "PR24105008", "PR24105009", "PR24105010",
            "OR24105011", "OR24105012", "OR24105013", "OR24105014", "OR24105015",
            "PR24105016", "PR24105017", "PR24105018", "OR24105019", "OR24105020",
            "PR24105021", "PR24105022", "OR24105023", "OR24105024", "PR24105025",

            "PR24106001", "PR24106002", "PR24106003", "PR24106004", "PR24106005",
            "PR24106006", "PR24106007", "PR24106008", "PR24106009", "PR24106010",
            "OR24106011", "OR24106012", "OR24106013", "OR24106014", "OR24106015",
            "PR24106016", "PR24106017", "PR24106018", "OR24106019", "OR24106020",
            "PR24106021", "PR24106022", "OR24106023", "OR24106024", "PR24106025",
            "PR24107001", "PR24107002", "PR24107003", "PR24107004", "PR24107005",

            "PR24107006", "PR24107007", "PR24107008", "PR24107009", "PR24107010",
            "OR24107011", "OR24107012", "OR24107013", "OR24107014", "OR24107015",
            "PR24107016", "PR24107017", "PR24107018", "OR24107019", "OR24107020",
            "PR24107021", "PR24107022", "OR24107023", "OR24107024", "PR24107025",
            "PR24108001", "PR24108002", "PR24108003", "PR24108004", "PR24108005",
            "PR24108006", "PR24108007", "PR24108008", "PR24108009", "PR24108010",

            "OR24108011", "OR24108012", "OR24108013", "OR24108014", "OR24108015",
            "PR24108016", "PR24108017", "PR24108018", "OR24108019", "OR24108020",
            "PR24108021", "PR24108022", "OR24108023", "OR24108024", "PR24108025",
            "PR24109001", "PR24109002", "PR24109003", "PR24109004", "PR24109005",
            "PR24109006", "PR24109007", "PR24109008", "PR24109009", "PR24109010",
            "OR24109011", "OR24109012", "OR24109013", "OR24109014", "OR24109015",

            "PR24109016", "PR24109017", "PR24109018", "OR24109019", "OR24109020",
            "PR24109021", "PR24109022", "OR24109023", "OR24109024", "PR24109025",
            "PR24110001", "PR24110002", "PR24110003", "PR24110004", "PR24110005",
            "PR24110006", "PR24110007", "PR24110008", "PR24110009", "PR24110010",
            "OR24110011", "OR24110012", "OR24110013", "OR24110014", "OR24110015",
            "PR24110016", "PR24110017", "PR24110018", "OR24110019", "OR24110020",

            "PR24110021", "PR24110022", "OR24110023", "OR24110024", "PR24110025"

    };

    public static String[] nicArray = {
            "199501012345", "199503153872", "199506202198", "199509102983", "199511258739",

            "199512303498", "199502183764", "199504223198", "199508153210", "199510293417",
            "199601102375", "199604182938", "199606243879", "199608142178", "199610312475",
            "199611173452", "199603293481", "199605083217", "199607232198", "199609192375",
            "199701212483", "199703132487", "199706253478", "199708083298", "199710243651",
            "199712152983", "199702182734", "199704293187", "199705142375", "199709083751",
            "199801032874", "199803232871", "199806193428", "199808013764", "199810242374",

            "199812302984", "199802152348", "199805213471", "199807172398", "199811283472",
            "199901122471", "199903052984", "199906213874", "199908093412", "199910273894",
            "199912153482", "199902202394", "199904163874", "199907293481", "199911083479",
            "200001112374", "200003143478", "200006293874", "200008103471", "200010252984",
            "200012043894", "200002193874", "200004212374", "200005183492", "200007153871",
            "200101232984", "200103083471", "200106273894", "200108123984", "200110043728",

            "200112213874", "200102253471", "200104103874", "200105293784", "200107202983",
            "200201013874", "200203253471", "200206143874", "200208083471", "200210293874",
            "200212183471", "200202103874", "200204123894", "200205283471", "200207153874",
            "200301093874", "200303283471", "200306153874", "200308123471", "200310083874",
            "200312243471", "200302273874", "200304203471", "200305123874", "200307213471",
            "200401153874", "200403123471", "200406293874", "200408083471", "200410213874",

            "200412153471", "200402203874", "200404273471", "200405143874", "200407183471",
            "200501023874", "200503193471", "200506153874", "200508213471", "200510083874",
            "200512293471", "200502123874", "200504153471", "200505283874", "200507173471"
            ,"200203456782", "200305678901", "199601234567", "199511223344", "200412345678",
            "200512345678", "199909876543", "199812346789", "200010203040", "200608789012",
            "200012345678", "199812345679", "199902345678", "199712345670", "200102345671",

            "200203456782", "200305678901", "199601234567", "199511223344", "200412345678",
            "200512345678", "199909876543", "199812346789", "200010203040", "200608789012",
            "200012345678", "199812345679", "199902345678", "199712345670", "200102345671",
            "200203456782", "200305678901", "199601234567", "199511223344", "200412345678",
            "200203456782", "200305678901", "199601234567", "199511223344", "200412345678"
        };


    public static String[] nameArray = {
            "Gunawardena Weerasinghe", "Senanayake Silva", "Silva Kumara", "Kumara Herath", "Rathnayake Herath",
            "Wijesinghe Bandara", "Rajapaksha Herath", "Senanayake Karunaratne", "Karunaratne Jayasinghe",
            "Gunawardena Silva",
            "Weerasinghe Rajapaksha", "Silva Rathnayake", "Fernando Perera", "Kumara Abeysekera",

            "Ekanayake Rathnayake",
            "Herath Gunawardena", "Abeysekera Silva", "Weerasinghe Silva", "Jayasinghe Dias", "Bandara Rathnayake",
            "Silva Perera", "De Silva Dias", "Abeysekera Jayasinghe", "Rajapaksha Senanayake", "Kumara Karunaratne",
            "Silva Abeysekera", "Jayasinghe Bandara", "Rathnayake Kumara", "Weerasinghe Rajapaksha",
            "Senanayake Herath",
            "Perera Ekanayake", "Herath Jayasinghe", "Kumara Gunawardena", "Abeysekera Silva", "Dias Fernando",

            "Karunaratne Weerasinghe", "Ekanayake Bandara", "Rajapaksha Kumara", "Silva De Silva",
            "Gunawardena Rathnayake",
            "Bandara Karunaratne", "Fernando Perera", "De Silva Silva", "Rajapaksha Gunawardena", "Herath Weerasinghe",
            "Karunaratne Dias", "Jayasinghe Silva", "Senanayake Abeysekera", "Silva Jayasinghe", "Rathnayake Kumara",
            "Gunawardena Kumara", "Rajapaksha Silva", "Perera Jayasinghe", "Silva Ekanayake", "Dias Senanayake",
            "Herath Abeysekera", "Rathnayake Fernando", "Kumara Herath", "Weerasinghe Silva", "Senanayake Karunaratne",

            "Abeysekera Silva", "Bandara Gunawardena", "Karunaratne Weerasinghe", "Perera Herath", "Fernando Dias",
            "Weerasinghe Gunawardena", "Rathnayake Kumara", "Senanayake Fernando", "Silva Bandara", "Herath Rajapaksha",
            "Kumara Jayasinghe", "Abeysekera Perera", "Rathnayake Jayasinghe", "Kumara Weerasinghe",
            "Rajapaksha Ekanayake",
            "Fernando Rajapaksha", "Silva Gunawardena", "Perera Wijesinghe", "Herath Abeysekera",
            "Rajapaksha Ekanayake",

            "Karunaratne Silva", "Weerasinghe Fernando", "Silva Bandara", "Abeysekera Weerasinghe",
            "Kumara Karunaratne",
            "Dias Rajapaksha", "Herath Perera", "Rathnayake Gunawardena", "Ekanayake Jayasinghe", "Gunawardena Silva",
            "Rajapaksha Perera", "Karunaratne Jayasinghe", "Weerasinghe Abeysekera", "Rathnayake Fernando",
            "Kumara Herath",
            "Silva Weerasinghe", "Herath Karunaratne", "Abeysekera Silva", "Gunawardena Ekanayake",

            "Weerasinghe Kumara",
            "Weerasinghe Kumara", "Rajapaksha Abeysekera", "Gunawardena Perera", "Karunaratne Silva",
            "Herath Wijesinghe",
            "Rathnayake Ekanayake", "Silva Fernando", "Abeysekera Rajapaksha", "Fernando Bandara", "Perera Herath",
            "Weerasinghe Jayasinghe", "Silva Karunaratne", "Rathnayake Gunawardena", "Herath Kumara",
            "Abeysekera Silva",

            "Ekanayake Bandara", "Rajapaksha Fernando", "Gunawardena Weerasinghe", "Kumara Karunaratne", "Silva Dias",
            "Perera Weerasinghe", "Karunaratne Rajapaksha", "Jayasinghe Silva", "Rathnayake Perera", "Silva Ekanayake",
            "Silva Karunaratne", "Herath Fernando", "Kumara Jayasinghe", "Weerasinghe Perera", "Abeysekera Rajapaksha",
            "Rathnayake Karunaratne", "Ekanayake Bandara", "Gunawardena Perera", "Silva Wijesinghe",
            "Rajapaksha Jayasinghe",
            "Rathnayake Fernando", "Karunaratne Kumara", "Perera Silva", "Gunawardena Ekanayake", "Bandara Rajapaksha",

            "Silva Herath", "Rathnayake Weerasinghe", "Perera Gunawardena", "Herath Karunaratne", "Silva Rajapaksha",
            "Ekanayake Kumara", "Bandara Herath", "Weerasinghe Rajapaksha", "Karunaratne Abeysekera", "Perera Dias",

    };

    public static int[] prfArray = {

            85, 39, -1, 72, 44,
            91, 60, 38, 95, 49,
            -1, 67, 23, 58, 88,
            81, 73, 29, 62, -1,
            79, 53, 94, 47, 35,
            93, 15, -1, 82, 45,

            88, 23, 79, 37, -1,
            68, 100, 59, 29, 92,
            12, 77, 38, 66, 9,
            84, 51, 32, -1, 97,
            95, -1, 63, 88, 32,
            76, 97, 54, -1, 23,

            90, 35, 81, 61, 44,
            67, 100, 17, 85, 29,
            70, 42, -1, 60, 86,
            86, 57, 91, 35, -1,
            76, 48, 94, 23, 69,
            -1, 80, 55, 88, 32,

            100, 67, 43, -1, 90,
            60, 77, 25, 71, 84,
            92, 68, 59, 85, 63,
            76, 91, 70, 84, 63,
            72, 89, 45, 81, 77,
            68, 63, 88, 75, 90,

            57, 79, 92, 62, 100,
            -2, -2, -2, -2, -2,
            -2, -2, -2, -2, -2,
            -2, -2, -2, -2, -2,
            -2, -2, -2, -2, -2,
            -2, -2, -2, -2, -2


    };

    public static int[] dbmsArray = {
            66, 45, 93, 58, -1,
            37, 88, 21, 79, 40,

            76, 54, -1, 69, 92,
            25, 84, 33, 60, 71,
            59, -1, 98, 27, 48,
            35, 91, 60, -1, 72,
            49, 26, 80, 14, 89,
            67, -1, 31, 94, 53,

            78, 5, 90, 24, 86,
            39, -1, 61, 73, 100,
            38, 91, -1, 74, 55,
            82, 66, 49, 99, 13,
            80, 70, 93, 36, 59,
            85, 47, 90, -1, 22,

            77, 34, 63, 100, 29,
            79, 62, 87, -1, 54,
            46, 99, 39, 70, -1,
            75, 83, 58, 92, 30,
            91, 40, 63, 95, 68,
            -1, 66, 21, 88, 37,

            67, 91, 85, 73, 70,
            63, 76, 88, 55, 64,
            79, 80, 59, 92, 68,
            100, 77, 83, 45, 62,
            66, 59, 78, 85, 56,
            -2, -2, -2, -2, -2,

            -2, -2, -2, -2, -2,
            -2, -2, -2, -2, -2,
            -2, -2, -2, -2, -2,
            -2, -2, -2, -2, -2
    };


    public static void clearConsole() {
            try {
                String os = System.getProperty("os.name");
    
                if (os.contains("Windows")) {
                    new ProcessBuilder("cmd", "/c", "cls")

                            .inheritIO()
                            .start()
                            .waitFor();
                } else {
                    System.out.print("\033[H\033[2J");
                    System.out.flush();

                }
            } catch (Exception e) {
                System.out.println();
            }
        }


    public static void exit() {
            clearConsole();
            System.out.println("\n\t\tYou left the program...\n");
            System.exit(0);
        }


    public static void homePage() {
            Scanner input = new Scanner(System.in);
    
            while (true) {
                clearConsole();
    

                System.out.println("-----------------------------------------------------------------");
                System.out.println("|\t\t\tiCET Student Management System\t\t|");
                System.out.println("-----------------------------------------------------------------\n");
    
                System.out.println("[1] Student Management");
                System.out.println("\n[2] Batch Management");

                System.out.println("\n[3] Grade Management");
                System.out.println("\n[4] Report Generator");
                System.out.println("\n[5] Exit");
    
                System.out.print("\n\nEnter an option to continue > ");
                int option = input.nextInt();

    
                switch (option) {
                    case 1:
                        studentManagement();
                        break;
    

                    case 2:
                        batchManagement();
                        break;
    
                    case 3:
                        gradeManagement();

                        break;
    
                    case 4:
                        reportGenerator();
                        break;
    

                    case 5:
                        exit();
                        break;
    
                    default:
                        System.out.println("\nInvalid option!");

                        pause();
                }
            }
        }

//Student mangement
    public static void studentManagement() {

            Scanner input = new Scanner(System.in);
    
            while (true) {
                clearConsole();
    
                System.out.println("-----------------------------------------------------------------");

                System.out.println("|\t\t\tStudent Management\t\t\t|");
                System.out.println("-----------------------------------------------------------------\n");
    
                System.out.println("[1] Add Student");
                System.out.println("\n[2] Update Student");
                System.out.println("\n[3] View Student Profile");

                System.out.println("\n[4] Delete Student Profile");
                System.out.println("\n[5] Exit");
    
                System.out.print("\n\nEnter an option to continue > ");
                int studentOption = input.nextInt();
    

                switch (studentOption) {
                    case 1:
                        addStudent();
                        break;
    
                    case 2:

                        updateStudent();
                        break;
    
                    case 3:
                        viewStudentProfile();
                        break;

    
                    case 4:
                        deleteStudentProfile();
                        break;
    
                    case 5:

                        return;
    
                    default:
                        System.out.println("\nInvalid option!");
                        pause();
                }

            }
        }

    public static void extendBatchArrays() {
            int[] tempBatchNos = new int[batchNameArray.length + 1];
            int[] tempBatchStatus = new int[batchStatusArray.length + 1];

    
            for(int i=0; i<batchNameArray.length; i++){
                tempBatchNos[i] = batchNameArray[i];
                tempBatchStatus[i] = batchStatusArray[i];
            }
    

            batchNameArray = tempBatchNos;
            batchStatusArray = tempBatchStatus;
        }

    public static void extendArrays() {
            String[] tempStudentIDs = new String[regNoArray.length + 1];

            String[] tempStudentNames = new String[nameArray.length + 1];
            String[] tempNICs = new String[nicArray.length + 1];
            int[] tempPRFMarks = new int[prfArray.length + 1];
            int[] tempDBMSMarks = new int[dbmsArray.length + 1];
    
            for(int i=0; i<regNoArray.length; i++){

                tempStudentIDs[i] = regNoArray[i];
                tempStudentNames[i] = nameArray[i];
                tempNICs[i] = nicArray[i];
                tempPRFMarks[i] = prfArray[i];
                tempDBMSMarks[i] = dbmsArray[i];
            }

    
            regNoArray = tempStudentIDs;
            nameArray = tempStudentNames;
            nicArray = tempNICs;
            prfArray = tempPRFMarks;
            dbmsArray = tempDBMSMarks;

        }

    public static boolean checkBatchStatus(int batchNo) {
            for(int i=0; i<batchNameArray.length; i++){
                if (batchNo == batchNameArray[i]) {
                    return batchStatusArray[i] == ENROLLMENTOPEN;

                }
            }
            return false;
        }

    public static boolean checkNICIsExists(String NIC) {

            for(int i=0; i<nicArray.length; i++){
                if (NIC.equals(nicArray[i])) {
                    return true;
                }
            }
            return false;

        }

    public static String generateStudentId(int userInputBatchNo, int mode) {
            int studentCount = 0;
    
            for(int i=0; i<regNoArray.length; i++){

                if (regNoArray[i] != null) {
                    String studentId = regNoArray[i];
                    String batchNo = studentId.substring(4, 7);
                    int currentBatchNo = Integer.parseInt(batchNo);
    
                    if (currentBatchNo == userInputBatchNo) {

                        studentCount++;
                    }
                }
            }
    
            String studentId;

    
            if (mode == 1) {
                studentId = "PR" + 26 + userInputBatchNo
                        + String.format("%03d", studentCount + 1);
            } else {
                studentId = "OR" + 26 + userInputBatchNo

                        + String.format("%03d", studentCount + 1);
            }
    
            return studentId;
        }


    public static void addStudentDetailsToArrays(String studentId, String name, String NIC) {
            int lastIndex = regNoArray.length - 1;
    
            regNoArray[lastIndex] = studentId;
            nameArray[lastIndex] = name;
            nicArray[lastIndex] = NIC;

            prfArray[lastIndex] = -2;
            dbmsArray[lastIndex] = -2;
        }

    public static void addStudent() {
            Scanner input = new Scanner(System.in);

            while (true) {
                clearConsole();
    
                System.out.println("-----------------------------------------------------------------");
                System.out.println("|\t\t\t\tAdd Student\t\t\t|");

                System.out.println("-----------------------------------------------------------------\n");
    
                System.out.print("Input batch number (Student should be added): ");
                int batchNo = input.nextInt();
    
                if (!checkBatchStatus(batchNo)) {

                    System.out.println("\nStudent cannot be added because enrollment is closed or batch does not exist.");
    
                    System.out.print("\nDo you want to try another batch (Y/N): ");
                    char retryOpt = input.next().charAt(0);
    
                    if (retryOpt == 'Y' || retryOpt == 'y') {

                        continue;
                    }
                    return;
                }
    
                System.out.print("Enter Student NIC: ");

                String NIC = input.next();
    
                if (checkNICIsExists(NIC)) {
                    System.out.println("\nThis student is already added to the system.");
                    System.out.print("Do you want to try again (Y/N): ");
                    char retryOpt = input.next().charAt(0);

    
                    if (retryOpt == 'Y' || retryOpt == 'y') {
                        continue;
                    }
                    return;
                }

    
                input.nextLine();
                System.out.print("Enter Student name: ");
                String studentName = input.nextLine();
    
                System.out.print("Enter Lecturer Mode (1- PHYSICAL / 2- ONLINE): ");

                int lecturerMode = input.nextInt();
    
                while (lecturerMode != 1 && lecturerMode != 2) {
                    System.out.print("Invalid mode. Enter 1 for PHYSICAL or 2 for ONLINE: ");
                    lecturerMode = input.nextInt();
                }

    
                String studentId = generateStudentId(batchNo, lecturerMode);
    
                System.out.println("\nStudent Registration No - " + studentId);
    
                extendArrays();

                addStudentDetailsToArrays(studentId, studentName, NIC);
    
                System.out.println("\nStudent added successfully...");
    
                System.out.print("\nDo you want to add another student (Y/N): ");
                char retryOpt = input.next().charAt(0);

    
                if (retryOpt != 'Y' && retryOpt != 'y') {
                    return;
                }
            }
        }


    public static int isRegistrationNoExists(String registrationNo) {
            for(int i=0; i<regNoArray.length; i++){
                if (registrationNo.equals(regNoArray[i])) {
                    return i;
                }

            }
            return -1;
        }

    public static void printStudentFullDetails(int index) {
            System.out.println("\tRegistration No      : " + regNoArray[index]);

            System.out.println("\tStudent Name         : " + nameArray[index]);
            System.out.println("\tStudent NIC          : " + nicArray[index]);
    
            if (prfArray[index] == -2) {
                System.out.println("\tStudent PRF Marks    : Not Conducted");
            } else if (prfArray[index] == -1) {

                System.out.println("\tStudent PRF Marks    : Absent");
            } else {
                System.out.println("\tStudent PRF Marks    : " + prfArray[index]);
            }
    
            if (dbmsArray[index] == -2) {

                System.out.println("\tStudent DBMS Marks   : Not Conducted");
            } else if (dbmsArray[index] == -1) {
                System.out.println("\tStudent DBMS Marks   : Absent");
            } else {
                System.out.println("\tStudent DBMS Marks   : " + dbmsArray[index]);
            }

    
            System.out.println("\tStudent GPA          : " + calculateGPA(index));
        }

    public static double getGPA(int marks) {
            if (marks >= 90) {

                return 4.25;
            } else if (marks >= 80) {
                return 4.00;
            } else if (marks >= 75) {
                return 3.70;
            } else if (marks >= 70) {

                return 3.30;
            } else if (marks >= 65) {
                return 3.00;
            } else if (marks >= 60) {
                return 2.70;
            } else if (marks >= 55) {

                return 2.30;
            } else if (marks >= 50) {
                return 2.00;
            } else if (marks >= 45) {
                return 1.70;
            } else if (marks >= 40) {

                return 1.30;
            } else if (marks >= 30) {
                return 1.00;
            } else {
                return 0.70;
            }

        }

    public static double calculateGPA(int index) {
            int prfMarks = prfArray[index];
            int dbmsMarks = dbmsArray[index];
    

            double prfGPA = 0.0;
            double dbmsGPA = 0.0;
            int subjectCount = 0;
    
            if (prfMarks >= 0) {
                prfGPA = getGPA(prfMarks);

                subjectCount++;
            }
    
            if (dbmsMarks >= 0) {
                dbmsGPA = getGPA(dbmsMarks);
                subjectCount++;

            }
    
            if (subjectCount == 0) {
                return 0.0;
            }
    

            return (prfGPA + dbmsGPA) / subjectCount;
        }

    public static void viewStudentProfile() {
            Scanner input = new Scanner(System.in);
    

            while (true) {
                clearConsole();
    
                System.out.println("------------------------------------------------");
                System.out.println("|\t\tView Student's Profile\t\t|");
                System.out.println("------------------------------------------------\n");

    
                System.out.print("Enter Student Registration No: ");
                String registrationNo = input.next().toUpperCase();
    
                int index = isRegistrationNoExists(registrationNo);
    

                if (index >= 0) {
                    System.out.println();
                    printStudentFullDetails(index);
                } else {
                    System.out.println("\nThis student does not exists in the system...");
                }

    
                System.out.print("\nDo you want to search another student (Y/N): ");
                char retryOpt = input.next().charAt(0);
    
                if (retryOpt != 'Y' && retryOpt != 'y') {
                    return;

                }
            }
        }

    public static void updateStudent() {
        Scanner input = new Scanner(System.in);

        do {
            clearConsole();

            System.out.println("-------------------------------------------------------------------------");
            System.out.println("|\t\t\t\tUpdate Student\t\t\t\t|");
            System.out.println("-------------------------------------------------------------------------\n");

            System.out.print("Enter Student Registration No: ");
            String registrationNo = input.next().toUpperCase();

            int index = isRegistrationNoExists(registrationNo);

            if (index == -1) {
                System.out.println("\nThis student does not exists in the system...");
            } else {
                System.out.println("\n\t\tStudent Name\t: " + nameArray[index]);
                System.out.println("\t\tStudent NIC\t: " + nicArray[index]);

                System.out.println("\nWhat do you want to update ?");
                System.out.println("\t\t(01) Student Name");
                System.out.println("\t\t(02) Student NIC");

                System.out.print("\nEnter your option - ");
                int option = input.nextInt();

                if (option == 1) {
                    clearConsole();

                    System.out.println("Student Name Update");
                    System.out.println("===================\n");

                    System.out.println("Registration No\t: " + regNoArray[index]);
                    System.out.println("Student NIC\t: " + nicArray[index]);
                    System.out.println("Student Current Name\t: " + nameArray[index]);

                    input.nextLine();
                    System.out.print("\nEnter student name to update - ");
                    String newName = input.nextLine();

                    nameArray[index] = newName;

                    System.out.println("\nStudent name updated successfully...");

                } else if (option == 2) {
                    clearConsole();

                    System.out.println("Student NIC Update");
                    System.out.println("==================\n");

                    System.out.println("Registration No\t: " + regNoArray[index]);
                    System.out.println("Student Name\t: " + nameArray[index]);
                    System.out.println("Student Current NIC\t: " + nicArray[index]);

                    System.out.print("\nEnter student NIC to update - ");
                    String newNIC = input.next();

                    if (!newNIC.equals(nicArray[index]) && checkNICIsExists(newNIC)) {
                        System.out.println("\nThis NIC is already used by another student.");
                    } else {
                        nicArray[index] = newNIC;
                        System.out.println("\nStudent NIC updated successfully...");
                    }

                } else {
                    System.out.println("\nInvalid option...");
                }
            }

            System.out.print("\nDo you want to update another student (Y/N): ");
            char retryOpt = input.next().charAt(0);

            if (retryOpt != 'Y' && retryOpt != 'y') {
                return;
            }

        } while (true);
    }

    public static boolean isReEnter(String option) {
            return option.equalsIgnoreCase("Y");
        }

    
        public static void deleteStudentProfile() {
            Scanner input = new Scanner(System.in);
            String stuRegNo = "";
            boolean isRegFound = false;
            boolean repeat = true;

    
            do {
                clearConsole();
                System.out.println("-----------------------------------------------------------------");
                System.out.println("|\t\t\tDelete Student Profile\t\t\t|");
                System.out.println("-----------------------------------------------------------------\n");

                System.out.print("Enter Students Registration No : ");
                stuRegNo = input.next();
                isRegFound = false;
    
                for(int i=0; i<regNoArray.length; i++){
                    if (stuRegNo.equalsIgnoreCase(regNoArray[i])) {

                        isRegFound = true;
                        clearConsole();
                        System.out.println("-----------------------------------------------------------------");
                        System.out.println("|\t\t\tDelete Student Profile\t\t\t|");
                        System.out.println("-----------------------------------------------------------------\n");
    

                        String PRFmarks = "" + prfArray[i];
                        String DBMSmarks = "" + dbmsArray[i];
    
                        if (prfArray[i] == -1) {
                            PRFmarks = "Absent";
                        } else if (prfArray[i] == -2) {

                            PRFmarks = "Not Conducted";
                        }
                        if (dbmsArray[i] == -1) {
                            DBMSmarks = "Absent";
                        } else if (dbmsArray[i] == -2) {
                            DBMSmarks = "Not Conducted";

                        }
    
                        System.out.println("Registration no\t\t: " + regNoArray[i]);
                        System.out.println("Student Name\t\t: " + nameArray[i]);
                        System.out.println("Student NIC\t\t: " + nicArray[i]);
                        System.out.println("Student PRF Marks\t: " + PRFmarks);

                        System.out.println("Student DBMS Marks\t: " + DBMSmarks);
                        System.out.println("Student GPA\t\t: " + calculateGPA(i));
    
                        System.out.print("Do you want to delete this student profile(Y/N) : ");
                        String delete = input.next();
                        repeat = isReEnter(delete);

    
                        if (repeat) {
                            deleteFromArrays(stuRegNo);
                            System.out.println("\tStudent was Successfully deleted from the system.");
                        }
                        break;

                    }
                }
    
                if (isRegFound == false) {
                    System.out.println("\n\tThis student does not exists in the system...\n");
                }

    
                System.out.print("Do you want to delete another student profile(Y/N) : ");
                String reEnter = input.next();
                repeat = isReEnter(reEnter);
    
            } while (repeat);

        }

    public static void deleteFromArrays(String stuRegNo) {
            String[] temp_regNoArray = new String[regNoArray.length - 1];
            String[] temp_nicArray = new String[nicArray.length - 1];
            String[] temp_nameArray = new String[nameArray.length - 1];

            int[] temp_prfArray = new int[prfArray.length - 1];
            int[] temp_dbmsArray = new int[dbmsArray.length - 1];
    
            int j = 0;
            for(int i=0; i<regNoArray.length; i++){
                if (stuRegNo.equalsIgnoreCase(regNoArray[i])) {

                    continue;
                }
                temp_regNoArray[j] = regNoArray[i];
                temp_nicArray[j] = nicArray[i];
                temp_nameArray[j] = nameArray[i];
                temp_prfArray[j] = prfArray[i];

                temp_dbmsArray[j] = dbmsArray[i];
                j++;
            }
    
            regNoArray = temp_regNoArray;
            nicArray = temp_nicArray;

            nameArray = temp_nameArray;
            prfArray = temp_prfArray;
            dbmsArray = temp_dbmsArray;
        }

    public static void pause() {

            Scanner input = new Scanner(System.in);
            System.out.print("\nPress Enter to continue...");
            input.nextLine();
        }

    //batch management

    public static void batchManagement() {
        Scanner input = new Scanner(System.in);

        do {
            clearConsole();


            System.out.println("-------------------------------------------------------------------------");
            System.out.println("|\t\t\t\tBatch Management\t\t\t|");
            System.out.println("-------------------------------------------------------------------------\n");

            System.out.println("[1] Add Batch");
            System.out.println("\n[2] Update Batch");

            System.out.println("\n[3] View Batches");
            System.out.println("\n[4] Exit");

            System.out.print("\n\nEnter an option to continue > ");
            int option = input.nextInt();


            switch (option) {
                case 1:
                    addBatch();
                    break;
                case 2:
                    updateBatch();

                    break;
                case 3:
                    viewBatches();
                    break;
                case 4:
                    return;

                default:
                    System.out.println("\nInvalid option!");
                    pause();
            }
        } while (true);
    }


    //add batch
    public static void addBatch() {
        Scanner input = new Scanner(System.in);

        do {

            clearConsole();

            System.out.println("-------------------------------------------------------------------------");
            System.out.println("|\t\t\t\tAdd Batch\t\t\t\t|");
            System.out.println("-------------------------------------------------------------------------\n");


            System.out.print("Enter Batch Number : ");
            int batch = input.nextInt();

            if (findBatch(batch) != -1) {
                System.out.println("\nThis batch is already added to the system...");
            } else if (batch < 100) {

                System.out.println("\nBatch number must start from 100.");
            } else {
                addBatchArrays(batch);
                System.out.println("\nBatch added successfully.");
                System.out.println("Batch Number : " + batch);
                System.out.println("Batch Status : ENROLLMENTOPEN");

            }

            System.out.print("\nDo you want to add another batch (Y/N): ");
            char retryOpt = input.next().charAt(0);

            if (retryOpt != 'Y' && retryOpt != 'y') {

                return;
            }
        } while (true);
    }

    public static void addBatchArrays(int batch) {

        int newSize = batchNameArray.length + 1;

        int[] newBatch = new int[newSize];
        int[] newStatus = new int[newSize];

        for(int i=0; i<batchNameArray.length; i++){

            newBatch[i] = batchNameArray[i];
            newStatus[i] = batchStatusArray[i];
        }

        newBatch[newSize - 1] = batch;
        newStatus[newSize - 1] = ENROLLMENTOPEN;


        batchNameArray = newBatch;
        batchStatusArray = newStatus;
    }

    //update batch

    public static void updateBatch() {
        Scanner input = new Scanner(System.in);

        do {
            clearConsole();


            System.out.println("-------------------------------------------------------------------------");
            System.out.println("|\t\t\t\tUpdate Batch\t\t\t|");
            System.out.println("-------------------------------------------------------------------------\n");

            System.out.print("Enter Batch Number : ");
            int batch = input.nextInt();


            int index = findBatch(batch);

            if (index == -1) {
                System.out.println("\nThis batch does not exist in the system.");
            } else {

                System.out.println("\nBatch Number : " + batch);

                if (batchStatusArray[index] == ENROLLMENTOPEN) {
                    System.out.println("Current Status : ENROLLMENTOPEN");
                } else {
                    System.out.println("Current Status : ENROLLMENTCLOSED");

                }

                System.out.println("\n[1] Open Enrollment");
                System.out.println("[0] Close Enrollment");

                System.out.print("\nEnter new status : ");

                int status = input.nextInt();

                if (status == 1 || status == 0) {
                    batchStatusArray[index] = status;
                    System.out.println("\nBatch status changed successfully.");
                } else {

                    System.out.println("\nInvalid status.");
                }
            }

            System.out.print("\nDo you want to update another batch (Y/N): ");
            char retryOpt = input.next().charAt(0);


            if (retryOpt != 'Y' && retryOpt != 'y') {
                return;
            }
        } while (true);
    }


    //view batches
    public static void viewBatches() {
        Scanner input = new Scanner(System.in);

        do {

            clearConsole();

            System.out.println("-------------------------------------------------------------------------");
            System.out.println("|\t\t\t\tView Batches\t\t\t|");
            System.out.println("-------------------------------------------------------------------------\n");


            System.out.printf("%-15s %-20s %-15s%n",
                    "Batch Number", "Student Count", "Status");

            System.out.println("------------------------------------------------------------");

            for(int i=0; i<batchNameArray.length; i++){

                int count = getBatchStudentCount(batchNameArray[i]);

                String status;

                if (batchStatusArray[i] == ENROLLMENTOPEN) {
                    status = "ENROLLMENTOPEN";

                } else {
                    status = "ENROLLMENTCLOSED";
                }

                System.out.printf("%-15d %-20d %-15s%n",
                        batchNameArray[i], count, status);

            }

            System.out.print("\nDo you want to stay here (Y/N): ");
            char retryOpt = input.next().charAt(0);

            if (retryOpt != 'Y' && retryOpt != 'y') {

                return;
            }
        } while (true);
    }

    //grade management

    public static void gradeManagement() {
        Scanner input = new Scanner(System.in);

        do {
            clearConsole();


            System.out.println("-------------------------------------------------------------------------");
            System.out.println("|\t\t\t\tGrade Management\t\t\t|");
            System.out.println("-------------------------------------------------------------------------\n");

            System.out.println("[1] PRF Marks Update");
            System.out.println("\n[2] DBMS Marks Update");

            System.out.println("\n[3] Exit");

            System.out.print("\n\nEnter an option to continue > ");
            int option = input.nextInt();

            switch (option) {

                case 1:
                    updatePRF();
                    break;
                case 2:
                    updateDBMS();
                    break;

                case 3:
                    return;
                default:
                    System.out.println("\nInvalid option!");
                    pause();
            }

        } while (true);
    }

    //prf marks update
    public static void updatePRF() {
        Scanner input = new Scanner(System.in);


        do {
            clearConsole();

            System.out.println("-------------------------------------------------------------------------");
            System.out.println("|\t\t\t\tPRF Marks Update\t\t\t|");

            System.out.println("-------------------------------------------------------------------------\n");

            System.out.print("Enter Student Registration No : ");
            String regNo = input.next();

            int index = isRegistrationNoExists(regNo);


            if (index == -1) {
                System.out.println("\nThis student does not exists in the system...");
            } else {
                printStudentFullDetails(index);


                System.out.print("\nEnter PRF Marks (-1 for absent / 0-100): ");
                int marks = input.nextInt();

                while (marks < -1 || marks > 100) {
                    System.out.print("Invalid marks. Enter -1 or 0-100: ");
                    marks = input.nextInt();

                }

                prfArray[index] = marks;
                System.out.println("\nPRF marks updated successfully.");
            }


            System.out.print("\nDo you want to update another student (Y/N): ");
            char retryOpt = input.next().charAt(0);

            if (retryOpt != 'Y' && retryOpt != 'y') {
                return;
            }

        } while (true);
    }

    //dbms marks update
    public static void updateDBMS() {
        Scanner input = new Scanner(System.in);


        do {
            clearConsole();

            System.out.println("-------------------------------------------------------------------------");
            System.out.println("|\t\t\t\tDBMS Marks Update\t\t|");

            System.out.println("-------------------------------------------------------------------------\n");

            System.out.print("Enter Student Registration No : ");
            String regNo = input.next();

            int index = isRegistrationNoExists(regNo);


            if (index == -1) {
                System.out.println("\nThis student does not exists in the system...");
            } else {
                printStudentFullDetails(index);


                System.out.print("\nEnter DBMS Marks (-1 for absent / 0-100): ");
                int marks = input.nextInt();

                while (marks < -1 || marks > 100) {
                    System.out.print("Invalid marks. Enter -1 or 0-100: ");
                    marks = input.nextInt();

                }

                dbmsArray[index] = marks;
                System.out.println("\nDBMS marks updated successfully.");
            }


            System.out.print("\nDo you want to update another student (Y/N): ");
            char retryOpt = input.next().charAt(0);

            if (retryOpt != 'Y' && retryOpt != 'y') {
                return;
            }

        } while (true);
    }


    //report generator
    public static void reportGenerator() {
        Scanner input = new Scanner(System.in);


        do {
            clearConsole();

            System.out.println("-------------------------------------------------------------------------");
            System.out.println("|\t\t\t\tReport Generator\t\t\t|");

            System.out.println("-------------------------------------------------------------------------\n");

            System.out.println("[1] Student Registration Report");
            System.out.println("\n[2] Batch-wise Student Report");
            System.out.println("\n[3] Industry Training Eligibility Report");
            System.out.println("\n[4] Exit");


            System.out.print("\n\nEnter an option to continue > ");
            int option = input.nextInt();

            switch (option) {
                case 1:

                    studentRegistrationReport();
                    break;
                case 2:
                    batchWiseReport();
                    break;
                case 3:

                    industryTrainingReport();
                    break;
                case 4:
                    return;
                default:
                    System.out.println("\nInvalid option!");

                    pause();
            }
        } while (true);
    }

    //student registration report

    public static void studentRegistrationReport() {
        Scanner input = new Scanner(System.in);

        do {
            clearConsole();


            System.out.println("-------------------------------------------------------------------------");
            System.out.println("|\t\t\tStudent Registration Report\t\t\t|");
            System.out.println("-------------------------------------------------------------------------\n");

            int[] order = createOrder();
            sortByName(order);


            System.out.printf("%-25s %-12s %-12s %-8s %-8s %-8s%n",
                    "Student Name", "Batch", "Reg No", "PRF", "DBMS", "GPA");

            System.out.println("-------------------------------------------------------------------------------");


            for (int i = 0; i < order.length; i++) {
                int index = order[i];
                int batch = getStudentBatch(index);

                System.out.printf("%-25s %-12d %-12s %-8s %-8s %-8.3f%n",
                        nameArray[index],

                        batch,
                        regNoArray[index],
                        getMarkDisplay(prfArray[index]),
                        getMarkDisplay(dbmsArray[index]),
                        calculateGPA(index));
            }


            System.out.print("\nDo you want to stay here (Y/N): ");
            char retryOpt = input.next().charAt(0);

            if (retryOpt != 'Y' && retryOpt != 'y') {
                return;

            }
        } while (true);
    }

    //batch wise student report
    public static void batchWiseReport() {

        Scanner input = new Scanner(System.in);

        do {
            clearConsole();

            System.out.println("-------------------------------------------------------------------------");

            System.out.println("|\t\t\tBatch-wise Student Report\t\t\t|");
            System.out.println("-------------------------------------------------------------------------\n");

            System.out.print("Enter Batch Number : ");
            int batch = input.nextInt();


            if (findBatch(batch) == -1) {
                System.out.println("\nThis batch does not exist in the system.");
            } else {
                System.out.printf("%-25s %-12s %-8s %-8s %-8s%n",
                        "Student Name", "Reg No", "PRF", "DBMS", "GPA");


                System.out.println("-----------------------------------------------------------------------");

                for(int i=0; i<regNoArray.length; i++){
                    if (getStudentBatch(i) == batch) {
                        System.out.printf("%-25s %-12s %-8s %-8s %-8.3f%n",
                                nameArray[i],

                                regNoArray[i],
                                getMarkDisplay(prfArray[i]),
                                getMarkDisplay(dbmsArray[i]),
                                calculateGPA(i));
                    }
                }

            }

            System.out.print("\nDo you want to stay here (Y/N): ");
            char retryOpt = input.next().charAt(0);

            if (retryOpt != 'Y' && retryOpt != 'y') {

                return;
            }
        } while (true);
    }

    //industry training report
    public static void industryTrainingReport() {
        Scanner input = new Scanner(System.in);

        do {
            clearConsole();


            System.out.println("-------------------------------------------------------------------------");
            System.out.println("|\t\tIndustry Training Eligibility Report\t\t\t|");
            System.out.println("-------------------------------------------------------------------------\n");

            System.out.printf("%-12s %-12s %-25s %-8s %-8s %-8s%n",
                    "Batch", "Reg No", "Student Name", "PRF", "DBMS", "GPA");


            System.out.println("--------------------------------------------------------------------------------");

            for(int i=0; i<regNoArray.length; i++){
                double gpa = calculateGPA(i);


                if (gpa > 3.25 &&
                        prfArray[i] > 50 &&
                        dbmsArray[i] > 50) {

                    System.out.printf("%-12d %-12s %-25s %-8d %-8d %-8.3f%n",
                            getStudentBatch(i),

                            regNoArray[i],
                            nameArray[i],
                            prfArray[i],
                            dbmsArray[i],
                            gpa);
                }

            }

            System.out.print("\nDo you want to stay here (Y/N): ");
            char retryOpt = input.next().charAt(0);

            if (retryOpt != 'Y' && retryOpt != 'y') {

                return;
            }
        } while (true);
    }

    public static int findStudent(String regNo) {

        for(int i=0; i<regNoArray.length; i++){
            if(regNoArray[i] != null &&
                    regNoArray[i].equalsIgnoreCase(regNo)) {
                return i;
            }
        }

        return -1;
    }

    public static int findNIC(String nic) {
        for(int i=0; i<nicArray.length; i++){
            if(nicArray[i] != null && 
                    nicArray[i].equals(nic)) {
                return i;
            }
        }
        return -1;
    }


    public static int findBatch(int batch) {
        for(int i=0; i<batchNameArray.length; i++){
            if(batchNameArray[i] == batch){
                return i;
            }

        }
        return -1;
    }

    public static int getStudentBatch(int index) {
        String regNo = regNoArray[index];

        return Integer.parseInt(regNo.substring(4, 7));
    }

    public static int getBatchStudentCount(int batch) {
        int count = 0;


        for(int i=0; i<regNoArray.length; i++){
            if(regNoArray[i] != null && getStudentBatch(i) == batch) {
                count++;
            }
        }


        return count;
    }

    public static void batchStudentCountIncrease(int batch) {
    }


    public static void batchStudentCountDecrease(int batch) {
    }

    public static int[] createOrder() {
        int[] order = new int[regNoArray.length];


        for (int i = 0; i < order.length; i++) {
            order[i] = i;
        }

        return order;
    }


    public static void sortByName(int[] order) {
        for (int i = 0; i < order.length - 1; i++) {
            for (int j = 0; j < order.length - i - 1; j++) {
                if (nameArray[order[j]].compareToIgnoreCase(
                        nameArray[order[j + 1]]) > 0) {


                    int temp = order[j];
                    order[j] = order[j + 1];
                    order[j + 1] = temp;
                }
            }

        }
    }

    public static String getMarkDisplay(int mark) {
        if (mark == -1) {
            return "Absent";

        }

        if (mark == -2) {
            return "N/A";
        }


        return String.valueOf(mark);
    }

    // main method
    public static void main(String args[]) {
        homePage();

    }
}
