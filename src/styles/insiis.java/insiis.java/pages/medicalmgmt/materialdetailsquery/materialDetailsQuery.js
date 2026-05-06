

function openQuery(){
	var rs=window.showModalDialog(contextPath+"/pages/common/openHospitalInfoCommonQueryAction.do?c=1",null,"help:no;status:yes;dialogWidth:50;dialogHeight:35");	
	if(rs){
		document.all.aaz107.value=rs.aaz107;
		odin.setSelectValue("aae044",rs.aae044);
	}	
}

function getInfo(record,index){
	document.all.aaz107.value=record.get('key');
	document.all.akb020.value=record.get('value'); 
}

function query(){
	Ext.getCmp("grid1").store.removeAll();
	var querySQL="";
	var querySQL1="select a.aaz107,d.aae044,a.ake005,a.ake006,a.ake001,a.ake002,a.aka052,a.aka074,a.eke001, " +
			" a.aka088,a.ake007,a.aka068,a.akc226,a.aae019,c.eac001,a.aaz216,a.aae283 " +
			" from kc62 a,kc25 b,ac01 c,kb01 d " +
			" where a.aaz216=b.aaz216 and a.aae283=b.aae283 and b.aac001=c.aac001 and a.aaz107=d.aaz107";

	if(document.all.aaz107.value.toString().replace(/(-)/g,"").length>0){
		querySQL=querySQL+" and a.aaz107 = "+document.all.aaz107.value;
	}
	if(document.all.aae030bg.value.toString().replace(/(-)/g,"").length>0){
		querySQL=querySQL+" and a.ake007 >= " + document.all.aae030bg.value.toString().replace(/(-)/g,"");
	}
	if(document.all.aae030ed.value.toString().replace(/(-)/g,"").length>0){
		querySQL=querySQL+" and a.ake007 <= " + document.all.aae030ed.value.toString().replace(/(-)/g,"");
	}
	if(document.all.ake002.value.toString().length>0){
		querySQL=querySQL+" and a.ake006 like '%" + document.all.ake002.value.toString()+"%'";
	}
 	querySQL=querySQL1+querySQL;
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

function doAae031(obj){
	doTime(obj);
	if(obj.value==""){
		return false;
	}
	if(obj.value<document.all.aae030bg.value){
		alert("开始时间不能大于结束时间！");
		obj.value="";
	}
}

function doTab(obj){
	if(window.event.keyCode == "0x09"){
		doTime(obj);
	}
}



