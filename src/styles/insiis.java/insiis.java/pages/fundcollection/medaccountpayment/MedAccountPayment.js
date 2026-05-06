function clear(){
	odin.reset();
}
function start(){
	Ext.getCmp('mygroupBox2').show();
	Ext.getCmp('mygroupBox1').collapse();
}

function orgSearch(){
	var rs=OrgIntelligentSearch();
    if(rs == null || rs.data.aaz001 == null || rs.data.aaz001 == ""){
    	alert("无此单位");
    }
}



function cannel(){
	Ext.getCmp('mygroupBox2').hide();
	Ext.getCmp('mygroupBox1').expand();
}


 function checkChange(value, params, record,rowIndex,colIndex,ds){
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
	sum();	
}

function query(){
	var aac001 = document.all.aac001.value;
	var aab033 = document.all.aab033.value;
	if(aab033==null || aab033 ==''){
		aab033 = "";
	}
	if(aac001==null || aac001 ==''){
		aac001 = 0;
	}
	var aaz001 = document.all.aaz001.value;
	if(aaz001==null || aaz001 ==''){
		aaz001 = 0;
	}
	var aae140 = document.all.aae140.value;
	if(aae140==null || aae140 ==''){
		aae140 = "";
	}
	var begin_time = document.all.begin_time.value;
	if(begin_time==null || begin_time ==''){
		begin_time = 0;
	}
	var end_time = document.all.end_time.value;
	if(end_time==null || end_time ==''){
		end_time = 0;
	}
	var ead136 = document.all.ead136.value;
	if(aac001 == 0 && aaz001 == 0 && aae140 == "" && begin_time == 0 && end_time == 0 && aab033 == ""){
		alert("请输入查询条件！")
	}else{
		getTaxAccountData(aaz001,aac001,aae140,begin_time,end_time,ead136,aab033,querySuccess,null);	
	}

}

function querySuccess(response){
	var ad10Store = Ext.getCmp('ad10list').store;
		if (response.data != null && response.data !='') {
			var ad10Data = Array(response.data.length);
			for (var i = 0; i < response.data.length; i++) {
				ad10Data[i] = new Ext.data.Record({});
				ad10Data[i].data.check = true;
				ad10Data[i].data.ead001 = response.data[i].ead001;
				ad10Data[i].data.aaa121 = response.data[i].aaa121;
				ad10Data[i].data.aae002 = response.data[i].aae002;
				ad10Data[i].data.aaz001 = response.data[i].aaz001;
				ad10Data[i].data.aac001 = response.data[i].aac001;
				ad10Data[i].data.aae044 = response.data[i].aae044;
				ad10Data[i].data.aac003 = response.data[i].aac003;
				ad10Data[i].data.aae140 = response.data[i].aae140;
				ad10Data[i].data.aab033 = response.data[i].aab033;
				ad10Data[i].data.aae020 = response.data[i].aae020;
				ad10Data[i].data.aae022 = response.data[i].aae022;
				ad10Data[i].data.aae024 = response.data[i].aae024;
				ad10Data[i].data.aae026 = response.data[i].aae026;
				ad10Data[i].data.aae028 = response.data[i].aae028;
				ad10Data[i].data.ead168 = response.data[i].ead168;
				ad10Data[i].data.ead169 = response.data[i].ead169;
				ad10Data[i].data.total  = response.data[i].aae020 + response.data[i].aae022;
				ad10Data[i].data.ead136 = response.data[i].ead136;
				ad10Data[i].data.aae017 = response.data[i].aae017;
				ad10Data[i].data.aae011 = response.data[i].aae011;
				ad10Data[i].data.eae051 = response.data[i].eae051;
				ad10Data[i].data.eae054 = response.data[i].eae054;
				ad10Data[i].data.eae055 = response.data[i].eae055;
				ad10Data[i].data.aae036 = odin.Ajax.formatDate(response.data[i].aae036);
			}
			ad10Store.removeAll();
			ad10Store.add(ad10Data);
		}else{
			ad10Store.removeAll();
		}
		sum();
}

function sum(){
	var i = 0;
	var sum = 0.00;
	var grid = odin.ext.getCmp('ad10list');
	var view  = grid.getView();
	for(var j=0;j<grid.store.getCount();j++){
		var c = grid.store.getAt(j).get('check');
		if(c){
			i++;
			sum += (grid.store.getAt(j).get('aae020')+grid.store.getAt(j).get('aae022'));
			view.addRowClass(j,'redbackgroundcolor');
		}else{
			view.addRowClass(j,'whitebackgroundcolor');
		}
	}
	document.all.times.value = i;
	document.all.sum.value = Math.round(sum*100)/100;
}

function renderDigest(value, params, record, rowIndex, colIndex, ds){
	if(value==null || value ==''){
		value = '';
	}
    return "<font color='#009933'><a style='text-decoration:none' href='javascript:void(0);' title='"+value+"'>"+value+"</a></font>";
}

function doSelect(record){
	document.all.aac001.value =  record.aac001;
	document.all.aac003.value =  record.aac003;
}

function doReset(){
	document.all.aac001.value =  '';
	document.all.aac003.value =  '';
	
}

function doAddAll(){
	var grid = Ext.getCmp('ad10list');
	for(var j=0;j<grid.store.getCount();j++){
		grid.store.getAt(j).set('check',true);
	}
	sum();
}

function doRemoveAll(){
	var grid = Ext.getCmp('ad10list');
	for (var j = 0; j < grid.store.getCount(); j++) {
		grid.store.getAt(j).set('check', false);
	}
	sum();
}

function save(){
	var eae051 = document.all.eae051.value;
	chechEae051(eae051,checkSucc,null);
}

function checkSucc(response){
	if(response.data == false){
		odin.confirm('是否确认到账？',function(btn){     
			if(btn=='ok') {
				saveok();
			}
			else{
				return false;
			}    
		},'提示');
	}
	else{
		odin.confirm('该票据号已使用过,是否确认到账？',function(btn){     
			if(btn=='ok') {
				saveok();
			}
			else{
				return false;
			}    
		},'提示');
	}
}
/*
function save(){
	odin.confirm('是否确认到账？',function(btn){     
		if(btn=='ok') {
			saveok();
		}else{
			return false;
		}    
	},'提示');
}*/
function saveok(){
	odin.getGridJsonData("ad10list");
	odin.submit(document.medaccountpaymentForm,doSuccess,null);
}
function doSuccess(rm){
	alert("保存成功");
	odin.reset();
}
	
function compute(){}

function showDetails(grid,rowIndex,e){
	var record = grid.store.data.itemAt(rowIndex);
	var ead001 = record.data.ead001;
	var rs=window.showModalDialog(contextPath+"/pages/fundcollection/medaccountpayment/PayDetails.jsp?ead001="+ead001,null,"help:no;status:no;dialogWidth:45;dialogHeight:29");
		
}


