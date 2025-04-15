class Solution {
public:
    double findMedianSortedArrays(vector<int>& nums1, vector<int>& nums2) {
        int n1 = nums1.size();
        int n2 = nums2.size();
        std::vector<int> arr(n1+n2);
        int i=0,j=0,k=0;
        while(i<n1 && j<n2){
            if(nums1[i]<nums2[j]){
                arr[k]=nums1[i];
                k++;i++;
            }
            else{
                arr[k]=nums2[j];
                k++;j++;
            }
        }
        while(i<n1){
            arr[k]=nums1[i];
            i++;k++;
        }
        while(j<n2){
            arr[k]=nums2[j];
            j++;k++;
        }
        if((arr.size())%2==0){
            return (arr[arr.size()/2] + arr[(arr.size()/2) -1]) / 2.0;
        }
        else{
            return arr[ceil(arr.size()/2)];
        }
    }
};