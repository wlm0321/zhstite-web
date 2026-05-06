function doSelect(record){
	//人员ID
	document.all.aac001.value = record.aac001;
	var aac001 = document.all.aac001.value;
	//alert(aac001);
	
	var aaz001 = document.all.aaz001.value;
	var eab009 = document.all.eab009.value;
	if(aaz001 == null || aaz001 == ""){
		aaz001 = 0;
	}
	if(eab009 == null || eab009 == ""){
		eab009 = "";
	}
	odin.loadPageGridWithQueryParams("grid",{aac001:aac001,aaz001:aaz001,eab009:eab009});
}
	
function save(){}

function clear(){}

function compute(){}

function doReset(){
    odin.reset();
}

function orgSucc(){
	var aaz001 = document.all.aaz001.value;
	var aac001 = 0;
	var eab009 = "";
    odin.loadPageGridWithQueryParams("grid",{aac001:aac001,aaz001:aaz001,eab009:eab009});
}

function orgSearch(){
	var rs=OrgIntelligentSearch();
    if(rs == null || rs.data.aaz001 == null || rs.data.aaz001 == ""){
     	alert("无此单位");
    }else{
    	var aaz001 = document.all.aaz001.value;
    	
    	var aac001 = document.all.aac001.value;
		var eab009 = document.all.eab009.value;
	if(aac001 == null || aac001 == ""){
		aac001 = 0;
	}
	if(eab009 == null || eab009 == ""){
		eab009 = "";
	}
    	odin.loadPageGridWithQueryParams("grid",{aac001:aac001,aaz001:aaz001,eab009:eab009});
    }
}

//jubaobatchfundcalcForm

function query(){
	var aac001 = document.all.aac001.value;
	var aaz001 = document.all.aaz001.value;
	var eab009 = document.all.eab009.value;
	if(aac001 == null || aac001 == ""){
		aac001 = 0;
	}
	if(aaz001 == null || aaz001 == ""){
		aaz001 = 0;
	}
    odin.loadPageGridWithQueryParams("grid",{aac001:aac001,aaz001:aaz001,eab009:eab009});
}


function print(){
	var aac001 = document.all.aac001.value;
	var aaz001 = document.all.aaz001.value;
	var eab009 = document.all.eab009.value;
	var aaa121 = "T20090";
	if(aac001 == null || aac001 == ""){
		aac001 = 0;
	}
	if(aaz001 == null || aaz001 == ""){
		aaz001 = 0;
	}
	if(eab009 == null || eab009 == ""){
		eab009 = "0";
	}
	odin.billPrint("JX01019033","","aaz001 "+aaz001+" aac001 "+aac001+" eab009 "+eab009+" aaa121 "+aaa121,true);
}

function printfree(){
	var aac001 = document.all.aac001.value;
	var aaz001 = document.all.aaz001.value;
	var eab009 = document.all.eab009.value;
	var aaa121 = "T20090";
	if(aac001 == null || aac001 == ""){
		aac001 = 0;
	}
	if(aaz001 == null || aaz001 == ""){
		aaz001 = 0;
	}
	if(eab009 == null || eab009 == ""){
		eab009 = "0";
	}
	odin.billPrint("JX01019035","","aaz001 "+aaz001+" aac001 "+aac001+" eab009 "+eab009+" aaa121 "+aaa121,true);
}

