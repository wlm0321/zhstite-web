	var aac001;
	
	var canSave= false;
	
	function doSelect(record){
		//人员ID
		 aac001 = record.aac001;
	
		basicVerify(aac001,checkJoinInsuranceSucc,checkJoinInsuranceFail);
	
	
	}
	
	function checkJoinInsuranceSucc(response){
	
			document.all.aaz001.value = response.data.aaz001;
			document.all.aic162.value=odin.Ajax.formatDate(response.data.aic162);
			document.all.eae007.value = response.data.eae007;
			document.all.aab001.value = response.data.aab001;
			document.all.aab004.value = response.data.aab004;
			odin.setSelectValue("aic161",response.data.aic161);
			var date=SysParam.pyym;
	
		
		
		 
    	var querySQL=" select t.eaz047,t.aae002,(sbp_common.F_AddMonths(t.aae002,1)) as eac064,t.eac046,t.aae145,t.aae008,t.aae010 from ac82 t,ac60 a where   t.aae002= "+date+" and   a.aac001=t.aac001 and  a.aae116 in ('1','0') and t.aae145='11' and  t.aac001= "+aac001+" and t.eae003 in ('10','13','16') and t.eae014='1' order by t.aae002";							
		var params = {};
    		params.querySQL = querySQL;
    		params.sqlType = "SQL";
    		odin.loadPageGridWithQueryParams('list', params);
    	canSave= true;
	}
	
	
	
	function save(){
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
				
				listData[j].eaz047=addStore.data.itemAt(i).get('eaz047');
				listData[j].check=addStore.data.itemAt(i).get('check');
				
				listData[j].aae010=addStore.data.itemAt(i).get('aae010');
				listData[j].aae002=addStore.data.itemAt(i).get('aae002');
				listData[j].eac064=addStore.data.itemAt(i).get('eac064');
				listData[j].aae145=addStore.data.itemAt(i).get('aae145');
				listData[j].aae008=addStore.data.itemAt(i).get('aae008');
				listData[j].eac046=addStore.data.itemAt(i).get('eac046');
				
				
				
				
				
				j++;
			   }	
		}
 		if(j==0){
			odin.alert("请先选中");
    		return;
		}
    	var addData = Array(j);
		for (var i = 0; i < j; i++) {
			addData[i] = new Ext.data.Record(listData[i]);
		}
    	addStore.removeAll();
  		addStore.add(addData);
        odin.getGridJsonData("list");	
	
	   	odin.submit(document.DeadPersonReturnForm,saveSuccess,savefail);	
    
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

	
	
	function checkJoinInsuranceFail(response){
		odin.showErrorMessage(response);
		odin.reset();
	}
	
	
	
	
	 function doDbClick(grid,rowIndex,event){
    	var ds=grid.store.data;
		var eaz047=ds.itemAt(rowIndex).get("eaz047");
		window.showModalDialog(contextPath+"/pages/suburbiamgmt/allaroundquery/HistoryPayInfo.jsp?eaz047="+eaz047+"&aac001="+aac001,null,"help:no;status:no;dialogWidth:49;dialogHeight:31");     
	}
  
	

	
	
	

