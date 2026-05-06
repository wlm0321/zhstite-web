	//查询
	function query()
	{
		var aae140 = document.all.aae140.value;
		if(aae140 == ""){
			alert("请输入险种信息");
		}
		
	}
	//获取基数规则参数
	function getbasepara(){
		var aae140 = document.all.aae140.value;
		getBasePara(aae140, getSucc, null);	//根据险种获取基数规则参数信息
	}
	
	function getSucc(response){
		var aa06Store = Ext.getCmp("aa06").store
		var aa06Data = new Array(response.data.length);
		for(var i = 0; i < response.data.length; i++){
			aa06Data[i] = new Ext.data.Record({});
			aa06Data[i].data.aae140 = response.data[i].aae140;	//险种类型
			aa06Data[i].data.aaz136 = response.data[i].aaz136;	//基数核定规则参数ID
			aa06Data[i].data.aaa023 = response.data[i].aaa023;	//基数核定规则名称
			aa06Data[i].data.aaa022 = response.data[i].aaa022;	//参考基准类型(市社平)
			aa06Data[i].data.eaa015 = response.data[i].eaa015;	//上限值参考类型
			aa06Data[i].data.eaa016 = response.data[i].eaa016;	//下限值参考类型
		}
		aa06Store.removeAll();
  		aa06Store.add(aa06Data);
	}
	//双击显示编辑
	function doubleclick(){
		var grid = Ext.getCmp('aa06');
		var record = grid.getSelectionModel().getSelections()[0];
		document.all.aaz136.value = record.data.aaz136;	//基数核定规则参数ID
		document.all.aaa023.value = record.data.aaa023;	//基数核定规则名称
		odin.setSelectValue('aae140', record.data.aae140);	//参考基准类型(市社平)
		odin.setSelectValue('aaa022', record.data.aaa022);	//参考基准类型(市社平)
		odin.setSelectValue('eaa015', record.data.eaa015);	//上限值参考类型
		odin.setSelectValue('eaa016', record.data.eaa016);	//下限值参考类型
	}
	//新增
	function add(){
		document.all.aaz136.value = "0";	//基数核定规则参数ID默认为0
		save();
	}
	//保存
	function save(){
		var aaz136=document.all.aaz136.value;
		if(aaz136==''||aaz136==null)
		{
			alert('如果新增，请点击新增；否则请选择一条规则进行修改再点击保存');
			return false;
		}
		odin.submit(document.baseparaForm, saveSucc, null);
	}
	
	function saveSucc(){
		alert("保存成功");
		clear();
	}
	/////////检验规则名是否重复
	/*
	function checkAaa023()
	{
		var aaa023 = document.all.aaa023.value;
		var data = odin.ext.getCmp('aaa023').store.data;
		for(var i=0;i<data.length;i++)
		{
			alert('基数规则名重复，请重新输入');
			document.all.aaa023.value='';
			return false;
		}
	}
	* */
	function compute(){}
	function clear()
	{
		document.all.aaz136.value = "";	//基数核定规则参数ID
		document.all.aaa023.value = "";	//基数核定规则名称
		odin.setSelectValue('aaa022', "");	//参考基准类型(市社平)
		odin.setSelectValue('eaa015', "");	//上限值参考类型
		odin.setSelectValue('eaa016', "");	//下限值参考类型
		getbasepara();
	}
	
	
	
	
	

