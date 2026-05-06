canSave= false;

function doQuery(){
		 var aae001=document.all.aae001.value;
		 var eae003=document.all.eae003.value;
	
		 var eab009=document.all.eab009.value;
		 var eab030=document.all.eab030.value;
	
		if(document.all.aae001.value == null || document.all.aae001.value == ''){
    		odin.alert("请先选择年度");
    		return;
    	}
   		 if(document.all.eae003.value == null || document.all.eae003.value == ''){
    		odin.alert("请先选择待遇类别");
    		return;
    	}		
		findOldageInfo(aae001,eae003,eab009,eab030,getInfoSuccess,failfun);		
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
				addData[i].data.aab001 = response.data[i].aab001;
				addData[i].data.aab004 = response.data[i].aab004;				
				addData[i].data.eae007 = response.data[i].eae007;
				addData[i].data.aic161 = response.data[i].aic161;
				addData[i].data.aic162 = response.data[i].aic162;
				addData[i].data.aaz159 = response.data[i].aaz159;
				addData[i].data.eab009 = response.data[i].eab009;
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
	function save(){
		
		var aae001=document.all.aae001.value;
		var eae003=document.all.eae003.value;
		
		if(document.all.aae001.value == null || document.all.aae001.value == '' || document.all.eae003.value == null || document.all.eae003.value == ''){
    			odin.alert("请先输入信息") 
    			canSave= false;
    			return;     	  			  	
    	}
    	if(!canSave){
			odin.alert("请先查询");
		return;
		}		
		var addStore = Ext.getCmp('list').store;	
		var aa=0;	 
		for(var i=0; i<addStore.data.length;i++){
			var check = addStore.data.itemAt(i).get('check');
			if(check == true){
			aa = aa+1;
			};		
		}
		if(aa==0){
			odin.alert("请先选中人员");
					canSave= false;
    				return;
		}		
		odin.getGridJsonData("list");
	
     	odin.submit(document.RemoteSurvivalAccreditationForm,saveSuccess,fail);		
			
	}
	
	function saveSuccess(){		
		odin.alert("保存成功",other);
				
	}	
	 
  	function other(){
    	odin.reset();
    }
	function fail(){
		odin.alert("保存失败");
		odin.reset();
	}	
	function clear(){
	
	odin.reset();
	}
	function eab009Change(){
		var eab009 = document.all.eab009.value;
		if(eab009 == null || eab009 == ""){
    		return; 
    	}
		filter="aaa105='"+eab009+"'";
		odin.loadDataForSelectStore('eab030','EAB030',null,filter);
		odin.setSelectValue("eab030","");
	}

