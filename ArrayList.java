package ArrayListData-Structure;
class ArrayList<T>
{
    static  final int default_capacity=16;
    int size=0;
    int []arr;
    int capacity;
    ArrayList()
    {
        size=0;
        arr=new int[default_capacity];
        capacity=default_capacity;
    }
    public void add(int val)
    {
        if (size==capacity)
            expandArray();
        arr[size++]=val;

    }
    private void expandArray()
    {
        capacity=capacity*2;
        arr=Arrays.copyOf(arr,capacity);
    }
    public void display()
    {
        for (int i=0;i<size;i++)
        {
            System.out.print(+arr[i]+" " );

        }
        System.out.println(" ");
    }

    public void inseratpos(int pos,int val)
    {
        if (pos < 0 || pos > size) {
            System.out.println("Invalid position"+pos);
            return;
        }
        if (size == capacity)
            expandArray();
        for (int i=size-1;i>=pos;i--)
        {
            arr[i+1]=arr[i];
        }
        arr[pos]=val;
        size++;
    }
    public void deletePos(int pos)
    {
        if (pos < 0 || pos >= size) {
            System.out.println("Invalid position"+pos);
            return;
        }
        for (int i=pos+1;i<size;i++)
        {
            arr[i-1]=arr[i];
        }
        size--;
    }
    public int length()
    {
        System.out.println("size  of the array ="+size);
        return size;
    }
    public int getindex(int val) {
        for (int i = 0; i < size; i++) {
            if (arr[i] == val)
            {
                System.out.println("element found at index of ="+i);
                return i;
            }
        }
        System.out.println("Element not found");
        return -1;
    }
    public static void main(String[] args)
    {
        int pos, val;
        ArrayList list=new ArrayList();
        list.add(23);
        list.add(34);
        list.display();
        list.deletePos(1);
        list.display();
        list.inseratpos(1,100);
        list.display();
        list.inseratpos(2,200);
        list.display();
        list.length();
        list.getindex(1100);




    }
}
