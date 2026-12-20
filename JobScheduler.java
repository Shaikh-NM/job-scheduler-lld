import java.util.*;

public class JobScheduler{
    private final Map<String, Machine> machines = new TreeMap<>();
    static final class Machine{
        final String machineId;
        final Set<String> capabilities;
        final Set<String> assignedJobs = new HashSet<>();
        final List<String> finishedJobs = new ArrayList<>();

        public Machine(String id, Set<String> c){
            this.machineId = id;
            this.capabilities = c;
        }
    }

    private final Map<String, Job> jobs = new HashMap<>();
    enum JobStatus{
        PENDING,
        IN_PROGRESS,
        COMPLETED
    }
    static final class Job{
        final String jobId;
        JobStatus status = JobStatus.PENDING;
        String assignedMachineId;

        public Job(String id){
            this.jobId = id;
        }
    }

    private final Map<Integer, SelectionStrategy> machineSelectionAlgorithms = new HashMap<>();
    public interface SelectionStrategy{
        Machine findMachine(List<Machine> capableMachines);
    }
    public class LeastUnfinishedJobs implements SelectionStrategy{
        @Override
        public Machine findMachine(List<Machine> capableMachines){
            Machine best = null;
            int mini = Integer.MAX_VALUE;
            for (Machine m : capableMachines){
                int unfinishedJobs = m.assignedJobs.size();
                if (unfinishedJobs < mini){
                    mini = m.assignedJobs.size();
                    best = m;
                }
            }
            return best;
        }
    }
    public class MostFinishedJobs implements SelectionStrategy{
        @Override
        public Machine findMachine(List<Machine> capableMachines){
            Machine best = null;
            int maxi = Integer.MIN_VALUE;
            for (Machine m : capableMachines){
                int finishedJobs = m.finishedJobs.size();
                if (finishedJobs > maxi){
                    maxi = finishedJobs;
                    best = m;
                }
            }
            return best;
        }
    }

    public JobScheduler(){
        machineSelectionAlgorithms.put(0, new LeastUnfinishedJobs());
        machineSelectionAlgorithms.put(1, new MostFinishedJobs());
    }

    public void addMachine(String machineId, String[] capabilities){
        Set<String> uniqueCapabilities = new HashSet<>();
        for (String capability : capabilities){
            uniqueCapabilities.add(capability.toLowerCase());
        }

        Machine machine = new Machine(machineId, uniqueCapabilities);
        machines.put(machineId, machine);
    }

    public String assignMachineToJob(String jobId, String[] capabilitiesRequired, int criteria){
        SelectionStrategy strategy = machineSelectionAlgorithms.get(criteria);
        if (strategy == null){
            return "";
        }

        Set<String> uniqueCapabilities = new HashSet<>();
        for (String capability : capabilitiesRequired){
            uniqueCapabilities.add(capability.toLowerCase());
        }
        if (uniqueCapabilities.isEmpty()){
            return "";
        }

        List<Machine> capableMachines = new ArrayList<>();
        for (String machineId : machines.keySet()){
            Machine machine = machines.get(machineId);
            if (machine.capabilities.containsAll(uniqueCapabilities)){
                capableMachines.add(machine);
            }
        }
        if (capableMachines.isEmpty()){
            return "";
        }

        Machine machine = strategy.findMachine(capableMachines);
        if (machine == null){
            return "";
        }

        Job job = new Job(jobId);
        jobs.put(jobId, job);

        machine.assignedJobs.add(jobId);
        job.assignedMachineId = machine.machineId;
        job.status = JobStatus.IN_PROGRESS;
        return machine.machineId;
    }

    public void jobCompleted(String jobId){
        Job job = jobs.get(jobId);
        if (job == null || job.status == JobStatus.COMPLETED){
            return;
        }
        job.status = JobStatus.COMPLETED;

        Machine machine = machines.get(job.assignedMachineId);
        machine.assignedJobs.remove(jobId);
        machine.finishedJobs.add(jobId);
    }
}