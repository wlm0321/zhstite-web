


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
		var d=response.data[i].aae217;
		var d1= new Date(d.time);
		data[i].data.aac001=response.data[i].aac001;
		data[i].data.hkc001=response.data[i].hkc001;
		data[i].data.opseno=response.data[i].opseno;
		data[i].data.functionid=response.data[i].functionid;
		data[i].data.title=response.data[i].title;
		data[i].data.aae011=response.data[i].aae011;
		data[i].data.aae217=d1.getYear()+"-"+(d1.getMonth()+1)+"-"+d1.getDate();
		data[i].data.aae012=response.data[i].aae012;
		data[i].data.aac003=response.data[i].aac003;
		data[i].data.aae135=response.data[i].aae135;
		data[i].data.aaa='<a href=javascript:audit('+response.data[i].hkc001+','+response.data[i].aac001+');>审批</a>';
		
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
function audit(hkc001,aac001){
	if(hkc001==null||hkc001==""){
		alert("不存在低保流水号！");
		return;
	}
	//alert(hkc001);
	var rs=window.showModalDialog(contextPath+"/pages/civilcheckmgmt/townaudit/TownInfo.jsp?hkc001="+hkc001+"&aac001="+aac001,MDParam,"help:no;status:no;dialogWidth:50;dialogHeight:33")
	//alert(rs.aac003);
	if(rs!=null){
		if(rs=="ok"){
			odin.reset();
			return;
		}
	}
}

