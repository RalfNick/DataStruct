package com.ralf.stack;

import java.util.LinkedList;

public class StackTestTemp {

    class MinStack {

        private int min = Integer.MIN_VALUE;
        private LinkedList<Integer> stack = new LinkedList<>();

        public MinStack() {

        }

        public void push(int val) {
            if (min >= val) {
                stack.push(min);
            }
            min = val;
            stack.push(val);
        }

        public void pop() {
            if (stack.isEmpty()) {
                return;
            }
            int val = stack.pop();
            if (val == min) {
                min = stack.pop();
            }
        }

        public int top() {
            if (stack.isEmpty()) {
                return -1;
            }
            return stack.peek();
        }

        public int getMin() {
            return min;
        }
    }

}
