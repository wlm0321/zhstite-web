/**
 * 退休人员工伤中断模块
 * @author 周兆巍
 */

	///////////////变动时间付初值//////////////////////
	function insertAae035(){
       var aae035=""+SysParam.opym;
       var mm=aae035.substr(4,2);
       var yy=aae035.substr(0,4);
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
       document.all.aae035.value=time;
       var date=new Date(""+SysParam.sysdate);
       document.all.date.value=date.format('Y-m-d');
	}
    ///////////////////////清屏////////////////////////
    function clear(){
    	odin.reset();
    }
    ////////////////////获取需要中断的男性人员信息/////////////////////
    function getManInjureNeedTerminate(){
	    getPersonInjureNeedTerminate("1",getManInjureNeedTerminateSuccess,null,true,true);
	}

    ////////////////////获取需要中断的女性人员信息/////////////////////
    function getWomanInjureNeedTerminate(){
	    getPersonInjureNeedTerminate("2",getWomanInjureNeedTerminateSuccess,null,true,true);	 
	}
	
	function getManInjureNeedTerminateSuccess(response){
		document.all.countmen.value=response.data.length;
		
		var manStore=Ext.getCmp("men").store;
  		var manData=new Array(response.data.length); 
  		for(var i=0;i<response.data.length;i++){
  			manData[i]=new Ext.data.Record({});
            manData[i].data.check=true;
            manData[i].data.aac001=response.data[i].aac001;
            manData[i].data.aaz001=response.data[i].aaz001;
            manData[i].data.aac003=response.data[i].aac003;
            manData[i].data.aae135=response.data[i].aae135;
            manData[i].data.aae044=response.data[i].aae044;
  		}  		
  		manStore.removeAll();
  		manStore.add(manData);  
  		getWomanInjureNeedTerminate();		
	}
	function getWomanInjureNeedTerminateSuccess(response){
		document.all.countwomen.value=response.data.length;
		var womanStore=Ext.getCmp("women").store;
  		var womanData=new Array(response.data.length); 
  		for(var i=0;i<response.data.length;i++){
  			womanData[i]=new Ext.data.Record({});
            womanData[i].data.check=true;
            womanData[i].data.aac001=response.data[i].aac001;
            womanData[i].data.aaz001=response.data[i].aaz001;
            womanData[i].data.aac003=response.data[i].aac003;
            womanData[i].data.aae135=response.data[i].aae135;
            womanData[i].data.aae044=response.data[i].aae044;
  		}  		
  		womanStore.removeAll();
  		womanStore.add(womanData); 		
	}
	
    function save(){
        odin.ext.getCmp('men').stopEditing();
  	    odin.ext.getCmp('women').stopEditing();  
  	    odin.getGridJsonData("men"); 
  	    odin.getGridJsonData("women");   
    	odin.submit(document.retireInjureTerminateForm_ins,saveSuccess,null);
    }
    
    function saveSuccess(){
    	odin.alert("保存成功",clear);
    }

