package service;

import model.Complaint;
import model.ComplaintCategory;
import model.ComplaintPriority;
import model.ComplaintStatus;
import repository.ComplaintRepository;

import java.util.ArrayList;
import java.util.UUID;

public class ComplaintService {

    private final ComplaintRepository complaintRepository;

    public ComplaintService() {
        complaintRepository = new ComplaintRepository();
    }

    public Complaint submitComplaint(String userId,
                                     String title,
                                     String description,
                                     ComplaintCategory category,
                                     ComplaintPriority priority) {

        if (userId == null || userId.trim().isEmpty()) {
            return null;
        }

        if (title == null || title.trim().isEmpty()) {
            return null;
        }

        if (description == null || description.trim().isEmpty()) {
            return null;
        }

        Complaint complaint = new Complaint(
                generateComplaintId(),
                userId,
                title.trim(),
                description.trim(),
                category,
                priority
        );

        complaintRepository.add(complaint);

        return complaint;
    }

    private String generateComplaintId() {

        String id;

        do {

            id = "CMP" +
                    UUID.randomUUID()
                            .toString()
                            .substring(0, 6)
                            .toUpperCase();

        } while (complaintRepository.exists(id));

        return id;
    }

    public Complaint findComplaintById(String complaintId) {

        return complaintRepository.findById(complaintId);
    }

    public ArrayList<Complaint> getAllComplaints() {

        return complaintRepository.getAllComplaints();
    }

    public ArrayList<Complaint> getComplaintsByUser(String userId) {

        return complaintRepository.getComplaintsByUser(userId);
    }

    public ArrayList<Complaint> getComplaintsByStatus(
            ComplaintStatus status) {

        return complaintRepository.getComplaintsByStatus(status);
    }

    public ArrayList<Complaint> getComplaintsByPriority(
            ComplaintPriority priority) {

        return complaintRepository.getComplaintsByPriority(priority);
    }

    public ArrayList<Complaint> getComplaintsByCategory(
            ComplaintCategory category) {

        return complaintRepository.getComplaintsByCategory(category);
    }

    public boolean assignComplaint(String complaintId,
                                   String assignedTo) {

        Complaint complaint =
                complaintRepository.findById(complaintId);

        if (complaint == null) {
            return false;
        }

        complaint.setAssignedTo(assignedTo);
        complaint.setStatus(ComplaintStatus.ASSIGNED);

        complaintRepository.update(complaint);

        return true;
    }

    public boolean updatePriority(String complaintId,
                                  ComplaintPriority priority) {

        Complaint complaint =
                complaintRepository.findById(complaintId);

        if (complaint == null) {
            return false;
        }

        complaint.setPriority(priority);

        complaintRepository.update(complaint);

        return true;
    }
        public boolean updateStatus(String complaintId,
                                ComplaintStatus status) {

        Complaint complaint =
                complaintRepository.findById(complaintId);

        if (complaint == null) {
            return false;
        }

        complaint.setStatus(status);

        complaintRepository.update(complaint);

        return true;
    }

    public boolean addResolution(String complaintId,
                                 String resolution) {

        Complaint complaint =
                complaintRepository.findById(complaintId);

        if (complaint == null) {
            return false;
        }

        complaint.setResolution(resolution);

        if (complaint.getStatus() != ComplaintStatus.CLOSED) {
            complaint.setStatus(ComplaintStatus.RESOLVED);
        }

        complaintRepository.update(complaint);

        return true;
    }

    public boolean closeComplaint(String complaintId,
                                  String feedback) {

        Complaint complaint =
                complaintRepository.findById(complaintId);

        if (complaint == null) {
            return false;
        }

        if (feedback != null && !feedback.trim().isEmpty()) {
            complaint.setFeedback(feedback.trim());
        }

        complaint.setStatus(ComplaintStatus.CLOSED);

        complaintRepository.update(complaint);

        return true;
    }

    public void displayComplaint(String complaintId) {

        Complaint complaint =
                complaintRepository.findById(complaintId);

        if (complaint == null) {

            System.out.println("\nComplaint not found.");

            return;
        }

        complaint.display();
    }

    public void displayComplaints(ArrayList<Complaint> complaints) {

        if (complaints == null || complaints.isEmpty()) {

            System.out.println("\nNo complaints found.");

            return;
        }

        for (Complaint complaint : complaints) {
            complaint.display();
        }
    }

    public int getComplaintCount() {

        return complaintRepository.count();
    }

    public void saveComplaints() {

        complaintRepository.save();
    }
}