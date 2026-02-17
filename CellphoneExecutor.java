class CellphoneExecutor {

    public static void main(String[] args) {

        String contactName;
        long contactNo;

        contactName = "Virat Kohli";
        contactNo = Cellphone.getContactNumber(contactName);
        System.out.println("The Contact No of " + contactName + " is: " + contactNo);

        contactName = "Vijayalaxmi";
        contactNo = Cellphone.getContactNumber(contactName);
        System.out.println("The Contact No of " + contactName + " is: " + contactNo);

        contactName = "Appajji";
        contactNo = Cellphone.getContactNumber(contactName);
        System.out.println("The Contact No of " + contactName + " is: " + contactNo);
    }
}
