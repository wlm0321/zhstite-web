		function clear(){
		odin.reset();
	}
	function query(){}
	function compute(){}
	//////////////////查找人员的险种信息/////////////////////
	var aac001;
	function findPersonInfo(response)
	{   
        aac001=response.aac001;
        document.all.aac001.value=aac001;
    	document.all.eac001.value=response.eac001;
    	document.all.aac003.value=response.aac003;
    	if(aac001!=""){   
    	    findPersonInsureInfoEnd(aac001,findInsureInfoSuccess,findUnitsFail);
    	}
	}
	
	function findUnitsFail(response){
		odin.showErrorMessage(response);
		odin.reset();
	}
	
		function findInsureInfoSuccess(response){
			var ab02Store=Ext.getCmp("ac25").store;
  			var ab02Data=new Array(response.data.length);
  			for(var i=0;i<response.data.length;i++){
	  			ab02Data[i]=new Ext.data.Record({});
	  			ab02Data[i].data.aae140=response.data[i].aae140;
	  			ab02Data[i].data.aab004=response.data[i].aab004;
				ab02Data[i].data.aab001 = response.data[i].aab001;
	            ab02Data[i].data.aaz289=response.data[i].aaz289;
	            ab02Data[i].data.ezd001=response.data[i].ezd001;
	  			ab02Data[i].data.aaz157=response.data[i].aaz157;	
	  			ab02Data[i].data.aaz159=response.data[i].aaz159;	
	  			ab02Data[i].data.aaz001=response.data[i].aaz001;	
  			} 
  			ab02Store.removeAll();
  			ab02Store.add(ab02Data);
		}
		
		function checkUnitsInsuresState(response){
			
		}
		
	function save(){
		odin.ext.getCmp('ac25').stopEditing(); 
		 odin.getGridJsonData("ac25"); 
     	 odin.submit(document.personunits_wanghForm,saveSuccess,saveFail);
	}
		
			
	 function saveSuccess(response)
    {
  		alert('保存成功');
  		odin.reset(); 		
    }
    
     function saveFail(response){
    	odin.showErrorMessage(response);
    	//odin.reset();
    }

