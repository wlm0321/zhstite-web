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

function getPayParaSuccess(response){
	
	//alert(MDParam.param2);
	if (MDParam.param2 == 'D10035') {
	
		odin.loadDataForSelectStore('ead040', 'EAD040', null, " aaa102 = '107' ");
		odin.setSelectValue('ead040', '107');
	}
	else if(MDParam.param2 =='D10021' || MDParam.param2== 'D10023'){//工伤生育
			odin.setSelectValue('ead040', '103');
	}
	else if(MDParam.param2 =='D10020'){//养老
		odin.setSelectValue('ead040', '102');
	}
	else if(MDParam.param2 =='D10025'){//养老转出

		odin.setSelectValue('ead040', '103');
	}
	else if(MDParam.param2 =='D10036'){//

		odin.setSelectValue('ead040', '103');
	}
	else if(MDParam.param2 =='D10026'){//医保转出

		odin.loadDataForSelectStore('ead040','EAD040',null," aaa102 in ('101','102','103','106') ");
		odin.setSelectValue('ead040', '106');
	}
	else if(MDParam.param2 =='D10043'){

		odin.reSetSelectData('ead040', response.data);
	
	}
}

function opsenoToRollbackUrl(ead001,params,record){
	var ead001=record.data.ead001;
	if(record.data.aae117=='4'){
		odin.alert('财务已退回');
		return false;
	}
	return "<a href='javascript:doRollback("+ead001+")'>财务退回</a>";
}
function doRollback(ead001){//D10024医保
//	if(MDParam.param2!='D10024' && MDParam.param2!='D10028'){
//		odin.alert('该业务不支持退回功能');
//		return;
//	}
	if(MDParam.param2=='D10020'){
		if( document.all.aaa121.value!='K10053'){
			odin.alert('该业务不支持退回功能!');
			return;
		}
	}
	var aaa121s=document.all.aaa121.value;
	if(!confirm("是否确认退回？")) return;
	//财务退回（医保基金支付）
	rollBack(ead001,MDParam.param2,aaa121s,doRollbackSuccess,null);
		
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
//		    if(MDParam.param2== 'D10021' || MDParam.param2== 'D10023'){
//			    document.all.aae009.value = grid.store.getAt(j).get('aab004');
//		    }
			//if(MDParam.param2 != 'D10021' && MDParam.param2 != 'D10023' && MDParam.param2 != 'D10026')
			//{   //alert("s"+grid.store.getAt(j).get('aae009')+"s");
		    	if(grid.store.getAt(j).get('aae009') == null || grid.store.getAt(j).get('aae009') == ''){
		    		//alert(grid.store.getAt(j).get('aae009'));
		    		document.all.aae009.value = grid.store.getAt(j).get('aac003');
		    	}
		    	
		   
			//}
		}else{
			view.addRowClass(j,'whitebackgroundcolor');
		}
	}
	document.all.times.value = i;
	document.all.sum.value = Math.round(sum*100)/100;
	
}

function communityBulwarkAccount(){
	var aaa121 = document.all.aaa121.value;
	//根据业务类型取得社保帐户(社保帐户ID,社保帐户名称)
	getCommunityBulwarkAccount(aaa121,getCommunityBulwarkAccountSuccess,null);
}



function getCommunityBulwarkAccountSuccess(response){
	if (response.data.length == 1) {
		odin.reSetSelectData('ead014',response.data);
		odin.setSelectValue('ead014', response.data[0].key);
	}else {
		odin.reSetSelectData('ead014',response.data);
	}
	
	if(MDParam.param2=='D10024'){//医保
		odin.setSelectValue('ead014','6');
		//odin.setSelectValue('ead040','101');
	}
//	if(MDParam.param2=='D10028'){
//		odin.setSelectValue('ead014','181');
//		odin.setSelectValue('ead040','101');
//	}
	if(MDParam.param2=='D10020'){//养老
		odin.setSelectValue('ead014',response.data[0].key);
	}
//	if(MDParam.param2=='D10021'){//工伤
//		odin.setSelectValue('ead014','3');
//	}
}


 function checkChange(value, params, record,rowIndex,colIndex,ds){
 	document.all.eaz052.value="";
 			var rtn = '';rtn += '<div class="x-grid-editor">';
	   	   rtn += '<div class="x-form-check-wrap">';
	   	   if(value==true)
	   	   {
	   	   		rtn += "<input type='checkbox' alowCheck='true' style='x-form-checkbox" +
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
	document.all.aae036s.value=grid.store.getAt(rowIndex).get('aae036');
	document.all.ead001s.value=grid.store.getAt(rowIndex).get('ead001');
    document.all.aac001s.value=grid.store.getAt(rowIndex).get('aac001');
    document.all.aac003.value=grid.store.getAt(rowIndex).get('aac003');
	//if(MDParam.param2== 'D10020'){
		var aaa121 = grid.store.getAt(rowIndex).get('aaa121');
	    odin.setSelectValue("aaa121",aaa121);
	//}
	
	communityBulwarkAccount();
	var ead040 = document.all.ead040.value;
	if(aae117!='0'){
		odin.alert('该数据不是未支付数据');
		return false;
	}
//	alert(MDParam.param2);
//	alert(ead040);
//	alert(grid.store.getAt(rowIndex).get('aae009'));
	if(grid.store.getAt(rowIndex).get('check')){
		if(MDParam.param2=='D10024'&& (ead040=='102'||ead040=='104'||ead040=='105'||ead040=='106')){//医疗财务支出
		//if(ead040=='102'||ead040=='104'||ead040=='105'||ead040=='106'){
			//获取人员银行帐号
			getPerBankAccountDTO(r,'220',getPerBankAccountDTOSuccess,null);
		}else if(MDParam.param2=='D10025'){
			odin.setSelectValue('ead040','103');
			//getAccountDTO(r,getPerBankAccountDTOSuccess,null);
		//	alert(grid.store.getAt(rowIndex).get('aae008'));
			odin.setSelectValue("aae008",grid.store.getAt(rowIndex).get('aae008'));
		//	document.all.aae008.value = grid.store.getAt(rowIndex).get('aae008');
			document.all.aae009.value = grid.store.getAt(rowIndex).get('aae009');
			document.all.aae010.value = grid.store.getAt(rowIndex).get('aae010');
		}
		//if(ead040=='102'||ead040=='101'){
		//	document.all.aae009.value = grid.store.getAt(rowIndex).get('aac003');
	//	}else{
	 		odin.setSelectValue("aae008",grid.store.getAt(rowIndex).get('aae008'));
		//	document.all.aae008.value = grid.store.getAt(rowIndex).get('aae008');
			document.all.aae009.value = grid.store.getAt(rowIndex).get('aae009');
			document.all.aae010.value = grid.store.getAt(rowIndex).get('aae010');
	
	//	}
			if(MDParam.param2=='D10025'){
			 var aae013=document.all.aae009.value;
		    document.all.aae013.value = aae013.substring(0,3);
		}
	}
	sum();
	//alert(document.all.aae009.value);
	if(MDParam.param2=='D10024' && document.all.sum.value<500){//支付方式：医保小于500现金支付 大于等于500现金支票支付
			odin.setSelectValue('ead040','101');
		}else if(MDParam.param2=='D10024' && document.all.sum.value>500){
			odin.setSelectValue('ead040','102');
		}
	if(MDParam.param2=='D10021'){//工伤
		odin.setSelectValue('ead040','103');
		//getCBankAccountDTO(r,'230','30',getPerBankAccountDTOSuccess,null);
	}else if(MDParam.param2=='D10023'){//生育
		odin.setSelectValue('ead040','103');
		//getCBankAccountDTO(r,'240','40',getPerBankAccountDTOSuccess,null);
	}else if(MDParam.param2=='D10025'){
		odin.setSelectValue('ead040','103');
	}else if(aaa121=='K10053'){
		odin.setSelectValue('ead040',['103','106']);
	}	
}

function getPerBankAccountDTOSuccess(response){
	if(response.data.aae009!= null && response.data.aae009 !=''){
		odin.setSelectValue("aae008", response.data.aae008);
//		document.all.aae008.value = response.data.aae008;
		document.all.aae009.value = response.data.aae009;
		document.all.aae010.value = response.data.aae010;
	}
}

function opsenToDetail(ead001,params,record){
	var ead001=record.data.ead001;
	return "<a href='javascript:showDetail("+ead001+")'>应付明细</a>";
	
}

function showDetail(ead001){
	var src=contextPath+"/pages/financemgmt/disposablepayment/DisposablePaymentDetail.jsp?ead001="+ead001;
	var tabs=top.main.tabs;
	var aid="orioplog";
	var atitle="财务应付明细";
	var tab=tabs.getItem(aid);
	if (tab){tabs.remove(tab);}
	top.main.addTab(atitle,aid,src);
}


function query(){
	var aac001 = document.all.aac001s.value;//人员ID
	var aaa121 = document.all.aaa121.value;//业务类型
	var aae117 = document.all.aae117.value;//支付标记
	var begin_date = document.all.begin_date.value;
	var end_date = document.all.end_date.value;
	var sql="select ad11.* from ad11 ad11 where 1=1 ";
	var sql2="select ead001 from df82 where 1=1 ";
	if(aaa121!=null && aaa121!=''){
		sql=sql+ " and ad11.aaa121= '" +aaa121+"'";
	}else sql=sql+ " and aaa121= 'DF0001'";
	if(aac001!=null && aac001!='')
		sql=sql + " and ad11.aac001= "+aac001;
	if(aae117!=null && aae117!='')
		sql=sql + " and ad11.aae117= '"+ aae117+"'";	
	if(begin_date!=null && begin_date!='')
		sql=sql + " and to_char(ad11.aae036,'yyyymmdd')>= '"+ begin_date.replace(/-/g, '')+"'";
	if(end_date!=null && end_date!='')
		sql=sql + " and to_char(ad11.aae036,'yyyymmdd') <= '"+ end_date.replace(/-/g, '')+"'";
		//sql=sql+ " and ead001 in ("+sql2+")";
	var params = {};
    	params.querySQL = sql;
    	params.sqlType = "SQL";
  //  	odin.alert(sql);
    	odin.loadPageGridWithQueryParams('ad11list', params);
	//根据查询条件查询财务应付主表
	//getFinanceanteDefray(aac001,aaz001,aaa121,aae117,begin_date,end_date,querySuccess,null);
}

function querySuccess(response){
		var ad11Store = Ext.getCmp('ad11list').store;
		if (response.data != null && response.data !='') {
			var ad11Data =new Array(response.data.length);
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
				ad11Data[i].data.aab004 = response.data[i].aab004;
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
				ad11Data[i].data.aae036 = response.data[i].aae036;
			}
			ad11Store.removeAll();
			ad11Store.add(ad11Data);
		}else{
			ad11Store.removeAll();	
			
		}
}

function changed(){
	var ead040 = document.all.ead040.value;
	if(document.all.aaa121.value=='L10025' && (document.all.ead040=='101' ||document.all.ead040=='102'||document.all.ead040=='105')){
		odin.setSelectValue('ead014','323');
	}
//	Ext.getCmp('aae010').reset();
//	Ext.getCmp('aae009').reset();
//	Ext.getCmp('aae008').reset();
//	Ext.getCmp('eaz052').reset();
	if(ead040=='101'){
		Ext.getCmp('eaz052').setDisabled(true);
		Ext.getCmp('aae009').setDisabled(true);
		Ext.getCmp('aae010').setDisabled(true);
	}
	if(ead040=='102'){
		Ext.getCmp('eaz052').setDisabled(false);
		Ext.getCmp('aae009').setDisabled(false);
		Ext.getCmp('aae010').setDisabled(false);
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
		Ext.getCmp('eaz052').setDisabled(true);
		Ext.getCmp('aae009').setDisabled(true);
		Ext.getCmp('aae010').setDisabled(true);
	}
	if(MDParam.param2=='D10024'){
		
//		if(ead040=='101'){
			odin.setSelectValue('ead014','6');
//		}else{
//			odin.setSelectValue('ead014','82');
//		}
		if(ead040=='102'||ead040=='104'){
			document.all.checked.checked = false;
		}else{
			document.all.checked.checked = false;
		}
	}
//	var aac001=document.all.aac001.value;
//	if(aac001!=null){
//	getPerBankAccountDTO(aac001,'220',getPerBankAccountDTOSuccess,null);
//	}
//	if(MDParam.param2=='D10028'){
//		if(ead040=='101'){
//			odin.setSelectValue('ead014','181');
//		}else{
//			odin.setSelectValue('ead014','121');
//		}
//		if(ead040=='102'||ead040=='104'){
//			document.all.checked.checked = true;
//		}else{
//			document.all.checked.checked = false;
//		}
//	}
}

function getPayNumberSucc(response){
	document.all.ead050.value = response.data;
	save();
}
function savenew(){
	getPayNumber(MDParam.param2,getPayNumberSucc,null);
	
}
function save(){
	document.all.biaoji.value = "0";
	
	
	var ead050 = document.all.ead050.value;
	if(ead050=='' || ead050==null){
		odin.alert('支付编号不能为空');
		return false;
	}
	var aae013 = document.all.aae013.value;
	if(MDParam.param2== 'D10025'){
		if(aae013==''||aae013==null){
			odin.alert('备注不能为空');
			return false;
		}
	}
	var ead014 = document.all.ead014.value;
	if(ead014==''|| ead014==null){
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
	if(ead040 == '102'&& MDParam.param2=='D10024' ){
		if(eaz052=='' || eaz052 == null ){
			odin.alert('支票号码不能为空');
			return false;
		}
		if(aae009=='' || aae009 == null ){
			odin.alert('收款人不能为空');
			return false;
		}
	}else if(ead040=='104' && MDParam.param2=='D10024'){
		
		if( eaz052 ==''||eaz052 == null ){
			odin.alert('支票号码不能为空');
			return false;
		}
//		if(aae008 =='' || aae008 == null ){
//			odin.alert('对方开户银行不能为空');
//			return false;
//		}
//		if(aae009 =='' || aae009 == null ){
//			odin.alert('对方开户名不能为空');
//			return false;
//		}
//		if(aae010 =='' || aae010 == null ){
//			odin.alert('对方帐号不能为空');
//			return false;
//		}
	}else if( (ead040=='105')  && MDParam.param2=='D10024'){// || ead040=='106'
//		if( aae008 =='' || aae008 == null){
//			odin.alert('对方开户银行不能为空');
//			return false;
//		}
//		if(aae009 =='' || aae009 == null ){
//			odin.alert('对方开户名不能为空');
//			return false;
//		}
//		if(aae010 =='' || aae010 == null){
//			odin.alert('对方帐号不能为空');
//			return false;
//		}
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

	if (document.all.checked.checked) {
		document.all.flag.value=true;
	}else{
		document.all.flag.value=false;
	}

	if (document.all.checkeds.checked) {
		document.all.aae117s.value=true;
	}else{
		document.all.aae117s.value=false;
	}
		///////////////////////////////////////
		var gridItemStore=Ext.getCmp("ad11list").store;
		var saveData=new Array();
		var j=0;
		var rizhi="";
		for(var i=0;i<gridItemStore.data.length;i++){
			if(gridItemStore.data.itemAt(i).get('check')==true){	
				saveData[j]={};
				for(k in gridItemStore.data.itemAt(i).data){
					saveData[j][k]=gridItemStore.data.itemAt(i).data[k];
				}
				j++;
			}
			}

		var store = Ext.util.JSON.encode(saveData);//把数组打包成json
   		document.all.ad11listData.value=store;
    	if(document.all.ad11listData.value==""||document.all.ad11listData.value==null){
    		alert("请选择要保存的项目");
    	}
		//////////////////////////////////////
//	odin.getGridJsonData("ad11list");

	var ead040 = document.all.ead040.value;
	odin.submit(FinancePayVSForm,doSuccessI104,null);
	//alert(ead040)
/*	if(ead040=='104'){//转账支票
		if(MDParam.param2=='D10024'||MDParam.param2=='D10028'||MDParam.param2=='D10026'||MDParam.param2=='D10027'||MDParam.param2=='D10029'){
			odin.submit(FinancePayVSForm,doSuccessY104,null);
		}else if(ead040=='104'&&(MDParam.param2=='D10020'||MDParam.param2=='D10021'||MDParam.param2=='D10023'||MDParam.param2=='D10025'||MDParam.param2=='D10030')){
			odin.submit(FinancePayVSForm,doSuccessI104,null);
		}
	}
	else if(ead040=='102'){//现金支票
	//alert(1)
		odin.submit(FinancePayVSForm,doSuccess102,null);
	}
	else if(ead040=='103'){
		odin.submit(FinancePayVSForm,doSuccess103,null);
	}else{
		odin.submit(FinancePayVSForm,doSuccess,doFail);
	}*/
	document.all.ead050.value = "";
}
function doFail(response){
   		odin.showErrorMessage(response);
    }
function doSuccessI104(rm){
		if(confirm("是否打印转账支票？")){
  			odin.billPrint("JX01010028","","sno "+rm.data,false);
  		}
  		if(confirm("是否打印进账单？")){
  			odin.billPrint("YW01010005","","sno "+rm.data,false);
  		}
  		odin.alert("保存成功");
  		odin.setSelectValue('aaa121',null);
		query();
		Ext.getCmp('mygroupBox1').expand();
		Ext.getCmp('mygroupBox2').hide();
		Ext.getCmp('aae010').reset();
		Ext.getCmp('aae009').reset();
		odin.setSelectValue('aae008',null);
		odin.setSelectValue('eaz052',null);
		Ext.getCmp('eaz052').reset();
		odin.setSelectValue('ead040',null);
		document.all.checked.checked = false;
	}
	
function doSuccess(rm){
		
  		odin.alert("保存成功");
  		odin.setSelectValue('aaa121',null);
		query();
		Ext.getCmp('mygroupBox1').expand();
		Ext.getCmp('mygroupBox2').hide();
		Ext.getCmp('aae010').reset();
		Ext.getCmp('aae009').reset();
		odin.setSelectValue('aae008',null);
		odin.setSelectValue('eaz052',null);
		Ext.getCmp('eaz052').reset();
		odin.setSelectValue('ead040',null);
		document.all.checked.checked = false;
	}
	
function doSuccessY104(rm){
		if(confirm("是否打印转账支票？")){
  			odin.billPrint("YW01010003","","sno "+rm.data,false);
  		}
  		if(confirm("是否打印进账单？")){
  			odin.billPrint("YW01010007","","sno "+rm.data,false);
  		}
  		odin.alert("保存成功");
  		odin.setSelectValue('aaa121',null);
		query();
		Ext.getCmp('mygroupBox1').expand();
		Ext.getCmp('mygroupBox2').hide();
		Ext.getCmp('aae010').reset();
		Ext.getCmp('aae009').reset();
		odin.setSelectValue('aae008',null);
		Ext.getCmp('eaz052').reset();
		odin.setSelectValue('ead040',null);
		odin.setSelectValue('eaz052',null);
		document.all.checked.checked = false;
		
	}
function doSuccess103(rm){
//		if(confirm("是否打印电汇凭证？")){
//  			odin.billPrint("YW01010004","","sno "+rm.data,false,1);
//  		}
  		odin.alert("保存成功");
  		odin.setSelectValue('aaa121',null);
		query();
		Ext.getCmp('mygroupBox1').expand();
		Ext.getCmp('mygroupBox2').hide();
		Ext.getCmp('aae010').reset();
		Ext.getCmp('aae009').reset();
		odin.setSelectValue('aae008',null);
		Ext.getCmp('eaz052').reset();
		odin.setSelectValue('ead040',null);
		odin.setSelectValue('eaz052',null);
		document.all.checked.checked = false;
	}
function doSuccess102(rm){
		if(MDParam.param2=='D10020'||MDParam.param2=='D10021'||MDParam.param2=='D10023'||MDParam.param2=='D10025'||MDParam.param2=='D10030'){
			if(confirm("是否打印现金支票？")){
  			odin.billPrint("YW01010009","","sno "+rm.data,false,1);
  			}
		}else{
			if(confirm("是否打印现金支票？")){
  				odin.billPrint("YW01010019","","sno "+rm.data,false,1);
  			}
		}
  		odin.alert("保存成功");
  		odin.setSelectValue('aaa121',null);
		query();
		Ext.getCmp('mygroupBox1').expand();
		Ext.getCmp('mygroupBox2').hide();
		Ext.getCmp('aae010').reset();
		Ext.getCmp('aae009').reset();
		odin.setSelectValue('aae008',null);
		Ext.getCmp('eaz052').reset();
		odin.setSelectValue('ead040',null);
		odin.setSelectValue('eaz052',null);
		document.all.checked.checked = false;
	}

function doSelect(record){
	document.all.aac001s.value =  record.aac001;
	document.all.aac003.value =  record.aac003;
}

function doReset(){
	document.all.aac001s.value =  '';
	document.all.aac003.value =  '';
	
}

function orgSearch(){
        var rs=OrgIntelligentSearch();
        if(rs!=null&&rs.data.aaz001!=null&&rs.data.aaz001!=""){
    	   getOrgInsureInfo(rs);
        }
    }

function starts(){
	var ead014 = document.all.ead014.value;
	document.all.biaoji.value = "1";
	if(ead014==''|| ead014==null){
		odin.alert('社保帐户不能为空');
		return false;
	}
	


	odin.confirm('是否确认传输征收？',function(btn){     
		if(btn=='ok') {
			saveok();
		}else{
			return false;
		}    
	},'提示');
}



