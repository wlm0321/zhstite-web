
	//获取征缴规则参数
	function getCollPara(){
		var aae140 = document.all.aae140.value;
		getCollectionPara(aae140, getSucc, null);	//根据险种查询征缴规则参数		
	}
	////显示获取的征缴规则参数
	function getSucc(response){
		var aa05Store = Ext.getCmp("aa05").store
		var aa05Data = new Array(response.data.length);
		for(var i = 0; i < response.data.length; i++){
			aa05Data[i] = new Ext.data.Record({});
			aa05Data[i].data.eaz098 = response.data[i].eaz098;
			aa05Data[i].data.aaz289 = response.data[i].aaz289;
			aa05Data[i].data.aaa044 = response.data[i].aaa044;
			aa05Data[i].data.aaa027 = response.data[i].aaa027;
			aa05Data[i].data.aae140 = response.data[i].aae140;
			aa05Data[i].data.aae041 = response.data[i].aae041;
			aa05Data[i].data.aae042 = response.data[i].aae042;
			aa05Data[i].data.aaa041 = response.data[i].aaa041;
			aa05Data[i].data.eaa007 = response.data[i].eaa007;
			aa05Data[i].data.aaa042 = response.data[i].aaa042;
			aa05Data[i].data.eaa010 = response.data[i].eaa010;
			aa05Data[i].data.aaa046 = response.data[i].aaa046;
			aa05Data[i].data.eaa013 = response.data[i].eaa013;
			aa05Data[i].data.aaa048 = response.data[i].aaa048;
			aa05Data[i].data.eaa014 = response.data[i].eaa014;
			aa05Data[i].data.aaa050 = response.data[i].aaa050;
			aa05Data[i].data.eaa040 = response.data[i].eaa040;
			aa05Data[i].data.aaa045 = response.data[i].aaa045;
			aa05Data[i].data.eaa042 = response.data[i].eaa042;
			aa05Data[i].data.aaa043 = response.data[i].aaa043;
			aa05Data[i].data.eaa043 = response.data[i].eaa043;
			aa05Data[i].data.aaa047 = response.data[i].aaa047;
			aa05Data[i].data.eaa044 = response.data[i].eaa044;
			aa05Data[i].data.aaa049 = response.data[i].aaa049;
			aa05Data[i].data.eaa045 = response.data[i].eaa045;
			aa05Data[i].data.aaa051 = response.data[i].aaa051;
			aa05Data[i].data.eaa046 = response.data[i].eaa046;
			aa05Data[i].data.aaa053 = response.data[i].aaa053;
			aa05Data[i].data.aaz136 = response.data[i].aaz136;
			aa05Data[i].data.ezd001 = response.data[i].ezd001;
			aa05Data[i].data.aae300 = response.data[i].aae300;
			aa05Data[i].data.aae100 = response.data[i].aae100;
		}
		aa05Store.removeAll();
  		aa05Store.add(aa05Data);
	}
	//双击显示选定的征缴规则
	function doubleclick(){
		var grid = Ext.getCmp('aa05');
		var record = grid.getSelectionModel().getSelections()[0];
		document.all.eaz098.value = record.data.eaz098;	//征缴规则参数ID
		odin.setSelectValue('aaz289', record.data.aaz289);	//征缴规则参数类型
		document.all.aaa044.value = record.data.aaa044;	//征缴规则名称
		document.all.aaa027.value = record.data.aaa027;	//统筹区编码
		odin.setSelectValue('aae140', record.data.aae140); // 险种类型
		document.all.aae041.value = record.data.aae041;	//开始年月
		document.all.aae042.value = record.data.aae042;	//结束年月
		document.all.aaa041.value = record.data.aaa041;	//个人缴纳比例
		document.all.eaa007.value = record.data.eaa007;	//个人缴纳金额
		document.all.aaa042.value = record.data.aaa042;	//单位缴纳比例
		document.all.eaa010.value = record.data.eaa010;	//单位缴纳金额
		document.all.aaa046.value = record.data.aaa046;	//财政拨款比例(市)
		document.all.eaa013.value = record.data.eaa013;	//财政拨款金额(市)
		document.all.aaa048.value = record.data.aaa048;	//个帐缴纳统筹比例
		document.all.eaa014.value = record.data.eaa014;	//个帐缴纳统筹金额
		document.all.aaa050.value = record.data.aaa050;	//其他来源二缴纳比例
		document.all.eaa040.value = record.data.eaa040;	//其他来源二缴纳金额
		document.all.aaa045.value = record.data.aaa045;	//个人缴纳划账比例
		document.all.eaa042.value = record.data.eaa042;	//个人缴纳划账金额
		document.all.aaa043.value = record.data.aaa043;	//单位缴纳划账比例
		document.all.eaa043.value = record.data.eaa043;	//单位缴纳划账金额
		document.all.aaa047.value = record.data.aaa047;	//财政拨入账户比例
		document.all.eaa044.value = record.data.eaa044;	//财政拨入账户金额
		document.all.aaa049.value = record.data.aaa049;	//个帐缴纳统筹划账比例
		document.all.eaa045.value = record.data.eaa045;	//个帐缴纳统筹划账金额
		document.all.aaa051.value = record.data.aaa051;	//其他来源二缴纳划账比例
		document.all.eaa046.value = record.data.eaa046;	//其他来源二缴纳划账金额
		odin.setSelectValue('aaa053',record.data.aaa053); //动态分账标志
		odin.setSelectValue('aaz136',record.data.aaz136); //基数核定规则参数ID
		odin.setSelectValue('ezd001',record.data.ezd001); //特殊标志
		odin.setSelectValue('aae300',record.data.aae300); //一次性缴费标志
		odin.setSelectValue('aae100',record.data.aae100); //当前有效标志
		
		showfenzhang();
	}
	//新增
	function add(){
		document.all.eaz098.value = "0";
		save();
	}
	//保存
	function save(){
		//if(checkDate()!=false)
		//{
			var eaz098 = document.all.eaz098.value;
			if(eaz098==''||eaz098==null)
			{
				alert('如果是新增规则，请点击"新增"；否则请选择一条规则修改后再点保存');
				return false;
			}
			odin.submit(document.CollectionParaForm, saveSucc, null);
		//}
		//else
			//return false;
	}
	
	function saveSucc(){
		alert("保存成功");
		clear();
	}
	
	//根据险种获取基数核定规则参数以及存在的征缴规则参数
	function getAaz136(){
		var aae140 = document.all.aae140.value;
		odin.setSelectValue('aaz136','');
		clearAaz136();
		odin.loadDataForSelectStore('aaz136','AAZ136',aae140,null,null);
		
		odin.setSelectValue('aaz289','');
		clearAaz289();
		odin.loadDataForSelectStore('aaz289','AAZ289',aae140,null,null);
		clear();
	}
	function clearAaz136()
	{
		var store = odin.ext.getCmp("aaz136_combo").store;
   		var count = store.getCount();
		for(i=0;i<count;i++){
			store.remove(store.getAt(0));
		}
	}
	function clearAaz289()
	{
		var store = odin.ext.getCmp("aaz289_combo").store;
   		var count = store.getCount();
		for(i=0;i<count;i++){ 
			store.remove(store.getAt(0));
		}
	}
	//查询
	function query(){
		var aae140 = document.all.aae140.value;
		if(aae140 == ""){
			alert("请先选择险种信息");
			return false;
		}
		getCollPara();
	}
	function clear()
	{
		document.all.eaz098.value = 0;	//征缴规则参数ID
		odin.setSelectValue('aaz289', '');	//征缴规则参数类型
		document.all.aaa044.value = '';	//征缴规则名称
		//document.all.aaa027.value = record.data.aaa027;	//统筹区编码
		//odin.setSelectValue('aae140', record.data.aae140); // 险种类型
		document.all.aae041.value = '';	//开始年月
		document.all.aae042.value = '';	//结束年月
		document.all.aaa041.value = 0;	//个人缴纳比例
		document.all.eaa007.value = 0;	//个人缴纳金额
		document.all.aaa042.value = 0;	//单位缴纳比例
		document.all.eaa010.value = 0;	//单位缴纳金额
		document.all.aaa046.value = 0;	//财政拨款比例(市)
		document.all.eaa013.value = 0;	//财政拨款金额(市)
		document.all.aaa048.value = 0;	//个帐缴纳统筹比例
		document.all.eaa014.value = 0;	//个帐缴纳统筹金额
		document.all.aaa050.value = 0;	//其他来源二缴纳比例
		document.all.eaa040.value = 0;	//其他来源二缴纳金额
		document.all.aaa045.value = 0;	//个人缴纳划账比例
		document.all.eaa042.value = 0;	//个人缴纳划账金额
		document.all.aaa043.value = 0;	//单位缴纳划账比例
		document.all.eaa043.value = 0;	//单位缴纳划账金额
		document.all.aaa047.value = 0;	//财政拨入账户比例
		document.all.eaa044.value = 0;	//财政拨入账户金额
		document.all.aaa049.value = 0;	//个帐缴纳统筹划账比例
		document.all.eaa045.value = 0;	//个帐缴纳统筹划账金额
		document.all.aaa051.value = 0;	//其他来源二缴纳划账比例
		document.all.eaa046.value = 0;	//其他来源二缴纳划账金额
		odin.setSelectValue('aaa053','1'); //动态分账标志
		odin.setSelectValue('aaz136',''); //基数核定规则参数ID
		odin.setSelectValue('ezd001','00'); //特殊标志
		odin.setSelectValue('aae300','9'); //一次性缴费标志
		odin.setSelectValue('aae100','1'); //当前有效标志
		
		getCollPara();
	}
	///////////检验征缴规则开始年月////////////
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
	///////////检验征缴规则结束年月////////////
	function checkAae042()
	{
		var aae041=document.all.aae041.value;
		if(aae041==""||aae041==null){
			alert("先输入开始年月");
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
	}
	//////////检验起止年月和已有同种规则是否冲突
	function checkDate()
	{
		var eaz098 = document.all.eaz098.value;
		var aae140 = document.all.aae140.value;
		var ezd001 = document.all.ezd001.value;
		var aae041 = document.all.aae041.value;
		var aae042 = document.all.aae042.value;
		
		var data = odin.ext.getCmp('aa05').store.data;
		for(var i=0;i<data.length;i++)
		{
			if(data.itemAt(i).get('eaz098')!=eaz098&&data.itemAt(i).get('aae100')=='1'&&
			   data.itemAt(i).get('aae140')==aae140&&data.itemAt(i).get('ezd001')==ezd001)
			{
				if((aae041-data.itemAt(i).get('aae041')<=0&&aae042-data.itemAt(i).get('aae041')>0)&&
				   (aae041-data.itemAt(i).get('aae041')>=0&&aae041-data.itemAt(i).get('aae041')<=0))
				{
					odin.setSelectValue('aae140_', data.itemAt(i).get('aae140'));//险种类型
					odin.setSelectValue('ezd001_', data.itemAt(i).get('ezd001'));//特殊标志
					document.all.aae041_.value=data.itemAt(i).get('aae041');
					document.all.aae042_.value=data.itemAt(i).get('aae042');
					document.all.aaa044_.value=data.itemAt(i).get('aaa044');
	   				Ext.getCmp('mygroupbox').show();
				   	alert('要保存的规则和同类规则的起止年月有交集，具体请看"起止年月有交集的已有规则"');
				   	return false;
				}
			}
		}
	}
	////根据分账标志是否显示划账参数
	function showfenzhang()
	{
		var aaa053 = document.all.aaa053.value;
		if(aaa053=='0')
	    	Ext.getCmp('mygroupbox1').show();
	    else
	    	Ext.getCmp('mygroupbox1').hide();
	}
	/////检验规则名是否重复
	function checkAaa044()
	{
		var eaz098 = document.all.eaz098.value;
		var aaa044 = document.all.aaa044.value;
		var aae140 = document.all.aae140.value;
		var ezd001 = document.all.ezd001.value;
		var data=odin.ext.getCmp('aaa044').store.data;
		for(var i=0;i<data.length;i++)
		{
			if(data.itemAt(i).get('aaa044')==aaa044&&data.itemAt(i).get('eaz098')!=ezd098&&
				data.itemAt(i).get('aae140')==aae140&&data.itemAt(i).get('ezd001')==ezd001)
			{
				alert('征缴规则名重复，请重新输入');
				document.all.aaa044.value='';
				return false;
			}
		}
	}
	

