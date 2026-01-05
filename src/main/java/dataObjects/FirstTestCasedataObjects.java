package dataObjects;
import utils.ReadExcel;
import java.time.LocalDate;

import java.time.format.DateTimeFormatter;
import java.util.ArrayList;

public class FirstTestCasedataObjects {

    public static ReadExcel RE = new ReadExcel();
    private String Name;
    public String getName() {
        Name = RE.getExcelValuesByColumnAndAlias("testData.xlsx","Sheet1","Test001","Name");
        return Name;
    }

    public void setName(String name) {
        Name = name;
    }

    private String Email;

    public String getEmail(){
        Email = RE.getExcelValuesByColumnAndAlias("testData.xlsx","Sheet1","Test001","Email");
        return Email;
    }
    public void setEmail(String email) {
        Email = email;
    }
    private String Phone;
    public String getNumber() {
        Phone = RE.getExcelValuesByColumnAndAlias("testData.xlsx","Sheet1","Test001","Phone");
        return Phone;
    }

    public void setNumber(String phone) {
        Phone = phone;
    }
    private String Address;
    public String getAddress() {
        Address = RE.getExcelValuesByColumnAndAlias("testData.xlsx","Sheet1","Test001","Address");
        return Address;
    }

    public void setAddress(String address) {
        Address = address;
    }
    private String Gender;
    public String getGender() {
        Gender = RE.getExcelValuesByColumnAndAlias("testData.xlsx","Sheet1","Test001","Gender");
        return Gender;
    }

    public void setGender(String gender) {
        Gender = gender;
    }

    private String Days;
    public String getDays() {
        Days = RE.getExcelValuesByColumnAndAlias("testData.xlsx","Sheet1","Test001","Days");
        return Days;
    }

    public void setDays(String days) {
        Days = days;
    }

    private String Country;
    public String getCountry() {
        Country = RE.getExcelValuesByColumnAndAlias("testData.xlsx","Sheet1","Test001","Country");
        return Country;
    }

    public void setCountry(String country) {
        Country = country;
    }

    private String Colour;
    public String getColour() {
        Colour = RE.getExcelValuesByColumnAndAlias("testData.xlsx","Sheet1","Test001","Colours");
        return Colour;
    }


    public void setColour(String colour) {
        Colour = colour;
    }
    private String Animals;
    public String getAnimal() {
        Animals = RE.getExcelValuesByColumnAndAlias("testData.xlsx","Sheet1","Test001","Animals");
        return Animals;
    }

    public void setAnimal(String animal) {
        Animals = animal;
    }
    private String Date1;
    public void setDate1(String date1) {
        Date1 = date1;
    }


    public String getDate1(){
        Date1 = RE.getExcelValuesByColumnAndAlias("testData.xlsx","Sheet1","Test001","Date1");
        Date1 = this.getDateFromDateObject(Date1,"MM/dd/yyyy");
        return Date1;
    }

    private String Date2;
    public String getDate2() {
        Date2 = RE.getExcelValuesByColumnAndAlias("testData.xlsx","Sheet1","Test001","Date2");
        Date2 = this.getDateFromDateObject(Date2,"MM/dd/yyyy");
        return Date2;
    }

    public void setDate2(String date2) {
        Date2 = date2;
    }

    private String DateRangeFrom;
    public String getDateRangeFrom() {
        DateRangeFrom = RE.getExcelValuesByColumnAndAlias("testData.xlsx","Sheet1","Test001","DateRangeFrom");
        DateRangeFrom = this.getDateFromDateObject(DateRangeFrom,"dd-MM-yyyy");
        return DateRangeFrom;
    }

    public void setDateRangeFrom(String dateRangeFrom) {
        DateRangeFrom = dateRangeFrom;
    }

    private String DateRangeTo;
    public String getDateRangeTo() {
        DateRangeTo = RE.getExcelValuesByColumnAndAlias("testData.xlsx","Sheet1","Test001","DateRangeTo");
        DateRangeTo = this.getDateFromDateObject(DateRangeTo,"dd-MM-yyyy");
        return DateRangeTo;
    }

    public void setDateRangeTo(String dateRangeTo) {
        DateRangeTo = dateRangeTo;
    }

    public String getDateFromDateObject(String date,String dateFormat){
        LocalDate currDate = LocalDate.now();
        if(date.contains("+")){
            String[] arrDate = date.split("[+]");
            String incrementDays = arrDate[arrDate.length-1];
            Integer incrDays = Integer.parseInt(incrementDays);
            date = currDate.plusDays(incrDays).format(DateTimeFormatter.ofPattern(dateFormat));
        }else if(date.contains("-")){
            String[] arrDate = Date1.split("[-]");
            String incrementDays = arrDate[arrDate.length-1];
            Integer incrDays = Integer.parseInt(incrementDays);
            date = currDate.minusDays(incrDays).format(DateTimeFormatter.ofPattern(dateFormat));
        }else {
            date = currDate.format(DateTimeFormatter.ofPattern(dateFormat));
        }
        return date;
    }





    public ArrayList getRowsForFirstTest(){
        ArrayList<String> values = RE.getExcelValuesByAlias("testData.xlsx","Sheet1","Test001");
        return values;
    }
}
