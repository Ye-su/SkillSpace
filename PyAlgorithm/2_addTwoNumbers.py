# Definition for singly-linked list.
from typing import Optional


class ListNode:
    def __init__(self, val=0, next=None):
        self.val = val
        self.next = next

class Solution:
    def addTwoNumbers(self, l1: Optional[ListNode], l2: Optional[ListNode]) -> Optional[ListNode]:
        # 虚拟头节点
        head = None;
        # 中间节点
        temp = None;
        next_num = 0;
        
        while l1 is not None or l2 is not None or next_num != 0:
            l1_val = 0 if l1 is None else l1.val;
            l2_val = 0 if l2 is None else l2.val;
            res = 0;

            if l1_val + l2_val + next_num < 10:
                res = l1_val + l2_val + next_num;
                next_num = 0;
                
            else:
                res = l1_val + l2_val + next_num - 10;
                next_num = 1;
            
            l1 = l1.next if l1 is not None else None;
            l2 = l2.next if l2 is not None else None;
            if head is None:
                head = temp = ListNode(res);
            else:
                temp.next = ListNode(res);
                temp = temp.next;

        return head;

class Solution2:
    def addTwoNumbers(self, l1: Optional[ListNode], l2: Optional[ListNode]) -> Optional[ListNode]:
        # 虚拟头节点
        head = None;
        # 中间节点
        temp = None;
        next_num = 0;
        
        while l1 is not None or l2 is not None or next_num != 0:
            l1_val = 0 if l1 is None else l1.val;
            l2_val = 0 if l2 is None else l2.val;
            res = 0;
            
            res = (l1_val + l2_val + next_num) % 10;
            next_num = (l1_val + l2_val + next_num) // 10;
            
            l1 = l1.next if l1 is not None else None;
            l2 = l2.next if l2 is not None else None;
            if head is None:
                head = temp = ListNode(res);
            else:
                temp.next = ListNode(res);
                temp = temp.next;

        return head;

# 为什么2比1更耗时
# 1: 1更容易被cpu预测分支，而cpu预测分支失败的惩罚较大
# 2: 取模运算和除法比简单加减法更昂贵
# 3: 解法1存在多数直接赋值的情况，2总是要运算

class Solution3:
    def addTwoNumbers(self, l1: Optional[ListNode], l2: Optional[ListNode], carry = 0) -> Optional[ListNode]:
        if l1 is None and l2 is None and carry == 0:
            return None;

        total = carry;
        if l1:
            total += l1.val;
            l1 = l1.next;
        if l2:
            total += l2.val;
            l2 = l2.next;

        return ListNode(total % 10, self.addTwoNumbers(l1,l2,total // 10));

# 只使用最长的链表，把另一个链表加到这个最长的链表上
class Solution4:
    def addTwoNumbers(self, l1: Optional[ListNode], l2: Optional[ListNode], carry = 0) -> Optional[ListNode]:
        # 保证 l1 不是空节点，当l2 比 l1 长时，把l2接到l1上
        if l1 is None and l2 is None :
            return None if carry == 0 else ListNode(carry);
        if l1 is None:
            l1, l2 = l2 , l1;
        
        total = carry + l1.val + (l2.val if l2 is not None else 0);
        l1.val = total % 10;
        l1.next = self.addTwoNumbers(l1.next,l2.next if l2 else None, total //10)
        return l1;


l1 = ListNode(9, ListNode(9, ListNode(9,ListNode(9,ListNode(9,ListNode(9,ListNode(9)))))))
l2 = ListNode(9, ListNode(9, ListNode(9,ListNode(9))))
solution = Solution3()
result = solution.addTwoNumbers(l1, l2)

while result:
    print(result.val, end=" -> " if result.next else "")
    result = result.next
