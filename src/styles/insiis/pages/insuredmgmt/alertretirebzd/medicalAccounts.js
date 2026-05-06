    //////////////////桌面清屏/////////////////
	 function clear()
	 {
       	odin.reset();	
	 } 
	    function query(){}
      function compute(){}
      
      function save(){}
	   //////////////////////盘片导入///////////////////////////////
     function  excuteExcel(){
     	

		var gridData=readExcel("4");
 		var ac01Store=Ext.getCmp("ab02").store;
  		var ac01Data=new Array();
  		var date=new Date();
        if(gridData!=null){
	  		for(var i=0;i<gridData.length;i++){
	  			ac01Data[i]=new Ext.data.Record({}); 
	            ac01Data[i].data.check=true;
	            ac01Data[i].data.num=gridData[i][0];//序号
	           	ac01Data[i].data.aae135=gridData[i][1].replace(/\s|\-/g, "");//身份证
                ac01Data[i].data.aac003=gridData[i][2].replace(/\s|\-/g, "");//姓名
	  	    	ac01Data[i].data.aae001=gridData[i][3];//年度
	  		}  		
	  		ac01Store.removeAll();
	  		ac01Store.add(ac01Data); 
        }
             var ab02Json = odin.getGridJsonData("ab02");
        checkPersonBatchInsureInfo(ab02Json,checkPersonBatchInsureSuccess,null);  
	 }
	 
	 
	  /////////////////////校验批量导入的人员信息回调成功///////////////////////////////
	 function checkPersonBatchInsureSuccess(response){
	 	var ac01Store=Ext.getCmp("ab02").store;
  		var ac01Data=new Array(response.data.length);
  		for(var i=0;i<response.data.length;i++){
  			ac01Data[i] = new Ext.data.Record(response.data[i]);
 			ac01Data[i].data.num=ac01Store.data.itemAt(i).get('num');//序号
  		    ac01Data[i].data.aae135=response.data[i].aae135;
            ac01Data[i].data.aac003=response.data[i].aac003;
            ac01Data[i].data.aae001=response.data[i].aae001;
            ac01Data[i].data.ekb028=response.data[i].ekb028;
            ac01Data[i].data.eke132=response.data[i].eke132;
            ac01Data[i].data.eke133=response.data[i].ekb028+response.data[i].eke132;
            ac01Data[i].data.error=response.data[i].error;
  		}  		
  		ac01Store.removeAll();
  		ac01Store.add(ac01Data); 	 	
	 }
	 
	 
	  //退休失败导出
     function expExcelData2(){
		expExcel("ab02");	
     }

