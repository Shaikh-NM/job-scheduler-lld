public class Machine{
        final String machineId;
        final Set<String> capabilities;
        final Set<String> assignedJobs = new HashSet<>();
        final List<String> finishedJobs = new ArrayList<>();

        public Machine(String id, Set<String> c){
            this.machineId = id;
            this.capabilities = c;
        }
    }
