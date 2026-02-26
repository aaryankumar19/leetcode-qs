class Solution:
    def isMatch(self, s: str, p: str) -> bool:
        is_match = re.match(p,s)
        # print(p)
        # print(is_match.group())
        if not is_match:
            return False

        if len(str(is_match.group()))==len(s):
            return True
        else:
            return False