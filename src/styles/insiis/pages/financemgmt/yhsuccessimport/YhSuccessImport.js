function clear(){
	odin.reset();
}

var canSave = true;
var fileNameSim = "信息导出";
var sheetNameSim ="信息导出";
var querySQLSim = "";
function query(){
	var balanceproject = document.all.balanceproject.value;
	var begin = document.all.begin.value;
	var end = document.all.end.value;
	var aac003 = document.all.aac003.value;
	var aae135 = document.all.aae135.value;
	
	querySQLSim="select  sbp_public.f_Get_Codeview('BALANCEPROJECT',trim(b.BALANCECODE)) 指标名称,b.dealdate 银行入账日期, c.aac003 姓名,c.aae135 身份证," +
			"b.COLLECTNAME 收款人户名称,b.COLLECTNO 收款人账号,b.COLLECTBANKNO 收款人开户行,d.vouno 凭证号,trim(substr(e.remark,34)) 摘要信息,b.DEALMONEY/100 金额  ";
	querySQLSim = querySQLSim +" from ad11 a, we24 b,ac01 c,acdh d,adf7 e Where 1=1 "; 
	querySQLSim = querySQLSim +" and a.EAD001 = trim(b.SBNO) and b.aae117 = '0' and a.aac001 = c.aac001 and a.ead001 = d.ead001 and b.DEALMONEY >0 and d.ezd001 = e.ezd001 "; 
	  if(balanceproject==""){
	  	null;
	  }else{
	  	querySQLSim = querySQLSim +" and b.BALANCECODE='"+balanceproject+"'";
	  }
	   if(begin==""){
	  	null;
	  }else{
	  	querySQLSim = querySQLSim +" and b.dealdate>='"+begin+"'";
	  }
	   if(end==""){
	  	null;
	  }else{
	  	querySQLSim = querySQLSim +" and b.dealdate<='"+end+"'";
	  }
	    if(aac003==""){
	  	null;
	  }else{
	  	querySQLSim = querySQLSim +" and c.aac003 like '%"+aac003+"%'";
	  }
	  if(aae135==""){
	  	null;
	  }else{
	  	querySQLSim = querySQLSim +" and c.aae135='"+aae135+"'";
	  }
	  querySQLSim = querySQLSim + " order by b.dealdate,b.DEALTIME,d.vouno ";
	  
	 // odin.alert(querySQLSim);
	querySendInfo(balanceproject,begin,end,aac003,aae135,querySuccess,null);
}

function update(){
	var ead001 = document.all.ead001.value;
	alert(ead001);
	var aae008 = document.all.aae008.value;
	alert(aae008);
	var aae009 = document.all.aae009.value;
	alert(aae008);
	var aae010 = document.all.aae010.value;
	updateAcdh(ead001,aae008,aae009,aae010,updateSuccess,null);
}

function updateSuccess(rm){
	alert("更新成功！");
	odin.reset();
}


function querySuccess(response){
	var adf7Store = Ext.getCmp('adf7list').store;
		if (response.data != null && response.data !='') {
			var adf7Data = Array(response.data.length);
			for (var i = 0; i < response.data.length; i++) {
				adf7Data[i] = new Ext.data.Record({});
				adf7Data[i].data.check = false;
				adf7Data[i].data.ead001 = response.data[i].ead001;
				adf7Data[i].data.aac003 = response.data[i].aac003;
				adf7Data[i].data.aae135 = response.data[i].aae135;
				adf7Data[i].data.aae008 = response.data[i].aae008;
				adf7Data[i].data.aae009 = response.data[i].aae009;
				adf7Data[i].data.aae010 = response.data[i].aae010;
				adf7Data[i].data.dealdate = response.data[i].dealdate;
				adf7Data[i].data.balanceproject = response.data[i].balanceproject;
				adf7Data[i].data.money = response.data[i].money;
				adf7Data[i].data.vouno = response.data[i].vouno;
				adf7Data[i].data.remark = response.data[i].remark;


			}
			adf7Store.removeAll();
			adf7Store.add(adf7Data);
		}else{
			adf7Store.removeAll();		
		}
}


function save(){
	 
	var adf7Store = Ext.getCmp('adf7list').store;
	var ezd001s = "0";;
	var count = 0;
	var money = 0.0;
	for(var i = 0; i < adf7Store.getCount(); i++){
		if(adf7Store.getAt(i).get('check') == true){
			//money = money + adf7Store.getAt(i).get('money')
			//count = count + 1;
			ezd001s = ezd001s + "," + adf7Store.getAt(i).get('ead001');
			
		}
	}
	
	document.all.ezd001s.value = ezd001s;
	odin.submit(document.all.yhsuccessimportForm, doSuccess, null);
}

	
function doSuccess(rm){
	alert("处理成功！");
	odin.reset();
}
	
function doDbClick(grid,rowIndex,event){
	var ds=grid.store.data;
	//document.all.aae008.value=ds.itemAt(rowIndex).get("aae008");   	
	odin.setSelectValue("aae008",ds.itemAt(rowIndex).get("aae008"));
	document.all.aae009.value=ds.itemAt(rowIndex).get("aae009");
	document.all.aae010.value=ds.itemAt(rowIndex).get("aae010");
    document.all.ead001.value=ds.itemAt(rowIndex).get("ead001");
}


function checkBoxClick(rowIndex,colIndex,dataIndex,grid){
	var i = 0;
	var sum = 0.00;
	var grid = odin.ext.getCmp('adf7list');
	var view  = grid.getView();
	for(var j=0;j<grid.store.getCount();j++){
		var c = grid.store.getAt(j).get('check');
		if(c){
			i++;
			sum += grid.store.getAt(j).get('money');
			view.addRowClass(j,'redbackgroundcolor');
		}else{
			view.addRowClass(j,'whitebackgroundcolor');
		}
	}
	document.all.count.value = i;
	document.all.sum.value = Math.round(sum*100)/100;
	
}

function expPersonInfo(){
		odin.showWindowWithSrc('simpleExpWin',contextPath+"/sys/excel/simpleExpExcelWindow.jsp");	
}



