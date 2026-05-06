/**
 * 人员特殊属性变更JS
 * @author 周兆巍
 */
 
     /////////////////////////////校验人员的基本信息//////////////////////
     var aac001,time;
     function getPersonInfo(response){
     	aac001=response.aac001;
     	var eac001=response.eac001;
     	var aac003=response.aac003;
     	document.all.aac001.value=aac001;
     	document.all.eac001.value=eac001;
     	document.all.aac003.value=aac003;
     	getPersonnelProperty(aac001,getPersonnelPropertySuccess,failfun);
     }
     /////////////////////获取人员特殊属性回调成功/////////////////////////
     function getPersonnelPropertySuccess(response){ 
     	if(response.data.aac019!=""){
     		odin.setSelectValue("aac019",response.data.aac019);//特殊工种
     	}
     	if(response.data.eac076!=""){
     		odin.setSelectValue("eac076",response.data.eac076);//特殊人员类别
     	}
     	if(response.data.eac065!=""){
     		document.all.eac065.value=response.data.eac065;//特殊工种月数
     	}
     	if(response.data.aac013!=""){
     		odin.setSelectValue("aac013",response.data.aac013);//用工性质 
     	}
     	if(response.data.aaa152!=""){
     		odin.setSelectValue("aaa152",response.data.aaa152);//军转级别
     	}
     	if(response.data.aac022!=""){
     		document.all.aac022.value=response.data.aac022; //军龄
     	}
     	if(response.data.aaa154!=""){
     		odin.setSelectValue("aaa154",response.data.aaa154);//荣誉级别
     	}
     	if(response.data.aaa054!=""){
     	    var aaa054=response.data.aaa054;
     	    if(aaa054.length==6){
	  		   aaa054=aaa054.substr(0,4)+"-"+aaa054.substr(4,2);
	   	    }
	    	document.all.aaa054.value=aaa054;//荣誉时间
     	}     	     	     	     	     	    	
     	if(response.data.eac075!=""){
            odin.setSelectValue("eac075",response.data.eac075);//公务员标记
     	}  		
     	if(response.data.eac078!=""){
            odin.setSelectValue("eac078",response.data.eac078); //建国前老工人
     	} 		
     	if(response.data.eac077!=""){
            odin.setSelectValue("eac077",response.data.eac077); //二乙
     	} 		
     	if(response.data.aaa179!=""){
            odin.setSelectValue("aaa179",response.data.aaa179); //从业状态	
     	} 
     	if(response.data.eac113!=""){
            odin.setSelectValue("eac113",response.data.eac113); //从业状态	
     	} 	
     	if(response.data.eac115!=""){
            odin.setSelectValue("eac115",response.data.eac115); //从业状态	
     	} 					    
	}
	/////////////////////回调失败//////////////////////////////
	function failfun(response){
		odin.showErrorMessage(response);
		//odin.reset();
	}
    //////////////////桌面清屏/////////////////
	function clear()
	{   
        odin.reset();
	}
	
	////////////////////保存////////////////////////////	
	function save(){
		if(aac001!=""){
			odin.submit(document.propertyAlterForm_insure,saveSuccess,failfun);
		}
		
	}
	////////////////////保存成功后回调成功////////////////////////////
	function saveSuccess(response){
		odin.alert('保存成功',doOther);
	}
	function doOther(btn)
    {
       odin.reset();
    }
	/////////////////////激活荣誉时间///////////////////////////
	function fiterAaa054(){	  
	  var aaa154=document.all.aaa154.value;
	  if(aaa154!="000"){
	      odin.ext.getCmp('aaa054').enable();
	  }
	  else{
	      odin.ext.getCmp('aaa054').disable();
	  }
	}
	////////////////////荣誉时间修改////////////////////////
    function changeAaa054(obj){
       var aaa054=document.all.aaa054.value;
       if(controlDate(obj,aaa054.length)==false){
           document.all.aaa054.value="";
       }
    }
    
    function query(){}
    function compute(){}
    
    ///////////////修改荣誉时间/////////////////////////
    function changeAaa054(obj){
       if(obj.value.indexOf("-")==-1){
			date = Date.parseDate(obj.value,'Ym');
	   }else{
			date = Date.parseDate(obj.value,'Y-m');
	   }
	   obj.value = date.format('Y-m');   	
    }

