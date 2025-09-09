package assignment1;

	import java.util.*;

	
	class Job {
	    private String jobId, title, dept, location, status;

	    public Job(String jobId, String title, String dept, String location, String status) {
	        this.jobId = jobId;
	        this.title = title;
	        this.dept = dept;
	        this.location = location;
	        this.status = status;
	    }

	    public String getJobId() { return jobId; }
	    public String getTitle() { return title; }
	    public String getDept() { return dept; }
	    public String getLocation() { return location; }
	    public String getStatus() { return status; }
	    public void setStatus(String status) { this.status = status; }

	    public String toString() {
	        return "[JobId=" + jobId + ", Title=" + title + ", Dept=" + dept +
	                ", Location=" + location + ", Status=" + status + "]";
	    }
	}

	class Applicant {
	    protected String appId, name, email;
	    protected int experience;
	    protected List<String> skills;

	    public Applicant(String appId, String name, String email, int experience, List<String> skills) {
	        this.appId = appId;
	        this.name = name;
	        this.email = email;
	        this.experience = experience;
	        this.skills = skills;
	    }

	    public String getAppId() { return appId; }
	    public String getName() { return name; }
	    public int getExperience() { return experience; }

	    public int evaluate() {
	        return experience * 10; // base score
	    }

	    public String toString() {
	        return "[AppId=" + appId + ", Name=" + name + ", Exp=" + experience + "yrs, Skills=" + skills + "]";
	    }
	}

	class TechApplicant extends Applicant {
	    public TechApplicant(String appId, String name, String email, int experience, List<String> skills) {
	        super(appId, name, email, experience, skills);
	    }

	    @Override
	    public int evaluate() {
	        return super.experience * 15 + skills.size() * 5; // higher weight for tech skills
	    }
	}

	class NonTechApplicant extends Applicant {
	    public NonTechApplicant(String appId, String name, String email, int experience, List<String> skills) {
	        super(appId, name, email, experience, skills);
	    }

	    @Override
	    public int evaluate() {
	        return super.experience * 12 + skills.size() * 3;
	    }
	}

	class Application {
	    private Applicant applicant;
	    private Job job;
	    private String stage;
	    private int score;
	    private String remarks;

	    public Application(Applicant applicant, Job job) {
	        this.applicant = applicant;
	        this.job = job;
	        this.stage = "Applied";
	        this.score = applicant.evaluate();
	        this.remarks = "";
	    }

	    public void advanceStage() {
	        switch(stage) {
	            case "Applied": stage = "Screening"; break;
	            case "Screening": stage = "Interview"; break;
	            case "Interview": stage = "Offer"; break;
	            case "Offer": stage = "Hired"; break;
	            default: stage = "Completed";
	        }
	    }

	    public int getScore() { return score; }
	    public String getStage() { return stage; }
	    public Applicant getApplicant() { return applicant; }

	    public String toString() {
	        return applicant.getName() + " applied for " + job.getTitle() +
	                " | Stage: " + stage + " | Score: " + score;
	    }
	}

	class ATSService {
	    private List<Job> jobs = new ArrayList<>();
	    private List<Applicant> applicants = new ArrayList<>();
	    private List<Application> applications = new ArrayList<>();

	    public void addJob(Job job) { jobs.add(job); }
	    public void addApplicant(Applicant app) { applicants.add(app); }
	    public void acceptApplication(Applicant app, Job job) {
	        applications.add(new Application(app, job));
	    }

	    public List<Applicant> searchApplicants(String skill) {
	        List<Applicant> result = new ArrayList<>();
	        for(Applicant a : applicants) {
	            if(a.skills.contains(skill)) result.add(a);
	        }
	        return result;
	    }
	    public List<Applicant> searchApplicants(int minExp) {
	        List<Applicant> result = new ArrayList<>();
	        for(Applicant a : applicants) {
	            if(a.getExperience() >= minExp) result.add(a);
	        }
	        return result;
	    }

	    public void advanceAll() {
	        for(Application app : applications) {
	            app.advanceStage();
	        }
	    }

	    public void rankByScore() {
	        applications.sort((a, b) -> b.getScore() - a.getScore());
	    }

	    public void printApplications() {
	        for(Application app : applications) {
	            System.out.println(app);
	        }
	    }
	}

	public class ATSAppMain {
	    public static void main(String[] args) {
	        ATSService service = new ATSService();

	        
	        Job j1 = new Job("J101", "Software Engineer", "CSE", "Coimbatore", "Open");
	        Job j2 = new Job("J102", "HR Manager", "HR", "Chennai", "Open");
	        service.addJob(j1);
	        service.addJob(j2);

	        
	        Applicant a1 = new TechApplicant("A1", "Kumar", "kumar@mail.com", 3, Arrays.asList("Java", "Spring", "SQL"));
	        Applicant a2 = new TechApplicant("A2", "Priya", "priya@mail.com", 2, Arrays.asList("Python", "ML"));
	        Applicant a3 = new NonTechApplicant("A3", "Rahul", "rahul@mail.com", 5, Arrays.asList("Communication", "Management"));

	        service.addApplicant(a1);
	        service.addApplicant(a2);
	        service.addApplicant(a3);

	        
	        service.acceptApplication(a1, j1);
	        service.acceptApplication(a2, j1);
	        service.acceptApplication(a3, j2);

	        
	        System.out.println("=== Job Applications ===");
	        service.printApplications();

	        
	        service.advanceAll();
	        System.out.println("\n=== After Advancing Stage ===");
	        service.printApplications();

	        
	        service.rankByScore();
	        System.out.println("\n=== Top Candidates ===");
	        service.printApplications();
	    }
	}



