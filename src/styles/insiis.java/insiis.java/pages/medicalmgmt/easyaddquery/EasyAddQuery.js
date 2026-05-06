

function getPersonnelPropertys(response){
	document.all.aac001.value = response.aac001;
	onQuery();
}

function onQuery(){
	
	var aac001 = document.all.aac001.value;
	var querySQL=" Select Aac003, Aae135,(select aae140 from Dbwybcxz where aac003=b.aac003 and aae135=b.aae135 and rownum=1) Aae140, " +
				 " Ake063, Ake064, Ake065 + Ake165 Ake065, Ake066 + Ake166  Ake066, Ake067 + Ake167 Ake067, Ake068, Ake069 " +
       			 " From Kc96 a, Ac01 b Where a.aac001=b.aac001 And Ake069 > 0 ";
    
	if(aac001!=""){
        querySQL+=" and b.aac001 = " + aac001;
    }
	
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

function qingKong(){
	odin.reset();
}



