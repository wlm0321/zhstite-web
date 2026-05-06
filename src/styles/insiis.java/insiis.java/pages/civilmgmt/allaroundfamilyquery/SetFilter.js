	
	var select = false;
	var rowNum = null; 
	
	function fieldChange(){
		var eae003 = document.all.eae003.value;
		var field = document.all.field.value;
		queryCodeType(eae003,field,queryCodeTypeSucc,queryCodeTypeFail);
	} 
	
	function queryCodeTypeSucc(response){
		document.all.aaa100.value = response.data.aaa100;
		var aaa100 = response.data.aaa100;
		if(aaa100 == null || aaa100==""){
			document.getElementById("ccc").style.display="";
			document.getElementById("ddd").style.display="none";
		}else{
			odin.loadDataForSelectStore('values',aaa100,null,null);
			document.getElementById("ccc").style.display="none";
			document.getElementById("ddd").style.display="";
		}			
	}
	
	function queryCodeTypeFail(response){
		odin.showErrorMessage(response);
	}
	
	function doCreate(){
		document.getElementById("aaa").style.display="none";
		//document.getElementById("bbb").style.display="";
		odin.getGridJsonData("list");
	
		var dto={};
		dto.listData = document.all.listData.value;
		dto.eae003 = document.all.eae003.value;
		
		patchUpSQL(dto,patchUpSQLSucc,patchUpSQLFail);
		
	}
	
	function patchUpSQLSucc(response){
		document.all.eae031.value = response.data;
		doExec();
	}
	
	function patchUpSQLFail(response){
		odin.showErrorMessage(response);
		document.all.eae031.value = "";
	}
	
    
	function doAdd(){
		select = true;
		
		var eae003 = document.all.eae003.value;
	   	var filter = "aaa105='"+eae003+"'";
		odin.loadDataForSelectStore('field','FIELD',null,filter);
		
		odin.setSelectValue("lbrackrt",'');
  		odin.setSelectValue("field",'');
  		odin.setSelectValue("operator",'=');
  		odin.setSelectValue("values",'');
  		odin.setSelectValue("logic",'and');
  		odin.setSelectValue("rbracket",'');
  		document.all.value.value = '';
  		document.all.aaa100.value = '';
		
		document.getElementById("aaa").style.display="";
		document.getElementById("bbb").style.display="none";
		
		document.getElementById("ccc").style.display="none";
		document.getElementById("ddd").style.display="none";
	}	
	
	function filterfield(e){
	
        var field = e.field;
        var column = e.column;
        if(column == 9){
        	e.cancel = true;
        }
    }
    
    function doModify(rowIndex){
    	
    	var eae003 = document.all.eae003.value;
	   	var filter = "aaa105='"+eae003+"'";
		odin.loadDataForSelectStore('field','FIELD',null,filter);
		
    	select = false;
    	
    	rowNum = rowIndex;
	
    	document.getElementById("aaa").style.display="";
		document.getElementById("bbb").style.display="none";
    	
    	var benefitListStore=Ext.getCmp("list").store;
    	
    	odin.setSelectValue("lbrackrt",benefitListStore.data.itemAt(rowNum).get('lbrackrt'));
    	odin.setSelectValue("operator",benefitListStore.data.itemAt(rowNum).get('operator'));
    	odin.setSelectValue("logic",benefitListStore.data.itemAt(rowNum).get('logic'));
    	odin.setSelectValue("rbracket",benefitListStore.data.itemAt(rowNum).get('rbracket'));
    	odin.setSelectValue("field",benefitListStore.data.itemAt(rowNum).get('field'));
    	
    	document.all.aaa100.value = benefitListStore.data.itemAt(rowNum).get('aaa100');
		var aaa100 = document.all.aaa100.value;
		if(aaa100 == null || aaa100==""){
			document.getElementById("ccc").style.display="";
			document.getElementById("ddd").style.display="none";
			document.all.value.value = benefitListStore.data.itemAt(rowNum).get('value');
		}else{
			odin.loadDataForSelectStore('values',aaa100,null,null);
			document.getElementById("ccc").style.display="none";
			document.getElementById("ddd").style.display="";
			odin.setSelectValue("values",benefitListStore.data.itemAt(rowNum).get('value'));
		}	
			
    }
    
    function doOption(value, params, record,rowIndex,colIndex,ds){
    	return '<a href="#" onclick="doModify('+rowIndex+');">修改</a> / <a href="#" onclick="doDelete('+rowIndex+');">删除</a>';
    }
    
    function doDelete(rowIndex){
    	
    	rowNum = rowIndex;
    	
    	document.getElementById("aaa").style.display="none";
		document.getElementById("bbb").style.display="none";
    	
    	var benefitListStore=Ext.getCmp("list").store;
		var listData=new Array();
		
		var i=0;
		var j=0;   
 		for(i=0;i<benefitListStore.data.length;i++){  
	  		if(i != rowNum){
	  			listData[j]=new Ext.data.Record({});
		  		listData[j].data.lbrackrt=benefitListStore.data.itemAt(i).get('lbrackrt');
		  		listData[j].data.field=benefitListStore.data.itemAt(i).get('field');
		  		listData[j].data.operator=benefitListStore.data.itemAt(i).get('operator');
		  		listData[j].data.value=benefitListStore.data.itemAt(i).get('value');
		  		listData[j].data.values=benefitListStore.data.itemAt(i).get('values');
		  		listData[j].data.rbracket=benefitListStore.data.itemAt(i).get('rbracket');
		  		listData[j].data.logic=benefitListStore.data.itemAt(i).get('logic');	
		  		listData[j].data.aaa100=benefitListStore.data.itemAt(i).get('aaa100');	
		  		listData[j].data.aaaa=benefitListStore.data.itemAt(i).get('aaaa');
		  		j++;		
		  	}	
		}
		
		benefitListStore.removeAll();
	    benefitListStore.add(listData); 
    }	
    
    function doConfirm(){
    	
    	var lbrackrt = document.all.lbrackrt.value;
    	var field = document.all.field.value; 
    	var operator = document.all.operator.value;
    	var aaa100 = document.all.aaa100.value;
    	
    	var value = '';
    	var values = '';
    	
    	if(aaa100 == null || aaa100==""){
  			value = document.all.value.value;
    		values = document.all.value.value;		
    	}else{
    		value = document.all.values.value;
    		var sel_data  = eval(aaa100+"_select");
            for(var m=0;m<sel_data.length;m++){
	        	if(sel_data[m][0] == value){
	            	values = sel_data[m][1];
	                break;
	          	}
           	}      		
    	}
    	
    	var logic = document.all.logic.value;
    	var rbracket = document.all.rbracket.value;
    	
    	if(select){
    		odin.addGridRowData('list',{lbrackrt:lbrackrt,field:field,operator:operator,value:value,values:values,logic:logic,rbracket:rbracket,aaa100:aaa100,aaaa:''});
    	}else{
    		var benefitListStore=Ext.getCmp("list").store;
    		benefitListStore.data.itemAt(rowNum).set("lbrackrt",lbrackrt);
    		benefitListStore.data.itemAt(rowNum).set("field",field);
    		benefitListStore.data.itemAt(rowNum).set("operator",operator);
    		benefitListStore.data.itemAt(rowNum).set("value",value);
    		benefitListStore.data.itemAt(rowNum).set("values",values);
    		benefitListStore.data.itemAt(rowNum).set("logic",logic);
    		benefitListStore.data.itemAt(rowNum).set("rbracket",rbracket);
    		benefitListStore.data.itemAt(rowNum).set("aaa100",aaa100);
    	
    	}
    	
  		odin.setSelectValue("lbrackrt",'');
  		odin.setSelectValue("field",'');
  		odin.setSelectValue("operator",'');
  		odin.setSelectValue("values",'');
  		odin.setSelectValue("logic",'');
  		odin.setSelectValue("rbracket",'');
  		document.all.value.value = '';
  		document.all.aaa100.value = '';
  		
  		document.getElementById("aaa").style.display="none";
		document.getElementById("bbb").style.display="none";
  		
    }
    
    
    
    
	
	
		

