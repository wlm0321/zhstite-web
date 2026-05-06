	 
    /**
	 * 搜索条选择的时候调用的方法
	 */
	function doSelect(record){
		//人员ID
		document.all.aac001.value = record.aac001;
		//人员证件编码 
		document.all.aae135.value = record.aae135;
		
		document.all.aac003.value = record.aac003;
		var aac001 = document.all.aac001.value;
		getAc70Bass(aac001,getAc70BassSucc,null);

	}
	function getAc70BassSucc(response)
	{
		document.all.eac060.value=response.data.eac060;
		document.all.aac177.value=response.data.aac177;
		document.all.aac181.value=response.data.aac181;
		
		document.all.eic007_1.value=response.data.eic007;
		document.all.eac048_1.value=response.data.eac048;
		document.all.eac046_1.value=response.data.eac046;
		document.all.aac182_1.value=response.data.aac182;
		document.all.aac178_1.value=response.data.aac178;
		var aac183=response.data.aac183*(response.data.eic007/response.data.eac046)
		document.all.aac183_1.value=aac183.toFixed(2);//(round(b.aac183*(b.eic007/ b.eac046),2) )
		document.all.eic007.value=-response.data.eic007;
		document.all.eac048.value=-response.data.eac048;
		document.all.eac046.value=-response.data.eac046;
		document.all.aac182.value=-response.data.aac182;
		document.all.aac178.value=-response.data.aac178;
		document.all.aac183.value=-response.data.aac183;
		
		document.all.aac180.value=response.data.aac180;
		document.all.aac179.value=response.data.aac179;
		
		if(response.data.eae021!=null||response.data.eae021!='')
		{
			//alert(response.data.eae021)
			odin.setSelectValue("eae021",response.data.eae021);
			//alert(document.all.eae021.value)
		}
		document.all.aae133.value=response.data.aae133;
		document.all.aae136.value=response.data.aae136;
		
		if(response.data.aae008!=null||response.data.aae008!='')
		{
			odin.setSelectValue("aae008",response.data.aae008);
		}
		document.all.aae010.value=response.data.aae010;
		document.all.aae005.value=response.data.aae005;
		
		document.all.aae009.value=response.data.aae009;
		document.all.eaz049.value=response.data.eaz049;
		
		
		odin.setSelectValue("aae145","21");
		aae145Change();
	}

	
	function save()
	{
		odin.submit(document.ZbTurnsJbForm,doSuccess,null);
		
	}	
	
	/**
	 * 保存成功之后的回调函数
	 */
	function doSuccess(response){
		//alert(response.data)
  		alert("操作成功！");
  		var aac001=document.all.aac001.value;
  		odin.confirm
    	('是否打印单据？',
    		function(btn)
	    	{
	    		if(btn=="ok")
	    		{
	    			odin.billPrint("JX01010029","","aaz308 "+response.data,true);
			  		odin.billPrint("JX01010030","","aaz308 "+response.data,true);
			  		odin.billPrint("JX01010031","","aaz308 "+response.data,true);
			  		odin.billPrint("JX01010032","","aaz308 "+response.data,true);
			  		odin.billPrint("JX01010033","","aaz308 "+response.data,true);
			  		odin.billPrint("JX01010034","","aaz308 "+response.data,true);
			  		odin.billPrint("JX01010035","","aaz308 "+response.data,true);
			  		odin.reset();
	    		}
	    		else
	    		{
	    			odin.reset();
	    		}
	    	},
	    	'提示'
    	);
  		
  	}
    
  
    function doReset(){
    	odin.reset();
    }
    /**
	 * 当暂停年月改变时调用
	 */
    function eac061Change(){
    	var eac061 = document.all.eac061.value;
    	if(eac061.length != 6){
    		alert("请输入正确格式的时间！例如：200805");
    		document.all.eac061.value = "";
    		return;
    	}
    	canSave = false;
    }
    
	
	function eae021Change(){
		var eae021 = document.all.eae021.value;
		if(eae021 == "01"){
			document.all.aae133.value = document.all.aac003.value;
			document.all.aae136.value = document.all.aae135.value;
			aae136change();
		}else{
			document.all.aae133.value = "";
			document.all.aae136.value = "";
		}
	}
	
	function aae136change()
	{
		var aae136=document.all.aae136.value;
		getReciAcc(aae136,getReciAccSucc,null)
	}
	function getReciAccSucc(response)
	{
		odin.setSelectValue('aae008',response.data.aae008);
		document.all.aae009.value=response.data.aae009;
		document.all.aae010.value=response.data.aae010;
		document.all.aae005.value=response.data.aae005;
	}



