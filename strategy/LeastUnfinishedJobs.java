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