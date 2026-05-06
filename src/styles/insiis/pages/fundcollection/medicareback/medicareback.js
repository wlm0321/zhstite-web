	var documpute = true;
	var aac001;
	//清空操作
	function reset(){
		odin.reset();
	}
	
	function findPersonInfo(response){
		 aac001 = response.aac001;
		 document.all.aac001_1.value=aac001;
		 var aae135=response.aae135;
		 document.all.aae135.value=aae135;
		 var aac003=response.aac003;
		 document.all.aac003.value=aac003;
		 
		  var aaa121 = document.all.aaa121.value;	
     	     if(aaa121=='' || aaa121==null ){
     			alert("请先填写75周岁业务类型！");
     			odin.reset();
     		}
     		 var aaa122 = document.all.aaa122.value;
     		  if(aaa122=='' || aaa122==null ){
     			alert("请先填写补年限补缴比例！");
     			odin.reset();
     		}
     		 var aaa123 = document.all.aaa123.value;
     		  if(aaa123=='' || aaa123==null ){
     			alert("请先填写中断补缴比例！");
     			odin.reset();
     		}
     		var aic020 = document.all.aic020.value;
     		  if(aic020=='' || aic020==null ){
     			alert("请先填写医保基数！");
     			odin.reset();
     		}
     		 
     		 var aae002 = document.all.aae002.value;
//     		  if(aae002=='' || aae002==null|| aae002==0){
//     			alert("请先填写移交年月！");
//     			odin.reset();
//     		}
     		
     		  if(aaz001=='' || aaz001==null|| aaz001==0){
     			alert("请先填写移交单位！");
     			odin.reset();
     		}
		 
		 
		 
 		var ac01Store=Ext.getCmp("ac01").store;
  		var ac01Data=new Array();
	  			ac01Data[0]=new Ext.data.Record({}); 
	            ac01Data[0].data.check=true;
	            ac01Data[0].data.num="1";//序号
                ac01Data[0].data.aac003=aac003.replace(/\s|\-/g, "");//姓名
                ac01Data[0].data.aae135=aae135.replace(/\s|\-/g, "");//身份证               
	  	    	ac01Data[0].data.aic004="0";//中断	
	  	    	ac01Data[0].data.aae002=aae002;//移交年月		 		
	  		ac01Store.removeAll();
	  		ac01Store.add(ac01Data); 
        var ac01Json = odin.getGridJsonData("ac01"); 
		//odin.alert(ac01Json);
		//alert(document.all.eaa125.value);
	    checkPersonBatchInsureInfo(ac01Json,aaa121,aaa122,aaa123,aic020,document.all.eaa125.value,checkPersonBatchInsureSuccess,null);  
		 
	}
	
	
	 //////////////////校验单位的参保状态////////////////
          var aaz001;
	function checkUnitsInsuresState(response)
	{	
		aaz001=response.data.aaz001;
		             document.all.aab001_.value=response.data.aab001;
                document.all.aab004_.value=response.data.aab004;
		document.all.aaz001.value=aaz001;
    	
	}
	
	
	
	function time(){
		var data=SysParam.opym;
	    document.all.aae003.value=data+"20";
	}
	
		function query(){
		search();
	}
	function clear(){
		reset();
	}
	function compute(){
	}
	
	function getEaa023t(){
		getEaa023(getEaa023Success,null);
	};
	
	function getEaa023Success(response){
		document.all.aic020.value=response.data;
		
	}
	

//设置征收方式
	function setAab033(){
		var aab033 = document.all.aab033.value;
		if(aab033 == null){
			aab033 = "";
		}
		if(aab033=='2'||aab033=='6'||aab033=='7'){
			odin.setSelectValue('eaa035','1');
		}else{
			odin.setSelectValue('eaa035','2');
		}
		
	}
	
	//退休失败导出
     function expExcelData2(){
		expExcel("ac01");	
     }
     
     
        //////////////////////盘片导入//////////////////////////////
     function  excuteExcel(){
     	     var aaa121 = document.all.aaa121.value;	
     	     document.all.aae002.value = "";
     	     if(aaa121=='' || aaa121==null ){
     			alert("请先填写75周岁业务类型！");
     			odin.reset();
     		}
     		 var aaa122 = document.all.aaa122.value;
     		  if(aaa122=='' || aaa122==null ){
     			alert("请先填写补年限补缴比例！");
     			odin.reset();
     		}
     		 var aaa123 = document.all.aaa123.value;
     		  if(aaa123=='' || aaa123==null ){
     			alert("请先填写中断补缴比例！");
     			odin.reset();
     		}
     		var aic020 = document.all.aic020.value;
     		  if(aic020=='' || aic020==null ){
     			alert("请先填写医保基数！");
     			odin.reset();
     		}
     		 
//     		 var aae002 = document.all.aae002.value;
//     		  if(aae002=='' || aae002==null|| aae002==0){
//     			alert("请先填写移交年月！");
//     			odin.reset();
//     		}
     		
     		  if(aaz001=='' || aaz001==null|| aaz001==0){
     			alert("请先填写移交单位！");
     			odin.reset();
     		}
     	
		var gridData=readExcel("5");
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
	  	    	ac01Data[i].data.aic004=gridData[i][3];//中断
	  	    	
	  	    	ac01Data[i].data.aae002=gridData[i][4];//移交年月	
	  		}  		
	  		ac01Store.removeAll();
	  		ac01Store.add(ac01Data); 
        }
        var ac01Json = odin.getGridJsonData("ac01");
        //odin.alert(ac01Json); 
        checkPersonBatchInsureInfo(ac01Json,aaa121,aaa122,aaa123,aic020,document.all.eaa125.value,checkPersonBatchInsureSuccess,null);  
	 }
	 
	  /////////////////////校验批量导入的人员信息回调成功///////////////////////////////
	 function checkPersonBatchInsureSuccess(response){
	 	var aic013=document.all.aic013.value;
	 	var ac01Store=Ext.getCmp("ac01").store;
  		var ac01Data=new Array(response.data.length);
  		for(var i=0;i<response.data.length;i++){
  			ac01Data[i] = new Ext.data.Record(response.data[i]);
 			ac01Data[i].data.num=ac01Store.data.itemAt(i).get('num');//序号
 			ac01Data[i].data.aic013=aic013;
 			
 			 document.all.aac001_1.value=ac01Store.data.itemAt(i).get('aac001');
		     document.all.aae135.value=ac01Store.data.itemAt(i).get('aae135');
		     document.all.aac003.value=ac01Store.data.itemAt(i).get('aac003');

  		}  		
  		ac01Store.removeAll();
  		ac01Store.add(ac01Data); 	 	
	 }
	 
	 
	 function save(){
	 	if(documpute == true){
	 		odin.ext.getCmp('ac01').stopEditing(); 
      		odin.getGridJsonData("ac01"); 
	   		odin.submit(medicareback_whForm, saveSuccess, null);
	    	documpute = false;
	 	}else{
	 		odin.alert("已点过保存不能多次保存");
	 	}
	 	
	 }
	
	var sno=null;		
	//保存成功
	function saveSuccess(rm){
		sno=rm.data;
    	odin.alert("保存成功");
	}	
	
	
	function dayi1()
	{
    	odin.billPrint("JX01019005","","sno "+sno,true);//养老
		odin.billPrint("JX01019006","","sno "+sno,true);//养老
//				odin.billPrint("JX01019007","","sno "+sno,true);//养老
//				odin.billPrint("JX01019008","","sno "+sno,true);//养老		
		odin.billPrint("JX01019037","","sno "+sno,true);//养老	
	}
	
	function dayi2()
	{
    	odin.billPrint("JX01019017","","aaz002 "+sno,true);//养老 
	}
	//企业
	function dayi3()
	{
		var aae003=document.all.aae003.value;
    	odin.billPrint("JX01019014","","aaz002 "+sno,true);//养老 
    	odin.billPrint("JX01019016","","aaz002 "+sno+" aae003 "+aae003.toString().substring(0,4)+" aae004 "+aae003.toString().substring(4,6)+" aae005 "+aae003.toString().substring(6,8),true);//养老 
		odin.billPrint("JX01019037","","sno "+sno,true);
	}
	
	function dayi4()
	{
		var aae003=document.all.aae003.value;
    	odin.billPrint("JX01019013","","aaz002 "+sno,true);//养老 
    	odin.billPrint("JX01019015","","aaz002 "+sno+" aae003 "+aae003.toString().substring(0,4)+" aae004 "+aae003.toString().substring(4,6)+" aae005 "+aae003.toString().substring(6,8),true);//养老 
	}
	
	function dayi5()
	{
    	odin.billPrint("JX01019018","","aaz002 "+sno,true);//养老 
	}
	
	function checkAae002(){
		var begin = document.all.begin.value;
		var end = document.all.end.value;
		var aae002 = document.all.aae002.value;
//		if(aae002==null || aae002==""){
//			aae002 = 0;
//		}
		if(aae002!=null && aae002!=""){
			if(aae002<begin || aae002>end){
				alert("请核实移交年月！");
			}
			if(aae002>1000000){
				alert("请核实移交年月！");
			}
		}
	}

