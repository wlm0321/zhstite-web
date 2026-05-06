


function doSelect(record){
	var aac001=record.aac001;
	if(aac001==null||aac001==""){
		alert("请先选择人员！");
		return;
	}
	takeHK25(aac001,takeSucc,takeFail);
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
		//alert(d1.toString());
		data[i].data.aae217=d1.getYear()+"-"+(d1.getMonth()+1)+"-"+d1.getDate()+" "+d1.getHours()+":"+d1.getMinutes()+":"+d1.getSeconds();
		data[i].data.aae012=response.data[i].aae012;
		data[i].data.aac003=response.data[i].aac003;
		data[i].data.aae135=response.data[i].aae135;
		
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
	var rs=window.showModalDialog(contextPath+"/pages/civilcheckmgmt/applyinfoaudit/ApplyInfo.jsp?hkc001="+hkc001+"&aac001="+aac001,MDParam,"help:no;status:no;dialogWidth:50;dialogHeight:23")
	//alert(rs.aac003);
	
	if(rs.ok=="ok"){
		document.all.aac003.value=rs.aac003;
		document.all.aae135.value=rs.aae135;
		odin.reset();
		return;
	}
}

//////////////////获取业务的操作日志////////////////////////////
	function getChangeInfo(grid,rowIndex,e){
        var opseno=grid.store.data.itemAt(rowIndex).get("opseno");
        showOriOpLog(opseno);
	}
	///////////////////界面还原///////////////////////////
	function showOriOpLog(opseno){
		var src=contextPath+"/sys/OpLogAction.do?method=getOriOpLog&opseno="+opseno;
		var tabs=top.main.tabs;
		var aid="orioplog";
		var atitle="界面还原";
		var tab=tabs.getItem(aid);
		if (tab){tabs.remove(tab);}
		top.main.addTab(atitle,aid,src);
	}

