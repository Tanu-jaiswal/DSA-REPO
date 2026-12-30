class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        // 100 light bulbs numbered 1 to 100, initially all false (off)
        boolean[] isOn = new boolean[101];
        
        // Toggle the state of each specified bulb
        for (int b : bulbs) {
            isOn[b] = !isOn[b];
        }
        
        // Collect all bulbs that remain on in ascending order
        List<Integer> result = new ArrayList<>();
        for (int i = 1; i <= 100; i++) {
            if (isOn[i]) {
                result.add(i);
            }
        }
        
        return result;
    }
}