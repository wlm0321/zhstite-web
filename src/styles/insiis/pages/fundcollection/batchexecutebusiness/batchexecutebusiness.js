function clear(){
	odin.reset();
}
function done(){
	
}
function  execute(){
	odin.getGridJsonData("aa60list");
	odin.submit(document.batchExecuteBusinessForm,doSuccess,null);
}

function doSuccess(rm){
  		odin.alert("执行成功");
		//odin.reset();
  		
}

function executeplan(){
	//odin.alert(MDParam.param1);
	var aae002_s = document.all.aae002_s.value;
	if(aae002_s == null || aae002_s == ''){
		odin.alert('业务期不能为空');
	}
	getExecutePlan(MDParam.param1,aae002_s,executeplanSuccess,null)
}

function executeplanSuccess(response){
	var aa60Store = Ext.getCmp("aa60list").store;
		if (response.data != null && response.data !='') {
			var aa60Data = Array(response.data.length);
			for (var i = 0; i < response.data.length; i++) {
				aa60Data[i] = new Ext.data.Record({});
				aa60Data[i].data.check = false;
				aa60Data[i].data.eaz083 = response.data[i].eaz083;
				aa60Data[i].data.aaa121 = response.data[i].aaa121;
				aa60Data[i].data.eaa025 = response.data[i].eaa025;
				aa60Data[i].data.eaa026 = response.data[i].eaa026;
				aa60Data[i].data.eaa027 = response.data[i].eaa027;
				aa60Data[i].data.eaa028 = response.data[i].eaa028;
				aa60Data[i].data.aae002 = response.data[i].aae002;
				aa60Data[i].data.eaa030 = response.data[i].eaa030;
				aa60Data[i].data.eaa031 = response.data[i].eaa031;
				aa60Data[i].data.eaa032 = response.data[i].eaa032;
			}
			aa60Store.removeAll();
			aa60Store.add(aa60Data);
		}else{
			odin.alert('没有可执行的计划');
			aa60Store.removeAll();	
			
		}
	
}


function doRowDClick(grid,rowIndex,event){ 	
	
	var eaz083=grid.store.getAt(rowIndex).get('eaz083');

	getBusinessRecord(eaz083,doRowDClickSuccess,null);
}

function doRowDClickSuccess(response){
	var ab90Store = Ext.getCmp("ab90list").store;
		if (response.data != null && response.data !='') {
			var ab90Data = Array(response.data.length);
			for (var i = 0; i < response.data.length; i++) {
				ab90Data[i] = new Ext.data.Record({});
				ab90Data[i].data.eaz083 = response.data[i].eaz083;
				ab90Data[i].data.aaz315 = response.data[i].aaz315;
				ab90Data[i].data.aae030 = response.data[i].aae030;
				ab90Data[i].data.aae031 = response.data[i].aae031;
				ab90Data[i].data.ead025 = response.data[i].ead025;
				ab90Data[i].data.aaz001 = response.data[i].aaz001;
				ab90Data[i].data.aae002 = response.data[i].aae002;
				ab90Data[i].data.ead026 = response.data[i].ead026;
				ab90Data[i].data.aae036 = response.data[i].aae036;
			
			}
			ab90Store.removeAll();
			ab90Store.add(ab90Data);
		}else{
			//odin.alert('');
			ab90Store.removeAll();	
			
		}
	
}
function query(){
	executeplan();
}
function save(){
	execute();
}
function compute(){}

function doOption(value, params, record,rowIndex,colIndex,ds){
    return '<a href="#" onclick="doExecute('+rowIndex+');">结算执行</a> ' + 
    '/ <a href="#" onclick="doBackAll('+rowIndex+');">结算全部回退</a> ' + 
    '/ <a href="#" onclick="doSendFinance('+rowIndex+');">发送财务</a>' +
    '/ <a href="#" onclick="doBackFinanceAll('+rowIndex+');">财务全部回退</a> ' +
    '/ <a href="#" onclick="doBackFinanceSingle('+rowIndex+');">单位操作</a>' +
    '/ <a href="#" onclick="doSendTax('+rowIndex+');">发送地税</a>'+
    '/ <a href="#" onclick="doComplete('+rowIndex+');">检查结算是否完成</a>';
}

function doComplete(rowIndex){
	var aae002 = Ext.getCmp('aa60list').store.getAt(rowIndex).get('aae002');
	complete(aae002,doCompleteSucc,null);
	
}
function doCompleteSucc(response){
	alert('还有'+response.data+'条数据未完成');
	
}





function doExecute(rowIndex){
	var aa60Store = Ext.getCmp('aa60list').store 
	for(var i = 0; i < aa60Store.getCount(); i++){
		aa60Store.getAt(i).set("check", false);
	}
	Ext.getCmp('aa60list').store.getAt(rowIndex).set('check',true);
	odin.confirm('是否确认执行结算？',function(btn){     
		if(btn=='ok') {
			execute();
			//checkBlack(Ext.getCmp('aa60list').store.getAt(rowIndex).get('aae002'), checkBlackSucc, null);
		}
		else{
			return false;
		}    
	},'提示');
	//execute();
}

function checkBlackSucc(response){
	//alert(response.data);
	if(response.data == false){
		odin.confirm('没生成欠费黑名单,是否继续执行结算？',function(btn){     
			if(btn=='ok') {
				execute();
			}
			else{
				return false;
			}    
		},'提示');
	}
	else{
		execute();
	}
}

function doBack(rowIndex){
	var aae002_s = document.all.aae002_s.value;
	var aae002 = Ext.getCmp('aa60list').store.getAt(rowIndex).get('aae002');
	if(aae002 != aae002_s){	//不是当前业务期时需判断当前业务期是否已结算过
		var aa60Store = Ext.getCmp('aa60list').store 
		for(var i = 0; i < aa60Store.getCount(); i++){
			if(aa60Store.getAt(i).get("aae002") == aae002_s){
				if(aa60Store.getAt(i).get("aae002") == "2"){
					alert("当前业务期已结算过，不能回退以前结算业务");
					return false;
				}
			}
		}
	}
	var eaz083 = Ext.getCmp('aa60list').store.getAt(rowIndex).get('eaz083');
	var eaa030 = Ext.getCmp('aa60list').store.getAt(rowIndex).get('eaa030');
	var rs=window.showModalDialog(contextPath+"/pages/fundcollection/batchexecutebusiness/organizationback.jsp?eaz083="
		+eaz083+"&eaa030="+eaa030+"&aae002="+aae002,"help:no;status:no;dialogWidth:43;dialogHeight:20");
}

function doBackAll(rowIndex){
	var aae002 = Ext.getCmp('aa60list').store.getAt(rowIndex).get('aae002');
	var eaz083 = Ext.getCmp('aa60list').store.getAt(rowIndex).get('eaz083');
	var aae002_s = document.all.aae002_s.value;
	if(aae002 != aae002_s){	//不是当前业务期时需判断当前业务期是否已结算过
		var aa60Store = Ext.getCmp('aa60list').store 
		for(var i = 0; i < aa60Store.getCount(); i++){
			if(aa60Store.getAt(i).get("aae002") == aae002_s){
				if(aa60Store.getAt(i).get("aae002") == "2"){
					alert("当前业务期已结算过，不能回退以前结算业务");
					return false;
				}
			}
		}
	}
	odin.confirm('是否确认结算全部回退？',function(btn){     
		if(btn=='ok') {
			rollbackall(aae002,eaz083,rollbackallSucc,null);
		}
		else{
			return false;
		}    
	},'提示');
	//rollbackall(aae002,eaz083,rollbackallSucc,null);
}

function rollbackallSucc(){
	alert("全部回退成功");
}

function doSendFinance(rowIndex){
	var aae002 = Ext.getCmp('aa60list').store.getAt(rowIndex).get('aae002');
	var eaz083 = Ext.getCmp('aa60list').store.getAt(rowIndex).get('eaz083');
	odin.confirm('是否确认发送财务？',function(btn){     
		if(btn=='ok') {
			sendfinance(aae002,0,eaz083,sendSucc,null);
		}
		else{
			return false;
		}    
	},'提示');
	//sendfinance(aae002,eaz083,sendSucc,null);
}

function sendSucc(){
	alert("发送财务成功");
}

function doBackFinanceAll(rowIndex){
	var aae002 = Ext.getCmp('aa60list').store.getAt(rowIndex).get('aae002');
	var aae002_s = document.all.aae002_s.value;
	if(aae002 != aae002_s){	//不是当前业务期时需判断当前业务期是否已结算过
		var aa60Store = Ext.getCmp('aa60list').store 
		for(var i = 0; i < aa60Store.getCount(); i++){
			if(aa60Store.getAt(i).get("aae002") == aae002_s){
				if(aa60Store.getAt(i).get("aae002") == "2"){
					alert("当前业务期已结算过，不能回退以前业务");
					return false;
				}
			}
		}
	}
	odin.confirm('是否确认财务全部回退？',function(btn){     
			if(btn=='ok') {
				backfinance(aae002,backfinanceSucc,null);
			}
			else{
				return false;
			}    
		},'提示');
	//backfinance(aae002,backfinanceSucc,null);
}

function backfinanceSucc(){
	alert("财务全部回退成功");
}

function doBackFinanceSingle(rowIndex){
	var eaz083 = Ext.getCmp('aa60list').store.getAt(rowIndex).get('eaz083');
	var eaa030 = Ext.getCmp('aa60list').store.getAt(rowIndex).get('eaa030');
	var aae002 = Ext.getCmp('aa60list').store.getAt(rowIndex).get('aae002');
	var aae002_s = document.all.aae002_s.value;
	if(aae002 != aae002_s){	//不是当前业务期时需判断当前业务期是否已结算过
		var aa60Store = Ext.getCmp('aa60list').store 
		for(var i = 0; i < aa60Store.getCount(); i++){
			if(aa60Store.getAt(i).get("aae002") == aae002_s){
				if(aa60Store.getAt(i).get("aae002") == "2"){
					alert("当前业务期已结算过，不能回退以前业务");
					return false;
				}
			}
		}
	}
	var rs=window.showModalDialog(contextPath+"/pages/fundcollection/batchexecutebusiness/organizationback.jsp?eaz083="
		+eaz083+"&eaa030="+eaa030+"&aae002="+aae002,"help:no;status:no;dialogWidth:43;dialogHeight:20");
}

function doSendTax(rowIndex){
	var aae002 = Ext.getCmp('aa60list').store.getAt(rowIndex).get('aae002');
	var rs=window.showModalDialog(contextPath+"/pages/fundcollection/batchexecutebusiness/sendtax.jsp?aae002="
		+aae002,"help:no;status:no;dialogWidth:60;dialogHeight:20");
}






