function clear(){
	odin.reset();
}

function compute(){}

function query(){
	var aaz001 = document.all.aaz001.value;
	getTakeInfo(aaz001, getSucc, null);
}

function getSucc(response){
	if(response.data.aae013 != null && response.data.aae013 != ""){
		document.all.aae013.value = response.data.aae013;
	}
	if(response.data.eab028 != null && response.data.eab028 != ""){
		odin.setSelectValue('eab028',response.data.eab028);
	}
	if(response.data.aae041 != null && response.data.aae041 != ""){
		document.all.aae041.value = response.data.aae041;
	}
	if(response.data.eab023 != null && response.data.eab023 != ""){
		document.all.eab023.value = response.data.eab023;
	}
}

function save(){
	odin.submit(document.orgtakemaintainForm, saveSucc);
}

function saveSucc(){
	odin.reset();
}

function getOrgInfo(response){
	document.all.aaz001.value = response.data.aaz001;
	query();
}

function orgSearch(){
	var rs=OrgIntelligentSearch();
    if(rs == null || rs.data.aaz001 == null || rs.data.aaz001 == ""){
     	alert("无此单位");
    }
    else{
    	document.all.aaz001.value = rs.data.aaz001;
    	query();
    }
}

