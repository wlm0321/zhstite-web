var falg1 = false;
var falg2 = false;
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
function getDataDictionarySuccess(response){
	odin.reSetSelectData('aaa121',response.data);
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

function opsenoToRollbackUrl(ead001,params,record){
	var ead001=record.data.ead001;
	if(record.data.aae117=='4'){
		odin.alert('财务已退回');
		return false;
	}
	return "<a href='javascript:doRollback("+ead001+")'>财务退回</a>";
}
function doRollback(ead001){
	if(!confirm("是否确认退回？")) return;
	rollBack(ead001,MDParam.param2,doRollbackSuccess,null);
		
}

function doRollbackSuccess(rm){
	alert("退回成功");
	query();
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


 function checkChange(value, params, record,rowIndex,colIndex,ds){
 			var rtn = '';rtn += '<div class="x-grid-editor">';
	   	   rtn += '<div class="x-form-check-wrap">';
	   	   if(value==true)
	   	   {rtn += "<input type='checkbox' alowCheck='true' style='x-form-checkbox" +
	   	   		" x-form-field' onclick='odin.accChecked(this,"+rowIndex+","+colIndex+",\"check\");doRowDbClick(this,"+record.data.aac001+","+rowIndex+")'" +
	   	   		" checked />";}
	   	   else{rtn += "<input type='checkbox' alowCheck='true' style='x-form-checkbox" +
	   	   		" x-form-field' onclick='odin.accChecked(this,"+rowIndex+","+colIndex+",\"check\");doRowDbClick(this,"+record.data.aac001+","+rowIndex+")' " +
	   	   		"/>";rtn += '</div></div>';}
	   	   		odin.checkboxds = ds;return rtn;
}
 


function doRowDbClick(a,r,rowIndex){
    var grid = odin.ext.getCmp('ad11list');
	var aae117 = grid.store.getAt(rowIndex).get('aae117');
	var aaa121 = grid.store.getAt(rowIndex).get('aaa121');
	var check = grid.store.getAt(rowIndex).get('check');
	if(check == true){
		if(aaa121 == "K10001" || aaa121 == "K10002" || aaa121 == "K10003" 
			|| aaa121 == "K10004" || aaa121 == "K10005" || aaa121 == "K10006"
			|| aaa121 == "K10007" || aaa121 == "K10009" || aaa121 == "A20022"){	//医保基金
			if(falg2 == true ){
				alert("医保与农保不能作为一笔费用支付！");
				return false;
			}else{
				falg1 = true;
			}
		
		}
		if(aaa121 == "N10001" || aaa121 == "A20034" || aaa121 == "A20068"){	//农保基金
			if(falg1 == true){
				alert("医保与农保不能作为一笔费用支付！");
				return false;
			}else{
				falg2 = true;
			}
		}
	}else{
		if(aaa121 == "N10001" || aaa121 == "A20034" || aaa121 == "A20068"){	//农保基金	
			falg2 = false;
		}else{
			falg1 = false;
		}
	}	
	
	if(aae117!='0'){
		odin.alert('该数据不是未支付数据');
		return false;
	}
	
	if(grid.store.getAt(rowIndex).get('check')){
		getPerBankAccountDTO(r,'220',getPerBankAccountDTOSuccess,null);			
	}
	sum();	
}

function getPerBankAccountDTOSuccess(response){
	if(response.data != null && response.data !=''){
		if(response.data.aae010 != null && response.data.aae010 != ""){
			document.all.aae009.value = response.data.aae009;
			document.all.aae136.value = response.data.aae136;
			document.all.aae010.value = response.data.aae010;
			document.all.aac003.value = "";
			odin.setSelectValue('ead202','2');
		}else{
			document.all.aae136.value = response.data.aae136;
			document.all.aac003.value = response.data.aac003;
			document.all.aae009.value = "";
			document.all.aae010.value = "";
			document.all.aac003.readOnly = false;
			document.all.aae136.readOnly = false;
			odin.setSelectValue('ead202','1');
		}	
	}
	else{
		document.all.aae009.value = "";
		document.all.aae136.value = "";
		document.all.aae010.value = "";
		document.all.aac003.readOnly = false;
		document.all.aae136.readOnly = false;
		odin.setSelectValue('ead202','1');
	}
}

function opsenToDetail(ead001,params,record){
	var ead001=record.data.ead001;
	return "<a href='javascript:showDetail("+ead001+")'>应付明细</a>";
	
}

function showDetail(ead001){
	var src=contextPath+"/pages/financemgmt/financepaybyccb/PaymentDetail.jsp?ead001="+ead001;
	var tabs=top.main.tabs;
	var aid="orioplog";
	var atitle="财务应付明细";
	var tab=tabs.getItem(aid);
	if (tab){tabs.remove(tab);}
	top.main.addTab(atitle,aid,src);
}


function query(){
	
	var aac001 = document.all.aac001.value;
	var aaz001 = document.all.aaz001.value;
	var aaa121 = document.all.aaa121.value;
	var aae117 = document.all.aae117.value;
	if(aaa121==null || aaa121==''){
		aaa121 = MDParam.param1;
	}
	if(aac001==null || aac001=='')
		aac001 = -1;
	if(aaz001==null || aaz001=='')
		aaz001 = -1;
	
	var begin_date = document.all.begin_date.value;
	var end_date = document.all.end_date.value;
	var ccbflag = document.all.ccbflag.value;
	getFinanceanteDefray(aac001,aaz001,aaa121,aae117,begin_date,end_date,ccbflag,querySuccess,null);
}

function querySuccess(response){
	var ad11Store = Ext.getCmp('ad11list').store;
		if (response.data != null && response.data !='') {
			var ad11Data = Array(response.data.length);
			for (var i = 0; i < response.data.length; i++) {
				ad11Data[i] = new Ext.data.Record({});
				if(MDParam.param2=='D10035'){
					ad11Data[i].data.check = true;
				}else{
					ad11Data[i].data.check = false;
				}
				ad11Data[i].data.check = false;
				ad11Data[i].data.ead001 = response.data[i].ead001;
				ad11Data[i].data.aaa121 = response.data[i].aaa121;
				ad11Data[i].data.aae002 = response.data[i].aae002;
				ad11Data[i].data.aae044 = response.data[i].aae044;
				ad11Data[i].data.aac001 = response.data[i].aac001;
				ad11Data[i].data.aaz001 = response.data[i].aaz001;
				ad11Data[i].data.aac003 = response.data[i].aac003;
				ad11Data[i].data.aae145 = response.data[i].aae145;
				ad11Data[i].data.ead031 = response.data[i].ead031;
				ad11Data[i].data.aae008 = response.data[i].aae008;
				ad11Data[i].data.aae009 = response.data[i].aae009;
				ad11Data[i].data.aae010 = response.data[i].aae010;
				ad11Data[i].data.aae011 = response.data[i].aae011;
				ad11Data[i].data.aae117 = response.data[i].aae117;
				ad11Data[i].data.ccbflag = response.data[i].ccbflag;
			}
			ad11Store.removeAll();
			ad11Store.add(ad11Data);
		}else{
			ad11Store.removeAll();	
			
		}
}

function changed(){
	var ead202 = document.all.ead202.value;
	if(ead202 == "1"){	//一次性支付
		document.all.aae009.value = "";
		document.all.aae010.value = "";
		document.all.aae009.readOnly = true;
		document.all.aae010.readOnly = true;
		document.all.aac003.readOnly = false;
		document.all.aae136.readOnly = false;
	//	Ext.getCmp('aae009').setDisabled(true);
	//	Ext.getCmp('aae010').setDisabled(true);
	//	Ext.getCmp('aac003').setDisabled(false);
	//	Ext.getCmp('aae136').setDisabled(false);
	}
	if(ead202 == "2"){	//转账
		document.all.aac003.value = "";
		//document.all.aae136.value = "";
		document.all.aac003.readOnly = true;
		document.all.aae136.readOnly = true;
		document.all.aae009.readOnly = true;
		document.all.aae010.readOnly = true;
	}
}


function save(){

	var ead202 = document.all.ead202.value;
	if(ead202==''|| ead202==null){
		odin.alert('支付方式不能为空');
		return false;
	}
	var aae008 = document.all.aae008.value;
	var aae009 = document.all.aae009.value;
	var aae010 = document.all.aae010.value;
	if(ead202 == '2'){
		if(aae009=='' || aae009 == null ){
			odin.alert('收款人开户名不能为空');
			return false;
		}
		if(aae010=='' || aae010 == null ){
			odin.alert('收款人开户账号不能为空');
			return false;
		}
	}
	odin.confirm('是否确认支付？',function(btn){     
		if(btn=='ok') {
			saveok();
		}else{
			return false;
		}    
	},'提示');
}
function saveok(){
	if(falg1 == true && falg2 == true ){
		alert("医保与农保不能作为一笔费用支付！");
		return false;
	}
	if(falg1 == true){
		document.all.aae140.value = "20";
	}
	if(falg2 == true){
		document.all.aae140.value = "25";
	}
	if(document.all.ead202.value == "1"){
		if(document.all.aac003.value == null || document.all.aac003.value == ""){
			alert("一次性支付必须输入领款人姓名！");
			return false;
		}
		if(document.all.aae136.value == null || document.all.aae136.value == ""){
			alert("一次性支付必须输入领款人身份证号码！");
			return false;
		}
	}
	if(document.all.ead202.value == "2"){
		if(document.all.aae136.value == null || document.all.aae136.value == ""){
			alert("转帐支付必须要有领款人身份证号码！");
			return false;
		}
		if(document.all.aae009.value == null || document.all.aae009.value == ""){
			alert("转帐支付必须要有开户名！");
			return false;
		}
		if(document.all.aae010.value == null || document.all.aae010.value == ""){
			alert("转帐支付必须要有开户帐号！");
			return false;
		}
	}

	odin.getGridJsonData("ad11list");
	odin.submit(document.financepaybyCCBForm,doSuccess,null);
	
}

	
function doSuccess(rm){
  	//odin.alert("保存成功");
  	//alert(rm.data.key);
  	if(rm.data.key == "20"){
  		alert("转账失败：受理号："+rm.data.value+",请进行转账数据重复进行确认是否转账失败！");
  	}
  	else if(rm.data.key == "11"){	//一次性支付成功
  		if(confirm("是否打印嘉兴医保基金支付单？")){
  			odin.billPrint("YW01010045","","ead184 "+rm.data.value.substring(0, 20),true);
  		}
  	}
  	else if(rm.data.key == "21"){	//转账支付成功
  		if(confirm("是否打印嘉兴医保基金转账支付成功单？")){
  			odin.billPrint("YW01010046","","ead184 "+rm.data.value.substring(0, 20),true);
  		}
  	}
  	else if(rm.data.key == "22"){	//转账需授权
  		//alert(rm.data.value);
  	}
	query();
	Ext.getCmp('mygroupBox1').expand();
	Ext.getCmp('mygroupBox2').hide();
	Ext.getCmp('aae010').reset();
	Ext.getCmp('aae009').reset();
	Ext.getCmp('aac003').reset();
	Ext.getCmp('aae136').reset();
	falg1 = false;
	falg2 = false;
}
	


function doSelect(record){
	document.all.aac001.value =  record.aac001;
	//document.all.aac003.value =  record.aac003;
}

function doReset(){
	document.all.aac001.value =  '';
	document.all.aac003.value =  '';
	
}

function orgSearch(){
        var rs=OrgIntelligentSearch();
        if(rs!=null&&rs.data.aaz001!=null&&rs.data.aaz001!=""){
    	   getOrgInsureInfo(rs);
        }
    }

