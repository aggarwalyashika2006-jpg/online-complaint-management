package model;

import java.io.Serializable;
import java.time.LocalDateTime;

public class Complaint implements Serializable {

    private static final long serialVersionUID = 1L;

    private String complaintId;
    private String userId;

    private String title;
    private String description;

    private ComplaintCategory category;
    private ComplaintPriority priority;
    private ComplaintStatus status;

    private String assignedTo;
    private String resolution;
    private String feedback;

    private LocalDateTime createdDate;
    private LocalDateTime updatedDate;

    public Complaint() {
    }

    public Complaint(String complaintId,
                     String userId,
                     String title,
                     String description,
                     ComplaintCategory category,
                     ComplaintPriority priority) {

        this.complaintId = complaintId;
        this.userId = userId;
        this.title = title;
        this.description = description;
        this.category = category;
        this.priority = priority;

        this.status = ComplaintStatus.OPEN;
        this.assignedTo = "Not Assigned";
        this.resolution = "";
        this.feedback = "";

        this.createdDate = LocalDateTime.now();
        this.updatedDate = LocalDateTime.now();
    }

    public String getComplaintId() {
        return complaintId;
    }

    public void setComplaintId(String complaintId) {
        this.complaintId = complaintId;
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
        touch();
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
        touch();
    }

    public ComplaintCategory getCategory() {
        return category;
    }

    public void setCategory(ComplaintCategory category) {
        this.category = category;
        touch();
    }

    public ComplaintPriority getPriority() {
        return priority;
    }

    public void setPriority(ComplaintPriority priority) {
        this.priority = priority;
        touch();
    }

    public ComplaintStatus getStatus() {
        return status;
    }

    public void setStatus(ComplaintStatus status) {
        this.status = status;
        touch();
    }

    public String getAssignedTo() {
        return assignedTo;
    }

    public void setAssignedTo(String assignedTo) {
        this.assignedTo = assignedTo;
        touch();
    }

    public String getResolution() {
        return resolution;
    }

    public void setResolution(String resolution) {
        this.resolution = resolution;
        touch();
    }

    public String getFeedback() {
        return feedback;
    }

    public void setFeedback(String feedback) {
        this.feedback = feedback;
        touch();
    }

    public LocalDateTime getCreatedDate() {
        return createdDate;
    }

    public void setCreatedDate(LocalDateTime createdDate) {
        this.createdDate = createdDate;
    }

    public LocalDateTime getUpdatedDate() {
        return updatedDate;
    }

    public void setUpdatedDate(LocalDateTime updatedDate) {
        this.updatedDate = updatedDate;
    }

    private void touch() {
        updatedDate = LocalDateTime.now();
    }

    @Override
    public String toString() {

        return complaintId + "|" +
                userId + "|" +
                title + "|" +
                description + "|" +
                category.name() + "|" +
                priority.name() + "|" +
                status.name() + "|" +
                assignedTo + "|" +
                resolution + "|" +
                feedback + "|" +
                createdDate + "|" +
                updatedDate;
    }

    public static Complaint fromString(String line) {

        String[] parts = line.split("\\|", -1);

        Complaint complaint = new Complaint();

        complaint.complaintId = parts[0];
        complaint.userId = parts[1];
        complaint.title = parts[2];
        complaint.description = parts[3];
        complaint.category = ComplaintCategory.valueOf(parts[4]);
        complaint.priority = ComplaintPriority.valueOf(parts[5]);
        complaint.status = ComplaintStatus.valueOf(parts[6]);
        complaint.assignedTo = parts[7];
        complaint.resolution = parts[8];
        complaint.feedback = parts[9];
        complaint.createdDate = LocalDateTime.parse(parts[10]);
        complaint.updatedDate = LocalDateTime.parse(parts[11]);

        return complaint;
    }

    public void display() {

        System.out.println("\n==========================================");
        System.out.println("Complaint ID : " + complaintId);
        System.out.println("User ID      : " + userId);
        System.out.println("Title        : " + title);
        System.out.println("Description  : " + description);
        System.out.println("Category     : " + category);
        System.out.println("Priority     : " + priority);
        System.out.println("Status       : " + status);
        System.out.println("Assigned To  : " + assignedTo);
        System.out.println("Resolution   : "
                + (resolution.isEmpty() ? "Pending" : resolution));
        System.out.println("Feedback     : "
                + (feedback.isEmpty() ? "Not Provided" : feedback));
        System.out.println("Created On   : " + createdDate);
        System.out.println("Updated On   : " + updatedDate);
        System.out.println("==========================================");
    }
}