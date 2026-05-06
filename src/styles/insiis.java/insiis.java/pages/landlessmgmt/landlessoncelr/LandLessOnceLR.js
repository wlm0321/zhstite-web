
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
		  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/landlessmgmt/landlessoncelr/GetPersonJbInfoAction.do?method=getPersonJbInfo',
			  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
		}
	
	function findInfoFail(response){
		odin.showErrorMessage(response);
		odin.reset();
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
		document.all.eaa082.value=response.data.eaa082;
		document.all.eaa083.value=response.data.eaa083;
		document.all.ylqsbjf.value=response.data.ylqsbjf; 
//		  if(response.data.bac150=="F"){
//			document.getElementById("fl1").style.visibility = "visible";
//			document.getElementById("qtl").style.visibility = "hidden";  
//			document.all.sbjfbz.value=response.data.sbjfbz; 
//			document.all.jtcz_1.value=response.data.jtcz_1;
//			bzdbzgrtcsum(); 
//		}else{
			document.getElementById("qtl").style.visibility = "visible"; 
			document.getElementById("fl1").style.visibility = "hidden";  
			document.all.sbjfbzje.value=response.data.sbjfbzje; 
			document.all.jtcz_3.value=response.data.jtcz_3; 
			bzdbzgrtcsum1();
//		}   
	}
	
	
	function bzdbzgrtcsum(){
		var czbt   =document.all.czbt.value;
		var jtcz_0 =document.all.jtcz_0.value;
		var sbjfbz =document.all.sbjfbz.value;
		var jtcz_1 =document.all.jtcz_1.value; 
		document.all.bzdbzgrtc.value = parseFloat(jtcz_0) + parseFloat(czbt);
		document.all.ycxtcbc.value   =  parseFloat(sbjfbz) + parseFloat(jtcz_1);
	}

	function bzdbzgrtcsum1(){
		var sbjfbzje   =document.all.sbjfbzje.value;
		var jtcz_3 =document.all.jtcz_3.value;
		var ylqsbjf =document.all.ylqsbjf.value; 
		document.all.ycxtc.value = parseFloat(sbjfbzje) + parseFloat(jtcz_3)-parseFloat(ylqsbjf); 
	}
	//清屏
function clear(){
       	odin.formClear(document.LandLessOnceLRFrom);	
	}
 
 function save(){  
 	   odin.submit(document.LandLessOnceLRFrom,saveInfoSuccess,saveInfofail);

 }

 function saveInfoSuccess(){  
	 alert("保存成功！");
     odin.reset();
   }
 
 function saveInfofail(){
 	odin.reset();
 }
   
   
 function heimingdan(){
	    var flag = document.all.flag.value;
	    if(flag =='1')
	    {  
	      document.getElementById("kb53_div").style.visibility = "visible"; ;
	      odin.ext.getCmp("aae031").disable();
	      document.getElementById("aae031").value="";
	    }
	    else if(flag='2')
	    {  
	      odin.ext.getCmp("aae031").enable();
	      document.getElementById("kb53_div").style.visibility = "hidden"; 
	    }
	    
	  }


