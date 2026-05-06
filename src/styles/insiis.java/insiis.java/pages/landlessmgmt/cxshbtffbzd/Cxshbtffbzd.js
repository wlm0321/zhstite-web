	function findPersonInfo(response){
		//alert("123");
		var aac001=response.aac001;
		if(aac001!=""){
			getPersonJbInfo(aac001,findInfoSuccess,findInfoFail);   
		}
	}
	function getPersonJbInfo(aac001,succfun,failfun,asynchronous,isMask){
		  var ODA_TRANSMIT_OBJECT = {};
		  ODA_TRANSMIT_OBJECT.aac001 = aac001;
		  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/landlessmgmt/cxshbtffbzd/GetPersonJbInfoAction.do?method=getPersonJbInfo',
			  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
		} 
	
	function findInfoFail(response){
		odin.showErrorMessage(response);
		odin.reset();
	}
	
	
	function aae041_change(response){
		
		var aae042_year = parseInt(new Date().getYear());
		var aae042_month = parseInt(new Date().getMonth()+1); 
		
		var nowtime = aae042_month+aae042_year*100;
		var aae041 = document.all.aae041.value;
		var eic112 = document.all.eic112.value;
		if(nowtime>aae041){
		var year1 = parseInt(aae041.substring(0,4));  
		var month1 = parseInt(aae041.substring(4,6));  
		//通过年,月差计算月份差
		months = (parseInt(aae042_year) - parseInt(year1)) * 12 + (parseInt(aae042_month) - parseInt(month1)) + 1;
		document.all.bfys.value = months;
		document.all.bfje.value = parseFloat(months) * parseFloat(eic112);
	   }else{
		   document.all.bfys.value = 0; 
		   document.all.bfje.value = 0;
	   }
	}
	
	
	function findInfoSuccess(response){
		//alert("123");
		document.all.aaz001.value=response.data.aaz001;
		document.all.aaz159.value=response.data.aaz159; 
		document.all.bac150.value=response.data.bac150;  
		document.all.aaz289.value=response.data.aaz289;
		document.all.aaz157.value=response.data.aaz157;
		document.all.aac001.value=response.data.aac001;
		document.all.aac003.value=response.data.aac003;
		document.all.aae135.value=response.data.aae135; 
		document.all.eic112.value=response.data.eic112;
		document.all.aae041.value=response.data.aae041;
		document.all.aae042.value=response.data.aae042;
		document.all.eaa082.value=response.data.eaa082;
		document.all.eaa083.value=response.data.eaa083;
		document.all.eac149.value=response.data.eac149;
		document.all.bfje.value=response.data.bfje;
		document.all.bfys.value=response.data.bfys; 
		odin.setSelectValue("aae145",response.data.aae145); 
		odin.setSelectValue("aae008",response.data.aae008); 
		document.all.aae010.value=response.data.aae010;
		document.all.aae009.value=response.data.aae009;
	}
	 
	//清屏
function clear(){
       	odin.formClear(document.CxshbtffbzdFrom);	
	}
 
 function save(){  
 	   odin.submit(document.CxshbtffbzdFrom,saveInfoSuccess,saveInfofail);

 }

 function saveInfoSuccess(response){ 
 
	 var sfdy = response.data.sfdy; 
		if(sfdy="1"){ 
			report7(response.data.aac003,
				      'report7',
				      response.data.aac147,//身份证
				      response.data.djnum,//单据号
				      response.data.aac003,//姓名
				      response.data.aac004,//性别
				      response.data.aae006,//地址
				      response.data.aaf013,//镇
				      response.data.aaf030,//社区
				      response.data.aac067,//电话
				      response.data.bab110,//征地时间
				      response.data.bac032,//县市区
				      response.data.eae007a,//
				      response.data.eae007b,//
				      response.data.aae010kh,//
				      response.data.aae008,//
				      response.data.aae010,//
				      ""// 
				      );  
		} 
	 alert("保存成功！");
     odin.reset();
   }
 
 function saveInfofail(){
 	odin.reset();
 }
   
   
 


