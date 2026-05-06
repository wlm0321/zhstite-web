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
	var rs=window.showModalDialog(contextPath+"/pages/suburbiamgmt/suburbiainsurereg/PerInsureReg.jsp?eab001="+eab001,MDParam,"help:no;status:no;dialogWidth:43;dialogHeight:20");
}

function clear(){}

function query(){}

function compute(){}

function save(){}



