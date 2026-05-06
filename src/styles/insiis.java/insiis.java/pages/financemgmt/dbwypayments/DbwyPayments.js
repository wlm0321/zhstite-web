function clear(){
	odin.reset();
}
function start(){
	//alert(document.all.parm.value);
	Ext.getCmp('mygroupBox2').show();
	Ext.getCmp('mygroupBox1').collapse();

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
	    	//if(grid.store.getAt(j).get('aae009') == null || grid.store.getAt(j).get('aae009') == '')
	    	//{
	    	// 	document.all.aae009.value = grid.store.getAt(j).get('aac003');
	    	//}
		   	//}else{
			//view.addRowClass(j,'whitebackgroundcolor');
		}
	}
	document.all.times.value = i;
	
	document.all.sum.value = Math.round(sum*100)/100;
	
}


function query(){

	var aae117 = document.all.aae117.value;
	var begin_date = document.all.begin_date.value;
	var end_date = document.all.end_date.value;
	var parm = MDParam.param2;
	var aab301 = document.all.aab301.value;
	var aaa121 = document.all.aaa121.value;
	var aac001s = document.all.aac001s.value;
	getFinanceanteDefray(aae117,begin_date,end_date,parm,aab301,aaa121,aac001s,querySuccess,null);
	
}

function querySuccess(response){
		var ad11Store = Ext.getCmp('ad11list').store;
		if (response.data != null && response.data !='')
		 {
			var ad11Data =new Array(response.data.length);
			for (var i = 0; i < response.data.length; i++) 
			{
				ad11Data[i] = new Ext.data.Record({});
				ad11Data[i].data.check = true;
				ad11Data[i].data.aac001 = response.data[i].aac001;
				ad11Data[i].data.ead001 = response.data[i].ead001;
				ad11Data[i].data.aac003 = response.data[i].aac003;
				ad11Data[i].data.ead031 = response.data[i].ead031;
				ad11Data[i].data.aae008 = response.data[i].aae008;
				ad11Data[i].data.aae009 = response.data[i].aae009;
				ad11Data[i].data.aae010 = response.data[i].aae010;
				ad11Data[i].data.aab004 = response.data[i].aae009;
				ad11Data[i].data.aae145 = response.data[i].aae145;
				ad11Data[i].data.aaa121 = response.data[i].aaa121;
			}
			ad11Store.removeAll();
			ad11Store.add(ad11Data);
			sum();
		}
		else{
			ad11Store.removeAll();	
			
		}
}

function save(){
	
	document.all.parm.value = MDParam.param2;
	

	var ead014 = document.all.ead014.value;
	if(ead014==''|| ead014==null){
		odin.alert('社保帐户不能为空');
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
	
	var adf7Store = Ext.getCmp('ad11list').store;
	var ezd001s = "0";;
	
	for(var i = 0; i < adf7Store.getCount(); i++){
		if(adf7Store.getAt(i).get('check') == true){
			ezd001s = ezd001s + "," + adf7Store.getAt(i).get('ead001');
			
		}
	}
	document.all.ezd001s.value = ezd001s;
	
	odin.getGridJsonData("ad11list");
	odin.submit(document.DbwyPaymentsForm,saveSuccess,doFail);

}

function saveSuccess(rm){
  		odin.alert("保存成功");
  		odin.reset();
	}
function doFail(response){
   		odin.showErrorMessage(response);
    }
function doSelect(record){
	document.all.aac001s.value =  record.aac001;
	document.all.aac003.value =  record.aac003;
}

function doReset(){
	document.all.aac001s.value =  '';
	document.all.aac003.value =  '';
	
}

function open(){
	var a = document.all.aaa121.value;
	var rs=window.showModalDialog(contextPath+"/pages/common/v_aa10.jsp?aaa100=EAD123&hidden="+a,null,"help:no;status:no;dialogWidth:50;dialogHeight:35");
	if(rs!=null){
		document.all.dis_aaa121.value = rs.value;
		document.all.aaa121.value = rs.key;
	}else{
		document.all.dis_aaa121.value = '';
		document.all.aaa121.value = '';
	}
	
}


function checkBoxClick(rowIndex,colIndex,dataIndex,grid){
	var i = 0;
	var sum = 0.00;
	var grid = odin.ext.getCmp('ad11list');
	var view  = grid.getView();
	for(var j=0;j<grid.store.getCount();j++){
		var c = grid.store.getAt(j).get('check');
		if(c){
			i++;
			sum += grid.store.getAt(j).get('ead031');
			//view.addRowClass(j,'redbackgroundcolor');
		}else{
			//view.addRowClass(j,'whitebackgroundcolor');
		}
	}
	document.all.times.value = i;
	document.all.sum.value = Math.round(sum*100)/100;
	
}





