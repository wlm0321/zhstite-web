/**
 * 单位批量参保登记
 * @author 周兆巍
 */
    /////////////////获取地税接口单位基本信息////////////////////////
    function query(){

    }
    
    ////////////////////////////////////////////////////////////
    function compute(){}
    
    //////////////////////盘片导入//////////////////////////////
    function  excuteExcel()
	{
		var gridData=readExcel("1");
 		var ab01Store=Ext.getCmp("ab01").store;
  		var ab01Data=new Array();
        if(gridData!=null){
        	document.all.count.value=gridData.length-1;
	  		for(var i=1;i<gridData.length;i++){
	  			ab01Data[i-1]=new Ext.data.Record({}); 
	            ab01Data[i-1].data.check=true;
                ab01Data[i-1].data.aab030=gridData[i][0];
	  		}  		
	  		ab01Store.removeAll();
	  		ab01Store.add(ab01Data); 
	  		odin.getGridJsonData("ab01");
	  		var ab01Data=document.all.ab01Data.value;
	  		checkBatchTerminate(ab01Data,checkBatchTerminateSuccess,null,true,true);
        }
	}

	/////////////////////校验成功/////////////////////////
	function checkBatchTerminateSuccess(response){
		var ab01Store=Ext.getCmp("ab01").store;
  		var ab01Data=new Array(response.data.length); 
  		for(var i=0;i<response.data.length;i++){
  			ab01Data[i]=new Ext.data.Record({});
  			ab01Data[i].data.check=response.data[i].check;	
  			ab01Data[i].data.eab001=response.data[i].eab001;//单位编码
  			ab01Data[i].data.aaz001=response.data[i].aaz001;//组织ID
  			ab01Data[i].data.aab030=response.data[i].aab030;//税号
  			ab01Data[i].data.aae044=response.data[i].aae044;//组织名称
  			ab01Data[i].data.error=response.data[i].error;//错误信息
  		}
  		ab01Store.removeAll();
  		ab01Store.add(ab01Data);
	}

    ///////////////////////清屏///////////////////////
    function clear(){
    	odin.reset();
    }  
    
    function save(){
    	odin.msg="正在批量注销单位....";
    	odin.ext.getCmp('ab01').stopEditing();
  	    odin.getGridJsonData("ab01");    	    
    	odin.submit(document.batchTerminateForm_org,saveSuccess,saveFail);   	
    }     
    function saveSuccess(){
    	odin.alert("批量注销成功！",doOther);
    }
    function saveFail(response){
    	odin.showErrorMessage(response);
    }
    function  doOther(){
    	odin.reset();
    }
    ///////////////缴费截止日期付初值//////////////////////
	function insertTime(){
       var aae035=""+SysParam.opym;
       var mm=aae035.substr(4,2);
       var yy=aae035.substr(0,4);
       //alert(aae035   +   "，该月最后一天是"   +   date.toLocaleDateString()); 
       if(mm=='01'){
       	  yy=yy-1;
       	  mm="12";
       }else{
       	  mm=mm-1;
       	  if(mm<10){
       	  	mm="0"+mm;
       	  }	  
       } 
       var date=Date.parseDate(''+yy+''+mm,'Ym'); 
       date.setMonth(date.getMonth()+1);   
       date.setDate(0);
       var time=yy+""+mm+""+date.getDate();
       document.all.jfjzrq.value=time;
    }
    
	/////////////////////获取未选中的单位税号和错误信息///////////////////
	function filterOrgInGrid(){
		odin.msg="正在过滤单位....";
		odin.getGridJsonData("ab01"); 
		var ab01Data=document.all.ab01Data.value;
		getCanNotTerminateOrgInfo(ab01Data,getCanNotTerminateOrgInfoSuccess,null,true,true);
	}
	/////////////////////获取未选中的单位税号和错误信息////////////////////
	function getCanNotTerminateOrgInfoSuccess(response){
		var ab01Store=Ext.getCmp("ab01").store;
  		var ab01Data=new Array(response.data.length); 
  		for(var i=0;i<response.data.length;i++){
  			ab01Data[i]=new Ext.data.Record({});
  			ab01Data[i].data.check=false;	
  			ab01Data[i].data.eab001=response.data[i].eab001;//单位编码
  			ab01Data[i].data.aaz001=response.data[i].aaz001;//组织ID
  			ab01Data[i].data.aab030=response.data[i].aab030;//税号
  			ab01Data[i].data.aae044=response.data[i].aae044;//组织名称
  			ab01Data[i].data.error=response.data[i].error;//错误信息
  		}
  		ab01Store.removeAll();
  		ab01Store.add(ab01Data);		
	}    
	function expExcelInGrid(){
		expExcel("ab01");
	}

