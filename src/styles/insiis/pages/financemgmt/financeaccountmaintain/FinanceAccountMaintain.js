	//获取财务社保账号信息
	function get(){
		var ead005=document.all.ead005.value;
		getFinanceAccount(ead005,getSucc, null);
	}
	
	function getSucc(response){
		var ad03Store = Ext.getCmp('ad03').store;
		var ad03Data = new Array(response.data.length);
		for(var i = 0; i < response.data.length; i++){
			ad03Data[i] = new Ext.data.Record({});
			ad03Data[i].data.ead014 = response.data[i].ead014;	//ID
			ad03Data[i].data.aae009 = response.data[i].aae009;	//社保账户名称
			ad03Data[i].data.ead015 = response.data[i].ead015;	//账户类型
			ad03Data[i].data.aae008 = response.data[i].aae008;	//开户银行
			ad03Data[i].data.aae010 = response.data[i].aae010;	//账号
			ad03Data[i].data.ead005 = response.data[i].ead005;	//账套编码
			ad03Data[i].data.ead004 = response.data[i].ead004;	//科目编码
			ad03Data[i].data.ead006 = response.data[i].ead006;	//科目名称
			ad03Data[i].data.ead011 = response.data[i].ead011;	//借贷方向
			ad03Data[i].data.ead007 = response.data[i].ead007;	//是否部门核算
			ad03Data[i].data.ead008 = response.data[i].ead008;	//是否项目核算
			ad03Data[i].data.ead009 = response.data[i].ead009;	//是否客户往来
			ad03Data[i].data.ead010 = response.data[i].ead010;	//是否供应商往来
			ad03Data[i].data.ead145 = response.data[i].ead145;	//项目核算编码
			ad03Data[i].data.aae100 = response.data[i].aae100;	//有效标记
		}
		ad03Store.removeAll();
		ad03Store.add(ad03Data);
	}
	//双击显示编辑
	function doubleclick(){
		var grid = Ext.getCmp('ad03');
		var response = grid.getSelectionModel().getSelections()[0];
		document.all.ead014.value = response.data.ead014;	//ID
		document.all.aae009.value = response.data.aae009;	//社保账户名称
		odin.setSelectValue('ead015', response.data.ead015);	//账户类型
		odin.setSelectValue('aae008', response.data.aae008);	//开户银行
		document.all.aae010.value = response.data.aae010;	//账号
		odin.setSelectValue('ead005', response.data.ead005);	//账套编码
		document.all.ead004.value = response.data.ead004;	//科目编码
		document.all.ead006.value = response.data.ead006;	//科目名称
		odin.setSelectValue('ead011', response.data.ead011);	//借贷方向
		odin.setSelectValue('ead007', response.data.ead007);	//是否部门核算
		odin.setSelectValue('ead008', response.data.ead008);	//是否项目核算
		odin.setSelectValue('ead009', response.data.ead009);	//是否客户往来
		odin.setSelectValue('ead010', response.data.ead010);	//是否供应商往来
		filterEAD145();		//根据账套过滤项目核算编码
		odin.setSelectValue('ead145', response.data.ead145);	//项目核算编码
		odin.setSelectValue('aae100', response.data.aae100);	//有效标记
	}
	//增加
	function add(){
		document.all.ead014.value = "0";	//ID
		document.all.aae009.value = "";		//社保账户名称
		odin.setSelectValue('ead015', "");	//账户类型
		odin.setSelectValue('aae008', "");	//开户银行
		document.all.aae010.value = "";		//账号
		odin.setSelectValue('ead005', "");	//账套编码
		document.all.ead004.value = "";		//科目编码
		document.all.ead006.value = "";		//科目名称
		odin.setSelectValue('ead011', "");	//借贷方向
		odin.setSelectValue('ead007', "");	//是否部门核算
		odin.setSelectValue('ead008', "");	//是否项目核算
		odin.setSelectValue('ead009', "");	//是否客户往来
		odin.setSelectValue('ead010', "");	//是否供应商往来
		odin.setSelectValue('ead145', "");	//项目核算编码
		odin.setSelectValue('aae100', "");	//有效标记
	}
	//保存
	function save(){
		odin.submit(document.financeaccountForm, saveSucc, null);
	}
	
	function saveSucc(){
		alert("保存成功");
		add();
		var ead005=document.all.ead005.value;
		getFinanceAccount(ead005,getSucc, null);
	}
	//根据账套过滤项目核算编码
	function filterEAD145(){
		var ead005 = document.all.ead005.value;
		odin.loadDataForSelectStore('ead145','EAD145',ead005,null);
	}
	function deleteChange(){
		odin.reset();
	}

