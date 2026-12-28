class Solution {
    public int minLights(int[] lights) {
        int rem = 0, etc = 0;
        int cont = 0;
        for (int i = lights.length - 1; i >= 0; i--) {
            rem = Math.max(lights[i] > 0 ? lights[i] + 1 : 0, rem - 1);
            lights[i] = rem;
        }
        rem = 0;
        for (int i = 0; i < lights.length; i++) {
            rem = Math.max(rem - 1, lights[i]);
            if (rem > 0) {
                etc += (cont + 2) / 3;
                cont = 0;
            } else {
                cont++;
            }
        }
        return etc + (cont + 2) / 3;
    }
}