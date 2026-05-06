
var aac001=null;
	//////////人员搜索成功后
	function getPerInfo(response){
	 	aac001=response.aac001;
		document.all.aac001.value = aac001;
		document.all.eac001.value = response.eac001;	
		document.all.aac003.value = response.aac003;
		
		if(aac001 == null || aac001==""){
			alert('请输入人员.....');
			return false;
		}
	}
	
	function query()
	{
		
	}
	function compute()
	{
		
	}
	function save()
	{
		if(aac001==null)
		{
			alert("请先进行人员查询！");
			return;
		}
		else
		{
			odin.submit(SpecialChargesForm,saveSucc,saveFail);
		}
	}
	
	var ead001;
	function saveSucc(response)
	{
		ead001=response.data;
		//odin.confirm("保存成功，是否打印特殊费用支付凭证？",doOther,"提示");	
		alert("保存成功");
		odin.reset();
	}
	//添加了审核功能，保存后无需打印
	function doOther(btn)
    {
    	 if(btn=="ok"){
    	 	odin.billPrint("JX01051607",""," ead001 "+ead001,true);
    	 	odin.billPrint("JX01051608",""," ead001 "+ead001,true);
    	 	odin.billPrint("JX01051609",""," ead001 "+ead001,true);
    	 }
         odin.reset();
    }
	function saveFail(response)
	{
		odin.showErrorMessage(response);
	}
	
	function clear()
	{
		odin.reset();
	}
		

