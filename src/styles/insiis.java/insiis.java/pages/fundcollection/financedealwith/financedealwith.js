	function clear(){
		odin.reset();
	}
	function query(){}
	function compute(){}
	
	var aac001;
	function findPersonInfo(response)
	{    
        aac001=response.aac001;
        document.all.aac001_1.value=aac001;
    	document.all.eac001.value=response.eac001;
    	document.all.aac003.value=response.aac003;
    	document.all.aae135.value=response.aae135;
    	findAc38Data(aac001,findAc38DataSuccess,null);	
	}
	
	function findAc38DataSuccess(response){
  		var ac38Store=Ext.getCmp("ac38").store;
  		var ac38Data=new Array(response.data.length);
  		for(var i=0;i<response.data.length;i++){
  			ac38Data[i]=new Ext.data.Record({});
            ac38Data[i].data.aaa121=response.data[i].aaa121;
            ac38Data[i].data.aae020=response.data[i].aae020;
  			ac38Data[i].data.aae022=response.data[i].aae022;	
  			ac38Data[i].data.aae002=response.data[i].aae002;	
  		} 
  		ac38Store.removeAll();
  		ac38Store.add(ac38Data);
	}
	
	
	function getEab009(){
       var aab301=document.all.aab301.value;
   	   odin.loadDataForSelectStore('eab009','EAB009',aab301,null,true);
   }
	
	
	function save(){
		if(aac001==null){
			alert("请先选择人员在点送财务！");
			return;
		}
		odin.submit(financedealwith_whForm, saveSuccess, null);
	}
	
	//保存成功
	function saveSuccess(rm){
    	odin.confirm("保存成功，,是否打印单据",doOtherSucc,"提示");
	}
	function doOtherSucc(btn)
	{
		
		if(btn=="ok"){
			odin.billPrint("JX01010024","","aac001 "+aac001,true);//无框打印
			odin.billPrint("0101900004","","aac001 "+aac001,true);//有框社保留存
			odin.billPrint("JX01010025","","aac001 "+aac001,true);//有框财政联
			odin.billPrint("JX01010026","","aac001 "+aac001,true);//有框个人存根联
 		    
//		    odin.billPrint("JX01019020","","aac001 "+aac001,true);//养老
//		    odin.billPrint("JX01019021","","aac001 "+aac001,true);//养老
//		    odin.billPrint("JX01019022","","aac001 "+aac001,true);//养老
//		    odin.billPrint("JX01019023","","aac001 "+aac001,true);//养老
		    
		}
   	
		odin.reset();
	}
	

