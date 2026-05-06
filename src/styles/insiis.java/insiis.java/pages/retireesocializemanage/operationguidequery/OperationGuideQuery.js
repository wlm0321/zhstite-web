
	var rowNum = null;
	
	function doClick(grid,rowIndex,e){
		rowNum = rowIndex;  
	}
	
	function doModify(){
		document.getElementById("aaa").style.display="";
    	var row = rowNum;
		var benefitListStore=Ext.getCmp("queryList").store;
		document.all.ifa040.value = benefitListStore.data.itemAt(row).get("ifa040");
		document.all.ifa041.value = benefitListStore.data.itemAt(row).get("ifa041");
		document.all.ifa042.value = benefitListStore.data.itemAt(row).get("ifa042");
		document.all.ifa043.value = benefitListStore.data.itemAt(row).get("ifa043");
	}
	
	function doAdd(){
		document.getElementById("aaa").style.display="";
		document.all.ifa040.value = "";
		document.all.ifa041.value = "";
		document.all.ifa042.value = "";
		document.all.ifa043.value = "";
	}
	
	function doSave(){
    	
    	var dto={};
    	
    	var ifa040 = document.all.ifa040.value;
    	if(ifa040 != null && ifa040 != ""){
    		dto.ifa040 = document.all.ifa040.value;
    	}
    	
    	if(document.all.ifa043.value==null || document.all.ifa043.value==''){ 		
    		odin.alert("请输入发布时间");
    		return;
    	}
 	
		dto.ifa041 = document.all.ifa041.value;
		dto.ifa042 = document.all.ifa042.value;
		dto.ifa043 = document.all.ifa043.value;
    	
    	savePolicy(dto,savePolicySucc,null);	
    		
    }
    
    function savePolicySucc(){
    	odin.alert("保存成功！");
    	odin.reset();
    }
    
	
	function doDelete(){
		var row = rowNum;
		var benefitListStore=Ext.getCmp("queryList").store;
		var ifa040 = benefitListStore.data.itemAt(row).get("ifa040");
		var ifa041 = benefitListStore.data.itemAt(row).get("ifa041");
		
		if(!confirm("确定要删除主题为“"+ifa041+"”的政策？")){
			return;
		}
		
		deletePolicy(ifa040,deletePolicySucc,null);
		
	}
	
	function deletePolicySucc(){
		odin.alert("删除成功！");
		odin.reset();
	} 
	
	function ifa043Change(obj){
		 var ifa043 = document.all.ifa043.value;
		if(controlDate(obj,ifa043.length) == false){
    		document.all.ifa043.value = "";
    		return;
    	}	
	}


