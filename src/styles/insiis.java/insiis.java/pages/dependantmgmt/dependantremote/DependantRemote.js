canSave= false;

function doQuery(){
		 var aaz001=document.all.aaz001.value;
		 var aae001=document.all.aae001.value;
		if(document.all.aaz001.value == null || document.all.aaz001.value == ''){
    		odin.alert("请先选择单位！");
    		return;
    	}
    	if(document.all.aae001.value == null || document.all.aae001.value == ''){
    		odin.alert("请先填写年度！");
    		return;
    	}		
		findOldageInfo(aaz001,aae001,getInfoSuccess,failfun);		
	}

	function getInfoSuccess(response){
		canSave= true;												
		var addStore = Ext.getCmp('list').store;		
		if (response.data != null && response.data !='') {
			var addData = Array(response.data.length);
			for (var i = 0; i < response.data.length; i++) {
				addData[i] = new Ext.data.Record({});
				addData[i].data.aac001 = response.data[i].aac001;
				addData[i].data.aaz001 = response.data[i].aaz001;
				addData[i].data.eac001 = response.data[i].eac001;
				addData[i].data.aac003 = response.data[i].aac003;
				addData[i].data.aae135 = response.data[i].aae135;				
				addData[i].data.aac004 = response.data[i].aac004;				
				addData[i].data.eae007 = response.data[i].eae007;
				addData[i].data.aae006 = response.data[i].aae006;
				addData[i].data.aae007 = response.data[i].aae007;
				addData[i].data.aaz159 = response.data[i].aaz159;
				addData[i].data.eae003 = response.data[i].eae003;
				addData[i].data.txgz = response.data[i].txgz;	
				addData[i].data.row1 = response.data[i].row1;				
			}
				addStore.removeAll();
			addStore.add(addData);
		}else{
			addStore.removeAll();
				}		
	}	
	function failfun(response){	 
		odin.showErrorMessage(response);
		odin.reset();	
	}



function clear(){
	odin.reset();
	}

	
function fail(){
		odin.alert("认证失败");
		odin.reset();
	}	
function saveSuccess()
{
	odin.alert("认证成功",doOther);
}
function doOther(){
		odin.reset();
	}
	
	
function save(){
	var aae001=document.all.aae001.value;
	var aaz001=document.all.aaz001.value;
		
		if(document.all.aae001.value == null || document.all.aae001.value == '' || document.all.aaz001.value == null || document.all.aaz001.value == ''){
    			odin.alert("请先输入信息") 
    			canSave= false;
    			return;     	  			  	
    	}
    	if(!canSave){
			odin.alert("请先查询");
		return;
		}	

		var addStore = Ext.getCmp('list').store;	
		var listData = new Array(); 
		var aac001=0;
		var aaz159=0;  
		var j=0; 
		var total = 0;
		for(var i=0; i<addStore.data.length;i++){
			var check = addStore.data.itemAt(i).get('check');
			if(check == true){
				listData[j]={};				
				listData[j].aac001=addStore.data.itemAt(i).get('aac001');
				listData[j].aaz001=addStore.data.itemAt(i).get('aaz001');
				listData[j].aaz159=addStore.data.itemAt(i).get('aaz159');
				listData[j].check=addStore.data.itemAt(i).get('check');
				listData[j].row1=addStore.data.itemAt(i).get('row1');
				listData[j].eac001=addStore.data.itemAt(i).get('eac001');
				listData[j].aac003=addStore.data.itemAt(i).get('aac003');
				listData[j].aae135=addStore.data.itemAt(i).get('aae135');
				listData[j].aac004=addStore.data.itemAt(i).get('aac004');
				listData[j].aae006=addStore.data.itemAt(i).get('aae006');
				listData[j].aae007=addStore.data.itemAt(i).get('aae007');
				listData[j].eae007=addStore.data.itemAt(i).get('eae007');
				listData[j].eae003=addStore.data.itemAt(i).get('eae003');
				j++;
			   }	
		}
 		if(j==0){
			odin.alert("请先选中人员");
    		return;
		}
    	var addData = Array(j);
		for (var i = 0; i < j; i++) {
			addData[i] = new Ext.data.Record(listData[i]);
		}
	    
    	addStore.removeAll();
  		addStore.add(addData);
        odin.getGridJsonData("list");

     	odin.submit(document.DependantRemoteForm,saveSuccess,fail);		
     	
     
     	
}	
	
	function expExcelData2(){
		expExcel("list");
	}
	
	
	

