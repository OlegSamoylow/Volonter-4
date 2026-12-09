package com.volunteer;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

/*
  Колекція, в якій зберігається документ бази даних MongoDB, що представляє
  запис про участь волонтера у зміні громадського проєкту волонтерського центру.
*/
@Document(collection = "volunteer-shift")
public class VolunteerShift {
    @Id
    private String id;
    private String volunteerFirstName;
    private String volunteerLastName;
    private String coordinatorFirstName;
    private String coordinatorLastName;
    private String centerHeadLastName;
    private String projectName;
    private String projectLocation;
    private String shiftDate;
    private String startTime;
    private String endTime;
    private String hoursWorked;
    private String participationStatus;

    public VolunteerShift(String volunteerFirstName, String volunteerLastName, String coordinatorFirstName, String coordinatorLastName, String centerHeadLastName, String projectName, String projectLocation, String shiftDate, String startTime, String endTime, String hoursWorked, String participationStatus) {
        this.volunteerFirstName = volunteerFirstName;
        this.volunteerLastName = volunteerLastName;
        this.coordinatorFirstName = coordinatorFirstName;
        this.coordinatorLastName = coordinatorLastName;
        this.centerHeadLastName = centerHeadLastName;
        this.projectName = projectName;
        this.projectLocation = projectLocation;
        this.shiftDate = shiftDate;
        this.startTime = startTime;
        this.endTime = endTime;
        this.hoursWorked = hoursWorked;
        this.participationStatus = participationStatus;
    }

    public String getId() {
        return id;
    }

    public String getVolunteerFirstName() {
        return volunteerFirstName;
    }

    public String getVolunteerLastName() {
        return volunteerLastName;
    }

    public String getCoordinatorFirstName() {
        return coordinatorFirstName;
    }

    public String getCoordinatorLastName() {
        return coordinatorLastName;
    }

    public String getCenterHeadLastName() {
        return centerHeadLastName;
    }

    public String getProjectName() {
        return projectName;
    }

    public String getProjectLocation() {
        return projectLocation;
    }

    public String getShiftDate() {
        return shiftDate;
    }

    public String getStartTime() {
        return startTime;
    }

    public String getEndTime() {
        return endTime;
    }

    public String getHoursWorked() {
        return hoursWorked;
    }

    public String getParticipationStatus() {
        return participationStatus;
    }

    @Override
    public String toString() {
        return "VolunteerShift {" +
                " id=\"" + id + "\"\n" +
                " volunteerFirstName=\"" + volunteerFirstName + "\"\n" +
                " volunteerLastName=\"" + volunteerLastName + "\"\n" +
                " coordinatorFirstName=\"" + coordinatorFirstName + "\"\n" +
                " coordinatorLastName=\"" + coordinatorLastName + "\"\n" +
                " centerHeadLastName=\"" + centerHeadLastName + "\"\n" +
                " projectName=\"" + projectName + "\"\n" +
                " projectLocation=\"" + projectLocation + "\"\n" +
                " shiftDate=\"" + shiftDate + "\"\n" +
                " startTime=\"" + startTime + "\"\n" +
                " endTime=\"" + endTime + "\"\n" +
                " hoursWorked=\"" + hoursWorked + "\"\n" +
                " participationStatus=\"" + participationStatus + "\"\n" +
                "}";
    }
}
