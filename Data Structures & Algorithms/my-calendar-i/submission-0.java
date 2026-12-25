class MyCalendar {

    class TreeNode{
        private int startTime;
        private int endTime;
        private TreeNode left;
        private TreeNode right;

        public TreeNode(int startTime, int endTime){
            this.startTime = startTime;
            this.endTime = endTime;
        }
    }

    TreeNode root;

    public MyCalendar() {
        
    }
    
    public boolean book(int startTime, int endTime) {
        if(root == null){
            root = new TreeNode(startTime, endTime);
            return true;
        }else{
            TreeNode curr = root;
            while(root != null){
                if(endTime <= curr.startTime){
                    // left 
                    if(curr.left == null){
                       curr.left = new TreeNode(startTime, endTime);
                       return true;
                    }else{
                       curr = curr.left;
                    }
                } else if(startTime >= curr.endTime){
                    // right
                    if(curr.right == null){
                        curr.right = new TreeNode(startTime, endTime);
                        return true;
                    }else{
                      curr = curr.right;  
                    }
                } else{
                    return false;
                }
            }
            return false;            
        }
    }
}

/**
 * Your MyCalendar object will be instantiated and called as such:
 * MyCalendar obj = new MyCalendar();
 * boolean param_1 = obj.book(startTime,endTime);
 */