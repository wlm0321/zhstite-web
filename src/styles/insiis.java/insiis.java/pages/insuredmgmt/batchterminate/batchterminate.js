/**
 * 人员批量减少VS 
 * @author 周兆巍
 */
 
    //////////////////桌面清屏/////////////////
	function clear()
	{
       	odin.reset();	
	}
	
	//////////////////校验单位的参保状态////////////////
	function checkOrgInsuresState(response)
	{
		
    	var eab001=document.all.eab001.value;
    	if(eab001!=""){    	
    	    checkOrgInsureState(eab001,checkOrgInsuresStateSuccess,checkOrgInsureStateFail);	 
    	}
	}
	/////////////////////校验单位的参保状态回调成功//////////////////////////
	function checkOrgInsuresStateSuccess(response){
	    //取与特定单位建立了委托关系的所有人员的基本信息
	    var eab001=document.all.eab001.value;
	    var checkFlag=document.all.checkFlag.value;
	    if(eab001!=""&&checkFlag==true){
	       getPersonInfoByAaz001(eab001,getPersonInfoByAaz001Success,null);
	    }
	}
	//////////////////校验单位的参保状态回调失败///////////////////////////
	function checkOrgInsureStateFail(response){
		odin.showErrorMessage(response);
		odin.reset();
	}
	function getPersonInfoByAaz001Success(response){
  		var ac01Store=Ext.getCmp("ac01").store;
  		var ac01Data=new Array(response.data.length);
  		var aae160=document.all.aae160.value;
  		var aae035=document.all.aae035.value;
  		//var date=Date.parseDate(aae035,'Y-m-d');
  		for(var i=0;i<response.data.length;i++){
  			ac01Data[i]=new Ext.data.Record({});
  			ac01Data[i].data.check=true;
            ac01Data[i].data.num=i+1;//社保编码
  			ac01Data[i].data.aae135=response.data[i].aae135;//身份证
  			ac01Data[i].data.aac001=response.data[i].aac001;//人员ID
  			ac01Data[i].data.aac003=response.data[i].aac003;//姓名
  			if(response.data[i].aae030.length=="6"){
  					response.data[i].aae030=response.data[i].aae030+"01"
  			}
  			ac01Data[i].data.aae030=Date.parseDate(response.data[i].aae030,'Ymd');//参加工作日期
  			ac01Data[i].data.aae035=aae035;//变动日期
  		} 
  		ac01Store.removeAll();
  		ac01Store.add(ac01Data);	    
	}
    //////////////////////智能获取单位信息/////////////////////////////////
    function orgSearch(){
        var rs=OrgIntelligentSearch();
    	checkOrgInsuresState(rs);
    }   		
    //////////////////根据变动类型过滤变动原因////////////////////
	function filterAae160(){
	   var aac050=document.all.aac050.value;
	   var aae160="";
	   var filter = "";
	   switch (aac050){
        case "21" : filter="aaa102>210 and aaa102<220";
        break; 
        case "22" : filter="aaa102>220 and aaa102<230";
        break;
        case "23" : filter="aaa102>230 and aaa102<240";
        break;
        case "24" : filter="aaa102>240 and aaa102<250";
        break;        
        default :   filter="aaa102>250 and aaa102<260";
        }  
	   odin.loadDataForSelectStore('aae160','AAE160',null,filter);
	   odin.setSelectValue("aae160",aae160);
	}
	///////////////改变grid中人员减少的原因//////////////////////////
	function changeAae160InGrid(){
	    var aae160=document.all.aae160.value;
	    var ac01Store=Ext.getCmp("ac01").store;
		var ac01Data=new Array(ac01Store.data.length);
  		if(aae160!=""){
	  		for(var i=0;i<ac01Data.length;i++){
	  			ac01Data[i]=new Ext.data.Record({});
	  			ac01Data[i].data.check=ac01Store.data.itemAt(i).get('check');
	  			//ac01Data[i].data.aae030=ac01Store.data.itemAt(i).get('aae030');
	  			ac01Data[i].data.aae135=ac01Store.data.itemAt(i).get('aae135');
	  			ac01Data[i].data.aac003=ac01Store.data.itemAt(i).get('aac003');	
	  			ac01Data[i].data.aac001=ac01Store.data.itemAt(i).get('aac001');
	  			ac01Data[i].data.aae160=aae160;	
	  		} 
	  		ac01Store.removeAll();
	  		ac01Store.add(ac01Data);
	  	} 	  	 	    
	}
    //////////////对时间格式的控制///////////////////
    function doChangeDate(obj,time){
       var date=new Date();
       var year=date.getYear();
       var month=date.getMonth()+1;
       var day=date.getDate();
       if(month<10){
          month="0"+month;
       }
       if(day<10){
          day="0"+day;
       }
       if(time.length<8){
          alert("参保时间格式不对，手动输时正确的格式为『19841028』！");       
          return false;
       }
	   if(obj.value.indexOf("-")==-1){
			date = Date.parseDate(obj.value,'Ymd');
	   }else{
			date = Date.parseDate(obj.value,'Y-m-d');
	   }
	   obj.value = date.format('Y-m-d');
		
    } 
	//////////////////改变grid中人员减少的时间///////////////////////
	function changeAae035InGrid(obj){
	   var opym=SysParam.opym;
	   var aae035=document.all.aae035.value;
       if(doChangeDate(obj,aae035)==false){
           document.all.aae035.value="";
       }	
       aae035=document.all.aae035.value;
  	   aae035=aae035.substr(0,4)+aae035.substr(5,2);
  	   if(parseInt(aae035)>parseInt(opym)){
	    	alert("变动日期不能大于业务期");
	    	document.all.aae035.value="";
	    	return false;
	   }        	  	    
	}
		
	//////////////////过滤掉未选中的人员////////////////////////
	function filterPersonInGrid(){
	    var ac01Store=Ext.getCmp("ac01").store;
		var ac01Data=new Array();
		var i=0;	 
 		while(i<ac01Store.data.length){   
	  			if(ac01Store.data.itemAt(i).get('check')){
	  		    	ac01Data[i]=new Ext.data.Record({});
	  		    	ac01Data[i].data.num=ac01Store.data.itemAt(i).get('num');//序号
		  			ac01Data[i].data.check=ac01Store.data.itemAt(i).get('check');		 
		  			ac01Data[i].data.aae135=ac01Store.data.itemAt(i).get('aae135');
		  			ac01Data[i].data.aac003=ac01Store.data.itemAt(i).get('aac003');			
		  			//ac01Data[i].data.aae030=ac01Store.data.itemAt(i).get('aae030');	 
		  			ac01Data[i].data.aae035=ac01Store.data.itemAt(i).get('aae035');
		  			ac01Data[i].data.aab033=ac01Store.data.itemAt(i).get('aab033');
		  			ac01Data[i].data.aac001=ac01Store.data.itemAt(i).get('aac001');
		  			ac01Data[i].data.error=ac01Store.data.itemAt(i).get('error'); 
		  			i++;		
  			    }else{
  			        ac01Store.remove(ac01Store.data.itemAt(i));
  			    } 		       
 		  }
	  	  ac01Store.removeAll();
	  	  ac01Store.add(ac01Data);	    
	}
	////////////////////保存人员批量减少///////////////////////
	function save(){
		odin.ext.getCmp('ac01').stopEditing(); 
      	odin.getGridJsonData("ac01");  
      	odin.msg="批量减少中.....";   
    	odin.submit(document.batchTerminateForm_ins,saveSuccess,null);	      
	}
    function saveSuccess(response)
    {
  		odin.alert('保存成功',doOther); 		
    }
    function doOther(btn)
    {
         odin.reset();
    }
	///////////////变动时间付初值//////////////////////
	function insertAae035(){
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
       var time=yy+"-"+mm+'-'+date.getDate();
       document.all.aae035.value=time;
	}
    //////////////对时间格式的控制///////////////////
    function doChangeDate(obj,time){
       var date=new Date();
       var year=date.getYear();
       var month=date.getMonth()+1;
       var day=date.getDate();
       if(month<10){
          month="0"+month;
       }
       if(day<10){
          day="0"+day;
       }
       if(time.length<8){
          alert("参保时间格式不对，手动输时正确的格式为『19841028』！");       
          return false;
       }
       if(obj.value.indexOf("-")>-1){
           time=time.substr(0,4)+""+time.substr(5,2)+""+time.substr(8,2);
       } 
//       var dateValue=year+""+month+""+day; 
//       if((time-dateValue>0)==true){
//          alert("参保时间不能大于当前日期！");
//          return false;
//       }       
	   if(obj.value.indexOf("-")==-1){
			date = Date.parseDate(obj.value,'Ymd');
	   }else{
			date = Date.parseDate(obj.value,'Y-m-d');
	   }
	   obj.value = date.format('Y-m-d');
		
    } 
    
     //////////////////////盘片导入//////////////////////////////
     function  excuteExcel()
	 {
		var gridData=readExcel("3");
 		var ac01Store=Ext.getCmp("ac01").store;
  		var ac01Data=new Array();
  		var aab033=document.all.aab033.value;
        if(gridData!=null){
	  		for(var i=1;i<gridData.length;i++){
	  			ac01Data[i-1]=new Ext.data.Record({}); 
	            ac01Data[i-1].data.check=true;
	            ac01Data[i-1].data.num=gridData[i][0];//序号
                ac01Data[i-1].data.aac003=gridData[i][1];//姓名
	  			ac01Data[i-1].data.aae135=gridData[i][2];//身份证
	  			ac01Data[i-1].data.aab033=aab033;//征收方式	
	  		}  		
	  		ac01Store.removeAll();
	  		ac01Store.add(ac01Data); 
        }
        odin.getGridJsonData("ac01"); 
        var ac01Data=document.all.ac01Data.value;
        var aaz001=document.all.aaz001.value;
        checkPersonBatchInsure(ac01Data,aaz001,checkPersonBatchInsureSuccess,failfun);  
	 }
	 
	 
	 /////////////////////校验批量导入的人员信息回调成功///////////////////////////////
	 function checkPersonBatchInsureSuccess(response){
	 	var ac01Store=Ext.getCmp("ac01").store;
  		var ac01Data=new Array(response.data.length);
  		var aae035=document.all.aae035_str.value;
		var date=Date.parseDate(aae035,'Y-m-d');
		var aab033=document.all.aab033.value;
  		for(var i=0;i<response.data.length;i++){
  			ac01Data[i]=new Ext.data.Record({}); 	
            ac01Data[i].data.check=response.data[i].check;
            ac01Data[i].data.num=ac01Store.data.itemAt(i).get('num');//序号
            ac01Data[i].data.aac003=response.data[i].aac003;//姓名
  			ac01Data[i].data.aae135=response.data[i].aae135;//身份证
  			ac01Data[i].data.aae035=date;//变动日期
  			ac01Data[i].data.aab033=aab033;//征收方式
  			ac01Data[i].data.error=response.data[i].error;
  		}  		
  		ac01Store.removeAll();
  		ac01Store.add(ac01Data); 	 	
	 }
	 ////////////////////////回调失败////////////////////
	 function failfun(response){
	 	odin.showErrorMessage(response);
	 } 
	 //////////////////改变征收方式//////////////////////
	 function changeAab033(){
	 	var aab033=document.all.aab033.value;
	    var ac01Store=Ext.getCmp("ac01").store;
		var ac01Data=new Array(ac01Store.data.length);
  		if(aab033!=""){
	  		for(var i=0;i<ac01Data.length;i++){
	  			ac01Data[i]=new Ext.data.Record({});
	  			ac01Data[i].data.check=ac01Store.data.itemAt(i).get('check');
	  			ac01Data[i].data.num=ac01Store.data.itemAt(i).get('num');
	  			ac01Data[i].data.aac001=ac01Store.data.itemAt(i).get('aac001');
	  			ac01Data[i].data.aae135=ac01Store.data.itemAt(i).get('aae135');
	  			ac01Data[i].data.aac003=ac01Store.data.itemAt(i).get('aac003');	
	  			ac01Data[i].data.error=ac01Store.data.itemAt(i).get('error');		
	  			ac01Data[i].data.aae035=ac01Store.data.itemAt(i).get('aae035');	
	  			ac01Data[i].data.aab033=aab033;	
	  		} 
	  		ac01Store.removeAll();
	  		ac01Store.add(ac01Data);
	  	}		  	  	    
	} 
	
	
	function query(){} 
    function compute(){}
    
    
    /////////////////////选中标记///////////////////////////	
    var num=1;
    function changeFlag(){
       num++;
	   if(num%2==0){
	      document.all.checkFlag.value=true;
	      var eab001=document.all.eab001.value;
	      if(eab001!=""){
	         getPersonInfoByAaz001(eab001,getPersonInfoByAaz001Success,null);
	      }
	      return;
	   }else{
	   	  document.all.checkFlag.value=false;
	   	  var ac01Store=Ext.getCmp("ac01").store;
	   	  ac01Store.removeAll();
	   }
    } 
    ///////////////////////选中标记////////////////////////////////////
    var number=1;
	function changeBackMoney(){
       number++;
	   if(number%2==0){
	      document.all.check.value=true;
	      return;
	   }else{
	   	  document.all.check.value=false;
	   }		
	}
	 
	       

