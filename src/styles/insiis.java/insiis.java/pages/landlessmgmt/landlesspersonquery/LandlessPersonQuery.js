function orgSearch(){
	var rs=OrgIntelligentSearch();
    if(rs == null || rs.data.aaz001 == null || rs.data.aaz001 == ""){
     	alert("无此单位");
    }
}

function clear(){
	odin.reset();
}

function query(){
	var aaz001 = document.all.aaz001.value;
	var ryzt = document.all.ryzt.value;
	var aae140 = MDParam.param1;
	var check;
	if(aae010_check.checked == true){
		check = '1';	//校验银行账户为空
	}else{
		check = '0';	//不校验银行账户为空
	}
	odin.loadPageGridWithQueryParams("grid",{aaz001:aaz001,ryzt:ryzt,aae140:aae140,check:check});
}

function compute(){}

function save(){}

