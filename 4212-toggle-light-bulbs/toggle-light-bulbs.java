class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        Set<Integer> set = new HashSet<>();

        for (int num : bulbs) {
            if (!set.add(num)) {
                set.remove(num);
            }
        }

        List<Integer> ans = new ArrayList<>(set);
        Collections.sort(ans);

        return ans;
    }
}