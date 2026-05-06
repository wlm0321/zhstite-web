


function doSelect(record){
	var aac001=-1;
	if(record!=null){
		aac001=record.aac001;
	}
	takehxk1(aac001,takeSucc,takeFail);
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
		data[i].data.aae030=response.data[i].aae030;
		data[i].data.aae031=response.data[i].aae031;
		data[i].data.aac003=response.data[i].aac003;
		data[i].data.aae135=response.data[i].aae135;
		data[i].data.hxk002=response.data[i].hxk002;
		data[i].data.hkc037=response.data[i].hkc037;
		data[i].data.hkc036=response.data[i].hkc036;
			data[i].data.aaa='<a href=javascript:audit('+response.data[i].hkc001+','+response.data[i].aac001+');>修改</a>';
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
	var rs=window.showModalDialog(contextPath+"/pages/civilrelief/troubledchildren/Modify.jsp?hkc001="+hkc001+"&aac001="+aac001,MDParam,"help:no;status:no;dialogWidth:50;dialogHeight:33");
	//alert(rs.aac003);
	
	if(rs!=null&&rs.ok=="ok"){
		document.all.aac003.value=rs.aac003;
		document.all.aae135.value=rs.aae135;
		
		odin.reset();
		return;
	}
}

