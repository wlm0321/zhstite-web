
	//新增
	function add(){
		document.all.aaz314.value = 0;//表示补缴缴费规则新增
		save();
	}
	//////查询
	function query(){
		var aaa121 = document.all.aaa121.value;
		if(aaa121=="")
		{
			alert("必须选择业务类型");
			return false;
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
			aa51Data[i].data.eaa081 = response.data[i].eaa081;  //规则名
			aa51Data[i].data.aaa121 = response.data[i].aaa121;	//业务类型
			aa51Data[i].data.aae041 = response.data[i].aae041; //开始年月
			aa51Data[i].data.aae042 = response.data[i].aae042;	//结束年月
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
			aa51Data[i].data.aaa045 = response.data[i].aaa045;	//个人划账比例
			aa51Data[i].data.eaa042 = response.data[i].eaa042;	//个人划账金额	
			aa51Data[i].data.aaa043 = response.data[i].aaa043;	//单位划账比例
			aa51Data[i].data.eaa043 = response.data[i].eaa043;	//单位划账金额
			aa51Data[i].data.aaa047 = response.data[i].aaa047;	//财政划账比例
			aa51Data[i].data.eaa044 = response.data[i].eaa044;	//财政划账金额	
			aa51Data[i].data.aaa049 = response.data[i].aaa049;	//其他一划账比例
			aa51Data[i].data.eaa045 = response.data[i].eaa045;	//其他一划账金额
			aa51Data[i].data.aaa051 = response.data[i].aaa051;	//其他二划账比例
			aa51Data[i].data.eaa046 = response.data[i].eaa046;	//其他二划账金额
			
			aa51Data[i].data.ezd001 = response.data[i].ezd001;//特殊标志
			aa51Data[i].data.aae100 = response.data[i].aae100;//当前有效标志
		}
		aa51Store.removeAll();
  		aa51Store.add(aa51Data);
	}
	//双击显示缴费规则信息////////////////
	function doubleclick(){
		var grid = Ext.getCmp('aa51');
		var record = grid.getSelectionModel().getSelections()[0];
		
		document.all.aaz314.value = record.data.aaz314;	//补缴规则参数ID
		document.all.eaa081.value = record.data.eaa081; //规则名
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
		odin.setSelectValue('ezd001', record.data.ezd001);//特殊标志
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
		odin.setSelectValue('aae100', record.data.aae100);//当前有效标志
		
	}
	//保存
	function save(){
		//var flag=checkDate();
		//if(flag!=false)
		//{
			var aaz314 = document.all.aaz314.value;
			if(aaz314=="")
			{
				alert('如果是新增规则请点"新增"；否则请选择已有规则修改后再点"保存"');
				return false;
			}
			odin.submit(document.DeferredPayRulesForm,saveSucc,null);
		//}
		//else
			//return false;
	}
	
	function saveSucc(){
		alert("保存成功");
		clearPayRules();
	}
	///////////检验缴费规则开始年月////////////
	function checkAae041()
	{
		var aae041=document.all.aae041.value;
		aae041 = aae041.replace(/\s|\-/g, "");//去掉所有空格及"-"
		if(aae041!=""&&aae041!=null){
			 if(aae041.length<6){
	          alert("开始年月格式不对，手动输时正确的格式为『198410』！");
	          document.all.aae041.value="";
			  document.all.aae041.focus();
	          return false;
			 }
	     document.all.aae041.value = aae041;
		}
		checkAae042();
	}
	///////////检验缴费规则结束年月////////////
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
		aae042 = aae042.replace(/\s|\-/g, "");//去掉所有空格及"-"
		if(aae042!=""&&aae042!=null){
			if(aae042.length<6){
	            alert("开始年月格式不对，手动输时正确的格式为『198410』！");
	            document.all.aae042.value="";
				document.all.aae042.focus();
	            return false;
			 }
			if((aae041-aae042>0)==true)
			{
				alert("结束年月不能小于开始年月");
	            document.all.aae042.value="";
				document.all.aae042.focus();
				return false;
			}
	     document.all.aae042.value=aae042;
		}
		//checkDate();
	}
	//////////检验起止年月和已有同种规则是否冲突
	function checkDate()
	{
		var aaz314 = document.all.aaz314.value;
		var aaa121 = document.all.aaa121.value;
		var aae140 = document.all.aae140.value;
		var ezd001 = document.all.ezd001.value;
		var aae041 = document.all.aae041.value;
		var aae042 = document.all.aae042.value;
		
		var data = odin.ext.getCmp('aa51').store.data;
		for(var i=0;i<data.length;i++)
		{
			if(data.itemAt(i).get('aaz314')!=aaz314&&data.itemAt(i).get('aaa121')==aaa121&&
			   data.itemAt(i).get('aae140')==aae140&&data.itemAt(i).get('ezd001')==ezd001&&
			   data.itemAt(i).get('aae100')=='1')
			{
				if((aae041-data.itemAt(i).get('aae041')<=0&&aae042-data.itemAt(i).get('aae041')>0)&&
				   (aae041-data.itemAt(i).get('aae041')>=0&&aae041-data.itemAt(i).get('aae041')<=0))
				{
					odin.setSelectValue('aaa121_', data.itemAt(i).get('aaa121'));//业务类型
					odin.setSelectValue('aae140_', data.itemAt(i).get('aae140'));//险种类型
					odin.setSelectValue('ezd001_', data.itemAt(i).get('ezd001'));//特殊标志
					document.all.aae041_.value=data.itemAt(i).get('aae041');
					document.all.aae042_.value=data.itemAt(i).get('aae042');
					document.all.eaa081_.value=data.itemAt(i).get('eaa081');
	   				Ext.getCmp('mygroupbox').show();
				   	alert('要保存的规则和已有规则的起止年月有交集，具体请看"起止年月有交集的已有规则"');
				   	return false;
				}
			}
		}
	}
	//判断同类规则的规则名是否重复
	function checkEaa081()
	{
		var eaa081 = document.all.eaa081.value;
		var aaa121 = document.all.aaa121.value
		var aae140 = document.all.aae140.value;
		var ezd001 = document.all.ezd001.value;
		var data=odin.ext.getCmp('aa51').store.data;
		for(var i=0;i<data.length;i++)
		{
			if(data.itemAt(i).get('eaa081')==eaa081&&data.itemAt(i).get('aaa121')==aaa121&&
				data.itemAt(i).get('aae140')==aae140&&data.itemAt(i).get('ezd001')==ezd001)
			{
				alert('补缴缴费规则名重复，请重新输入');
				document.all.eaa081.value='';
				return false;
			}
		}
	}
//////////////缴费规则信息输入框全部置空///////////////
	function clearPayRules()
	{
		document.all.aaz314.value = "";	//补缴规则参数ID
		document.all.eaa081.value = ""; //规则名称
		//odin.setSelectValue('aaa121', "");//业务类型
		document.all.aae041.value = "";	//开始年月
		document.all.aae042.value = "";	//结束年月
		odin.setSelectValue('aae140', "");//险种类型
		odin.setSelectValue('eaa005', 1);//缴费基数取值类型
		document.all.eaa006.value = "0";	//缴费基数
		odin.setSelectValue('eaa004', 1);	//征缴比例取值类型
		document.all.aaa041.value = "0";	//个人缴费比例
		document.all.eaa007.value = "0";	//个人缴费金额
		document.all.aaa042.value = "0";	//单位缴费比例
		document.all.eaa010.value = "0";	//单位缴费金额
		document.all.aaa046.value = "0";	//财政划拨比例
		document.all.eaa013.value = "0";	//财政划拨金额
		document.all.aaa048.value = "0";	//其他一缴费比例
		document.all.eaa014.value = "0";	//其他一缴费金额
		document.all.aaa050.value = "0";	//其他二缴费比例
		document.all.eaa040.value = "0";	//其他二缴费金额
		odin.setSelectValue('ezd001', '00');//特殊标志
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
		
		getPayRules();//刷新缴费规则
	    Ext.getCmp('mygroupbox').hide();
	}
	//清屏
	function clear(){
		clearPayRules();
	}
	////跳转到补缴划账界面
	/*function turn()
	{
		var aaz314 = document.all.aaz314.value;
		if(aaz314=="")
		{
			alert("请先选择补缴缴费规则");
			return false;
		}
   		if(aaz314==0)
   		{
   			alert("请先保存新增的补缴缴费规则");
   			return false;
   		}
   		odin.confirm("是否确定根据选择的补缴缴费规则跳转到补缴划账规则页面？",doOther,"提示");
	}
	 function doOther(btn){
    	if(btn=="ok"){
            var aaz314 = document.all.aaz314.value;
    		loadOrgPage(aaz314);
    	}
    	else 
    	    odin.reset();
    }
    function loadOrgPage(aaz314){
  	var tabs=top.main.tabs;
	var aid="4334ce268568b25b4127e90b563e76aa"; //模块编码，非子系统编码 	   
	var tab=tabs.getItem(aid);
	if (tab){tabs.remove(tab);}
    odin.loadPageInTab("4334ce268568b25b4127e90b563e76aa","/pages/fundcollection/deferredparamaintain/OpenDeferredTransferRulesAction.do?orgid="+aaz314+"",false,"");
    }
	*/
	
	

