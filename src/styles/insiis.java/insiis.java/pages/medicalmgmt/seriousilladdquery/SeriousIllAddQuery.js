

function getPersonnelPropertys(response){
	document.all.aac001.value = response.aac001; 
}
 
function onQuery(){
	 var aac001 = document.all.aac001.value;
	 var aae030 = document.all.aae030.value;
	 var aae031 = document.all.aae031.value; 
	 var aaz216 = document.all.aaz216.value; 
	 var querySQL=" Select Aka030, Aka130, Aaz107, Aae044, Aaz216, Aae030, Aae031, " +
       			  " Ake010, Akc264, Ekc017, Eke133, Eke145, Eke045, Eke233, Eke245 " +
       			  " From Kc78 Where 1=1 ";
       
       if(aac001!=""){
            querySQL+=" and aac001 = '" + aac001 + "'";
        }
        if(aae030!=""){
            querySQL+=" and ake010 >= " + aae030.replace(/(-)/g,"").replace(/(^\s*)|(\s*$)/g, "") ;
        }
        if(aae031!=null && aae031!=""){
   	        querySQL+=" and ake010 <= " + aae031.replace(/(-)/g,"").replace(/(^\s*)|(\s*$)/g, "");
        } 
        if(aaz216!=""){
            querySQL+=" and aaz216 = " + aaz216  ;
        }
        
        querySQL+= " Order By Ake010, Aae030, Aaz216 ";
 
	odin.loadPageGridWithQueryParams("grid1",{querySQL:querySQL,sqlType:"SQL"});
}

function doTime(obj){
	var thisTime = obj.value.replace(/-/g,"");
	if(thisTime==""){
		obj.value="";
	}else{
		obj.value = thisTime.substr(0,4)+"-"+thisTime.substr(4,2)+"-"+thisTime.substr(6,2);
	}	
}



