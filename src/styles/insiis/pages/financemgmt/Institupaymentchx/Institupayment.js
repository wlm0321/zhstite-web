function clear(){
	odin.reset();
}
function start(){
	Ext.getCmp('mygroupBox2').show();
	Ext.getCmp('mygroupBox1').collapse();
}

function cannel(){
	Ext.getCmp('mygroupBox2').hide();
	Ext.getCmp('mygroupBox1').expand();
}

function getPayParaSuccess(response){
	odin.reSetSelectData('ead040',response.data);
}


function doAddAll(){
	var grid = Ext.getCmp('ad11list');
	for(var j=0;j<grid.store.getCount();j++){
		grid.store.getAt(j).set('check',true);
	}
	sum();
}

function doRemoveAll(){
	var grid = Ext.getCmp('ad11list');
	for (var j = 0; j < grid.store.getCount(); j++) {
		grid.store.getAt(j).set('check', false);
	}
	sum();
}

function sum(){
	var i = 0;
	var sum = 0.00;
	var grid = odin.ext.getCmp('ad11list');
	var view  = grid.getView();
	for(var j=0;j<grid.store.getCount();j++){
		var c = grid.store.getAt(j).get('check');
		if(c){
			i++;
			sum += grid.store.getAt(j).get('ead031');
			view.addRowClass(j,'redbackgroundcolor');
		}else{
			view.addRowClass(j,'whitebackgroundcolor');
		}
	}
	document.all.times.value = i;
	document.all.sum.value = Math.round(sum*100)/100;
}

function openHospitalInfoCommonQuery(){
  	    
		var rs=window.showModalDialog(contextPath+"/pages/common/openHospitalInfoCommonQueryAction.do?a="+null+"&b="+null+"",null,"help:no;status:yes;dialogWidth:50;dialogHeight:30");	
		if(rs){
			document.all.aae044.value=rs.aae044;
			document.all.aaz107.value=rs.aaz107;
		}	
}

function getDataDictionarySuccess(response){
	odin.reSetSelectData('aaa121',response.data);
	
}

function communityBulwarkAccount(){//根据业务类型取得社保帐户(社保帐户ID,社保帐户名称)
	getCommunityBulwarkAccount(document.all.aaa121.value,getCommunityBulwarkAccountSuccess,null);
}

function getCommunityBulwarkAccountSuccess(response){
	if (response.data.length == 1) {
		odin.reSetSelectData('ead014',response.data);
		odin.setSelectValue('ead014', response.data[0].key);
	}
	else {
		odin.reSetSelectData('ead014',response.data);
	}
}


function onselect(value, params, record,rowIndex,colIndex,ds){
 			var rtn = '';rtn += '<div class="x-grid-editor">';
	   	   rtn += '<div class="x-form-check-wrap">';
	   	   if(value==true)
	   	   {rtn += "<input type='checkbox' alowCheck='true' style='x-form-checkbox" +
	   	   		" x-form-field' onclick='odin.accChecked(this,"+rowIndex+","+colIndex+",\"check\");doRowDbClick(this,"+rowIndex+")'" +
	   	   		" checked />";}
	   	   else{rtn += "<input type='checkbox' alowCheck='true' style='x-form-checkbox" +
	   	   		" x-form-field' onclick='odin.accChecked(this,"+rowIndex+","+colIndex+",\"check\");doRowDbClick(this,"+rowIndex+")' " +
	   	   		"/>";rtn += '</div></div>';}
	   	   		odin.checkboxds = ds;return rtn;
}

function doRowDbClick(a,rowIndex){
	var grid = odin.ext.getCmp('ad11list');
	var ead040 = document.all.ead040.value;
	var aae117 = document.all.aae117.value;
	if(aae117!='0'){
		odin.alert('该数据不是未支付数据');
		return false;
	}

	if(a.checked){
		getPayPara(grid.store.getAt(rowIndex).get('aaa121'),getPayParaSuccess,null);
		document.all.aae008.value = grid.store.getAt(rowIndex).get('aae008');
		document.all.aae009.value = grid.store.getAt(rowIndex).get('aae009');
		document.all.aae010.value = grid.store.getAt(rowIndex).get('aae010');
	}
	sum();	
}

function changed(){
	var ead040 = document.all.ead040.value;
	if(ead040=='102'){
		
		odin.setSelectValue('aae008',null);
		Ext.getCmp('aae010').reset();
		Ext.getCmp('eaz052').setDisabled(false);
		Ext.getCmp('aae009').setDisabled(false);
		Ext.getCmp('aae010').setDisabled(true);
	}
	else if(ead040=='104'){
		Ext.getCmp('eaz052').setDisabled(false);
		Ext.getCmp('aae009').setDisabled(false);
		Ext.getCmp('aae010').setDisabled(false);
	}
	else if(ead040=='103' || ead040=='105' || ead040=='106'){
		Ext.getCmp('eaz052').setDisabled(true);
		Ext.getCmp('aae009').setDisabled(false);
		Ext.getCmp('aae010').setDisabled(false);
	}else{
		Ext.getCmp('eaz052').reset();
		odin.setSelectValue('aae008',null);
		Ext.getCmp('aae009').reset();
		Ext.getCmp('aae010').reset();
		Ext.getCmp('eaz052').setDisabled(true);
		Ext.getCmp('aae009').setDisabled(true);
		Ext.getCmp('aae010').setDisabled(true);
	}
}

function opsenToDetail(ead001,params,record){
	var ead001=record.data.ead001;
	return "<a href='javascript:showDetail("+ead001+")'>应付明细</a>";
	
}

function snedfinancejs(){
	//window.showModalDialog(contextPath+"/pages/financemgmt/Institupayment/InstitupaymentCheck.jsp",MDParam,"help:no;status:no;dialogWidth:55;dialogHeight:60");
    var aaz107 = document.all.aaz107.value;
	var aaa121 = document.all.aaa121.value;
	var aae117 = document.all.aae117.value;
	if(aaz107==null || aaz107=='')
		aaz107 = -1;
	if(aaa121==null || aaa121==''){
		aaa121 = MDParam.param1;
	}
	var begin_date = document.all.begin_date.value;
	var end_date = document.all.end_date.value;
	snedfinance(aaz107,aaa121,aae117,begin_date,end_date,snedfinanceSuccess,null);
}

function snedfinanceSuccess(){
		odin.alert("生成财政数据成功!");
}

function snedfinance2(){
	window.showModalDialog(contextPath+"/pages/financemgmt/Institupayment/InstitupaymentCheck2.jsp",MDParam,"help:no;status:no;dialogWidth:43;dialogHeight:60");
}

function query(){
	var aaz107 = document.all.aaz107.value;
	var aaa121 = document.all.aaa121.value;
	var aae117 = document.all.aae117.value;
	if(aaz107==null || aaz107=='')
		aaz107 = -1;
	if(aaa121==null || aaa121==''){
		aaa121 = MDParam.param1;
	}
	var begin_date = document.all.begin_date.value;
	var end_date = document.all.end_date.value;
	getFinanceanteDefray(aaz107,aaa121,aae117,begin_date,end_date,querySuccess,null);
}

function querySuccess(response){
	var ad11Store = Ext.getCmp('ad11list').store;
		if (response.data != null && response.data !='') {
			var ad11Data = Array(response.data.length);
			for (var i = 0; i < response.data.length; i++) {
				ad11Data[i] = new Ext.data.Record({});
				ad11Data[i].data.check = false;
				ad11Data[i].data.ead001 = response.data[i].ead001;
				ad11Data[i].data.aaa121 = response.data[i].aaa121;
				ad11Data[i].data.aae002 = response.data[i].aae002;
				ad11Data[i].data.aae044 = response.data[i].aab004;
				ad11Data[i].data.aaz107 = response.data[i].aaz107;
				ad11Data[i].data.aae145 = response.data[i].aae145;
				ad11Data[i].data.ead031 = response.data[i].ead031;
				ad11Data[i].data.aae008 = response.data[i].aae008;
				ad11Data[i].data.aae009 = response.data[i].aae009;
				ad11Data[i].data.aae010 = response.data[i].aae010;
				ad11Data[i].data.aae011 = response.data[i].aae011;
				ad11Data[i].data.aae117 = response.data[i].aae117;
				
			}
			ad11Store.removeAll();
			ad11Store.add(ad11Data);
		}else{
			ad11Store.removeAll();	
			
		}
}


function save(){
	var ead014 = document.all.ead014.value;
	if(ead014==''||ead014==null){
		odin.alert('社保帐户不能为空');
		return false;
	}
	
	var ead131 = document.all.ead131.value;
	if(ead131==''){
		odin.alert('支付日期不能为空');
		return false;
	}
	
	var ead040 = document.all.ead040.value;
	if(ead040==''|| ead040==null){
		odin.alert('支付方式不能为空');
		return false;
	}
	var eaz052 = document.all.eaz052.value;
	var aae008 = document.all.aae008.value;
	var aae009 = document.all.aae009.value;
	var aae010 = document.all.aae010.value;
	if(ead040 == '102'){
		if(eaz052 == null || eaz052 ==''){
			odin.alert('支票号码不能为空');
		}
	}
	else if(ead040=='104'){
		if(eaz052 == null || eaz052 ==''){
			odin.alert('支票号码不能为空');
		}
		if(aae008 == null || aae008 ==''){
			odin.alert('对方开户银行不能为空');
		}
		if(aae009 == null || aae009 ==''){
			odin.alert('对方开户名不能为空');
		}
		if(aae010 == null || aae010 ==''){
			odin.alert('对方帐号不能为空');
		}
	}
	else if(ead040=='103' || ead040=='105' || ead040=='106'){
		if(aae008 == null || aae008 ==''){
			odin.alert('对方开户银行不能为空');
		}
		if(aae009 == null || aae009 ==''){
			odin.alert('对方开户名不能为空');
		}
		if(aae010 == null || aae010 ==''){
			odin.alert('对方帐号不能为空');
		}
	}
	odin.confirm('是否确认支付？',function(btn){     
		if(btn=='ok') {
			saveok();
		}else{
			odin.reset();
		}    
	},'提示');
}

function saveok(){
	if (document.all.checked.checked) {
		document.all.flag.value=true;
	}else{
		document.all.flag.value=false;
	}
	odin.getGridJsonData("ad11list");
	odin.submit(document.instituPayMentForm,doSuccess,null);
}

function doSuccess(rm){
		odin.alert("保存成功");
		query();
		Ext.getCmp('mygroupBox1').expand();
		Ext.getCmp('mygroupBox2').hide();
}

function opsenoToRollbackUrl(ead001,params,record){
	var ead001=record.data.ead001;
	if(record.data.aae117=='4'){
		odin.alert('财务已退回');
		return false;
	}
	return "<a href='javascript:doRollback("+ead001+")'>财务退回</a>";
}
function doRollback(ead001){
	if(MDParam.param2!='D10029'){
		odin.alert('该业务不支持退回功能');
		return;
	}
	if(!confirm("是否确认退回？")) return;
	rollBack(ead001,MDParam.param2,doRollbackSuccess,null);		
}

function doRollbackSuccess(){
	alert("退回成功");
	query();
}

function check(){
	
}

