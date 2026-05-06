	//获取财务供应商往来核算参数信息
	function get(){
		var ead005 = document.all.ead005.value;
		if(ead005 == ""){
			alert("请输入账套编码");
		}
		else{
			getFinanceProviderPara(ead005, getSucc, null);	//根据账套编码获取财务供应商往来核算参数信息
		}
	}
	
	function getSucc(response){
		var ad25Store = Ext.getCmp('ad25').store;
		var ad25Data = new Array(response.data.length);
		for(var i = 0; i < response.data.length; i++){
			ad25Data[i] = new Ext.data.Record({});
			ad25Data[i].data.ead174 = response.data[i].ead174;	//财务参数ID
			ad25Data[i].data.ead005 = response.data[i].ead005;	//账套编码
			ad25Data[i].data.ead147 = response.data[i].ead147;	//供应商编码
			ad25Data[i].data.ead175 = response.data[i].ead175;	//编码名称
			ad25Data[i].data.aaz107 = response.data[i].aaz107;	//医疗机构ID
		}
		ad25Store.removeAll();
		ad25Store.add(ad25Data);
	}
	//双击显示编辑
	function doubleclick(){
		var grid = Ext.getCmp('ad25');
		var record = grid.getSelectionModel().getSelections()[0];
		document.all.ead174.value = record.data.ead174;	//财务参数ID
		odin.setSelectValue('ead005', record.data.ead005);	//账套编码
		document.all.ead147.value = record.data.ead147;	//供应商编码
		document.all.ead175.value = record.data.ead175;	//编码名称
		document.all.aaz107.value = record.data.aaz107;	//医疗机构ID
	}
	//增加
	function add(){
		odin.reset();
		document.all.ead174.value = "0";
	}
	//保存
	function save(){
		odin.submit(document.financeproviderparaForm, saveSucc, null);
	}
	
	function saveSucc(){
		alert("保存成功");
		var ead005 = document.all.ead005.value;	//账套编码
		getFinanceProviderPara(ead005, getSucc, null);	//获取更新后的信息
		document.all.ead174.value = "0";	//财务参数ID
		document.all.ead147.value = "";	//供应商编码
		document.all.ead175.value = "";	//编码名称
		document.all.aaz107.value = "";	//医疗机构ID
		
	}

