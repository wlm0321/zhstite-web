	//查询已申报缴费基数的单位信息
	function Search(){
		var year = document.all.year.value;
		if(year == "" || year == null){
			alert("请输入年度");
		}
		else{
			getOrgInfo(year, getSucc, null);
		}
	}
	
	function getSucc(response){
		var gridStore = Ext.getCmp('grid').store;
		var gridData = new Array(response.data.length);
		for(var i = 0; i < response.data.length; i++){
			gridData[i] = new Ext.data.Record({});
			gridData[i].data.check = true;
			gridData[i].data.aaz001 = response.data[i].key;	//单位ID
			gridData[i].data.aae044 = response.data[i].value;	//单位名称
		}
		gridStore.removeAll();
		gridStore.add(gridData);
	}
	
	//启动缴费基数
	function TakeEffect(){
		var year = document.all.year.value;
		if(year == null || year == ""){
			alert("请输入年度");
		}
		else{
			var grid = odin.getGridJsonData('grid');
			takeeffectContrBase(year, grid, takeeffectSucc, null);	
		}
	}
	
	function takeeffectSucc(){
		alert("年度缴费基数启动成功");
	}
	function clear(){}
	function compute(){}
	function query(){
		Search();
	}
	function save(){
		TakeEffect();
	}
		

