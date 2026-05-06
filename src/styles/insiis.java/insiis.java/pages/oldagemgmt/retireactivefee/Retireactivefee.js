var canSave= false;
function query(){}

	function eic007doChange(){
		var eic007;
		var grid =Ext.getCmp('list').store;
		for(var i=0;i<grid.data.length;i++){
			
			//alert(grid.data.itemAt(i).get('aac001'));
			
			if(grid.data.itemAt(i).get('eab009')!="99")//	本地	
			
				grid.data.itemAt(i).set('eac046',document.all.eic007.value);	
						
		}	
	}

	function eic008doChange(){
		var eic008;
		var grid =Ext.getCmp('list').store;
		for(var i=0;i<grid.data.length;i++){
			
			//alert(grid.data.itemAt(i).get('aac001'));
			
			
			if(grid.data.itemAt(i).get('eab009')=="99")//	异地	
			
				grid.data.itemAt(i).set('eac046',document.all.eic008.value);	
						
		}
	}
function doChangeDate(obj){
		var date=obj.value;
		date=date.replace(/\s|\-/g, "");//去掉所有空格及"-"
		obj.value=date.substr(0,4)+"-"+date.substr(4,2)+"-"+date.substr(6,2);

    }
//---------------------------------------------------------------------------	
function compute(){
		if(!canSave){
			odin.alert("请先点击[查询]按钮");
		return;
		}
		var eac046=0;
		var grid =Ext.getCmp('list').store;
		var a=0;
		for(var i=0;i<grid.data.length;i++){			
			if(grid.data.itemAt(i).get('check')==true){
					eac046=parseFloat(grid.data.itemAt(i).get('eac046'))+parseFloat(eac046);					
					document.all.eac046.value=eac046.toFixed(2);//计算金额				
					a=a+1;
				}
											
			}	
					
			odin.alert("成功计算"+a+"条记录");
    		canSave= true;	
	
}
	function save(){
		var eib001=document.all.eib001.value;
		var eib002=document.all.eib002.value;
		var eac046=document.all.eac046.value;
		var aae133=document.all.aae133.value;
		var aae136=document.all.aae136.value;
		
    	
		if(!canSave){
			odin.alert("请先点击[计算]按钮");
		return;
		}
		if(document.all.eib001.value == null || document.all.eib001.value == '' || document.all.eib002.value == null || document.all.eib002.value == ''|| document.all.eac046.value == null || document.all.eac046.value == ''|| document.all.aae133.value == null || document.all.aae133.value == ''|| document.all.aae136.value == null || document.all.aae136.value == ''){
    			odin.alert("请先输入信息") 
    			canSave= false;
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
		odin.submit(document.RetireactivefeeForm,saveSuccess,failfun);	
		

		}
	function saveSuccess(){
  			odin.alert("保存成功",doOther);
		}
	function doOther(){
   			odin.reset();
		}
	function clear(){
  			odin.reset();
		}
	function doQuery(){
		var aae001=document.all.aae001.value;
		var aaz001=document.all.aaz001.value;
		
		if(aaz001 == null || aaz001 == ''){
    		odin.alert("请先选择单位");
    		return;
		}
		
		if(document.all.aae001.value == null || document.all.aae001.value == ''){
    			odin.alert("请先选择年度");
    	return;
    		}
//   		if(document.all.aaz001.value == null || document.all.aaz001.value == ''){
//    			odin.alert("请先选择单位");
//    		return;
//    		}		
		findOldageInfo(aaz001,aae001,getInfoSuccess,failfun);		
		}
		function failfun(response){	 
		odin.showErrorMessage(response);
		odin.reset();
		return false;
	}

	function getInfoSuccess(response){	
		canSave= true;							
		var addStore = Ext.getCmp('list').store;		
		if (response.data != null && response.data !='') {
			var addData = Array(response.data.length);
			for (var i = 0; i < response.data.length; i++) {
				addData[i] = new Ext.data.Record({});
				addData[i].data.check = true;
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
				addData[i].data.eaz049 = response.data[i].eaz049;
				addData[i].data.eab009 = response.data[i].eab009;	
				addData[i].data.eac046 = 0;	
			}
				addStore.removeAll();
			addStore.add(addData);
		}else{
			addStore.removeAll();
				}				
		}

