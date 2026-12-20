class WordDictionary {

    class TreeNode {
        private TreeNode[] children = new TreeNode[26];
        private boolean isEndOfWord;
    }

    private TreeNode root;

    public WordDictionary() {
        root = new TreeNode();
    }
    
    public void addWord(String word) {
        TreeNode curr = root;
        for(int i = 0; i < word.length(); i++){
            int charIndex =  word.charAt(i) - 'a';
            if(curr.children[charIndex] == null){
               curr.children[charIndex] = new TreeNode();                
            }
            curr = curr.children[charIndex];
        }
        curr.isEndOfWord = true;
    }
    
    public boolean search(String word) {  
        List<TreeNode> currentNodes = new ArrayList<>();
        currentNodes.add(root);
        for(int i = 0; i < word.length(); i++){
            int currChar = word.charAt(i);
            List<TreeNode> nextNodes = new ArrayList<>();
            for(TreeNode treeNode : currentNodes){
                if(currChar == '.'){
                    for(TreeNode childNode : treeNode.children){
                        if(childNode != null){
                            nextNodes.add(childNode);
                        }
                    }
                }else{
                    int currCharIndex = word.charAt(i)-'a';
                    if(treeNode.children[currCharIndex] != null){
                        nextNodes.add(treeNode.children[currCharIndex]);
                    }                    
                }
            }

            if(nextNodes.isEmpty()){
                return false;
            }
            currentNodes = nextNodes;
        }

        for(TreeNode treeNode : currentNodes){
            if(treeNode.isEndOfWord){
                return true;
            }
        }
        return false;
    }
}

/**
 * Your WordDictionary object will be instantiated and called as such:
 * WordDictionary obj = new WordDictionary();
 * obj.addWord(word);
 * boolean param_2 = obj.search(word);
 */