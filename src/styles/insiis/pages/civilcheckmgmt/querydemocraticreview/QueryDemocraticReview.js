


function doSelect(record){
	var aac001=-1;
	if(record!=null){
		aac001=record.aac001;
	}
	takeHK25(aac001,takeSucc,takeFail);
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
		data[i].data.hkc001=response.data[i].hkc001;
		data[i].data.aac003=response.data[i].aac003;
		//alert(response.data[i].aac003);
		data[i].data.aae135=response.data[i].aae135;
		//alert(response.data[i].hkc051);
		data[i].data.hkc142=response.data[i].hkc142;
		data[i].data.hkc602=response.data[i].hkc602;
		data[i].data.aaa121=response.data[i].hkc051;
		data[i].data.hkc037=response.data[i].hkc037;
		data[i].data.hkc052=response.data[i].hkc052;
		data[i].data.hkc078=response.data[i].hkc078;
		data[i].data.hkc079=response.data[i].hkc079;
		if(response.data[i].hkc051!=null&&response.data[i].hkc051=="H10004"){
			data[i].data.aaa='<a href=javascript:audit('+response.data[i].hkc001+');>退回录入</a> / <a href=javascript:audit2('+response.data[i].aac001+','+response.data[i].hkc001+','+response.data[i].hkc142+');>查看</a>';
		}else{
			data[i].data.aaa='<a href=javascript:audit('+response.data[i].hkc001+');>录入</a> / <a href=javascript:audit2('+response.data[i].aac001+','+response.data[i].hkc001+','+response.data[i].hkc142+');>查看</a>';
		}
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
function audit(hkc001){
	//odin.billPrint("JX04010104",""," hkc001 "+hkc001,false);
	//odin.submit(QueryCheckInfoForm,auditSucc,auditFail);
	var rs=window.showModalDialog(contextPath+"/pages/civilcheckmgmt/querydemocraticreview/DemocraticReview.jsp?hkc001="+hkc001,MDParam,"help:no;status:no;dialogWidth:50;dialogHeight:33");
	
		//alert(rs);
	if(rs=="ok"){
		odin.reset();
		return;
	}
	//odin.loadPageInTab("690201fbaf78d7be39e1e34c876066d3","/pages/civilcheckmgmt/democraticreview/OpenDemocraticReviewAction.do?aac001="+aac001+"",true,"");
}

//点击审核
function audit2(aac001,hkc001,hkc142){
	//odin.billPrint("JX04010104",""," hkc001 "+hkc001,false);
	//odin.submit(QueryCheckInfoForm,auditSucc,auditFail);
	odin.loadPageInTab("51C526E4066C0B00AB8ABE70AFF49674","/pages/civilcheckmgmt/simpleinfoquery/OpenSimpleInfoQueryAction.do?hkc001="+hkc001+"",true,"");
}


function auditSucc(response){
	
}

function auditFail(response){
	
}


