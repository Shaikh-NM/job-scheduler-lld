public class Job{
    final String jobId;
    JobStatus status = JobStatus.PENDING;
    String assignedMachineId;

    public Job(String id){
        this.jobId = id;
    }
}