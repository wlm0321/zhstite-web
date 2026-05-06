function clear(){
	odin.reset();
}
function start(){
	document.all.biaoji.value='0';
	Ext.getCmp('mygroupBox2').show();
	Ext.getCmp('mygroupBox1').collapse();
}

function cannel(){
	Ext.getCmp('mygroupBox2').hide();
	Ext.getCmp('mygroupBox1').expand();
}

function print1(){
	var aac003 = document.all.aac003.value;
var	sum2=document.all.sum.value;
	odin.billPrint("JX01039091","","aac003 "+aac003+" sum "+sum2,false);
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

function getDataDictionarySuccess(response){
	odin.reSetSelectData('aae140',response.data);
}

function onselect(value, params, record,rowIndex,colIndex,ds){
 			var rtn = '';rtn += '<div class="x-grid-editor">';
	   	   rtn += '<div class="x-form-check-wrap">';
	   	   if(value==true)
	   	   {rtn += "<input type='checkbox' alowCheck='true' style='x-form-checkbox" +
	   	   		" x-form-field' onclick='odin.accChecked(this,"+rowIndex+","+colIndex+",\"check\");doRowDbClick(this,"+record.data.aac001+","+rowIndex+")'  "+
	   	   		" checked />";}
	   	   else{rtn += "<input type='checkbox' alowCheck='true' style='x-form-checkbox" +
	   	   		" x-form-field' onclick='odin.accChecked(this,"+rowIndex+","+colIndex+",\"check\");doRowDbClick(this,"+record.data.aac001+","+rowIndex+")'  " +
	   	   		"/>";rtn += '</div></div>';}
	   	   		odin.checkboxds = ds;
	   	   		return rtn;
}

function doRowDbClick(a,r,rowIndex){
	var grid = odin.ext.getCmp('ad10list');
	var aaa121 = grid.store.getAt(rowIndex).get('aaa121');
	if(aaa121=='A21002' || aaa121=='A21006' || aaa121=='A21009'){
		getCommunityBulwarkAccount(aaa121,getCommunityBulwarkAccountSuccess,null);
	}else if(aaa121=='N20007'){
		getCommunityBulwarkAccount(aaa121,getCommunityBulwarkAccountSuccess,null);
	}else{
		odin.setSelectValue('ead014', '');
		getCommunityBulwarkAccount('D10050',getCommunityBulwarkAccountSuccess,null);
	}
	sum();
}


function query(){
	var aac001 = document.all.aac001.value;
	if(aac001==null || aac001 ==''){
		aac001 = 0;
	}
	var aaz001 = document.all.aaz001.value;
	if(aaz001==null || aaz001 ==''){
		aaz001 = 0;
	}
	var aae140 = document.all.aae140.value;
	if(aae140==null || aae140 ==''){
		aae140 = MDParam.param1;
	}
	var aae002 = document.all.aae002.value;
	if(aae002==null || aae002 ==''){
		aae002 = 0;
	}
	var ead136 = '0';
	getAutonomousAccountData(aaz001,aac001,aae140,aae002,ead136,querySuccess,null);
}

function querySuccess(response){
	var ad10Store = Ext.getCmp('ad10list').store;
		if (response.data != null && response.data !='') {
			var ad10Data = Array(response.data.length);
			for (var i = 0; i < response.data.length; i++) {
				ad10Data[i] = new Ext.data.Record({});
				ad10Data[i].data.check = false;
				ad10Data[i].data.ead001 = response.data[i].ead001;
				ad10Data[i].data.aaa121 = response.data[i].aaa121;
				ad10Data[i].data.aae002 = response.data[i].aae002;
				ad10Data[i].data.aaz001 = response.data[i].aaz001;
				ad10Data[i].data.aac001 = response.data[i].aac001;
				ad10Data[i].data.aab004 = response.data[i].aab004;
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
				ad10Data[i].data.ead136 = response.data[i].ead136;
				ad10Data[i].data.aae017 = response.data[i].aae017;
				ad10Data[i].data.aae011 = response.data[i].aae011;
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
	var aac003='';
	var aab004='';
	var ead001='';
	var grid = odin.ext.getCmp('ad10list');
	var view  = grid.getView();
	for(var j=0;j<grid.store.getCount();j++){
		var c = grid.store.getAt(j).get('check');
		if(c){
			i++;
			sum += (grid.store.getAt(j).get('ead168')+grid.store.getAt(j).get('ead169'));
			aac003=grid.store.getAt(j).get('aac003');
			aab004=grid.store.getAt(j).get('aab004');
			view.addRowClass(j,'redbackgroundcolor');
		}else{
			view.addRowClass(j,'whitebackgroundcolor');
		}
	}
	document.all.aac003.value=aac003;
	document.all.aab004s.value=aab004;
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
	odin.confirm('是否确认到账？',function(btn){     
		if(btn=='ok') {
			saveok();
		}else{
			return false;
		}    
	},'提示');
}
function saveok(){
	document.all.aaa121.value =  MDParam.param2;
		var grid = odin.ext.getCmp('ad10list');
	var view  = grid.getView();
	for(var j=0;j<grid.store.getCount();j++){
		var c = grid.store.getAt(j).get('check');
		if(c){
			odin.getGridJsonData("ad10list");
		}
	}
	
	odin.submit(document.fundEntryBySelfForm,doSuccess,null);
	document.all.biaoji.value='0';
	getCommunityBulwarkAccount(document.all.aaa121.value,getCommunityBulwarkAccountSuccess,null)
}
function doSuccess(rm){
		odin.alert("保存成功");
		//odin.formClear(document.employeeForm);
		//odin.reset();
	query();
	}
function orgSearch(){
        var rs=OrgIntelligentSearch();
        if(rs!=null&&rs.data.aaz001!=null&&rs.data.aaz001!=""){
    	   getOrgInsureInfo(rs);
        }
    }
    
function showDetails(grid,rowIndex,e){
	var record = grid.store.data.itemAt(rowIndex);
	var ead001 = record.data.ead001;
	var rs=window.showModalDialog(contextPath+"/pages/financemgmt/fundentrybyself/PayDetails.jsp?ead001="+ead001,null,"help:no;status:no;dialogWidth:45;dialogHeight:29");		
}
      //////////////对时间格式的控制///////////////////
    function doChangeDate(obj){
		var date=obj.value;
		date=date.replace(/\s|\-/g, "");//去掉所有空格及"-"
		date = Date.parseDate(date,'Ymd');
		obj.value = date.format('Y-m-d');
    }
    function starts(){
    	document.all.biaoji.value='1';
    	Ext.getCmp('mygroupBox2').show();
	Ext.getCmp('mygroupBox1').collapse();
    	saveok();
    }
    function querys(){
    	//document.all.biaoji.value='1';
    	var aac001 = document.all.aac001.value;
		if(aac001==null || aac001 ==''){
			aac001 = 0;
		}
		var aaz001 = document.all.aaz001.value;
		if(aaz001==null || aaz001 ==''){
			aaz001 = 0;
		}
		var aae140 = document.all.aae140.value;
		if(aae140==null || aae140 ==''){
			aae140 = MDParam.param1;
		}
		var aae002 = document.all.aae002.value;
		if(aae002==null || aae002 ==''){
			aae002 = 0;
		}
		var ead136 = '0';
		getAutonomousAccountDatas(aaz001,aac001,aae140,aae002,ead136,querySuccess,null);	
    }


