
	
	
    //////////////////桌面清屏/////////////////
	 function clear()
	 {
       	odin.reset();	
	 } 
	 
	 
	 
	          //////////////////////盘片导入//////////////////////////////
     function  excuteExcel(){
     	

		var gridData=readExcel("5");
 		var ac01Store=Ext.getCmp("ac01").store;
  		var ac01Data=new Array();
  		var date=new Date();
        if(gridData!=null){
	  		for(var i=0;i<gridData.length;i++){
	  			ac01Data[i]=new Ext.data.Record({}); 
	            ac01Data[i].data.check=true;
	            ac01Data[i].data.num=gridData[i][0];//序号
	  			ac01Data[i].data.aac003=gridData[i][1];//姓名
	  			ac01Data[i].data.aae135=gridData[i][2];//身份证
	  			ac01Data[i].data.aae022=gridData[i][3];//身份证
				ac01Data[i].data.aae035=gridData[i][4];//划入日期
	  		}  		
	  		ac01Store.removeAll();
	  		ac01Store.add(ac01Data); 
        }
        var ac01Json = odin.getGridJsonData("ac01"); 
        checkPersonBatchInsure(ac01Json,checkPersonBatchInsureSuccess,checkfail);  
	 }
	 
	 
	 
	 function checkfail(response){
	 	odin.showErrorMessage(response);
		odin.reset();
	 }
	 
	 /////////////////////校验批量导入的人员信息回调成功///////////////////////////////
	 function checkPersonBatchInsureSuccess(response){
  		var ac01Store=Ext.getCmp("ac01").store;
  		var ac01Data=new Array(response.data.length);
  		for(var i=0;i<response.data.length;i++){
  			ac01Data[i]=new Ext.data.Record({}); 	
            ac01Data[i].data.check=response.data[i].check;
            ac01Data[i].data.num=Ext.getCmp("ac01").store.data.itemAt(i).get('num');//序号
     		ac01Data[i].data.aac001=response.data[i].aac001;//人员ID
	  		ac01Data[i].data.aac003=response.data[i].aac003;//姓名
	  		ac01Data[i].data.aae135=response.data[i].aae135;//身份证
	  		ac01Data[i].data.aae022=response.data[i].aae022;//身份证
	  		ac01Data[i].data.aae035=response.data[i].aae035;//划入年月
  			ac01Data[i].data.error=response.data[i].error;
  		}  		
  		ac01Store.removeAll();
  		ac01Store.add(ac01Data); 	 	
	 }
	 
	  function query(){}
      function compute(){}
	 
	  function save(){
	  	odin.ext.getCmp('ac01').stopEditing(); 
      	odin.getGridJsonData("ac01"); 
	  	  odin.submit(document.medicaresaveFrom,saveSuccess,null);  
	  }
	  
	  function saveSuccess(){
		alert("保存成功");
		odin.reset();
		
	}
	  
	   function expExcelData(){
		expExcel("ac01");	
     }

