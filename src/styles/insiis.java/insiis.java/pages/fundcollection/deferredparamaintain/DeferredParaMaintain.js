
	//新增
	function add(){
		var flag = document.all.flag.value;
		if(flag==1)
			document.all.aaz316.value = 0;//表示缴费划账规则新增
		else
			document.all.aaz314.value = 0;//表示补缴缴费规则新增
	}
///////////显示“补缴缴费划账规则”//////////////
    function huazhang(){
    	var aaz314 = document.all.aaz314.value;
    	if(aaz314=="")
    	{
    		alert("请先选择一条补缴缴费规则");
    		return false;
    	}
    	document.all.flag.value=1;
	    Ext.getCmp('mygroupBox2').show();
	    Ext.getCmp('mygrid2').show();
	    Ext.getCmp('mygroupBox1').collapse();
	    Ext.getCmp('mygrid1').collapse();
		getTransferRulesInfo(aaz314,getTransferRulesSucc, null);
    }
	//////查询
	function query(){
		var aaa121 = document.all.aaa121.value;
		if(aaa121=="")
		{
			alert("请选择业务类型");
			return false;
		}
		var aae140 = document.all.aae140.value;
		if(aae140==""||aae140==null)
		{
			alert("请选择险种类型");
			return fasle;
		}
		getPayRules();
	}
	///获取所有补缴缴费规则信息
	function getPayRules()
	{
		var aaa121 = document.all.aaa121.value;
		var aae140 = document.all.aae140.value;
		getPayRulesInfo(aaa121,aae140,getPayRulesSucc, null);
	} 
//////////////显示缴费规则信息////////////////
	function getPayRulesSucc(response){
		var aa51Store = Ext.getCmp('aa51').store;
		var aa51Data = new Array(response.data.length);
		for(var i = 0; i < response.data.length; i++){
			aa51Data[i] = new Ext.data.Record({});
			aa51Data[i].data.aaz314 = response.data[i].aaz314;	//补缴规则参数ID
			aa51Data[i].data.aaa121 = response.data[i].aaa121;	//业务类型
			//var aae041 = response.data[i].aae041.toString();//开始年月
			aa51Data[i].data.aae041 = response.data[i].aae041;
				//aa51Data[i].data.aae041 = aae041.substr(0,4)+""+aae041.substr(4,2);
			//var aae042 = response.data[i].aae042.toString();//结束年月
			aa51Data[i].data.aae042 = response.data[i].aae042;
				//aa51Data[i].data.aae042 = aae042.substr(0,4)+""+aae042.substr(4,2);	
			aa51Data[i].data.aae140 = response.data[i].aae140;	//险种类型
			aa51Data[i].data.eaa006 = response.data[i].eaa006;	//缴费基数
			aa51Data[i].data.ezd001 = response.data[i].ezd001;//特殊标志
			aa51Data[i].data.eaa005 = response.data[i].eaa005;	//缴费基数取值类型
			aa51Data[i].data.eaa004 = response.data[i].eaa004;	//征缴比例取值类型
			
			aa51Data[i].data.aaa041 = response.data[i].aaa041;	//个人缴费比例	
			aa51Data[i].data.eaa007 = response.data[i].eaa007;	//个人缴费金额
			aa51Data[i].data.aaa042 = response.data[i].aaa042;	//单位缴费比例
			aa51Data[i].data.eaa010 = response.data[i].eaa010;	//单位缴费金额
			aa51Data[i].data.aaa046 = response.data[i].aaa046;	//财政划拨比例	
			aa51Data[i].data.eaa013 = response.data[i].eaa013;	//财政划拨金额
			aa51Data[i].data.aaa048 = response.data[i].aaa048;	//其他一缴费比例
			aa51Data[i].data.eaa014 = response.data[i].eaa014;	//其他一缴费金额
			aa51Data[i].data.aaa050 = response.data[i].aaa050;	//其他二缴费比例
			aa51Data[i].data.eaa040 = response.data[i].eaa040;	//其他二缴费金额
			
			aa51Data[i].data.ezd001 = response.data[i].ezd001;//特殊标志
			aa51Data[i].data.aae100 = response.data[i].aae100;//当前有效标志
		}
		aa51Store.removeAll();
  		aa51Store.add(aa51Data);
	}
	//双击显示缴费规则信息////////////////
	function doubleclick1(){
		var grid = Ext.getCmp('aa51');
		var record = grid.getSelectionModel().getSelections()[0];
		
		document.all.aaz314.value = record.data.aaz314;	//补缴规则参数ID
		odin.setSelectValue('aaa121', record.data.aaa121);//业务类型
		document.all.aae041.value = record.data.aae041;	//开始年月
		document.all.aae042.value = record.data.aae042;	//结束年月
		odin.setSelectValue('aae140', record.data.aae140);//险种类型
		odin.setSelectValue('eaa005', record.data.eaa005);//缴费基数取值类型
		document.all.eaa006.value = record.data.eaa006;	//缴费基数
		odin.setSelectValue('eaa004', record.data.eaa004);	//征缴比例取值类型
		document.all.aaa041.value = record.data.aaa041;	//个人缴费比例
		document.all.eaa007.value = record.data.eaa007;	//个人缴费金额
		document.all.aaa042.value = record.data.aaa042;	//单位缴费比例
		document.all.eaa010.value = record.data.eaa010;	//单位缴费金额
		document.all.aaa046.value = record.data.aaa046;	//财政划拨比例
		document.all.eaa013.value = record.data.eaa013;	//财政划拨金额
		document.all.aaa048.value = record.data.aaa048;	//其他一缴费比例
		document.all.eaa014.value = record.data.eaa014;	//其他一缴费金额
		document.all.aaa050.value = record.data.aaa050;	//其他二缴费比例
		document.all.eaa040.value = record.data.eaa040;	//其他二缴费金额
		
		document.all.ezd001.value = record.data.ezd001;//特殊标志
		document.all.aae100.value = record.data.aae100;//当前有效标志
		
	}
//////////////显示补缴划账规则信息////////////////
	function getTransferRulesSucc(response){
		var aa49Store = Ext.getCmp('aa49').store;
		var aa49Data = new Array(response.data.length);
		for(var i = 0; i < response.data.length; i++){
			aa49Data[i] = new Ext.data.Record({});
			aa49Data[i].data.aaz316 = response.data[i].aaz316;	//划账规则ID
			//var aae041_ = response.data[i].aae041.toString();//开始年月
			aa49Data[i].data.aae041_ = response.data[i].aae041;
				//aa49Data[i].data.aae041_ = aae041_.substr(0,4)+"-"+aae041_.substr(5,2);
			//var aae042_ = response.data[i].aae042.toString();//结束年月
			aa49Data[i].data.aae042_ = response.data[i].aae042;
				//aa49Data[i].data.aae042_ = aae042_.substr(0,4)+"-"+aae042_.substr(5,2);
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
			aa49Data[i].data.aae100_ = response.data[i].aae100;//当前有效标志
		}
		aa49Store.removeAll();
  		aa49Store.add(aa49Data);
	}
	/////////双击显示划账规则信息/////////////
	function doubleclick2()
	{
		var grid = Ext.getCmp('aa49');
		var record = grid.getSelectionModel().getSelections()[0];
		
		document.all.aaz316.value = record.data.aaz316;//划账规则ID
		document.all.aae041_.value = record.data.aae041_;//开始年月
		document.all.aae042_.value = record.data.aae042_;//结束年月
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
		document.all.aae100_.value = record.data.aae100_;//当前有效标志
	}
	//保存
	function save(){
		var aaz314 = document.all.aaz314.value;
		var aaz316 = document.all.aaz316.value;
		if(aaz314=="")
		{
			alert("如果是新补缴缴费规则，请添加信息后先点‘新增’按钮；否则请先选择一条补缴缴费规则进行修改再保存");
			return false;
		}
		var flag = document.all.flag.value;
		if(flag==1)
			{
			if(aaz316=="")
			{
				alert("如果是新补缴缴费划账规则，请添加信息后先点‘新增’按钮；否则请先选择一条补缴缴费划账规则进行修改再保存");
				return false;
			}
		}
		odin.submit(document.DeferredParaForm,saveSucc,null);
	}
	
	function saveSucc(){
		alert("保存成功");
		var flag = document.all.flag.value;
		if(flag==1)
		    claerTransferRules();
		else
			claerPayRules();
	}
	///////////检验缴费规则开始年月////////////
	function checkAae041(obj)
	{
		var aae041=obj.value;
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
	     obj.value=aae041;
		}
	}
	///////////检验缴费规则结束年月////////////
	function checkAae042(obj)
	{
		var aae041=document.all.aae041.value;
		if(aae041==""||aae041==null){
			alert("先输入开始年月");
			document.all.aae041.focus();
			return false;
		}
        aae041=aae041.substr(0,4)+""+aae041.substr(5,2);
		var aae042=document.all.aae042.value;
        
		if(aae042!=""&&aae042!=null){
			if(aae042.length<6){
	            alert("开始年月格式不对，手动输时正确的格式为『198410』！");
	            document.all.aae042.value="";
				document.all.aae042.focus();
	            return false;
			 }
			if(obj.value.indexOf("-")>-1){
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
	        if(month<10){
	          month="0"+month;
	        }
	     document.all.aae042.value=aae042;
		}
	}
	///////////检验缴费划账规则结束年月////////////
	function checkAae042_(obj)
	{
		var aae041=document.all.aae041_.value;
		if(aae041==""||aae041==null){
			alert("先输入开始年月");
			document.all.aae041.focus();
			return false;
		}
        aae041=aae041.substr(0,4)+""+aae041.substr(5,2);
		var aae042=document.all.aae042_.value;
        var date=new Date();
        var year=date.getYear();
        var month=date.getMonth()+1;
        
		if(aae042!=""&&aae042!=null){
			if(aae042.length<6){
	            alert("开始年月格式不对，手动输时正确的格式为『198410』！");
	            document.all.aae042.value="";
				document.all.aae042.focus();
	            return false;
			 }
			if(obj.value.indexOf("-")>-1){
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
	        if(month<10){
	          month="0"+month;
	        }
	        var dateValue=year+""+month;
	        if((aae042-dateValue>0)==true){
	            alert("结束日期不能大于开始日期！");
	            document.all.aae042.value="";
				document.all.aae042.focus();
	            return false;
	        }
	     //aae042=aae042=aae042.substr(0,4)+"-"+aae042.substr(4,2);
	     document.all.aae042_.value=aae042;
		}
	}
	function clear(){
		odin.reset();
	}
//////////////缴费规则信息输入框全部置空///////////////
	function claerPayRules()
	{
		document.all.aaz314.value = "";	//补缴规则参数ID
		odin.setSelectValue('aaa121', "");//业务类型
		document.all.aae041.value = "";	//开始年月
		document.all.aae042.value = "";	//结束年月
		odin.setSelectValue('aae140', "");//险种类型
		odin.setSelectValue('eaa005', 1);//缴费基数取值类型
		document.all.eaa006.value = "";	//缴费基数
		odin.setSelectValue('eaa004', 1);	//征缴比例取值类型
		document.all.aaa041.value = "";	//个人缴费比例
		document.all.eaa007.value = "";	//个人缴费金额
		document.all.aaa042.value = "";	//单位缴费比例
		document.all.eaa010.value = "";	//单位缴费金额
		document.all.aaa046.value = "";	//财政划拨比例
		document.all.eaa013.value = "";	//财政划拨金额
		document.all.aaa048.value = "";	//其他一缴费比例
		document.all.eaa014.value = "";	//其他一缴费金额
		document.all.aaa050.value = "";	//其他二缴费比例
		document.all.eaa040.value = "";	//其他二缴费金额
		document.all.ezd001.value = 1;//特殊标志
		document.all.aae100.value = 1;//当前有效标志
		
		getPayRules();//刷新缴费规则
	}
	//////////////缴费划账规则信息输入框全部置空///////////////
	function claerTransferRules()
	{
		document.all.aaz316.value = "";//划账规则ID
		document.all.aae041_.value = "";//开始年月
		document.all.aae042_.value = "";//结束年月
		odin.setSelectValue('eaa047', 1);//划账基数取值类型
		document.all.eaa048.value =  "";//划账基数
		odin.setSelectValue('eaa041', 1);//划账比例取值类型
		document.all.aaa045.value = "";	//个人划账比例
		document.all.eaa042.value = "";	//个人划账金额	
		document.all.aaa043.value = "";	//单位划账比例
		document.all.eaa043.value = "";	//单位划账金额
		document.all.aaa047.value = "";	//财政划账比例
		document.all.eaa044.value = "";	//财政划账金额	
		document.all.aaa049.value = "";	//其他一划账比例
		document.all.eaa045.value = "";	//其他一划账金额
		document.all.aaa051.value = "";	//其他二划账比例
		document.all.eaa046.value = "";	//其他二划账金额
		document.all.aae100_.value = 1;//当前有效标志
		
		huazhang();
	}
	
	

