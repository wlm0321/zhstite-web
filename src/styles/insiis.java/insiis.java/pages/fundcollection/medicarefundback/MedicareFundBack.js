	 var documpute = true;
	var aac001;
	//清空操作
	function reset(){
		odin.reset();
	}
	
	
	
	 //////////////////校验单位的参保状态////////////////
    var aaz001;
	function checkUnitsInsuresState(response)
	{	
		aaz001=response.data.aaz001;
		document.all.aaz001.value=aaz001;	
	}
	
	
	
	
	function query(){
		search();
	}
	function clear(){
		reset();
	}
	function compute(){
	}
	

	


	
	//退休失败导出
     function expExcelData2(){
		expExcel("ac01");	
     }
     
     
        //////////////////////盘片导入//////////////////////////////
     function  excuteExcel(){
       var aaa121 = "";
     	if(aaz001=='' || aaz001==null|| aaz001==0){
     		alert("请先填写移交单位！");
     		odin.reset();
     	}
		var gridData=readExcel("6");
 		var ac01Store=Ext.getCmp("ac01").store;
  		var ac01Data=new Array();
  		var date=new Date();
        if(gridData!=null){
	  		for(var i=0;i<gridData.length;i++){
	  			ac01Data[i]=new Ext.data.Record({}); 
	            ac01Data[i].data.check=true;
	            ac01Data[i].data.num=gridData[i][0];//序号
                ac01Data[i].data.aac003=gridData[i][1].replace(/\s|\-/g, "");//姓名
                ac01Data[i].data.aae135=gridData[i][2].replace(/\s|\-/g, "");//身份证
                ac01Data[i].data.aic002=gridData[i][3];//补75周岁月数                 
	  	    	ac01Data[i].data.aic003=gridData[i][4];//补年限月数 
                ac01Data[i].data.aic004=gridData[i][5];//补中断月数 
	  	    	//ac01Data[i].data.aic004=gridData[i][3];//中断		
	  		}  		
	  		ac01Store.removeAll();
	  		ac01Store.add(ac01Data); 
        }
        var ac01Json = odin.getGridJsonData("ac01"); 
        checkPersonBatchInsureInfo(ac01Json,'',0,0,0,0,checkPersonBatchInsureSuccess,null);  
	 }
	 
	  /////////////////////校验批量导入的人员信息回调成功///////////////////////////////
	 function checkPersonBatchInsureSuccess(response){
	 	
	 	var ac01Store=Ext.getCmp("ac01").store;
  		var ac01Data=new Array(response.data.length);
  		for(var i=0;i<response.data.length;i++){
  			ac01Data[i] = new Ext.data.Record(response.data[i]);
 			ac01Data[i].data.num=ac01Store.data.itemAt(i).get('num');//序号
 			
 			
 			
  		}  		
  		ac01Store.removeAll();
  		ac01Store.add(ac01Data); 	 	
	 }
	 
	 
	 function save(){
	 	if(documpute == true){
	 		odin.ext.getCmp('ac01').stopEditing(); 
      		odin.getGridJsonData("ac01"); 
	   		odin.submit(medicarefundbackForm, saveSuccess, null);
	    	//documpute = false;
	 	}else{
	 		odin.alert("已点过保存不能多次保存");
	 	}
	 	
	 }
	
	var sno=null;		
	//保存成功
	function saveSuccess(rm){
		sno=rm.data;
    	odin.alert("保存成功");
    	odin.reset();
    	//print();
	}
	
	
	
	function print()
	{
    	odin.billPrint("JX01019039","","aaz002 "+sno,true);//养老
    	odin.billPrint("JX01019038","","aaz002 "+sno,true);//养老
	}
	

	

	


