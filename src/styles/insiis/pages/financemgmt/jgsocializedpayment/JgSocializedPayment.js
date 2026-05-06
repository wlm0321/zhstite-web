function clear(){
	odin.reset();
}


function start(){
	Ext.getCmp('mygroupBox2').show();
	Ext.getCmp('mygroupBox1').collapse();
}

function getPayParaSuccess(response){
	odin.reSetSelectData('ead040',response.data);
	odin.setSelectValue('ead040',response.data[0].key);
}

function cannel(){
	Ext.getCmp('mygroupBox2').hide();
	Ext.getCmp('mygroupBox1').expand();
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

function getDataDictionarySuccess(response){
	odin.reSetSelectData('aaa121',response.data);
	odin.setSelectValue('aaa121',response.data[0].key);
	
}


function communityBulwarkAccount(){
	getCommunityBulwarkAccount(document.all.aaa121.value,getCommunityBulwarkAccountSuccess,null);
}

function getCommunityBulwarkAccountSuccess(response){
	if (response.data.length == 1) {
		odin.reSetSelectData('ead014',response.data);
		odin.setSelectValue('ead014', response.data[0].key);
	}
	else {
		odin.reSetSelectData('ead014',response.data);
		odin.setSelectValue('ead014', response.data[0].key);
	}
}



function opsenToDetail(ead001,params,record){
	var ead001=record.data.ead001;
	return "<a href='javascript:showDetail("+ead001+")'>应付明细</a>";
	
}

function showDetail(ead001){
	var src=contextPath+"/pages/financemgmt/jgsocializedpayment/SocializedPaymentDetail.jsp?ead001="+ead001;
	var tabs=top.main.tabs;
	var aid="orioplog";
	var atitle="财务应付明细";
	var tab=tabs.getItem(aid);
	if (tab){tabs.remove(tab);}
	top.main.addTab(atitle,aid,src);
}


function query(){
	
	var aae008 = document.all.aae008.value;
	var aaa121 = document.all.aaa121.value;
	var aae117 = document.all.aae117.value;
	if(aaa121==null || aaa121==''){
		aaa121 = MDParam.param1;
	}
//	if(aae008==null || aae008==''){
//		odin.alert('对方开户银行不能为空');
//		return false;
//	}
	var aae002 = document.all.aae002.value;
	if(aae002==null||aae002==''){
		odin.alert('费款所属期不能为空');
		return false;
	}
	getFinanceanteDefray(aae008,aaa121,aae117,aae002,querySuccess,null);
}

function querySuccess(response){
	var ad11Store = Ext.getCmp('ad11list').store;
		if (response.data != null && response.data !='') {
			var ad11Data = Array(response.data.length);
			for (var i = 0; i < response.data.length; i++) {
				ad11Data[i] = new Ext.data.Record({});
				ad11Data[i].data.check = false;
				ad11Data[i].data.aaa121 = response.data[i].aaa121;
				ad11Data[i].data.aae002 = response.data[i].aae002;
				ad11Data[i].data.ead031 = response.data[i].ead031;
				ad11Data[i].data.aae008 = response.data[i].aae008;
				ad11Data[i].data.aae117 = response.data[i].aae117;
			}
			ad11Store.removeAll();
			ad11Store.add(ad11Data);
		}else{
			ad11Store.removeAll();	
			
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
	var aae117 = Ext.getCmp('ad11list').store.getAt(rowIndex).get('aae117');
		if(aae117!='0'){
			odin.alert('该数据不是未支付数据');
			return false;
		}
	if(!a.checked){
		getPayPara(Ext.getCmp('ad11list').store.getAt(rowIndex).get('aaa121'),getPayParaSuccess,null);
	}
	sum();	
	odin.setSelectValue('ead040','108')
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
	odin.confirm('是否确认支付？',function(btn){     
		if(btn=='ok') {
			saveok();
		}else{
			return false;
		}    
	},'提示');
}


function saveok(){
	
	odin.getGridJsonData("ad11list");
	odin.submit(document.jgsocializedPaymentForm,doSuccess,null);
}
function doSuccess(rm){
		odin.alert("保存成功");
		query();
		Ext.getCmp('mygroupBox1').expand();
		Ext.getCmp('mygroupBox2').hide();
	
	}


