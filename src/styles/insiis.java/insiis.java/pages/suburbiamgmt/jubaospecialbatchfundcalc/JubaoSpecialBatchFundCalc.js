function orgSucc(){
	var aaz001 = document.all.aaz001.value;
    odin.loadPageGridWithQueryParams("grid",{aaz001:aaz001});
}

function orgSearch(){
	var rs=OrgIntelligentSearch();
    if(rs == null || rs.data.aaz001 == null || rs.data.aaz001 == ""){
     	alert("无此单位");
    }else{
    	var aaz001 = document.all.aaz001.value; 	
    	odin.loadPageGridWithQueryParams("grid",{aaz001:aaz001});
    }
}

//jubaobatchfundcalcForm

function query(){
	var aaz001 = document.all.aaz001.value;
	var eab009 = document.all.eab009.value;
	if(aaz001 == null || aaz001 == ""){
		aaz001 = 0;
	}
    odin.loadPageGridWithQueryParams("grid",{aaz001:aaz001,eab009:eab009});
}

function save(){
	odin.submit(document.jubaospecialbatchfundcalcForm, saveSucc, null);
}

function saveSucc(response){
	odin.alert("保存成功")
	odin.reset();
}

function clear(){odin.reset();}

function compute(){}

