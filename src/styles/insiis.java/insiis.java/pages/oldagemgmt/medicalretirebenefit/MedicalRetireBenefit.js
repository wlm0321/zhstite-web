	  
    /**
	 * 搜索条选择的时候调用的方法
	 */
	function doSelect(record){
		document.all.thisForm.reset();
		//人员ID
		document.all.aac001.value = record.aac001;
	 
		document.all.aac004.value = record.aac004;
		var aac001 = document.all.aac001.value;
		basicVerify(aac001,doVerifySucc,doVerifyFail);
	}
	
	function doVerifySucc(response){
		//alert(response.data.aaz289);
		odin.setSelectValue("ekc009",response.data.ekc009);//原医疗人员类别
		odin.setSelectValue("aaz289",response.data.aaz289);
        	document.all('aaz289_combo').readOnly = true;	    
			odin. setComboReadOnly ('aaz289',true);
		
 
		var filter = "";
		if(response.data.aaz289=='2001'||response.data.aaz289=='2003'){//基本医疗保险统帐二
		 odin.setSelectValue("aaz289o",'2002');//退休后征缴规则
		  document.all.aaz289_o.value='2002';
	 	document.all('aaz289o_combo').readOnly = true;	    
 		odin. setComboReadOnly ('aaz289o',true);	
		}else 
		if(response.data.aaz289=='2004' ){//基本医疗保险统帐一
		 odin.setSelectValue("aaz289o",'2005');
		  document.all.aaz289_o.value='2005';
		document.all('aaz289o_combo').readOnly = true;	    
 		odin. setComboReadOnly ('aaz289o',true);	
		 	 
		}else 
		if(response.data.aaz289=='2006'||response.data.aaz289=='2008' ){//基本医疗保险单统
		 odin.setSelectValue("aaz289o",'2007');
		   document.all.aaz289_o.value='2007';
		 	 	document.all('aaz289o_combo').readOnly = true;	    
 		odin. setComboReadOnly ('aaz289o',true);	
		 
		}else 
		if(response.data.aaz289=='2009'  ){//直管统帐二
	 
		filter =" aaa102 in ( '2010','2015')";
//		document.all('aaz289o_combo').readOnly = false;	    
//			odin. setComboReadOnly ('aaz289o',false);	
 	odin.loadDataForSelectStore('aaz289o','AAZ289',null,filter);	
	
  			 
		}else 
		if(response.data.aaz289=='2013'  ){//直管统帐一
		document.all.zhiguan.value='1';
			 	document.all('aaz289o_combo').readOnly = true;	    
 		odin. setComboReadOnly ('aaz289o',true);	
			 odin.setSelectValue("aaz289o",'2014');
			  document.all.aaz289_o.value='2014';
		}else 
		if (response.data.aaz289=='2011' ){
				 	document.all('aaz289o_combo').readOnly = true;	    
 		odin. setComboReadOnly ('aaz289o',true);	
			odin.setSelectValue("aaz289o",'2011');
			 document.all.aaz289_o.value='2011';
		}else{
			alert("改人员在职状态不正常");
		}
			
  			
		// odin.loadDataForSelectStore('aaz289_o','AAZ289',null,filter);	
		document.all.eae007.value = response.data.eae007;//享受开始年月
		document.all.ekc008.value = response.data.ekc008;//医保基数
		document.all.aic162s.value = odin.Ajax.formatDate(response.data.aic162);		
		
		document.all.aaz001.value = response.data.aaz001;
		 document.all.aab001.value = response.data.aab001;
		// alert(response.data.aab004);
		 document.all.aab004.value = response.data.aab004;
		
		document.all.ekc002.value = response.data.ekc002;//累计医保缴费月数
		var ekc002 = document.all.ekc002.value;
		if(ekc002==null||ekc002==""){
			document.all.ekc002y.value = 0;
			document.all.ekc002m.value = 0;		
		}else{
			document.all.ekc002y.value = parseInt(parseInt(ekc002)/12);
			document.all.ekc002m.value = parseInt(ekc002)%12;
		}
		
		var aic162s = document.all.aic162s.value; 
		var aic162ss = aic162s.replace("-","");
		var aic162sss = aic162ss.substring(0,6);
		document.all.flag.value=response.data.flag; //0  ac20  1 ac25
// 		if(aic162sss >= 200807){
//			if(document.all.ekc002y.value < 25){
//				if(!confirm("该人员医保缴费年限不足，不符合医保退休条件!"+"\n"+"继续操作点 “确定”")){
//	      			odin.reset();
//	      			return;
//	    		}	
//			}
//		}else{
//			var aac004 = document.all.aac004.value;
//			if(aac004 == "1"){//男
//				if(document.all.ekc002y.value < 30){
//					if(!confirm("该人员医保缴费年限不足，不符合医保退休条件!"+"\n"+"继续操作点 “确定”")){
//	      				odin.reset();
//	      				return;
//	    			}	
//				}
//			}
//			
//			if(aac004 == "2"){//女
//				if(document.all.ekc002y.value < 25){
//					if(!confirm("该人员医保缴费年限不足，不符合医保退休条件!"+"\n"+"继续操作点 “确定”")){
//	      				odin.reset();
//	      				return;
//	    			}	
//				}
//			}
//		}
	
	
	
	}
	  function getInfo(record,index){
	   
  //alert(record.get('key'));
	document.all.aaz289_o.value=record.get('key'); 
	// alert(document.all.aaz289_o.value);
		 
}
 
	
	function doVerifyFail(response){
		odin.showErrorMessage(response);
		odin.reset();
	}
	
	/**
	 * 做保存的JS调用，保存数据的方法调用
	 */
	function save(){
		
		
		
		if(document.all('aaz289_o').value.replace(/(^\s*)|(\s*$)/g, "").length<1){
			alert("退休后征缴参数类别不能为空");
			return;
		}
		//alert(document.all('aaz289_o_combo').value);
		var aac001 = document.all.aac001.value;
		if(aac001 == null || aac001 == ""){
    		odin.alert("必须先选定人员！");
    		return;
    	}	
		odin.submit(medicalRetireBenefitForm,doSuccess,null);
	}	
	
	/**
	 * 保存成功之后的回调函数
	 */
	function doSuccess(){
  		 alert("保存成功");
  		odin.reset();
  	}
    
    function doReset(){
    	odin.reset();
    }
    
    function aic162sChange(obj){
    	var aic162 = document.all.aic162s.value; 
    	if(aic162 == null || aic162 == ""){
    		return; 
    	}
    	if(controlDate(obj,aic162.length) == false){
    		document.all.aic162s.value = "";
    		document.all.eae007.value = "";
    		return;
    	}	
    	
    	var aic162s = document.all.aic162s.value; 
		var aic162ss = aic162s.replace("-","");
		var aic162sss = aic162ss.substring(0,6);
		document.all.eae007.value = Date.addMonthYM(aic162sss,1);
		
		if(aic162sss >= 200807){
			if(document.all.ekc002y.value < 25){
				if(!confirm("该人员医保缴费年限不足，不符合医保退休条件!"+"\n"+"继续操作点 “确定”")){
	      			odin.reset();
	      			return;
	    		}	
			}
		}else{
			var aac004 = document.all.aac004.value;
			if(aac004 == "1"){//男
				if(document.all.ekc002y.value < 30){
					if(!confirm("该人员医保缴费年限不足，不符合医保退休条件!"+"\n"+"继续操作点 “确定”")){
	      				odin.reset();
	      				return;
	    			}	
				}
			}
			if(aac004 == "2"){//女
				if(document.all.ekc002y.value < 25){
					if(!confirm("该人员医保缴费年限不足，不符合医保退休条件!"+"\n"+"继续操作点 “确定”")){
	      				odin.reset();
	      				return;
	    			}	
				}
			}
		}
    }
    
    function eae007Change(){
    	var eae007 = document.all.eae007.value;
    	if(eae007.length != 6){
    		odin.alert("请输入正确格式的时间！例如：200805");
    		document.all.eae007.value = "";
    		return;
    	}
    }
    
    function doChange(response){
    	document.all.aaz001.value=response.data.aaz001;	
    }
    
    function ekc002Change(){
    	
    	var ekc002y = document.all.ekc002y.value;
		var ekc002m = document.all.ekc002m.value;
		if(ekc002y != null && ekc002y != "" && ekc002m != null && ekc002m != ""){
    		var ekc002 = parseInt(ekc002y)*12 + parseInt(ekc002m);
    		document.all.ekc002.value = ekc002;
    	}
    	if((ekc002y == null || ekc002y == "") && ekc002m != null && ekc002m != ""){
    		var ekc002 = parseInt(ekc002m);
    		document.all.ekc002.value = ekc002;
    	}
    	
    }
    function doTab(obj){
    	return;
	if(window.event.keyCode == "0x09"){
		//doTime(obj);
	}
}


