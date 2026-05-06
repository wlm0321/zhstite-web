
 
     //////////////////桌面清屏/////////////////
	 function clear()
	 {
       	odin.reset();	
	 } 
 
     //////////////////////盘片导入//////////////////////////////
     function  excuteExcel()
	 {
	    
		var gridData=readExcel("5");
		
 		var ac01Store=Ext.getCmp("ac01").store;
  		var ac01Data=new Array();
  		var date=new Date();
  		
        if(gridData!=null){
	  		for(var i=1;i<gridData.length;i++){
	  			ac01Data[i-1]=new Ext.data.Record({}); 
	            ac01Data[i-1].data.check=true;
	            ac01Data[i-1].data.num=gridData[i][0];//序号
	            ac01Data[i-1].data.eac001=gridData[i][1];//社保编码
                ac01Data[i-1].data.aac003=gridData[i][2];//姓名
	  			ac01Data[i-1].data.aae135=gridData[i][3];//身份证
	  			ac01Data[i-1].data.aac156=gridData[i][4];//手机号码
	  				
	  		}  		
	  		ac01Store.removeAll();
	  		ac01Store.add(ac01Data); 
        }
        odin.getGridJsonData("ac01"); 
        var ac01Data=document.all.ac01Data.value;
        
        checkBatchNotice(ac01Data,checkPersonBatchInsureSuccess,failfun,true,true);  
	 }
	 /////////////////////校验批量导入的人员信息回调成功///////////////////////////////
	 function checkPersonBatchInsureSuccess(response){
	 	var ac01Store=Ext.getCmp("ac01").store;
  		var ac01Data=new Array(response.data.length);
  		for(var i=0;i<response.data.length;i++){
  			ac01Data[i]=new Ext.data.Record({}); 	
            ac01Data[i].data.check=response.data[i].check;
            ac01Data[i].data.num=ac01Store.data.itemAt(i).get('num');//序号
            ac01Data[i].data.eac001=response.data[i].eac001;//社保编码
            ac01Data[i].data.aac003=response.data[i].aac003;//姓名
  			ac01Data[i].data.aae135=response.data[i].aae135;//身份证
  			ac01Data[i].data.aac156=response.data[i].aac156;//身份证
  			ac01Data[i].data.error=response.data[i].error;//参保身份
  		}  		
  		ac01Store.removeAll();
  		ac01Store.add(ac01Data); 	 	
	 }
	 ////////////////////////回调失败////////////////////
	 function failfun(response){
	 	odin.showErrorMessage(response);
	 }
	 
	 ///////////////////变动时间付初值////////////////////////////
	 function insertAae035(){
	 	var aae035=SysParam.sysdate;
        var date=""+SysParam.opym;
        //var time=date.substr(0,4)+"-"+date.substr(4,2)+"-01";
	 	document.all.aae035.value=aae035.format('Y-m-d');
	 	document.all.eaz036.value=date;
	 }
//	 ///////////////////获取缴费基数////////////////////////////////
//	 function getAae180(){
//	 	var aae180=document.all.aae180.value;
//	 	if(IsNumeric(aae180)==false){
//	 		alert("缴费基数必须输入数字");
//	 		document.all.aae180="";
//	 		return false;
//	 	}
//  		var ab02Store=Ext.getCmp("ab02").store;
//  		var ab02Data=new Array(ab02Store.data.length);
//  		for(var i=0;i<ab02Store.data.length;i++){
//  			ab02Data[i]=new Ext.data.Record({});
//  		    ab02Data[i].data.check=true;
//  			ab02Data[i].data.aae140=ab02Store.data.itemAt(i).get('aae140');	
//  			ab02Data[i].data.aae180=aae180;
//  			ab02Data[i].data.aaz289=ab02Store.data.itemAt(i).get('aaz289');
//  			ab02Data[i].data.aab033=ab02Store.data.itemAt(i).get('aab033');
//  		} 
//  		ab02Store.removeAll();
//  		ab02Store.add(ab02Data);	 	
//	 }
	 /////////////数字判断函数IsNumeric()/////////////////
	 function IsNumeric(oNum) 
	 { 
		  if(!oNum) return false; 
		  var strP= /^[0-9]+.?[0-9]*$/; 
		  if(!strP.test(oNum)) return false; 
		  try{ 
		  if(parseFloat(oNum)!=oNum) return false; 
		  } 
		  catch(ex) 
		  { 
		   return false; 
		  } 
		  return true; 
	 }	 
	 /////////////////保存人员批量增加////////////////////////////////
	 function save(){
	 
	    var ac01Store=Ext.getCmp("ac01").store;
	    var listData = new Array();
	    var j=0;
	    var count=0;
	   
	 	
  		for(var i=0;i<ac01Store.data.length;i++){
  		    var check= ac01Store.data.itemAt(i).get('check')
  			
	        if(check==true){
	              count=parseInt(count)+1;
    	    	  listData[j]={};
  		         
  				  listData[j].eac001=ac01Store.data.itemAt(i).get('eac001');
  				  listData[j].aac003=ac01Store.data.itemAt(i).get('aac003');
  				  listData[j].aae135=ac01Store.data.itemAt(i).get('aae135');
  				  listData[j].aac156=ac01Store.data.itemAt(i).get('aac156');
  				  j++;
    	    }	
  		}
  		
  		if(count=="0"){
  		  alert("没有符合人员需要发送！");
  		  return false;
  		}
  		
  		 var gridJsonStr = Ext.util.JSON.encode(listData);
         document.all.ac01Data.value = gridJsonStr;
	 	 odin.submit(document.BusinessBatchNoticeForm,saveSuccess,failfun);
	 } 
	 function saveSuccess(response){
	 	odin.alert('保存成功',doOther); 
	 }
	 function doOther(){
	 	odin.reset();
	 }
	 
	 function query(){}
	 function compute(){}

