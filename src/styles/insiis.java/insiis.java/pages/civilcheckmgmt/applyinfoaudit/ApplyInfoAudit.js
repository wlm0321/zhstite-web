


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
		data[i].data.hkc142=response.data[i].hkc142;
		data[i].data.hkc037=response.data[i].hkc037;
		data[i].data.hkc052=response.data[i].hkc052;
		if(response.data[i].ekc001!=null){
			data[i].data.ekc001=response.data[i].ekc001;
		}else{
			data[i].data.ekc001 = '';
		}
		var hkc184=response.data[i].hkc184;
		if(hkc184=='2'){
			data[i].data.aaa='<a href=javascript:audit('+response.data[i].hkc001+','+response.data[i].aac001+','+response.data[i].hkc142+');>退回修改</a>';
		}else{
			data[i].data.aaa='<a href=javascript:audit('+response.data[i].hkc001+','+response.data[i].aac001+','+response.data[i].hkc142+');>审核</a>';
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
function audit(hkc001,aac001,hkc142){
	if(hkc001==null||hkc001==""){
		alert("不存在低保流水号！");
		return;
	}
	var rs=window.showModalDialog(contextPath+"/pages/civilcheckmgmt/applyinfoaudit/ApplyInfo.jsp?hkc001="+hkc001+"&aac001="+aac001+"&hkc142="+hkc142,MDParam,"help:no;status:no;dialogWidth:50;dialogHeight:33");
	//alert(rs.aac003);
	
	if(rs!=null&&rs.ok=="ok"){
		document.all.aac003.value=rs.aac003;
		document.all.aae135.value=rs.aae135;
		odin.reset();
		return;
	}
}


function Openiman(openiman,params,record,rowIndex){
		//alert(1);
	//var opseno = record.data.opseno;
	var fla='业务影像';
	//opseno='K1007500002368';
	
	//var opseno = record.data.openiman;
	var opseno = record.data.ekc001;
//	if(MDParam.param2!='K10075'){
//		fla = ""
//	}
	return "<a href='javascript:showimanDetail("+opseno+")'>"+fla+"</a>";
}    

function showimanDetail(opseno){
	var rs = window.showModalDialog(contextPath+"/pages/yewuyingxiang/imagelist/ImageList.jsp?opseno="+opseno+"&aaa121='K10001'" +
			"&flag=0&acceptno='0'",null,"help:no;status:no;dialogWidth:37;dialogHeight:26");
}





