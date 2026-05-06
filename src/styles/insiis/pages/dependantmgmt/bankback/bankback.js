	var canSave = false;  
	 var aaz002 = null; 
	 var aac001;
    /**
	 * 搜索条选择的时候调用的方法
	 */
	 var aac001;
	function doSelect(record){
		//人员ID
		document.all.aac001.value = record.aac001;
		
		aac001=record.aac001;
		//人员证件编码 
		document.all.aae135.value = record.aae135;
		//人员姓名
		document.all.aac003.value = record.aac003;
		
	    aac001 = document.all.aac001.value;
		loadPayInfo(aac001,loadPayInfoSucc,null);		
	}

	
	
		function loadPayInfoSucc(response){
		
				//取历史发放信息
    	var querySQL="select t.eaz047,t.eae003,t.aae002,(sbp_common.F_AddMonths(t.aae002,1)) as eac064,t.eac046,t.aae145,t.aae008,t.aae010 ,a.eaz999  from ac82 t,acda a where t.aac001="+aac001+" and t.eae003 like '9%'  and a.eaz047(+)=t.eaz047 order by t.aae002 desc";
								
		var params = {};
    	params.querySQL = querySQL;
    	params.sqlType = "SQL";
    	odin.loadPageGridWithQueryParams('list', params);
    		
  
	 	if(response.data.cc<0){
		 	if(!confirm("该人员在系统中还有欠费，金额为"+response.data.cc+"\n"+"继续操作点 “确定”")){
	      		odin.reset();
	      		return;
			 }
		 }

		document.all.eae007.value=response.data.eae007;//待遇享受开始年月

		document.all.aab001.value=response.data.aab001;	
		document.all.aab004.value=response.data.aab004;

		


	}
	
	
	function save(){
		var aac001 = document.all.aac001.value;
		if(aac001 == null || aac001 == ""){
    		alert("必须先选定人员！");
    		return;
    	}	

	 	var benefitListStore=Ext.getCmp("list").store;
	 	var saveData = new Array(); 

	 	var j=0;   
 		for(var i=0;i<benefitListStore.data.length;i++){  
 			var check = benefitListStore.data.itemAt(i).get('check');
  			if(check==true){
	  			saveData[j]={};	  			
	  			saveData[j].eaz047=benefitListStore.data.itemAt(i).get('eaz047');
	  			saveData[j].eae003=benefitListStore.data.itemAt(i).get('eae003');
		  		saveData[j].aae002=benefitListStore.data.itemAt(i).get('aae002');
	  		
	  			j++;	
	  		}
 		}	
 		
 		var gridJsonStr = Ext.util.JSON.encode(saveData);
        document.all.saveData.value = gridJsonStr;
	 	odin.submit(bankbackForm,saveSucc,null);

	}
	
	
	
	function saveSucc(response){
  		alert("操作成功！");
  		
  		odin.reset();
  	}
	
	
	function doReset(){
    	odin.reset();
    }
	
	
    function defaultSumRender(v, params, data){
		return odin.round(v,2);
	}
	 function doDbClick(grid,rowIndex,event){
    	var ds=grid.store.data;
		var eaz047=ds.itemAt(rowIndex).get("eaz047");
		var aac001=document.all.aac001.value;
		window.showModalDialog(contextPath+"/pages/suburbiamgmt/allaroundquery/HistoryPayInfo.jsp?eaz047="+eaz047+"&aac001="+aac001,null,"help:no;status:no;dialogWidth:49;dialogHeight:31");     
	}
    
	
	function doReady(e){
        var column = e.column;
       	if(column == 1){
       		e.cancel = true;
       	}
	}
	
	
	
	
	
	
	
	
	
	
	
	
	

