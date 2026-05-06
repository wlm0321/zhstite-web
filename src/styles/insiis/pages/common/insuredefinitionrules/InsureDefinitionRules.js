/**
 * 单位险种定义规则
 * @author 金光亮
 */   
 ///////////根据险种过滤征缴规则参数
 function getRulesType()
 {
 	var aae140 = document.all.aae140.value;
 	odin.setSelectValue("aaz289",null);
   	odin.loadDataForSelectStore('aaz289','AAZ289',aae140,null,true);
   	getInsureRules();
 }
 function chearAaz289()
 {
   	var store = odin.ext.getCmp("aaz289_combo").store;
   	var count = store.getCount();
		for(i=0;i<count;i++){ 
			store.remove(store.getAt(0));
		}
 }
 function chearEzd001()
 {
 	var store = odin.ext.getCmp("ezd001_combo").store;
   	var count = store.getCount();
		for(i=0;i<count;i++){ 
			store.remove(store.getAt(0));
		}
 }
 /////////////////新增//////////////
   function add()
   {
 	 document.all.eaz130.value = 0;
 	 save();
   }
   ////////////保存///////////
    function save()
    {
    	var eaz130=document.all.eaz130.value;
    	if(eaz130==null||eaz130=='')
    	{
    		alert('如果是新增规则，请点击"新增"按钮；如果是修改，请选择一条规则修改后再点"保存"');
    		return false;
    	}
       odin.submit(document.all.InsureRulesForm,saveSuccess,null);
    }
    function saveSuccess()
    {
       alert("保存成功")
       clear();
    }
 	
	
	function clear()
	{
		document.all.eaz130.value = '';	//险种规则ID
		document.all.eaz131.value = '';	//险种规则名
		document.all.aaa027.value = '330400';	//统筹区编码
		//odin.setSelectValue('eab014', '');	//单位属性
		//odin.setSelectValue('aab019', '');	//单位类型
		//odin.setSelectValue('aae140', '');	//险种类型
		odin.setSelectValue('aab033', '2');	//征收方式
		odin.setSelectValue('aaz289', '');	//征缴规则参数类别
		odin.setSelectValue('ezd001', '');	//特殊标志
		odin.setSelectValue('eaa018', '1');	//默认选中
		odin.setSelectValue('eac086', '0');	//是否建账
		odin.setSelectValue('aae100', '1');	//当前有效标志
		chearAaz289();
		document.all.eaz138_s.value = '';	//险种规则名
		document.all.eaz138.value = '';	//险种规则名
   	    getInsureRules();
	}
	//////////////////桌面清屏/////////////////
	function clears()
	{
		odin.setSelectValue('aae140', '');	//险种类型
		clear();
	}
	/////////////根据征缴参数规则类别获取特殊标志///////
	function getEzd001()
	{
	 	var aaz289 = document.all.aaz289.value;
	 	getSpecialLogo(aaz289,getSpecialLogoSuccess,null)
	}
	function getSpecialLogoSuccess(response)
	{
		var f="AAA102 = '"+response.data+"'";
		odin.loadDataForSelectStore('ezd001','EZD001',null,f,true);
		odin.setSelectValue("ezd001",response.data);
	}
	//////////////////获取险种规则/////////////////
	function getInsureRules()
	{   
		var eab014 = document.all.eab014.value;
		var aab019 = document.all.aab019.value;
		var aae140 = document.all.aae140.value;
		getRules(eab014,aab019,aae140,getInsureRulesSuccFun,getInsureRulesFail);
	}
	/////////////根据单位属性和单位类型或者险种类型获取相关险种规则/////////////////
	function search()
	{
		var eab014 = document.all.eab014.value;
		var aab019 = document.all.aab019.value;
		if(eab014 == "" || eab014 == null)
		{
		  alert("请选择单位属性");
		  return false;
		}
		if(aab019 == "" || aab019 == null)
		{
		  alert("请选择单位类型");
		  return false;
		}
		clears();
		//getRules(eab014,aab019,null,getInsureRulesSuccFun,getInsureRulesFail);
	}
	/////////////显示所有险种规则////////////////
	function getInsureRulesSuccFun(response)
	{
		var ea33Store = Ext.getCmp('ea33').store;
		ea33Store.removeAll();
		var ea33Data = new Array(response.data.length);
		for(var i = 0; i < response.data.length; i++){
			ea33Data[i] = new Ext.data.Record({});
			ea33Data[i].data.eaz130 = response.data[i].eaz130;	//险种规则ID
			ea33Data[i].data.eaz131 = response.data[i].eaz131;	//险种规则名
			ea33Data[i].data.aaa027 = response.data[i].aaa027;	//统筹区编码
			ea33Data[i].data.eab014 = response.data[i].eab014;	//单位属性
			ea33Data[i].data.aab019 = response.data[i].aab019;	//单位类型
			ea33Data[i].data.aae140 = response.data[i].aae140;	//险种类型
			ea33Data[i].data.aab033 = response.data[i].aab033;	//征收方式
			ea33Data[i].data.aaz289 = response.data[i].aaz289;	//征缴规则参数类别
			ea33Data[i].data.ezd001 = response.data[i].ezd001;	//特殊标志
			ea33Data[i].data.eaa018 = response.data[i].eaa018;	//默认选中
			ea33Data[i].data.eac086 = response.data[i].eac086;	//是否建账
			ea33Data[i].data.aae100 = response.data[i].aae100;	//当前有效标志
			ea33Data[i].data.eaz138_s = response.data[i].eaz138_s;//绑定费率
			ea33Data[i].data.eaz138 = response.data[i].eaz138;//绑定费率
		}
		ea33Store.add(ea33Data);
	}
	function getInsureRulesFail(response)
	{
	    odin.showErrorMessage(response);
	    odin.reset();
	}
	/////////////////双击显示编辑///////////////
	function doubleclick(){
		var grid = Ext.getCmp('ea33');
		var record = grid.getSelectionModel().getSelections()[0];
		
		document.all.eaz130.value = record.data.eaz130;	//险种规则ID
		document.all.eaz131.value = record.data.eaz131;	//险种规则名
		document.all.aaa027.value = record.data.aaa027;	//统筹区编码
		odin.setSelectValue('eab014', record.data.eab014);	//单位属性
		odin.setSelectValue('aab019', record.data.aab019);	//单位类型
		odin.setSelectValue('aae140', record.data.aae140);	//险种类型
	 	var aae140 = document.all.aae140.value;
	 	odin.setSelectValue("aaz289",null);
	   	odin.loadDataForSelectStore('aaz289','AAZ289',aae140,null,true);
		odin.setSelectValue('aaz289', record.data.aaz289);	//征缴规则参数类别
		odin.setSelectValue('aab033', record.data.aab033);	//征收方式
		getEzd001();
		odin.setSelectValue('ezd001', record.data.ezd001);	//特殊标志
		odin.setSelectValue('eaa018', record.data.eaa018);	//默认选中
		odin.setSelectValue('eac086', record.data.eac086);	//是否建账
		odin.setSelectValue('aae100', record.data.aae100);	//当前有效标志
		document.all.eaz138_s.value = record.data.eaz138_s;	//绑定费率
		document.all.eaz138.value = record.data.eaz138;	//绑定费率
	}
	function checkEaz131()
	{
		var eaz131 = document.all.eaz131.value;
		var data = odin.ext.getCmp('eaz131').store.data;
		for(var i=0;i<data.length;i++)
		{
			alert('险种规则名重复，请重新输入');
			document.all.eaz131.value='';
			return false;
		}
	}
		
	function openeaz138(){
		var eaz138 = document.all.eaz138.value;
		var rs=window.showModalDialog(contextPath+"/pages/common/v_aa10.jsp?aaa100=AAZ289&hidden="+eaz138,null,"help:no;status:no;dialogWidth:50;dialogHeight:35");
		
		if(rs!=null){
			document.all.eaz138_s.value = rs.value;
			document.all.eaz138.value = rs.key;
		}else{
			document.all.eaz138_s.value = '';
			document.all.eaz138.value = '';
		}
	}
	
	

