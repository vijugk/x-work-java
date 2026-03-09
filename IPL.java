class IPL{
public static void main(String[] args){
        /*String rcb="RCB"*/
		/*String csk="CSK"*/
		String iplTeamNames[]={"rcb","csk","pbks"};
		String rcbArray = iplTeamNames[0];
		String cskArray = iplTeamNames[1];
		String pbksArray = iplTeamNames[2];
		
		int size = iplTeamNames.length;
		System.out.println("The no of teams available are:"+size);
		System.out.println("The list are available:");
		System.out.println(rcbArray+" "+cskArray+" "+pbksArray);
		
		for(String iplTeamName:iplTeamNames){
		System.out.println(iplTeamName);
		}
		}
		}
		
		