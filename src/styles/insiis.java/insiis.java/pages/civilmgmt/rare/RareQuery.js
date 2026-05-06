


function doSelect(record){
	var aac001=-1;
	if(record!=null){
		aac001=record.aac001;
	}
	takeHKM2(aac001,takeSucc,takeFail);
}


function query(){
	doSelect();
}

function doReset(){
	odin.reset();
	return;
}

//获取低保核对申请未审核信息
function takeSucc(response){
	var list=response.data;
	var grid=Ext.getCmp('grid2').store;
	var data=new Array(response.data.length);
	for(var i=0;i<response.data.length;i++){
		data[i]=new Ext.data.Record({});
		data[i].data.aac001=response.data[i].aac001;
		data[i].data.hkc002=response.data[i].hkc002;
		data[i].data.aac003=response.data[i].aac003;
		//alert(response.data[i].aac003);
		data[i].data.aae135=response.data[i].aae135;
		//alert(response.data[i].hkc051);
		data[i].data.aka121=response.data[i].aka121;
		data[i].data.aaz107=response.data[i].aaz107;
		data[i].data.aaa121=response.data[i].hkc051;
		data[i].data.hkm001=response.data[i].hkm001;
		data[i].data.hkm002=response.data[i].hkm002;
		data[i].data.hkm003=response.data[i].hkm003;
		data[i].data.aab301=response.data[i].aab301;
		data[i].data.aae011=response.data[i].aae011;
			data[i].data.aaa='<a href=javascript:audit('+response.data[i].hkc002+');>审核</a>';
	}
	grid.removeAll();
	grid.add(data);
}

function takeFail(response){
	odin.showErrorMessage(response);
	odin.reset();
	return;
}


//点击审核
function audit(hkc002){
	query(hkc002,querySucc,null);
	//odin.billPrint("JX04010104",""," hkc001 "+hkc001,false);
	//odin.submit(QueryCheckInfoForm,auditSucc,auditFail);
	//var rs=window.showModalDialog(contextPath+"/pages/civilmgmt/rare/RareAudit.jsp?hkc002="+hkc002,"help:no;status:no;dialogWidth:180;dialogHeight:33");
	
		//alert(rs);
	//if(rs=="ok"){
	//	odin.reset();
		//return;
	//}
	//odin.loadPageInTab("690201fbaf78d7be39e1e34c876066d3","/pages/civilcheckmgmt/democraticreview/OpenDemocraticReviewAction.do?aac001="+aac001+"",true,"");
}




function querySucc(response){
	alert("审核成功!");
	doSelect();
	return;
}

function auditFail(response){
	
}


