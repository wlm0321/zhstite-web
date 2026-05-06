	function openHospitalInfoCommonQuery(){
		var rs=window.showModalDialog(contextPath+"/pages/common/openHospitalInfoCommonQueryAction.do?",null,"help:no;status:yes;dialogWidth:50;dialogHeight:30");	
		if(rs){
			document.all.akb020.value=rs.aae044;
			document.all.aaz107.value=rs.aaz107;
			odin.setSelectValue("sakb020",rs.aae044);
		}	
	}
	
	function getInfo1(record,index){
		document.all.aaz107.value=record.get('key');
		document.all.akb020.value=record.get('value');  
	}
	
	function checkRetrieAdminAudit(response)
    {	
    	var aac001;
    	aac001=response.aac001;
    	document.all.aac001.value=aac001;
    	document.all.aac003.value=response.aac003;
    	if(aac001!=""){ 
			checkPeople(aac001,checkPeopleSuccess,null);
		}
    }
    
    function checkPeopleSuccess(response){
    	if(response.data.flag==-1){ 
    		alert("该人员未享受工伤待遇，不能报销");
    		odin.reset();
		}
	}
	
	function save(){	 
		odin.submit(document.MedInjuryForm5,doSuccess,null); 
	}

	function doSuccess(response){		
  		alert("保存成功");
  		odin.billPrint("YW03010002","","ID "+response.data.ekz027,true);
  		odin.reset();
  	}
  	
  	function changeAkb081()
     {	
     	var re = /^[0-9]+.?[0-9]*$/;   //判断字符串是否为数字     //判断正整数 /^[1-9]+[0-9]*]*$/   
	    if (!re.test(document.all.akb081.value))
	    {
	        alert("请输入数字(例如:100)");
	        document.all.akb081.value="";
	        return false;
	    }
	    var akb081=document.all.akb081.value;
	    var eke084=document.all.eke084.value;
	    document.all.elc007.value=odin.round(akb081-eke084,2);
	  }
	  
	function changeElc007()
     {	
     	var re = /^[0-9]+.?[0-9]*$/;   //判断字符串是否为数字     //判断正整数 /^[1-9]+[0-9]*]*$/   
	    if (!re.test(document.all.elc007.value))
	    {
	        alert("请输入数字(例如:100)");
	        document.all.elc007.value="";
	        return false;
	    }
	  }
	  
	 function changeEke084()
     {	
     	var re = /^[0-9]+.?[0-9]*$/;   //判断字符串是否为数字     //判断正整数 /^[1-9]+[0-9]*]*$/   
	    if (!re.test(document.all.eke084.value))
	    {
	        alert("请输入数字(例如:100)");
	        document.all.eke084.value="";
	        return false;
	    }
	    var akb081=document.all.akb081.value;
	    var eke084=document.all.eke084.value;
	    document.all.elc007.value=odin.round(akb081-eke084,2);
	  }
	 
	 
	function checkInfo1(obj){
		var ake010_str=document.all.aae030.value;
        if(controlDate(obj,ake010_str.length)==false){
        	document.all.aae030.value="";
        }
		var imDTO = {};
		imDTO.aae030=document.all.aae030.value;
		imDTO.aaz107=document.all.aaz107.value;
		imDTO.aac001=document.all.aac001.value;
		if(imDTO.aac001 == "" || imDTO.aac001 == null){
			alert("请先读卡或输入社保编号！");
			odin.reset(); 
		}
		checkInfo(imDTO,checkInfoSuccess,null);
	}
	function checkInfoSuccess(response){
		if(response.data.flag==-1){
			alert("该人员就诊时间不在工伤待遇享受时间期，不能报销");
    		odin.reset();
    		return;
		}
		if(response.data.flag1==-1){
			if(!confirm("该人员在该就诊时间已存在报销记录！"+"\n"+"继续报销点 “确定”")){
  				odin.reset();
	      		return;	  
	    	}
		}		
  	}

