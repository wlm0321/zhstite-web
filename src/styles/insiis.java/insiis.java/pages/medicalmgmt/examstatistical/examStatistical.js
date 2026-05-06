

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
	var querySQL2="select null aab301, null aaz107,null aae044,count(1) rc,sum(aae019) fy " +
			" from kc77 a,kb02 b where a.aaz107=b.aaz107 and a.aka077='0' ";
	var querySQL1="select b.aab301,b.aaz107 aaz107,b.aae044 aae044,count(1) rc,sum(aae019) fy " +
			" from kc77 a,kb02 b where a.aaz107=b.aaz107 and a.aka077='0' ";

	if(document.all.aaz107.value.toString().replace(/(-)/g,"").length>0){
		querySQL=querySQL+" and b.aaz107 = "+document.all.aaz107.value;
	}
	if(document.all.aae030bg.value.toString().replace(/(-)/g,"").length>0){
		querySQL=querySQL+" and a.ake010 >= " + document.all.aae030bg.value.toString().replace(/(-)/g,"");
	}
	if(document.all.aae030ed.value.toString().replace(/(-)/g,"").length>0){
		querySQL=querySQL+" and a.ake010 <= " + document.all.aae030ed.value.toString().replace(/(-)/g,"");
	}
	if(document.all.aab301.value.toString().replace(/(-)/g,"").length>0){
		querySQL=querySQL+" and b.aab301 = '" + document.all.aab301.value.toString().replace(/(-)/g,"")+"'";
	}
	if(document.all.aae140.value.toString().replace(/(-)/g,"").length>0){
		querySQL=querySQL+" and a.aae140 = '" + document.all.aae140.value.toString().replace(/(-)/g,"")+"'";
	}
	querySQL1 += querySQL + " group by b.aab301,b.aaz107,b.aae044 "
 	querySQL=querySQL2+querySQL+" union all "+querySQL1;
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



