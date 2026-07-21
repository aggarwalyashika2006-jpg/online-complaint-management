package repository;

import model.Complaint;
import model.ComplaintCategory;
import model.ComplaintPriority;
import model.ComplaintStatus;
import utility.FileManager;

import java.util.ArrayList;
import java.util.List;

public class ComplaintRepository {

    private static final String COMPLAINT_FILE = "data/complaints.txt";

    private final ArrayList<Complaint> complaints;

    public ComplaintRepository() {
        complaints = loadComplaints();
    }

    private ArrayList<Complaint> loadComplaints() {

        ArrayList<Complaint> list = new ArrayList<>();

        List<String> lines = FileManager.readAllLines(COMPLAINT_FILE);

        for (String line : lines) {

            if (line == null || line.trim().isEmpty()) {
                continue;
            }

            list.add(Complaint.fromString(line));
        }

        return list;
    }

    public void save() {

        ArrayList<String> lines = new ArrayList<>();

        for (Complaint complaint : complaints) {
            lines.add(complaint.toString());
        }

        FileManager.writeAllLines(COMPLAINT_FILE, lines);
    }

    public void add(Complaint complaint) {

        complaints.add(complaint);
        save();
    }

    public void update(Complaint complaint) {

        for (int i = 0; i < complaints.size(); i++) {

            if (complaints.get(i).getComplaintId()
                    .equalsIgnoreCase(complaint.getComplaintId())) {

                complaints.set(i, complaint);
                save();
                return;
            }
        }
    }

    public boolean delete(String complaintId) {

        Complaint complaint = findById(complaintId);

        if (complaint == null) {
            return false;
        }

        complaints.remove(complaint);
        save();

        return true;
    }

    public Complaint findById(String complaintId) {

        if (complaintId == null) {
            return null;
        }

        for (Complaint complaint : complaints) {

            if (complaint.getComplaintId()
                    .equalsIgnoreCase(complaintId.trim())) {

                return complaint;
            }
        }

        return null;
    }

    public boolean exists(String complaintId) {
        return findById(complaintId) != null;
    }

    public ArrayList<Complaint> getAllComplaints() {
        return complaints;
    }

    public ArrayList<Complaint> getComplaintsByUser(String userId) {

        ArrayList<Complaint> result = new ArrayList<>();

        for (Complaint complaint : complaints) {

            if (complaint.getUserId().equals(userId)) {
                result.add(complaint);
            }
        }

        return result;
    }

    public ArrayList<Complaint> getComplaintsByStatus(
            ComplaintStatus status) {

        ArrayList<Complaint> result = new ArrayList<>();

        for (Complaint complaint : complaints) {

            if (complaint.getStatus() == status) {
                result.add(complaint);
            }
        }

        return result;
    }

    public ArrayList<Complaint> getComplaintsByPriority(
            ComplaintPriority priority) {

        ArrayList<Complaint> result = new ArrayList<>();

        for (Complaint complaint : complaints) {

            if (complaint.getPriority() == priority) {
                result.add(complaint);
            }
        }

        return result;
    }

    public ArrayList<Complaint> getComplaintsByCategory(
            ComplaintCategory category) {

        ArrayList<Complaint> result = new ArrayList<>();

        for (Complaint complaint : complaints) {

            if (complaint.getCategory() == category) {
                result.add(complaint);
            }
        }

        return result;
    }

    public int count() {
        return complaints.size();
    }
}