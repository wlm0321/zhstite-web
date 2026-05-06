
	//新增
	function add(){
		document.all.aaz316.value = 0;//表示缴费划账规则新增
		save();
	}
///////////显示“补缴划账规则”//////////////
    function getTransferRules(){
    	var aaz314 = document.all.aaz314.value;
    	if(aaz314==0)
    	{
    		alert("请先选择一条缴费规则");
    	}
		getTransferRulesInfo(aaz314,getTransferRulesSucc, null);
    }
//////////////显示补缴划账规则信息////////////////
	function getTransferRulesSucc(response){
		var aa49Store = Ext.getCmp('aa49').store;
		var aa49Data = new Array(response.data.length);
		for(var i = 0; i < response.data.length; i++){
			aa49Data[i] = new Ext.data.Record({});
			aa49Data[i].data.aaz316 = response.data[i].aaz316;	//划账规则ID
			aa49Data[i].data.aae041 = response.data[i].aae041; //开始年月
			aa49Data[i].data.aae042 = response.data[i].aae042; //结束年月
			aa49Data[i].data.eaa047 = response.data[i].eaa047;	//划账基数取值类型
			aa49Data[i].data.eaa048 = response.data[i].eaa048;	//划账基数
			aa49Data[i].data.eaa041 = response.data[i].eaa041;	//划账比例取值类型
			aa49Data[i].data.aaa045 = response.data[i].aaa045;	//个人划账比例
			aa49Data[i].data.eaa042 = response.data[i].eaa042;	//个人划账金额	
			aa49Data[i].data.aaa043 = response.data[i].aaa043;	//单位划账比例
			aa49Data[i].data.eaa043 = response.data[i].eaa043;	//单位划账金额
			aa49Data[i].data.aaa047 = response.data[i].aaa047;	//财政划账比例
			aa49Data[i].data.eaa044 = response.data[i].eaa044;	//财政划账金额	
			aa49Data[i].data.aaa049 = response.data[i].aaa049;	//其他一划账比例
			aa49Data[i].data.eaa045 = response.data[i].eaa045;	//其他一划账金额
			aa49Data[i].data.aaa051 = response.data[i].aaa051;	//其他二划账比例
			aa49Data[i].data.eaa046 = response.data[i].eaa046;	//其他二划账金额
			aa49Data[i].data.aae100 = response.data[i].aae100;//当前有效标志
		}
		aa49Store.removeAll();
  		aa49Store.add(aa49Data);
	}
	/////////双击显示划账规则信息/////////////
	function doubleclick()
	{
		var grid = Ext.getCmp('aa49');
		var record = grid.getSelectionModel().getSelections()[0];
		
		document.all.aaz316.value = record.data.aaz316;//划账规则ID
		document.all.aae041.value = record.data.aae041;//开始年月
		document.all.aae042.value = record.data.aae042;//结束年月
		odin.setSelectValue('eaa047', record.data.eaa047);//划账基数取值类型
		document.all.eaa048.value =  record.data.eaa048;//划账基数
		odin.setSelectValue('eaa041', record.data.eaa041);//划账比例取值类型
		document.all.aaa045.value = record.data.aaa045;	//个人划账比例
		document.all.eaa042.value = record.data.eaa042;	//个人划账金额	
		document.all.aaa043.value = record.data.aaa043;	//单位划账比例
		document.all.eaa043.value = record.data.eaa043;	//单位划账金额
		document.all.aaa047.value = record.data.aaa047;	//财政划账比例
		document.all.eaa044.value = record.data.eaa044;	//财政划账金额	
		document.all.aaa049.value = record.data.aaa049;	//其他一划账比例
		document.all.eaa045.value = record.data.eaa045;	//其他一划账金额
		document.all.aaa051.value = record.data.aaa051;	//其他二划账比例
		document.all.eaa046.value = record.data.eaa046;	//其他二划账金额
		document.all.aae100.value = record.data.aae100;//当前有效标志
	}
	//保存
	function save(){
		var aaz316 = document.all.aaz316.value;
		if(aaz316=="")
		{
			alert('如果是新增规则，请点击"新增",否则选择已有规则修改后再进行保存');
			return false;
		}
		odin.submit(document.DeferredTransferRulesForm,saveSucc,null);
	}
	
	function saveSucc(){
		alert("保存成功");
		clearTransferRules();
	}
	///////////检验缴费规则开始年月////////////
	function checkAae041(obj)
	{
		var aae041=obj.value;
		var aae041_=document.all.aae041_.value;
		var aae042_=document.all.aae042_.value;
		if(aae041!=""&&aae041!=null){
			 if(aae041.length<6){
	          alert("开始年月格式不对，手动输时正确的格式为『198410』！");
	          document.all.aae041.value="";
			  document.all.aae041.focus();
	          return false;
			 }
			 if(obj.value.indexOf("-")>-1){
	           aae041=aae041.substr(0,4)+""+aae041.substr(5,2);
			 }
			 else
			   aae041=aae041.substr(0,4)+""+aae041.substr(4,2);
			 if(aae041<aae041_||aae041>aae042_)
			 {
			 	alert('划账规则开始年月应大于等于相应补缴规则开始年月并小于等于结束年月');
			 	document.all.aae041.value='';
			 	return false;
			 }
	     obj.value=aae041;
		}
		checkAae042();
	}
	///////////检验缴费划账规则结束年月////////////
	function checkAae042()
	{
		var aae041=document.all.aae041.value;
		if(aae041==""||aae041==null){
			alert("先输入开始年月");
			document.all.aae042.value='';
			document.all.aae041.focus();
			return false;
		}
        
		var aae042=document.all.aae042.value;
		var aae042_=document.all.aae042_.value;
		if(aae042!=""&&aae042!=null){
			if(aae042.length<6){
	            alert("开始年月格式不对，手动输时正确的格式为『198410』！");
	            document.all.aae042.value="";
				document.all.aae042.focus();
	            return false;
			 }
			if(aae042.indexOf("-")>-1){
	           aae042=aae042.substr(0,4)+""+aae042.substr(5,2);
			 }
			else
			   aae042=aae042.substr(0,4)+""+aae042.substr(4,2);
			if((aae041-aae042>0)==true)
			{
				alert("结束年月不能小于开始年月");
	            document.all.aae042.value="";
				document.all.aae042.focus();
				return false;
			}
			if(aae042>aae042_)
			{
			 	alert('划账规则结束年月应大于等于相应补缴规则开始年月，小于等于结束年月');
			 	document.all.aae042.value='';
			 	return false;
			}
	     document.all.aae042.value=aae042;
		}
	}
	///////获取缴费规则名
	function getPayRulesName()
	{
		getPayRules(getPayRulesSuccess,null);
	}
	function getPayRulesSuccess(response)
	{
		odin.reSetSelectData('eaa081',response.data);
		var aaz314 = document.all.aaz314.value;
		if(aaz314>0)
		{
			odin.setSelectValue('eaa081',aaz314);
			getAaz314();
		}
	}
	function getAaz314()
	{
		odin.setSelectValue("aaa121",'');
		odin.setSelectValue("aae140",'');
		document.all.aae041_.value='';
		document.all.aae042_.value='';
		document.all.eaa081_.value='';
		odin.setSelectValue("ezd001_",'');
		var aaz314 = document.all.eaa081.value;
		document.all.aaz314.value=aaz314;
		getPayRule(aaz314,getPayRulesuccfun,null);
	}
	function getPayRulesuccfun(response)
	{
	    Ext.getCmp('mygroupbox').show();
		odin.setSelectValue("aaa121",response.data.aaa121);
		odin.setSelectValue("aae140",response.data.aae140);
		document.all.aae041_.value=response.data.aae041;
		document.all.aae042_.value=response.data.aae042;
		document.all.eaa081_.value=response.data.eaa081;
		odin.setSelectValue("ezd001_",response.data.ezd001);
		clearTransferRules();
	}
	//////////////补缴划账规则信息输入框全部置空///////////////
	function clearTransferRules()
	{
		document.all.aaz316.value = "";//划账规则ID
		document.all.aae041.value = "";//开始年月
		document.all.aae042.value = "";//结束年月
		odin.setSelectValue('eaa047', 1);//划账基数取值类型
		document.all.eaa048.value = "0";//划账基数
		odin.setSelectValue('eaa041', 1);//划账比例取值类型
		document.all.aaa045.value = "0";	//个人划账比例
		document.all.eaa042.value = "0";	//个人划账金额	
		document.all.aaa043.value = "0";	//单位划账比例
		document.all.eaa043.value = "0";	//单位划账金额
		document.all.aaa047.value = "0";	//财政划账比例
		document.all.eaa044.value = "0";	//财政划账金额	
		document.all.aaa049.value = "0";	//其他一划账比例
		document.all.eaa045.value = "0";	//其他一划账金额
		document.all.aaa051.value = "0";	//其他二划账比例
		document.all.eaa046.value = "0";	//其他二划账金额
		odin.setSelectValue('aae100', 1);//当前有效标志
		
		getTransferRules();
	}
	function clear(){
		clearTransferRules();
	}
	

