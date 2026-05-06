function query(){
getInsInfo();
}
	//获取单位险种关系信息
	function getInsInfo(){
		var aab019 = document.all.aab019.value;
		if(aab019 == ""){
			alert("请输入单位性质");
		}
		else{
			getOrgInsRelation(aab019, getSucc, null);	//根据单位性质获取单位性质参保险种对应关系信息
		}
	}
	
	function getSucc(response){
		var ea01Store = Ext.getCmp("ea01").store
		var ea01Data = new Array(response.data.length);
		for(var i = 0; i < response.data.length; i++){
			ea01Data[i] = new Ext.data.Record({});
			ea01Data[i].data.eaa017 = response.data[i].eaa017;	//单位性质参保险种关系ID
			ea01Data[i].data.aae140 = response.data[i].aae140;	//险种
			ea01Data[i].data.aaz289 = response.data[i].aaz289;	//征缴规则参数
			ea01Data[i].data.aab033 = response.data[i].aab033;	//征收方式
			ea01Data[i].data.eaa018 = response.data[i].eaa018;
			if(response.data[i].eaa018 == "1"){					//默认选中
				ea01Data[i].data.eaa018.checked = true;
			}
			else{
				ea01Data[i].data.eaa018.checked = false;
			}
		}
		ea01Store.removeAll();
  		ea01Store.add(ea01Data);
	}
	
	function doubleclick(){
		var grid = Ext.getCmp('ea01');
		var record = grid.getSelectionModel().getSelections()[0];
		document.all.eaa017.value = record.data.eaa017;		//单位性质参保险种关系ID
		odin.setSelectValue('aae140', record.data.aae140);	//险种
		odin.loadDataForSelectStore('aaz289','AAZ289',record.data.aae140,null);
		odin.setSelectValue('aaz289', record.data.aaz289);	//征缴规则参数
		odin.setSelectValue('aab033', record.data.aab033);	//征收方式
		if(record.data.eaa018 == 1){						//默认选中
			document.all.eaa018_check.checked = true;
		}
		else{
			document.all.eaa018_check.checked = false;
		}
	}
	
	function add(){
		odin.reset();
		document.all.eaa017.value = 0;
	}
	
	function save(){
		if(document.all.eaa018_check.checked){	//当前有效标志，如果选择则为”1“，否则为”0“
			document.all.eaa018.value = "1";
		}
		else{
			document.all.eaa018.value = "0";
		}
		odin.submit(document.orginsrelationForm, saveSucc, null);
	}
	
	function saveSucc(){
		alert("保存成功");
		var aab019 = document.all.aab019.value;
		//将输入区置为空
		odin.setSelectValue('aab019', aab019);	//单位性质
		document.all.eaa017.value = "";		//单位性质参保险种关系ID
		odin.setSelectValue('aae140', "");	//险种
		odin.setSelectValue('aaz289', "");	//征缴规则参数
		odin.setSelectValue('aab033', "");	//征收方式
		document.all.eaa018_check.checked = false;	//默认选中标志
		document.all.eaa017.value = 0;
		//获取最新信息
		getOrgInsRelation(aab019, getSucc, null);
	}
	
	//根据险种过滤征缴规则参数
	function filter(){
		var aae140 = document.all.aae140.value;
		odin.loadDataForSelectStore('aaz289','AAZ289',aae140,null);
	}
	function clear(){}
	function compute(){}

