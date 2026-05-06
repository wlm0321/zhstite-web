function query(){
	var aae002=document.all.aae002.value;
	var aab001=document.all.aab001.value;
	queryDb03(aae002,aab001,queryDb03Succ,null);
}

function queryDb03Succ(response){
	var gridStore=Ext.getCmp("db03list").store;
	//alert(response.data.length);
	var gridData=new Array(response.data.length); 
	for(var i=0;i<response.data.length;i++){
		gridData[i]=new Ext.data.Record({});
		gridData[i].data.check=false;
		gridData[i].data.id=response.data[i].id;
		gridData[i].data.aae002=response.data[i].ssnf+response.data[i].ssyf;
		gridData[i].data.sjlx=response.data[i].sjlx;
		gridData[i].data.jjxl=response.data[i].jjxlbm;
		gridData[i].data.gzjs=response.data[i].gzjs;
		gridData[i].data.jfbl=response.data[i].jfbl;
		gridData[i].data.yzje=response.data[i].yzje;
		gridData[i].data.flag=response.data[i].flag;
	}	
	gridStore.removeAll();
	gridStore.add(gridData);
}

function save(){
	odin.getGridJsonData("db03list");
	odin.submit(document.taxInterface4205singleForm, saveSuccess, null);
}
function saveSuccess(response){
	//alert("已发送，请查看发送结果！");
	//alert(response.data);
	send(response.data,sendSucc,null);
}

function sendSucc(response){
	alert("已发送，请查看发送结果！");
	odin.reset();
}

function compute(){
	
}

function clear(){
	odin.reset();
}

function orgSearch(){
	var rs=OrgIntelligentSearch();
    if(rs == null || rs.data.aaz001 == null || rs.data.aaz001 == ""){
     	alert("无此单位");
     	return false;
    }
}

