	
	
	var canSave= false;
	
	function retrieveOldAgeArchiveInfo(response){
		document.all.aac001.value = response.aac001;
		var aaz001=document.all.aaz001.value;		
		var aac001=document.all.aac001.value;
		if(aac001 != ""){			
			findOldageInfo(aaz001,aac001,MDParam.param1,getInfoSuccess,failfun);			
  		}	
	}
	
	function save(){
				
		if(!canSave){
			odin.alert("请先查询");
			return;
		}			
		
	
		
		var aaz001n=document.all.aaz001n.value;
		var aaz001=document.all.aaz001.value;
		if(document.all.aaz001n.value == null || document.all.aaz001n.value == '' || document.all.aaz001.value == null || document.all.aaz001.value == ''){
    			odin.alert("请先选择单位") 
    			  //canSave= false;
    			return;     	  			  	
    	}
    	if(document.all.aaz001n.value==document.all.aaz001.value){
    			odin.alert("请选择不同的单位进行操作") 
    			//canSave= false;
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
				listData[j].aaz159=addStore.data.itemAt(i).get('aaz159');
				listData[j].check=addStore.data.itemAt(i).get('check');
				listData[j].eac001=addStore.data.itemAt(i).get('eac001');
				listData[j].aac003=addStore.data.itemAt(i).get('aac003');
				listData[j].aac004=addStore.data.itemAt(i).get('aac004');
				listData[j].aae135=addStore.data.itemAt(i).get('aae135');
				listData[j].aic162=addStore.data.itemAt(i).get('aic162');
				listData[j].eae007=addStore.data.itemAt(i).get('eae007');
				listData[j].txgz=addStore.data.itemAt(i).get('txgz');
				total = parseFloat(total) + Math.round(parseFloat(addStore.data.itemAt(i).get('txgz'))*100)/100;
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
		total = Math.round(parseFloat(total)*100)/100;	
		if(!confirm("本次调整共:"+j+"人,调整金额:"+total+"元"+"\n"+"继续操作点 “确定”")){
	      	return;
	    } 
    	addStore.removeAll();
  		addStore.add(addData);
        odin.getGridJsonData("list");
      
      
      
      
      
     	odin.submit(document.EnterpriseaAlterForm,saveSuccess,savefail);	
    
	}
	
		
	function saveSuccess(){	
		
		odin.alert("保存成功",other);		
	}	
	function other(){
    	odin.reset();
    }
    
    
    
	function savefail(response){
		odin.showErrorMessage(response);
		odin.reset();

	}			
	
	function doSelect(response){
		document.all.aaz001.value = response.data.aaz001;	
		 var aaz001=document.all.aaz001.value;	
		 var aac001=document.all.aac001.value;				
			if(aaz001!=""){		
				 
				findOldageInfo(aaz001,aac001,MDParam.param1,getInfoSuccess,failfun);			
  		    } 		        		
		}
		
	 function failfun(response){	 
		odin.showErrorMessage(response);
		odin.reset();
	}

	function getInfoSuccess(response){
			canSave= true;	
			document.all.aab001.value=response.data[0].aab001;
			document.all.aab004.value=response.data[0].aab004;
			document.all.aaz001.value=response.data[0].aaz001;							
			
			var addStore = Ext.getCmp('list').store;		
		if (response.data != null && response.data !='') {
			var addData = Array(response.data.length);
			for (var i = 0; i < response.data.length; i++) {
				addData[i] = new Ext.data.Record({});
				addData[i].data.check = false;
				addData[i].data.aac001 = response.data[i].aac001;
				addData[i].data.eac001 = response.data[i].eac001;
				addData[i].data.aac003 = response.data[i].aac003;
				addData[i].data.aac004 = response.data[i].aac004;
				addData[i].data.aaz001 = response.data[i].aaz001;
				addData[i].data.aae135 = response.data[i].aae135;
				addData[i].data.aic162 = response.data[i].aic162;
				addData[i].data.eae007 = response.data[i].eae007;
				addData[i].data.aaz159 = response.data[i].aaz159;
				addData[i].data.txgz = response.data[i].txgz;
			}
				addStore.removeAll();
			addStore.add(addData);
		}else{
			addStore.removeAll();
				}				
		}	
		
	function aab001nChange(response){
		
	if(document.all.aab001n.value == null || document.all.aab001n.value == ''){
    		canSave= false;
    		return;
    	}  	
		var aab001n = document.all.aab001n.value;							
		getEnterpriseaInfo(aab001n,doSuccess,getFail);			
		}
		
		
	function doSuccess(response){	
		document.all.aab004n.value=response.data.aab004n;
		document.all.aaz001n.value=response.data.aaz001n;
		document.all.aab001n.value=response.data.aab001n;
		canSave= true;
	}
	
	
	function getFail(response){
		odin.alert("系统无该单位信息",dother);
		
	}	
	function dother(){
		odin.reset();
	}
				
	function openPersonInfoQuery(){
		var rs=window.showModalDialog(contextPath+"/pages/common/openCorpInfoCommonQueryAction.do",null,"help:no;status:no;dialogWidth:50;dialogHeight:35");
		if(rs){
			//alert(rs.aab004+";"+rs.aaz001+";"+rs.aab001);
			document.all.aaz001n.value=rs.aaz001;
			document.all.aab001n.value=rs.aab001;
			document.all.aab004n.value=rs.aab004;
		}
	}
	function doCount(){
		
	}
		function clear(){
		odin.reset();
}
	function expExcelData2(){
		expExcel("list");
	}
	
	
		
		

