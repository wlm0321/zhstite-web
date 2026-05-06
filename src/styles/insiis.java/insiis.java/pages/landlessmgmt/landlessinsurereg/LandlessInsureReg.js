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

function add(){
	var eab001 = document.all.eab001.value;
	//alert(aae044);
	var rs=window.showModalDialog(contextPath+"/pages/landlessmgmt/landlessinsurereg/PerInsureReg.jsp?eab001="+eab001,MDParam,"help:no;status:no;dialogWidth:43;dialogHeight:20");
/*	if(rs != null){
		alert("rs");
		document.all.aac003.value = rs.aac003;
		document.all.aac004.value = rs.aac004;
		document.all.aac005.value = rs.aac005;
		document.all.aac006.value = rs.aac006;
		document.all.aae135.value = rs.aae135;
		document.all.aae005.value = rs.aae005;
		document.all.aae006.value = rs.aae006;
		document.all.aae007.value = rs.aae007;
		document.all.aae013.value = rs.aae013;
		document.all.aac033.value = rs.aac033;
		document.all.aaz289.value = rs.aaz289;*/
		save();
		//odin.addGridRowData('grid',{aae135:rs.aae135,aac003:rs.aac003,aac004:rs.aac004,aac006:rs.aac006});
//	}

	//alert(rs);
}

function clear(){}

function query(){}

function compute(){}

function save(){
	//alert("save");
	//odin.submit(document.landlessinrregForm, saveSucc, null);
}

function saveSucc(response){
	alert("保存");
}

