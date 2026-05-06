
function doSelect(record){
	var aac001=record.aac001;
	if(aac001==null || aac001==''){
		alert("请先选择人员！");
		return;
	}
	checkPerson(aac001,checkPersonSucc,checkPersonFail);
}

function query(){
	checkPerson("",checkPersonSucc,checkPersonFail);//查询全部未审核处理信息
}

function checkPersonSucc(response){
	var list=response.data;
	var grid=Ext.getCmp('grid2').store;
	var data=new Array(response.data.length);
	for(var i=0;i<response.data.length;i++){
		data[i]=new Ext.data.Record({});
		data[i].data.aaz002=response.data[i].aaz002;
		data[i].data.aaz308=response.data[i].aaz308;
		data[i].data.aac001=response.data[i].aac001;
		data[i].data.hkc001=response.data[i].hkc001;
		data[i].data.aac003=response.data[i].aac003;
		//alert(response.data[i].aac003);
		data[i].data.aae135=response.data[i].aae135;
		data[i].data.aaa121=response.data[i].hkc051;
		data[i].data.hkc037=response.data[i].hkc037;
		data[i].data.hkc052=response.data[i].hkc052;
		data[i].data.hkc078=response.data[i].hkc078;
		data[i].data.hkc079=response.data[i].hkc079;
		data[i].data.hkc303=response.data[i].hkc303;
		data[i].data.aaa='<a href=javascript:audit('+response.data[i].aac001+','+response.data[i].aaz002+','+response.data[i].aaz308+');>审核</a>';
		//alert(response.data[i].aac001);
	}
	grid.removeAll();
	grid.add(data);
}

function audit(aac001,aaz002,aaz308){
	var rs=window.showModalDialog(contextPath+"/pages/civilmgmt/townchangeaudit/TownInfo.jsp?aac001="+aac001+"&aaz002="+aaz002+"&aaz308="+aaz308,MDParam,"help:no;status:no;dialogWidth:50;dialogHeight:33");
	
		//alert(rs);
	if(rs=="ok"){
		odin.reset();
		return;
	}
}

function checkPersonFail(response){
	
}
function doReset(){
}


   
   





