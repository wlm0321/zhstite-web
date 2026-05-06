	  
	var canSave = false; 
	    
	function openPersonInfoQuery(){
		var rs=window.showModalDialog(contextPath+"/pages/ruralmgmt/common/PersonInfoQuery.jsp",null,"help:no;status:no;dialogWidth:50;dialogHeight:35");
		if(rs){
			document.all.eac001.value=rs.eac001;
			eac001Change();
		}
	}    
	
	function eac001Change(){
		
		var eac001 = document.all.eac001.value;
		if(eac001 == null || eac001 == "" || eac001.length < 2){
			return;
		}
		
		var temp = checkIsNum(eac001);
		if(temp == '0' || temp == 0){	
			personInfoSearchByName(eac001,personInfoSearchByNameSucc,personInfoSearchFail);
		}else{
			personInfoSearch(eac001,personInfoSearchSucc,personInfoSearchFail);
		}
	}    
	    
	function personInfoSearchSucc(response){
		//人员ID
		document.all.aac001.value = response.data.aac001;
		//单位名称
		document.all.aae044.value = response.data.aae135;
		//人员姓名
		document.all.aac003.value = response.data.aac003;
		//出生日期
		document.all.aac006s.value = response.data.aac006s;
		document.all.aac006.value = response.data.aac006;
		//性别
		odin.setSelectValue("aac004",response.data.aac004);
		
		//支付方式默认为:社保直接发放
		odin.setSelectValue("aae145","0");
		aae145Change();
		
		canSave = false; 
		
		var aac001 = document.all.aac001.value;
		basicVerify(aac001,basicVerifySucc,basicVerifyFail);
		
	}
	
	function personInfoSearchByNameSucc(response){
		if(response.data.length == 1){
			//人员ID
			document.all.aac001.value = response.data[0].aac001;
			//社保编码
			document.all.eac001.value = response.data[0].eac001;
			//单位名称
			document.all.aae044.value = response.data[0].aae135;
			//人员姓名
			document.all.aac003.value = response.data[0].aac003;
			//出生日期
			document.all.aac006s.value = response.data[0].aac006s;
			document.all.aac006.value = response.data[0].aac006;
			//性别
			odin.setSelectValue("aac004",response.data[0].aac004);
		
			//支付方式默认为:社保直接发放
			odin.setSelectValue("aae145","0");
			aae145Change();
		
			canSave = false; 
		
			var aac001 = document.all.aac001.value;
			basicVerify(aac001,basicVerifySucc,basicVerifyFail);
		}else{
			var rs=window.showModalDialog(contextPath+"/pages/ruralmgmt/common/PersonInfoQueryByName.jsp",response.data,"help:no;status:no;dialogWidth:38;dialogHeight:22");
			
			if(rs){
				//人员ID
				document.all.aac001.value = rs.aac001;
				//社保编码
				document.all.eac001.value = rs.eac001;
				//单位名称
				document.all.aae044.value = rs.aae135;
				//人员姓名
				document.all.aac003.value = rs.aac003;
				//出生日期
				document.all.aac006s.value = rs.aac006s;
				document.all.aac006.value = rs.aac006;
				//性别
				odin.setSelectValue("aac004",rs.aac004);
		
				//支付方式默认为:社保直接发放
				odin.setSelectValue("aae145","0");
				aae145Change();
		
				canSave = false; 
		
				var aac001 = document.all.aac001.value;
				basicVerify(aac001,basicVerifySucc,basicVerifyFail);
			}else{
				odin.reset();
			}
		}
	}
	
	function personInfoSearchFail(response){
   		odin.showErrorMessage(response);
		odin.reset();
    }
	
	function basicVerifyFail(response){
   		
   		odin.showErrorMessage(response);
		odin.reset();
    
    }
    
    function basicVerifySucc(response){
    	
    	document.all.aae042.value = response.data.aae042;
    	document.all.aaz159.value = response.data.aaz159;
    
    }
	/**
	 * 根据领取人证件号获取银行账号信息
	 */
	function aae136change()
	{
		var aae136=document.all.aae136.value;
		getReciAcc(aae136,getReciAccSucc,null);
	}
	
	function getReciAccSucc(response)
	{
		//alert(response.data.aae009)
		odin.setSelectValue('aae008',response.data.aae008);
		document.all.aae010.value=response.data.aae010;
		document.all.aae009.value=response.data.aae009;
		document.all.eaz049.value=response.data.eaz049;
		
	}
	
	function aae042Change(){
		var aae042 = document.all.aae042.value;//退保年月
    		if(aae042.length != 6){
    			alert("请输入正确格式的时间！例如：200805");
    			document.all.aae042.value = "";
    			return;
    		}
    	canSave = false; 	
    }
	
	function doCount(){
		
		var aac001 = document.all.aac001.value;
		if(aac001 == null || aac001 == ""){
    		alert("必须先选定人员！");
    		return;
    	}
					
		var aae042 = document.all.aae042.value;
		if(aae042 == null || aae042 == ""){
    		alert("“退保年月”不能为空！");
    		return;
    	}
				
    	calculateBenefit(aac001,aae042,calculateSucc,calculateFail);
    						
	}
	
	function calculateFail(response){
   		odin.showErrorMessage(response);
		odin.reset();
    }
    
    function calculateSucc(response){
    	
    	document.all.eac046.value = response.data.aic165;
    	canSave = true; 		
   
    }
	
	function save(){
		var aac001 = document.all.aac001.value;
		var aae145 = document.all.aae145.value;
		if(aac001 == null || aac001 == ""){
    		alert("必须先选定人员！");
    		return;
    	}
		if(!canSave){
			alert("请先点击[计算]按钮计算待遇！");
			return;
		}
		if(aae145 == "2"){
			var aae008 = document.all.aae008.value;		
			if(aae008 == null || aae008 == ""){
    			alert("银行行号不能为空！");
    			return;
    		}	
		}
		if(aae145 == "3"){
			var eac014 = document.all.eac014.value;		
			var eac015 = document.all.eac015.value;	
			var eac016 = document.all.eac016.value;	
			if(eac014 == null || eac014 == "" || eac015 == null || eac015 == "" || eac016 == null || eac016 == ""){
				alert("收款人姓名、地址、邮编不能为空！");
    			return;
			}
		}
		odin.submit(quitInsuranceForm,doSuccess,null);
	}	
	
	function doSuccess(response){
  		alert("保存成功");
  		odin.reset();
  	}
    
    function doReset(){
    	odin.reset();
    }

    
	function aae145Change(response){
		var aae145 = document.all.aae145.value;
		if(aae145 == "0"){	//社保直接发放
			clearAll();
			document.getElementById("aaa").style.display="";
			document.getElementById("bbb").style.display="none"; 
			document.getElementById("ccc").style.display="";
			document.getElementById("ddd").style.display="";
			
		}
		if(aae145 == "1"){	//单位代发
			clearAll();
			document.getElementById("aaa").style.display="none"; 
			document.getElementById("bbb").style.display="none";
			document.getElementById("ccc").style.display="none"; 
			document.getElementById("ddd").style.display="none"; 
		}
		if(aae145 == "2"){	//银行委托发放
			clearAll();
			document.getElementById("aaa").style.display="";
			document.getElementById("bbb").style.display="none"; 
			document.getElementById("ccc").style.display="none";
			document.getElementById("ddd").style.display="none"; 
		}
		if(aae145 == "3"){	//委托邮寄发放
			clearAll();
			document.getElementById("aaa").style.display="none";
			document.getElementById("bbb").style.display=""; 
			document.getElementById("ccc").style.display="none";
			document.getElementById("ddd").style.display="none"; 
		}
		if(aae145 == "4"){	//信汇
			clearAll();
			document.getElementById("aaa").style.display="";
			document.getElementById("bbb").style.display="none"; 
			document.getElementById("ccc").style.display="none";
			document.getElementById("ddd").style.display=""; 
		}
	}
	
	function clearAll(){
		document.all.eac014.value = "";
		document.all.eac015.value = "";
		document.all.eac016.value = "";
		document.all.aae133.value = "";
		document.all.aae136.value = "";
		document.all.aae010.value = "";
		document.all.aae009.value = "";
		document.all.eaz049.value = "";
		odin.setSelectValue("aae008",""); 
		odin.setSelectValue("eae021",""); 
	}
	
	function eae021Change(){
		var eae021 = document.all.eae021.value;
		if(eae021 == "01"){
			document.all.aae133.value = document.all.aac003.value;
			document.all.aae136.value = document.all.aae135.value;
		}else{
			document.all.aae133.value = "";
			document.all.aae136.value = "";
		}
	}
	
	function checkIsNum(str){ 
  		var i,j,strTemp; 
  		strTemp="0123456789"; 
  		for (i=0;i<str.length;i++){ 
    		j=strTemp.indexOf(str.charAt(i));  
    		if (j==-1){ 
    			//说明有字符不合法 
    			return 0; 
    		} 
  		} 
		//说明合法 
		return 1; 
	}  
	

