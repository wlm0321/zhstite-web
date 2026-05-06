
	var rowNum = null;
	
	function doClick(grid,rowIndex,e){
		rowNum = rowIndex;  
	}
	
	function doModify(){
		document.getElementById("aaa").style.display="";
    	var row = rowNum;
		var benefitListStore=Ext.getCmp("queryList").store;
		document.all.eae022.value = benefitListStore.data.itemAt(row).get("eae022");
		document.all.eae023.value = benefitListStore.data.itemAt(row).get("eae023");
		document.all.eae024.value = benefitListStore.data.itemAt(row).get("eae024");
		document.all.eae025.value = benefitListStore.data.itemAt(row).get("eae025s");
	}
	
	function doAdd(){
		document.getElementById("aaa").style.display="";
		document.all.eae022.value = "";
		document.all.eae023.value = "";
		document.all.eae024.value = "";
		document.all.eae025.value = "";
	}
	
	function doSave(){
    	
    	var dto={};
    	
    	var eae022 = document.all.eae022.value;
    	if(eae022 != null && eae022 != ""){
    		dto.eae022 = document.all.eae022.value;
    	}
    	
    	if(document.all.eae025.value==null || document.all.eae025.value==''){ 		
    		odin.alert("请输入发布时间");
    		return;
    	}
 	
		dto.eae023 = document.all.eae023.value;
		dto.eae024 = document.all.eae024.value;
		dto.eae025s = document.all.eae025.value;
    	
    	savePolicy(dto,savePolicySucc,null);	
    		
    }
    
    function savePolicySucc(){
    	odin.alert("保存成功！");
    	odin.reset();
    }
    
	
	function doDelete(){
		var row = rowNum;
		var benefitListStore=Ext.getCmp("queryList").store;
		var eae022 = benefitListStore.data.itemAt(row).get("eae022");
		var eae023 = benefitListStore.data.itemAt(row).get("eae023");
		
		if(!confirm("确定要删除主题为“"+eae023+"”的政策？")){
			return;
		}
		
		deletePolicy(eae022,deletePolicySucc,null);
		
	}
	
	function deletePolicySucc(){
		odin.alert("删除成功！");
		odin.reset();
	} 
	
	function eae025Change(obj){
		 var eae025 = document.all.eae025.value;
		if(controlDate(obj,eae025.length) == false){
    		document.all.eae025.value = "";
    		return;
    	}	
	}


