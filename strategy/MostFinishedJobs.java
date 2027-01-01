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