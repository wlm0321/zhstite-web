/**
 * 缴费基数申报参数维护模块
 * @author 周兆巍
 */
    ///////////////////清屏////////////////////////////
    function clear(){
    	odin.reset();
    }
    ////////////////////获取人员申报信息///////////////////////
    function save(){
    	odin.ext.getCmp('payment1').stopEditing();
      	odin.getGridJsonData("payment1");
    	odin.ext.getCmp('payment2').stopEditing();
      	odin.getGridJsonData("payment2");
    	odin.submit(document.paymentWageParaMaiatainForm_fun,saveSuccess,failfun);
    }
    
    ////////////////////////保存回调成功///////////////////////
    function saveSuccess(){
    	odin.alert("保存成功！",doOther);
    }
    function doOther(){
    	odin.reset();
    }

    ////////////////根据企业性质获得单位的险种//////////////////////////
  	function getAae140(){
  		var aab019=document.all.aab019.value;
  		getPaymentWageParaInfo(aab019,"0",getPaymentWageParaInfoHavingDeclare,failfun,true,true);
  		getPaymentWageParaInfo(aab019,"1",getPaymentWageParaInfoNotDeclare,failfun,true,true);
  	}
  	
  	////////////////////根据企业性质获得单位的险种回调成功///////////////////////////
  	function getPaymentWageParaInfoHavingDeclare(response){
  		var payment1Store=Ext.getCmp("payment1").store;
  		var payment1Data=new Array(response.data.length);
  		for(var i=0;i<response.data.length;i++){
  			payment1Data[i]=new Ext.data.Record({});
  			payment1Data[i].data.check=true;
  			payment1Data[i].data.aae140=response.data[i].aae140;
  		    payment1Data[i].data.eaz001=response.data[i].eaz001;
  			payment1Data[i].data.aae013=response.data[i].aae013;
  		}
  		payment1Store.removeAll();
  		payment1Store.add(payment1Data);
  	}
  	
  	////////////////////根据企业性质获得单位的险种回调成功///////////////////////////
  	function getPaymentWageParaInfoNotDeclare(response){
  		var payment2Store=Ext.getCmp("payment2").store;
  		var payment2Data=new Array(response.data.length);
  		for(var i=0;i<response.data.length;i++){
  			payment2Data[i]=new Ext.data.Record({});
  			payment2Data[i].data.check=true;
  			payment2Data[i].data.aae140=response.data[i].aae140;
  		    payment2Data[i].data.eaz001=response.data[i].eaz001;
  			payment2Data[i].data.aae013=response.data[i].aae013;
  		}
  		payment2Store.removeAll();
  		payment2Store.add(payment2Data);   
  	}  	
  	///////////////////////回调失败//////////////////////////
  	function failfun(response){
  		odin.showErrorMessage(response);
  		odin.reset();
  	}
  	
  	///////////////////////////////////////////
  	function changPayment1(e){
         var grid = e.grid;
        var record = e.record;
        var field = e.field;
        var originalValue = e.originalValue;
        var value = e.value;
        var row = e.row;
        var column = e.column;
        var cancel = e.cancel;
        var rowData = grid.store.getAt(row);
        var eaz001 = rowData.get('eaz001');
        if(field == 'aae013'){
        	if(eaz001=='9'){
        		e.cancel=false;
        	}else{
        		e.cancel=true;
        	}
        } 		
  	}
  	function changPayment2(e){
         var grid = e.grid;
        var record = e.record;
        var field = e.field;
        var originalValue = e.originalValue;
        var value = e.value;
        var row = e.row;
        var column = e.column;
        var cancel = e.cancel;
        var rowData = grid.store.getAt(row);
        var eaz001 = rowData.get('eaz001');
        if(field == 'aae013'){
        	if(eaz001=='9'){
        		e.cancel=false;
        	}else{
        		e.cancel=true;
        	}
        } 		
  	} 	

