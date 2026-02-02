import java.util.HashMap;
import java.util.Map;

class Test {
	public static void main(String args[]) {
		
		/*
		StringBuffer and stringBuilder 
		1)Every method present in StringBuffer is a sycnronised
		=No method present in StringBuilder is non sycnronised
		2)At time only one treead is allow to StringBuffer 
		object and henace StringBuffer object is thread safe.
		At time multile thread is allow to sTringBuiler object and heance 
		StringBuidlder object  is not thread safe..
		3)Increase the waiting time of thtead and heance perofamac
		wise low
		no increase the waiting time of tthread and heane  perorallcn
		wise is high..
		StringBuffer is introducuded in 1.0v feriosn
		and StringBuidder is intro dunced in 1.5 version...
		==================================================================
		List and set 
		list
		
		======================================
		what is the differnce between StringBuffer nad stringbuidler
		1)Every method present in StringBuffer is a syncronsed..
		-No method present in stringuilde  is a non sycnronsed
		2)At time only one thread is allow to stringBuffer object
		and heance stringBuffer object is thread safe...
		=at time multple thread is allow to sTringBufiler  and ehance 
		Stringbuildrer si not thread 
		3)Incrrease the waititing time of trhead and hence 
		perfoarce and heance stringBuffer is perfraomance wise is lwo
		No increse the witing time of trrhead and heance pefroamnce wise 
		is low...
		4)StringBuffer is introduced in 1.0 version 
		and StrinBuider is introd cuce in 1.5 vveriosn
		=========================
		
		abstract method and abstract classs..
		Every emthod peresent 
		===========================
		List and set
		=======================
		List is an index based data str
		and set is not index based data str
		list can be follow insertion order and set deos not follow
		insertion order .....
		
		 */
		String str = "Ashvini";
		Map<Character, Integer> map = new HashMap<>();
		for (int i = 0; i < str.length(); i++) {
			char ch = str.charAt(i);
			if (map.containsKey(ch)) {
				map.put(ch, map.get(ch) + 1);
			} else {
				map.put(ch, 1);
			}
		}
		for (Map.Entry<Character, Integer> entry : map.entrySet()) {
			if (entry.getValue() > 1) {
				System.out.println(entry.getKey() + ":->" + entry.getValue());
			}
		}

	}
}
