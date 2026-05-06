	function selectSucc(response){
		document.all.aaz001_s.value = document.all.aaz001.value;	//组织ID
	}
	
	//获取财务客户往来核算规则参数信息
	function get(){
		var ead005 = document.all.ead005.value;
		if(ead005 == ""){
			alert("请输入账套编码");
		}
		else{
			getFinanceClientPara(ead005, getSucc, null);	//根据账套编码获取财务客户往来核算规则参数信息
		}
	}
	
	function getSucc(response){
		var ad26Store = Ext.getCmp('ad26').store;
		var ad26Data = new Array(response.data.length);
		for(var i = 0; i < response.data.length; i++){
			ad26Data[i] = new Ext.data.Record({});
			ad26Data[i].data.ead174 = response.data[i].ead174;	//财务参数ID
			ad26Data[i].data.ead005 = response.data[i].ead005;	//账套编码
			ad26Data[i].data.ead148 = response.data[i].ead148;	//客户编码
			ad26Data[i].data.ead175 = response.data[i].ead175;	//编码名称
			ad26Data[i].data.aaz001 = response.data[i].aaz001;	//组织ID
		}
		ad26Store.removeAll();
		ad26Store.add(ad26Data);
	}
	//双击显示编辑
	function doubleclick(){
		var grid = Ext.getCmp('ad26');
		var record = grid.getSelectionModel().getSelections()[0];
		document.all.ead174.value = record.data.ead174;	//财务参数ID
		odin.setSelectValue('ead005', record.data.ead005);	//账套编码
		document.all.ead148.value = record.data.ead148;	//客户编码
		document.all.ead175.value = record.data.ead175;	//编码名称
		document.all.eab001.value = "";
		document.all.aae044.value = "";
		document.all.aaz001_s.value = record.data.aaz001;	//组织ID
		document.all.aaz001.value = record.data.aaz001
		
	}
	//增加
	function add(){
		odin.reset();
		document.all.ead174.value = "0";
	}
	//保存
	function save(){
		odin.submit(document.financeclientparaForm, saveSucc, null);
	}
	
	function saveSucc(){
		alert("保存成功");
		document.all.ead174.value = "0";	//财务参数ID
		document.all.ead148.value = "";	//客户编码
		document.all.ead175.value = "";//编码名称
		document.all.eab001.value = "";
		document.all.aae044.value = "";
		document.all.aaz001_s.value = "";	//组织ID
		document.all.aaz001.value = "";
		var ead005 = document.all.ead005.value;
		getFinanceClientPara(ead005, getSucc, null);
	}

